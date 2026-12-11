# MAVLink Java Performance Comparison

Source CSV: `benchmarks/results/performance.csv`

| Category | Library | Mean ns/op | Throughput Mops/s | Benchmark |
|---|---:|---:|---:|---|
| encode | Fast MAVLink | 86.524 | 11.557 | packV2 ByteBuffer in-place |
| encode | Dronefleet protocol | 96.869 | 10.323 | createUnsignedMavlink2Packet prebuilt payload |
| encode | Dronefleet high-level | 3395.495 | 0.295 | MavlinkConnection.send2 reflection serializer |
| decode | Fast MAVLink | 97.728 | 10.233 | strict parser + CRC + acceptFast field read |
| decode | Dronefleet high-level | 19336.490 | 0.052 | MavlinkConnection.next reflection deserializer |

- encode: Fast MAVLink is 39.2x faster than Dronefleet high-level; Dronefleet protocol is 35.1x faster than Dronefleet high-level.

- decode: Fast MAVLink is 197.9x faster than Dronefleet high-level.
