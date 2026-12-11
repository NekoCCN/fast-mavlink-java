# Publishing to Maven Central

This project is prepared for Sonatype Central Portal publishing with a `release` Maven profile.

## 1) Prerequisites

- A verified Central namespace for your `groupId` (`com.chulise` in this repository).
- A Central Portal token.
- A local GPG key for artifact signing.

## 2) Configure Maven credentials

Add your Central token to `~/.m2/settings.xml`:

```xml
<settings>
  <servers>
    <server>
      <id>central</id>
      <username>${env.CENTRAL_TOKEN_USERNAME}</username>
      <password>${env.CENTRAL_TOKEN_PASSWORD}</password>
    </server>
  </servers>
</settings>
```

## 3) Configure GPG

Example environment variables:

```powershell
$env:MAVEN_GPG_PASSPHRASE = "your-passphrase"
```

Maven will use your local GPG configuration during `verify`.

## 4) Choose a release version

- Use a non-SNAPSHOT version (for example `1.0.0`).
- Tag the commit before publishing.

## 5) Publish

```powershell
mvn -Prelease -DskipTests clean deploy
```

Notes:

- The release profile generates `-sources.jar`, `-javadoc.jar`, and GPG signatures.
- The publish step uses `org.sonatype.central:central-publishing-maven-plugin`.

## 6) Windows PowerShell tip

When a Maven property contains dots, quote it to avoid PowerShell parsing issues:

```powershell
mvn -Prelease "-Dgpg.skip=true" verify
```
