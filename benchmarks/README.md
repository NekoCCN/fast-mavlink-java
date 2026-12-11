# MAVLink Java Performance Benchmarks

This directory contains a reproducible microbenchmark comparing this project with Dronefleet MAVLink.

## Scope

- Fast MAVLink: `HeartbeatView.packV2`, `MavlinkParser` strict parsing, CRC validation, and `CommonDialect.acceptFast`.
- Dronefleet protocol: `MavlinkPacket.createUnsignedMavlink2Packet` with a prebuilt payload, used only as a low-level encode reference.
- Dronefleet high-level: `MavlinkConnection.send2` and `MavlinkConnection.next`, which exercise reflection-based payload serialization/deserialization.

The benchmark uses MAVLink 2 `HEARTBEAT` because it is the common high-frequency control-plane message and is supported by both libraries.

## Run

From the repository root:

```bash
mvn -q -DskipTests package
mkdir -p benchmarks/classes
javac -cp mavlink-core/target/fast-mavlink-core-1.0.2.jar:mavlink-common/target/fast-mavlink-common-1.0.2.jar \
  -sourcepath mavlink-master/src/main/java:mavlink-master/src/main/java-gen:mavlink-master/mavlink-protocol/src/main/java:benchmarks/java \
  -d benchmarks/classes benchmarks/java/PerformanceBenchmark.java
java -Xms1g -Xmx1g \
  -cp benchmarks/classes:mavlink-core/target/fast-mavlink-core-1.0.2.jar:mavlink-common/target/fast-mavlink-common-1.0.2.jar \
  PerformanceBenchmark 1 > benchmarks/results/performance.csv
```

Generate figures:

```bash
python3 -m venv benchmarks/.venv
benchmarks/.venv/bin/pip install matplotlib pandas
benchmarks/.venv/bin/python benchmarks/scripts/plot_performance.py
```

## Outputs

- `results/performance.csv`: raw benchmark table.
- `results/performance_summary.md`: formatted summary and speedups.
- `figures/mavlink_throughput.png` and `.pdf`: throughput comparison.
- `figures/mavlink_speedup.png` and `.pdf`: speedup relative to Dronefleet high-level API.

## Notes

This is a focused microbenchmark, not a complete transport benchmark. It does not include network I/O, scheduling, backpressure, or GC profiling under long-running telemetry workloads. Use JMH before publishing formal claims.

Dronefleet low-level protocol decode is intentionally excluded from the summary and figures because it only reads packet/payload bytes and does not perform message-level deserialization or field dispatch comparable to `acceptFast`.
