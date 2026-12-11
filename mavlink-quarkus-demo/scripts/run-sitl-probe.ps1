param(
    [int]$StartupTimeoutSeconds = 45,
    [int]$DisruptionTimeoutSeconds = 40,
    [switch]$SkipDisruption,
    [string]$MavenCmd = ""
)

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

$repoRoot = (Resolve-Path (Join-Path $PSScriptRoot "..\..")).Path
$containerName = "ardupilot-sitl-plane"
$stdoutLog = Join-Path $repoRoot "mavlink-quarkus-demo\target\sitl-probe.stdout.log"
$stderrLog = Join-Path $repoRoot "mavlink-quarkus-demo\target\sitl-probe.stderr.log"
$demoJob = $null

function Resolve-MavenCmd {
    param([string]$ConfiguredPath)

    if (-not [string]::IsNullOrWhiteSpace($ConfiguredPath)) {
        if (Test-Path $ConfiguredPath) {
            return (Resolve-Path $ConfiguredPath).Path
        }
        throw "MavenCmd not found: $ConfiguredPath"
    }

    $command = Get-Command mvn.cmd -ErrorAction SilentlyContinue
    if ($command -and (Test-Path $command.Source)) {
        return $command.Source
    }

    $ideaMaven = "D:\Program Files\JetBrains\IntelliJ IDEA 2024.1.5\plugins\maven\lib\maven3\bin\mvn.cmd"
    if (Test-Path $ideaMaven) {
        return $ideaMaven
    }

    throw "No Maven executable found. Provide -MavenCmd explicitly."
}

function Read-Logs {
    $out = ""
    $err = ""
    if (Test-Path $stdoutLog) {
        $out = Get-Content -Path $stdoutLog -Raw -ErrorAction SilentlyContinue
    }
    if (Test-Path $stderrLog) {
        $err = Get-Content -Path $stderrLog -Raw -ErrorAction SilentlyContinue
    }
    return ($out + "`n" + $err)
}

function Wait-ForPattern {
    param(
        [string]$Pattern,
        [int]$TimeoutSeconds,
        [string]$Label
    )

    $deadline = (Get-Date).AddSeconds($TimeoutSeconds)
    while ((Get-Date) -lt $deadline) {
        if ($demoJob -and $demoJob.State -in @("Completed", "Failed", "Stopped")) {
            throw "Demo exited before '$Label'. JobState=$($demoJob.State)"
        }

        $logs = Read-Logs
        if ($logs -match $Pattern) {
            Write-Host "Observed: $Label"
            return
        }
        Start-Sleep -Milliseconds 800
    }

    $tail = Read-Logs
    throw "Timed out waiting for '$Label'. Last logs:`n$tail"
}

function Start-Sitl {
    podman rm -f $containerName *> $null
    podman run -d --rm --name $containerName -p 5760:5760 -e VEHICLE=ArduPlane -e MODEL=plane radarku/ardupilot-sitl | Out-Null
}

function Stop-DemoProcesses {
    Get-CimInstance Win32_Process `
        | Where-Object {
            $_.Name -eq "java.exe" -and
            $_.CommandLine -like "*mavlink-quarkus-demo*quarkus-run.jar*"
        } `
        | ForEach-Object {
            Stop-Process -Id $_.ProcessId -Force -ErrorAction SilentlyContinue
        }

    Get-CimInstance Win32_Process `
        | Where-Object {
            $_.Name -eq "cmd.exe" -and
            $_.CommandLine -like "*mavlink-quarkus-demo*quarkus:run*"
        } `
        | ForEach-Object {
            Stop-Process -Id $_.ProcessId -Force -ErrorAction SilentlyContinue
        }
}

try {
    Stop-DemoProcesses
    New-Item -ItemType Directory -Force -Path (Split-Path $stdoutLog -Parent) | Out-Null
    Remove-Item -Force $stdoutLog, $stderrLog -ErrorAction SilentlyContinue

    Write-Host "Starting SITL container..."
    Start-Sitl

    $resolvedMaven = Resolve-MavenCmd -ConfiguredPath $MavenCmd
    Write-Host "Using Maven: $resolvedMaven"

    $installArgs = @(
        "-q",
        "-DskipTests",
        "-pl", "mavlink-quarkus-demo",
        "-am",
        "install"
    )
    Write-Host "Building latest workspace artifacts..."
    & $resolvedMaven @installArgs
    if ($LASTEXITCODE -ne 0) {
        throw "Build failed before probe. ExitCode=$LASTEXITCODE"
    }

    $mavenArgs = @(
        "-DskipTests",
        "-f", "mavlink-quarkus-demo/pom.xml",
        "compile",
        "quarkus:run"
    )

    Write-Host "Starting demo process..."
    $demoJob = Start-Job -ScriptBlock {
        param($mavenPath, $arguments, $workDir, $outLog, $errLog)
        Set-Location $workDir
        & $mavenPath @arguments 1>> $outLog 2>> $errLog
    } -ArgumentList $resolvedMaven, $mavenArgs, $repoRoot, $stdoutLog, $stderrLog

    Wait-ForPattern -Pattern "first COMMAND_ACK received, command=512" -TimeoutSeconds $StartupTimeoutSeconds -Label "COMMAND_ACK"
    Wait-ForPattern -Pattern "PASS \(inbound \+ outbound \+ command ack are active\)\." -TimeoutSeconds $StartupTimeoutSeconds -Label "PASS"

    if (-not $SkipDisruption) {
        Write-Host "Injecting disruption (stop SITL)..."
        podman stop $containerName | Out-Null
        Wait-ForPattern -Pattern "Mavlink demo probe: FAIL \(" -TimeoutSeconds $DisruptionTimeoutSeconds -Label "FAIL"

        Write-Host "Recovering connection (restart SITL)..."
        Start-Sitl
        Wait-ForPattern -Pattern "Mavlink demo probe: RECOVER \(" -TimeoutSeconds $DisruptionTimeoutSeconds -Label "RECOVER"
    }

    Write-Host "SITL probe succeeded."
}
finally {
    if ($demoJob) {
        Stop-Job -Job $demoJob -ErrorAction SilentlyContinue
        Remove-Job -Job $demoJob -Force -ErrorAction SilentlyContinue
    }
    Stop-DemoProcesses
    podman stop $containerName *> $null
}
