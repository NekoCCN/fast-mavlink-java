package com.chulise.mavlink.demo;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.messages.CommandAckView;
import com.chulise.mavlink.messages.CommandLongView;
import com.chulise.mavlink.messages.LocalPositionNedView;
import com.chulise.mavlink.messages.SetPositionTargetLocalNedView;
import com.chulise.mavlink.quarkus.MavlinkClient;
import com.chulise.mavlink.quarkus.MavlinkQuarkusRuntime;
import com.chulise.mavlink.quarkus.MavlinkRequestOptions;
import com.chulise.mavlink.quarkus.MavlinkResponseMatchers;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.eclipse.microprofile.config.ConfigProvider;

@ApplicationScoped
public class MavlinkDemoBoot
{
    private static final long HEARTBEAT_PERIOD_MS = 1000L;
    private static final long COMMAND_PROBE_PERIOD_MS = 3000L;
    private static final long LOCAL_POSITION_PROBE_PERIOD_MS = 3000L;
    private static final long STATUS_PERIOD_MS = 5000L;
    private static final long COMMAND_TIMEOUT_MS = 1500L;
    private static final long MAX_TX_AGE_MS = 5000L;
    private static final long MAX_RX_AGE_MS = 5000L;
    private static final long MAX_ACK_AGE_MS = 12000L;
    private static final int HEARTBEAT_MESSAGE_ID = 0;
    private static final int HEARTBEAT_CRC_EXTRA = 50;
    private static final int HEARTBEAT_PAYLOAD_LEN = 9;
    private static final int MAV_CMD_REQUEST_MESSAGE = 512;
    private static final int LOCAL_POSITION_MESSAGE_ID = LocalPositionNedView.ID;
    private static final int MAV_CMD_DO_SET_MODE = 176;
    private static final int MAV_CMD_NAV_TAKEOFF = 22;
    private static final int MAV_CMD_COMPONENT_ARM_DISARM = 400;
    private static final int MAV_MODE_FLAG_CUSTOM_MODE_ENABLED = 1;
    private static final int ARDUCOPTER_GUIDED_MODE = 4;
    private static final int MAV_RESULT_ACCEPTED = 0;
    private static final int MAV_RESULT_IN_PROGRESS = 5;
    private static final int MAV_FRAME_LOCAL_NED = 1;
    private static final int TYPE_MASK_USE_VELOCITY_ONLY = 3527;
    private static final int DEMO_SYS_ID = 255;
    private static final int DEMO_COMP_ID = 190;
    private static final long FLIGHT_TAKEOFF_WAIT_MS = 8000L;
    private static final long FLIGHT_MOVE_DURATION_MS = 6000L;
    private static final long FLIGHT_SEND_INTERVAL_MS = 200L;
    private static final long FLIGHT_SETTLE_WAIT_MS = 1500L;
    private static final float FLIGHT_VX_MPS = 2.0f;
    private static final float FLIGHT_VY_MPS = 0.0f;
    private static final float FLIGHT_VZ_MPS = 0.0f;
    private static final String PASS_LOG = "Mavlink demo probe: PASS (inbound + outbound + command ack are active).";
    private static final String FAIL_LOG_PREFIX = "Mavlink demo probe: FAIL (";
    private static final String RECOVER_LOG_PREFIX = "Mavlink demo probe: RECOVER (";

    @Inject
    MavlinkQuarkusRuntime runtime;

    @Inject
    MavlinkClient client;

    @Inject
    MavlinkDemoProbe probe;

    private final AtomicInteger sequence = new AtomicInteger();
    private final AtomicBoolean loggedFirstSend = new AtomicBoolean();
    private final AtomicBoolean loggedFirstAck = new AtomicBoolean();
    private final AtomicBoolean loggedFirstLocalPosition = new AtomicBoolean();
    private final AtomicBoolean hasSeenStrictPass = new AtomicBoolean();
    private final AtomicBoolean loggedTransportNotReady = new AtomicBoolean();
    private final AtomicBoolean commandProbeInFlight = new AtomicBoolean();
    private final AtomicBoolean localPositionProbeInFlight = new AtomicBoolean();
    private final AtomicBoolean flightSmokeInFlight = new AtomicBoolean();
    private final AtomicBoolean flightSmokeCompleted = new AtomicBoolean();
    private volatile boolean strictHealthy;
    private volatile String lastFailureReason = "unknown";
    private volatile boolean flightSmokeEnabled;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private final MavlinkClient.PacketWriter heartbeatWriter = this::writeHeartbeatV1;

    @jakarta.annotation.PostConstruct
    void init()
    {
        String listeners = ConfigProvider.getConfig()
                .getOptionalValue("mavlink.listeners", String.class)
                .orElse("<none>");
        flightSmokeEnabled = ConfigProvider.getConfig()
                .getOptionalValue("demo.flight.enabled", Boolean.class)
                .orElse(false);
        System.out.println("Mavlink demo init, listeners=" + listeners + ", demo.flight.enabled=" + flightSmokeEnabled);
    }

    void onStart(@Observes StartupEvent event)
    {
        runtime.ensureStarted();
        scheduler.scheduleAtFixedRate(this::sendHeartbeat, 0, HEARTBEAT_PERIOD_MS, TimeUnit.MILLISECONDS);
        scheduler.scheduleAtFixedRate(this::sendCommandProbe, 1500L, COMMAND_PROBE_PERIOD_MS, TimeUnit.MILLISECONDS);
        scheduler.scheduleAtFixedRate(this::sendLocalPositionProbe, 2200L, LOCAL_POSITION_PROBE_PERIOD_MS, TimeUnit.MILLISECONDS);
        scheduler.scheduleAtFixedRate(this::maybeRunFlightSmoke, 2500L, 1000L, TimeUnit.MILLISECONDS);
        scheduler.scheduleAtFixedRate(this::reportStatus, STATUS_PERIOD_MS, STATUS_PERIOD_MS, TimeUnit.MILLISECONDS);
    }

    @jakarta.annotation.PreDestroy
    void shutdown()
    {
        scheduler.shutdownNow();
    }

    private void sendHeartbeat()
    {
        try
        {
            client.send(heartbeatWriter);
            probe.onSendSuccess();
            if (loggedFirstSend.compareAndSet(false, true))
            {
                System.out.println("Mavlink demo: first outbound heartbeat sent.");
            }
        } catch (IllegalStateException e)
        {
            if (loggedTransportNotReady.compareAndSet(false, true))
            {
                System.out.println("Mavlink demo: transport not ready yet, retrying... reason=" + e.getMessage());
            }
        }
    }

    private void reportStatus()
    {
        long now = System.currentTimeMillis();
        MavlinkDemoProbe.Snapshot snapshot = probe.snapshot();
        boolean strictLive = snapshot.strictLiveNow(now, MAX_TX_AGE_MS, MAX_RX_AGE_MS, MAX_ACK_AGE_MS);
        String failureReason = snapshot.strictFailureReason(now, MAX_TX_AGE_MS, MAX_RX_AGE_MS, MAX_ACK_AGE_MS);

        System.out.println("Mavlink demo probe: tx=" + snapshot.sentPackets()
                + ", rxHeartbeat=" + snapshot.receivedHeartbeats()
                + ", ack=" + snapshot.commandAckCount()
                + ", last=[sys=" + snapshot.lastHeartbeatSysId()
                + ", comp=" + snapshot.lastHeartbeatCompId()
                + ", seq=" + snapshot.lastHeartbeatSeq()
                + "], lastAck=[cmd=" + snapshot.lastAckCommand()
                + ", result=" + snapshot.lastAckResult() + "]"
                + ", age=[tx=" + snapshot.sendAgeMillis(now)
                + "ms, rx=" + snapshot.heartbeatAgeMillis(now)
                + "ms, ack=" + snapshot.ackAgeMillis(now) + "ms]"
                + ", localNed=[samples=" + snapshot.localPositionSamples()
                + ", x=" + formatFloat(snapshot.lastLocalX())
                + ", y=" + formatFloat(snapshot.lastLocalY())
                + ", z=" + formatFloat(snapshot.lastLocalZ())
                + ", age=" + snapshot.localPositionAgeMillis(now) + "ms]"
                + ", strictLive=" + strictLive);

        if (strictLive)
        {
            if (hasSeenStrictPass.compareAndSet(false, true))
            {
                strictHealthy = true;
                System.out.println(PASS_LOG);
                return;
            }
            if (!strictHealthy)
            {
                strictHealthy = true;
                System.out.println(RECOVER_LOG_PREFIX + lastFailureReason + ")");
            }
            return;
        }

        if (strictHealthy)
        {
            strictHealthy = false;
            lastFailureReason = failureReason;
            System.out.println(FAIL_LOG_PREFIX + failureReason + ")");
        }
    }

    private void maybeRunFlightSmoke()
    {
        if (!flightSmokeEnabled || flightSmokeCompleted.get() || !strictHealthy)
        {
            return;
        }
        if (!flightSmokeInFlight.compareAndSet(false, true))
        {
            return;
        }

        MavlinkDemoProbe.Snapshot snapshot = probe.snapshot();
        int targetSysId = snapshot.lastHeartbeatSysId();
        int targetCompId = snapshot.lastHeartbeatCompId();
        if (targetSysId < 0 || targetCompId < 0)
        {
            flightSmokeInFlight.set(false);
            return;
        }

        float startX = snapshot.lastLocalX();
        float startY = snapshot.lastLocalY();
        float startZ = snapshot.lastLocalZ();

        System.out.println("Mavlink demo flight smoke: start, target=[sys=" + targetSysId + ", comp=" + targetCompId + "].");
        runFlightSmoke(targetSysId, targetCompId)
                .whenComplete((unused, error) ->
                {
                    flightSmokeInFlight.set(false);
                    if (error != null)
                    {
                        flightSmokeCompleted.set(true);
                        System.out.println("Mavlink demo flight smoke: failed, reason=" + rootMessage(error));
                        return;
                    }

                    MavlinkDemoProbe.Snapshot end = probe.snapshot();
                    float endX = end.lastLocalX();
                    float endY = end.lastLocalY();
                    float endZ = end.lastLocalZ();
                    if (Float.isFinite(startX) && Float.isFinite(endX))
                    {
                        float dx = endX - startX;
                        float dy = endY - startY;
                        float dz = endZ - startZ;
                        System.out.println("Mavlink demo flight smoke: PASS, local delta=[dx="
                                + formatFloat(dx) + ", dy=" + formatFloat(dy) + ", dz=" + formatFloat(dz) + "].");
                    } else
                    {
                        System.out.println("Mavlink demo flight smoke: PASS, commands acknowledged (local position unavailable).");
                    }
                    flightSmokeCompleted.set(true);
                });
    }

    private void sendCommandProbe()
    {
        MavlinkDemoProbe.Snapshot snapshot = probe.snapshot();
        if (!snapshot.receiveReady())
        {
            return;
        }
        if (!commandProbeInFlight.compareAndSet(false, true))
        {
            return;
        }

        int targetSysId = snapshot.lastHeartbeatSysId();
        int targetCompId = snapshot.lastHeartbeatCompId();
        if (targetSysId < 0 || targetCompId < 0)
        {
            commandProbeInFlight.set(false);
            return;
        }

        MavlinkRequestOptions options = MavlinkRequestOptions.builder()
                .timeoutMs(COMMAND_TIMEOUT_MS)
                .expectedSysId(targetSysId)
                .expectedCompId(targetCompId)
                .matcher(MavlinkResponseMatchers.commandAck(MAV_CMD_REQUEST_MESSAGE))
                .build();

        try
        {
            client.request(CommandAckView.class,
                            CommandAckView.ID,
                            options,
                            (buffer, offset) -> writeCommandRequestMessage(buffer, offset, targetSysId, targetCompId, HEARTBEAT_MESSAGE_ID))
                    .whenComplete((ack, error) ->
                    {
                        commandProbeInFlight.set(false);
                        if (error != null)
                        {
                            System.out.println("Mavlink demo command probe: awaiting COMMAND_ACK, retrying... reason=" + error.getMessage());
                            return;
                        }
                        probe.onCommandAck(ack.command(), ack.result());
                        if (loggedFirstAck.compareAndSet(false, true))
                        {
                            System.out.println("Mavlink demo: first COMMAND_ACK received, command="
                                    + ack.command() + ", result=" + ack.result());
                        }
                    });
        } catch (RuntimeException e)
        {
            commandProbeInFlight.set(false);
            System.out.println("Mavlink demo command probe: send failed, retrying... reason=" + e.getMessage());
        }
    }

    private void sendLocalPositionProbe()
    {
        MavlinkDemoProbe.Snapshot snapshot = probe.snapshot();
        if (!snapshot.receiveReady())
        {
            return;
        }
        if (!localPositionProbeInFlight.compareAndSet(false, true))
        {
            return;
        }

        int targetSysId = snapshot.lastHeartbeatSysId();
        int targetCompId = snapshot.lastHeartbeatCompId();
        if (targetSysId < 0 || targetCompId < 0)
        {
            localPositionProbeInFlight.set(false);
            return;
        }

        MavlinkRequestOptions options = MavlinkRequestOptions.builder()
                .timeoutMs(COMMAND_TIMEOUT_MS)
                .expectedSysId(targetSysId)
                .expectedCompId(targetCompId)
                .build();

        try
        {
            client.request(LocalPositionNedView.class,
                            LocalPositionNedView.ID,
                            options,
                            (buffer, offset) -> writeCommandRequestMessage(buffer,
                                    offset,
                                    targetSysId,
                                    targetCompId,
                                    LOCAL_POSITION_MESSAGE_ID))
                    .whenComplete((position, error) ->
                    {
                        localPositionProbeInFlight.set(false);
                        if (error != null)
                        {
                            return;
                        }
                        probe.onLocalPosition(position.x(), position.y(), position.z());
                        if (loggedFirstLocalPosition.compareAndSet(false, true))
                        {
                            System.out.println("Mavlink demo: first LOCAL_POSITION_NED sample, x="
                                    + formatFloat(position.x()) + ", y=" + formatFloat(position.y())
                                    + ", z=" + formatFloat(position.z()));
                        }
                    });
        } catch (RuntimeException e)
        {
            localPositionProbeInFlight.set(false);
        }
    }

    private CompletableFuture<Void> runFlightSmoke(int targetSysId, int targetCompId)
    {
        return sendCommandWithAck(targetSysId, targetCompId, MAV_CMD_DO_SET_MODE,
                        MAV_MODE_FLAG_CUSTOM_MODE_ENABLED, ARDUCOPTER_GUIDED_MODE, 0f, 0f, 0f, 0f, 0f)
                .thenCompose(ack -> sendCommandWithAck(targetSysId, targetCompId, MAV_CMD_COMPONENT_ARM_DISARM,
                        1f, 0f, 0f, 0f, 0f, 0f, 0f))
                .thenCompose(ack -> tryTakeoff(targetSysId, targetCompId))
                .thenCompose(ack -> delayAsync(FLIGHT_TAKEOFF_WAIT_MS))
                .thenCompose(unused -> sendVelocitySetpointBurst(targetSysId, targetCompId,
                        FLIGHT_VX_MPS, FLIGHT_VY_MPS, FLIGHT_VZ_MPS, FLIGHT_MOVE_DURATION_MS))
                .thenCompose(unused -> delayAsync(FLIGHT_SETTLE_WAIT_MS));
    }

    private CompletableFuture<Void> tryTakeoff(int targetSysId, int targetCompId)
    {
        return sendCommandWithAck(targetSysId, targetCompId, MAV_CMD_NAV_TAKEOFF,
                0f, 0f, 0f, 0f, 0f, 0f, 20f)
                .thenApply(ack -> (Void) null)
                .handle((unused, error) ->
                {
                    if (error != null)
                    {
                        System.out.println("Mavlink demo flight smoke: takeoff rejected, continue with setpoint test. reason=" + rootMessage(error));
                    }
                    return null;
                });
    }

    private CompletableFuture<CommandAckView> sendCommandWithAck(int targetSysId,
                                                                 int targetCompId,
                                                                 int command,
                                                                 float param1,
                                                                 float param2,
                                                                 float param3,
                                                                 float param4,
                                                                 float param5,
                                                                 float param6,
                                                                 float param7)
    {
        MavlinkRequestOptions options = MavlinkRequestOptions.builder()
                .timeoutMs(COMMAND_TIMEOUT_MS)
                .expectedSysId(targetSysId)
                .expectedCompId(targetCompId)
                .matcher(MavlinkResponseMatchers.commandAck(command))
                .build();

        CompletableFuture<CommandAckView> request = client.request(CommandAckView.class,
                CommandAckView.ID,
                options,
                (buffer, offset) -> writeCommandLongV1(buffer,
                        offset,
                        targetSysId,
                        targetCompId,
                        command,
                        param1,
                        param2,
                        param3,
                        param4,
                        param5,
                        param6,
                        param7));

        return request.thenApply(ack ->
        {
            probe.onCommandAck(ack.command(), ack.result());
            if (ack.result() != MAV_RESULT_ACCEPTED && ack.result() != MAV_RESULT_IN_PROGRESS)
            {
                throw new IllegalStateException("command rejected, cmd=" + ack.command() + ", result=" + ack.result());
            }
            System.out.println("Mavlink demo flight smoke: command ack ok, cmd=" + ack.command() + ", result=" + ack.result());
            return ack;
        });
    }

    private CompletableFuture<Void> sendVelocitySetpointBurst(int targetSysId,
                                                              int targetCompId,
                                                              float vx,
                                                              float vy,
                                                              float vz,
                                                              long durationMs)
    {
        return CompletableFuture.runAsync(() ->
        {
            long deadline = System.currentTimeMillis() + durationMs;
            while (System.currentTimeMillis() < deadline)
            {
                client.send((buffer, offset) -> writeLocalVelocitySetpointV1(buffer, offset, targetSysId, targetCompId, vx, vy, vz));
                probe.onSendSuccess();
                sleepQuietly(FLIGHT_SEND_INTERVAL_MS);
            }
            client.send((buffer, offset) -> writeLocalVelocitySetpointV1(buffer, offset, targetSysId, targetCompId, 0f, 0f, 0f));
            probe.onSendSuccess();
        });
    }

    private CompletableFuture<Void> delayAsync(long delayMs)
    {
        return CompletableFuture.runAsync(() -> sleepQuietly(delayMs));
    }

    private void sleepQuietly(long millis)
    {
        try
        {
            Thread.sleep(millis);
        } catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("interrupted");
        }
    }

    private int writeCommandLongV1(ByteBuffer buffer,
                                   int offset,
                                   int targetSysId,
                                   int targetCompId,
                                   int command,
                                   float param1,
                                   float param2,
                                   float param3,
                                   float param4,
                                   float param5,
                                   float param6,
                                   float param7)
    {
        CommandLongView.Payload payload = CommandLongView.PayloadPool.get();
        payload.targetSystem = targetSysId;
        payload.targetComponent = targetCompId;
        payload.command = command;
        payload.confirmation = 0;
        payload.param1 = param1;
        payload.param2 = param2;
        payload.param3 = param3;
        payload.param4 = param4;
        payload.param5 = param5;
        payload.param6 = param6;
        payload.param7 = param7;

        int seq = sequence.getAndIncrement() & 0xFF;
        return CommandLongView.packV1(buffer, offset, client.encoder(), seq, payload);
    }

    private int writeLocalVelocitySetpointV1(ByteBuffer buffer,
                                             int offset,
                                             int targetSysId,
                                             int targetCompId,
                                             float vx,
                                             float vy,
                                             float vz)
    {
        SetPositionTargetLocalNedView.Payload payload = SetPositionTargetLocalNedView.PayloadPool.get();
        payload.timeBootMs = System.currentTimeMillis() & 0xFFFFFFFFL;
        payload.targetSystem = targetSysId;
        payload.targetComponent = targetCompId;
        payload.coordinateFrame = MAV_FRAME_LOCAL_NED;
        payload.typeMask = TYPE_MASK_USE_VELOCITY_ONLY;
        payload.vx = vx;
        payload.vy = vy;
        payload.vz = vz;

        int seq = sequence.getAndIncrement() & 0xFF;
        return SetPositionTargetLocalNedView.packV1(buffer, offset, client.encoder(), seq, payload);
    }

    private int writeCommandRequestMessage(ByteBuffer buffer,
                                           int offset,
                                           int targetSysId,
                                           int targetCompId,
                                           int requestedMessageId)
    {
        return writeCommandLongV1(buffer,
                offset,
                targetSysId,
                targetCompId,
                MAV_CMD_REQUEST_MESSAGE,
                requestedMessageId,
                0f,
                0f,
                0f,
                0f,
                0f,
                0f);
    }

    private int writeHeartbeatV1(ByteBuffer buffer, int offset)
    {
        buffer.order(ByteOrder.LITTLE_ENDIAN);
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        buffer.putInt(payloadOffset, 0);
        buffer.put(payloadOffset + 4, (byte) 6);
        buffer.put(payloadOffset + 5, (byte) 8);
        buffer.put(payloadOffset + 6, (byte) 0);
        buffer.put(payloadOffset + 7, (byte) 4);
        buffer.put(payloadOffset + 8, (byte) 3);

        int seq = sequence.getAndIncrement() & 0xFF;
        return MavlinkPacketWriter.writeV1InPlace(
                buffer,
                offset,
                seq,
                DEMO_SYS_ID,
                DEMO_COMP_ID,
                HEARTBEAT_MESSAGE_ID,
                HEARTBEAT_CRC_EXTRA,
                HEARTBEAT_PAYLOAD_LEN);
    }

    private static String formatFloat(float value)
    {
        if (!Float.isFinite(value))
        {
            return "n/a";
        }
        return String.format(java.util.Locale.ROOT, "%.2f", value);
    }

    private static String rootMessage(Throwable error)
    {
        Throwable current = error;
        while (current.getCause() != null)
        {
            current = current.getCause();
        }
        return current.getMessage() == null ? current.toString() : current.getMessage();
    }
}
