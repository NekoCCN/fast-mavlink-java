import com.chulise.mavlink.core.MavlinkParser;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.messages.CommonDialect;
import com.chulise.mavlink.messages.CommonVisitor;
import com.chulise.mavlink.messages.HeartbeatView;
import io.dronefleet.mavlink.MavlinkConnection;
import io.dronefleet.mavlink.MavlinkMessage;
import io.dronefleet.mavlink.minimal.Heartbeat;
import io.dronefleet.mavlink.minimal.MavAutopilot;
import io.dronefleet.mavlink.minimal.MavModeFlag;
import io.dronefleet.mavlink.minimal.MavState;
import io.dronefleet.mavlink.minimal.MavType;
import io.dronefleet.mavlink.protocol.MavlinkPacket;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceBenchmark {
    private static final int WARMUP_ROUNDS = 3;
    private static final int MEASURE_ROUNDS = 7;
    private static volatile long blackhole;

    private final HeartbeatView.Payload fastPayload;
    private final MavlinkPacketWriter.Encoder fastEncoder;
    private final Heartbeat dronefleetHeartbeat;
    private final byte[] dronefleetPayload;
    private final byte[] packetBytes;
    private final ByteBuffer singlePacketBuffer;
    private final CommonDialect fastDialect;
    private final MavlinkParser fastParser;
    private final HeartbeatVisitor heartbeatVisitor;

    private PerformanceBenchmark() throws IOException {
        fastPayload = HeartbeatView.PayloadPool.get();
        fastPayload.type = 6;
        fastPayload.autopilot = 8;
        fastPayload.baseMode = 1;
        fastPayload.customMode = 0x11223344L;
        fastPayload.systemStatus = 1;
        fastPayload.mavlinkVersion = 3;

        fastEncoder = MavlinkPacketWriter.builder()
                .sysId(1)
                .compId(1)
                .compatFlags(0)
                .incompatFlags(0)
                .trimExtensionZeros(true)
                .build();

        dronefleetHeartbeat = Heartbeat.builder()
                .type(MavType.MAV_TYPE_GCS)
                .autopilot(MavAutopilot.MAV_AUTOPILOT_INVALID)
                .baseMode(MavModeFlag.MAV_MODE_FLAG_CUSTOM_MODE_ENABLED)
                .customMode(0x11223344L)
                .systemStatus(MavState.MAV_STATE_UNINIT)
                .mavlinkVersion(3)
                .build();

        ByteArrayOutputStream once = new ByteArrayOutputStream(64);
        MavlinkConnection.create(new ByteArrayInputStream(new byte[0]), once)
                .send2(1, 1, dronefleetHeartbeat);
        packetBytes = once.toByteArray();
        dronefleetPayload = MavlinkPacket.fromV2Bytes(packetBytes).getPayload();
        singlePacketBuffer = ByteBuffer.wrap(packetBytes).order(ByteOrder.LITTLE_ENDIAN);

        fastDialect = new CommonDialect();
        fastParser = new MavlinkParser(MavlinkParser.Options.builder()
                .strict(true)
                .allowUnknown(false)
                .build());
        heartbeatVisitor = new HeartbeatVisitor();
    }

    public static void main(String[] args) throws Exception {
        int scale = args.length == 0 ? 1 : Integer.parseInt(args[0]);
        PerformanceBenchmark benchmark = new PerformanceBenchmark();
        List<Result> results = new ArrayList<>();

        results.add(benchmark.run("encode", "Fast MAVLink", "packV2 ByteBuffer in-place",
                Math.max(1, scale) * 2_000_000, benchmark::fastEncode));
        results.add(benchmark.run("encode", "Dronefleet protocol", "createUnsignedMavlink2Packet prebuilt payload",
                Math.max(1, scale) * 700_000, benchmark::dronefleetProtocolEncode));
        results.add(benchmark.run("encode", "Dronefleet high-level", "MavlinkConnection.send2 reflection serializer",
                Math.max(1, scale) * 120_000, benchmark::dronefleetHighLevelEncode));
        results.add(benchmark.run("decode", "Fast MAVLink", "strict parser + CRC + acceptFast field read",
                Math.max(1, scale) * 1_500_000, benchmark::fastDecode));
        results.add(benchmark.run("decode", "Dronefleet high-level", "MavlinkConnection.next reflection deserializer",
                Math.max(1, scale) * 80_000, benchmark::dronefleetHighLevelDecode));

        System.out.println("# generated_at," + Instant.now());
        System.out.println("category,library,benchmark,iterations,mean_ns_per_op,ops_per_second,checksum");
        for (Result result : results) {
            System.out.printf(Locale.ROOT, "%s,%s,%s,%d,%.3f,%.3f,%d%n",
                    result.category, result.library, result.benchmark, result.iterations,
                    result.meanNsPerOp, result.opsPerSecond, result.checksum);
        }
    }

    private Result run(String category, String library, String benchmark, int iterations, BenchOp op) throws Exception {
        long checksum = 0;
        for (int i = 0; i < WARMUP_ROUNDS; i++) {
            checksum ^= op.run(Math.max(1, iterations / 8));
        }

        long totalNs = 0;
        for (int i = 0; i < MEASURE_ROUNDS; i++) {
            long start = System.nanoTime();
            checksum ^= op.run(iterations);
            long elapsed = System.nanoTime() - start;
            totalNs += elapsed;
        }
        blackhole ^= checksum;
        double meanNs = (double) totalNs / (double) (iterations * MEASURE_ROUNDS);
        return new Result(category, library, benchmark, iterations, meanNs, 1_000_000_000.0 / meanNs, checksum);
    }

    private long fastEncode(int iterations) {
        ByteBuffer buffer = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        long sum = 0;
        for (int i = 0; i < iterations; i++) {
            int len = HeartbeatView.packV2(buffer, 0, fastEncoder, i & 0xFF, 1234L, fastPayload);
            sum += len + (buffer.get(0) & 0xFF) + (buffer.get(10) & 0xFF);
        }
        return sum;
    }

    private long dronefleetProtocolEncode(int iterations) {
        long sum = 0;
        for (int i = 0; i < iterations; i++) {
            MavlinkPacket packet = MavlinkPacket.createUnsignedMavlink2Packet(i & 0xFF, 1, 1, 0, 50, dronefleetPayload);
            byte[] raw = packet.getRawBytes();
            sum += raw.length + (raw[0] & 0xFF) + packet.getMessageId();
        }
        return sum;
    }

    private long dronefleetHighLevelEncode(int iterations) throws IOException {
        CountingOutputStream out = new CountingOutputStream();
        MavlinkConnection connection = MavlinkConnection.create(new ByteArrayInputStream(new byte[0]), out);
        long sum = 0;
        for (int i = 0; i < iterations; i++) {
            out.reset();
            connection.send2(1, 1, dronefleetHeartbeat);
            sum += out.count();
        }
        return sum;
    }

    private long fastDecode(int iterations) {
        long sum = 0;
        for (int i = 0; i < iterations; i++) {
            MavlinkParser.ParseResult result = fastParser.next(singlePacketBuffer, 0, fastDialect);
            if (result == null) {
                throw new IllegalStateException("fast parser returned null");
            }
            fastDialect.acceptFast(result.view(), heartbeatVisitor);
            sum += result.length() + heartbeatVisitor.lastCustomMode;
        }
        return sum;
    }

    private long dronefleetHighLevelDecode(int iterations) throws IOException {
        byte[] stream = repeatedPackets(iterations);
        MavlinkConnection connection = MavlinkConnection.create(new ByteArrayInputStream(stream), OutputStream.nullOutputStream());
        long sum = 0;
        for (int i = 0; i < iterations; i++) {
            MavlinkMessage message = connection.next();
            Object payload = message.getPayload();
            if (payload instanceof Heartbeat heartbeat) {
                sum += heartbeat.customMode() + heartbeat.mavlinkVersion();
            } else {
                throw new IllegalStateException("unexpected payload: " + payload);
            }
        }
        return sum;
    }

    private byte[] repeatedPackets(int iterations) {
        byte[] stream = new byte[packetBytes.length * iterations];
        for (int i = 0; i < iterations; i++) {
            System.arraycopy(packetBytes, 0, stream, i * packetBytes.length, packetBytes.length);
        }
        return stream;
    }

    private interface BenchOp {
        long run(int iterations) throws Exception;
    }

    private record Result(String category, String library, String benchmark, int iterations,
                          double meanNsPerOp, double opsPerSecond, long checksum) {
    }

    private static final class HeartbeatVisitor implements CommonVisitor {
        long lastCustomMode;

        @Override
        public void visit(HeartbeatView msg) {
            lastCustomMode = msg.customMode();
        }
    }

    private static final class CountingOutputStream extends OutputStream {
        private long count;

        @Override
        public void write(int b) {
            count++;
        }

        @Override
        public void write(byte[] b, int off, int len) {
            count += len;
        }

        long count() {
            return count;
        }

        void reset() {
            count = 0;
        }
    }
}
