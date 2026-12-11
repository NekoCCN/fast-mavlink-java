package com.chulise.mavlink.demo;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@ApplicationScoped
public class MavlinkDemoProbe
{
    private final AtomicLong sentPackets = new AtomicLong();
    private final AtomicLong receivedHeartbeats = new AtomicLong();
    private final AtomicLong commandAckCount = new AtomicLong();
    private final AtomicLong localPositionSamples = new AtomicLong();
    private final AtomicInteger lastHeartbeatSeq = new AtomicInteger(-1);
    private final AtomicInteger lastHeartbeatSysId = new AtomicInteger(-1);
    private final AtomicInteger lastHeartbeatCompId = new AtomicInteger(-1);
    private final AtomicInteger lastAckCommand = new AtomicInteger(-1);
    private final AtomicInteger lastAckResult = new AtomicInteger(-1);
    private final AtomicInteger lastLocalXBits = new AtomicInteger(Float.floatToRawIntBits(Float.NaN));
    private final AtomicInteger lastLocalYBits = new AtomicInteger(Float.floatToRawIntBits(Float.NaN));
    private final AtomicInteger lastLocalZBits = new AtomicInteger(Float.floatToRawIntBits(Float.NaN));
    private final AtomicLong firstSendAtMillis = new AtomicLong(0);
    private final AtomicLong lastSendAtMillis = new AtomicLong(0);
    private final AtomicLong firstHeartbeatAtMillis = new AtomicLong(0);
    private final AtomicLong lastHeartbeatAtMillis = new AtomicLong(0);
    private final AtomicLong firstAckAtMillis = new AtomicLong(0);
    private final AtomicLong lastAckAtMillis = new AtomicLong(0);
    private final AtomicLong firstLocalPositionAtMillis = new AtomicLong(0);
    private final AtomicLong lastLocalPositionAtMillis = new AtomicLong(0);

    public void onSendSuccess()
    {
        long now = System.currentTimeMillis();
        sentPackets.incrementAndGet();
        firstSendAtMillis.compareAndSet(0, now);
        lastSendAtMillis.set(now);
    }

    public void onHeartbeat(int sysId, int compId, int sequence)
    {
        long now = System.currentTimeMillis();
        receivedHeartbeats.incrementAndGet();
        lastHeartbeatSysId.set(sysId);
        lastHeartbeatCompId.set(compId);
        lastHeartbeatSeq.set(sequence);
        firstHeartbeatAtMillis.compareAndSet(0, now);
        lastHeartbeatAtMillis.set(now);
    }

    public void onCommandAck(int command, int result)
    {
        long now = System.currentTimeMillis();
        commandAckCount.incrementAndGet();
        lastAckCommand.set(command);
        lastAckResult.set(result);
        firstAckAtMillis.compareAndSet(0, now);
        lastAckAtMillis.set(now);
    }

    public void onLocalPosition(float x, float y, float z)
    {
        long now = System.currentTimeMillis();
        localPositionSamples.incrementAndGet();
        lastLocalXBits.set(Float.floatToRawIntBits(x));
        lastLocalYBits.set(Float.floatToRawIntBits(y));
        lastLocalZBits.set(Float.floatToRawIntBits(z));
        firstLocalPositionAtMillis.compareAndSet(0, now);
        lastLocalPositionAtMillis.set(now);
    }

    public Snapshot snapshot()
    {
        return new Snapshot(sentPackets.get(),
                receivedHeartbeats.get(),
                commandAckCount.get(),
                localPositionSamples.get(),
                firstSendAtMillis.get(),
                lastSendAtMillis.get(),
                firstHeartbeatAtMillis.get(),
                lastHeartbeatAtMillis.get(),
                firstAckAtMillis.get(),
                lastAckAtMillis.get(),
                firstLocalPositionAtMillis.get(),
                lastLocalPositionAtMillis.get(),
                lastHeartbeatSysId.get(),
                lastHeartbeatCompId.get(),
                lastHeartbeatSeq.get(),
                lastAckCommand.get(),
                lastAckResult.get(),
                Float.intBitsToFloat(lastLocalXBits.get()),
                Float.intBitsToFloat(lastLocalYBits.get()),
                Float.intBitsToFloat(lastLocalZBits.get()));
    }

    public record Snapshot(long sentPackets,
                           long receivedHeartbeats,
                           long commandAckCount,
                           long localPositionSamples,
                           long firstSendAtMillis,
                           long lastSendAtMillis,
                           long firstHeartbeatAtMillis,
                           long lastHeartbeatAtMillis,
                           long firstAckAtMillis,
                           long lastAckAtMillis,
                           long firstLocalPositionAtMillis,
                           long lastLocalPositionAtMillis,
                           int lastHeartbeatSysId,
                           int lastHeartbeatCompId,
                           int lastHeartbeatSeq,
                           int lastAckCommand,
                           int lastAckResult,
                           float lastLocalX,
                           float lastLocalY,
                           float lastLocalZ)
    {
        public boolean sendReady()
        {
            return firstSendAtMillis > 0;
        }

        public boolean receiveReady()
        {
            return firstHeartbeatAtMillis > 0;
        }

        public boolean commandAckReady()
        {
            return firstAckAtMillis > 0;
        }

        public boolean ioReady()
        {
            return sendReady() && receiveReady();
        }

        public boolean strictReady()
        {
            return ioReady() && commandAckReady();
        }

        public boolean localPositionReady()
        {
            return firstLocalPositionAtMillis > 0;
        }

        public long sendAgeMillis(long nowMillis)
        {
            return ageMillis(nowMillis, lastSendAtMillis);
        }

        public long heartbeatAgeMillis(long nowMillis)
        {
            return ageMillis(nowMillis, lastHeartbeatAtMillis);
        }

        public long ackAgeMillis(long nowMillis)
        {
            return ageMillis(nowMillis, lastAckAtMillis);
        }

        public long localPositionAgeMillis(long nowMillis)
        {
            return ageMillis(nowMillis, lastLocalPositionAtMillis);
        }

        public boolean sendLiveNow(long nowMillis, long maxAgeMillis)
        {
            return sendReady() && sendAgeMillis(nowMillis) <= maxAgeMillis;
        }

        public boolean receiveLiveNow(long nowMillis, long maxAgeMillis)
        {
            return receiveReady() && heartbeatAgeMillis(nowMillis) <= maxAgeMillis;
        }

        public boolean ackLiveNow(long nowMillis, long maxAgeMillis)
        {
            return commandAckReady() && ackAgeMillis(nowMillis) <= maxAgeMillis;
        }

        public boolean strictLiveNow(long nowMillis,
                                     long maxSendAgeMillis,
                                     long maxHeartbeatAgeMillis,
                                     long maxAckAgeMillis)
        {
            return sendLiveNow(nowMillis, maxSendAgeMillis)
                    && receiveLiveNow(nowMillis, maxHeartbeatAgeMillis)
                    && ackLiveNow(nowMillis, maxAckAgeMillis);
        }

        public String strictFailureReason(long nowMillis,
                                          long maxSendAgeMillis,
                                          long maxHeartbeatAgeMillis,
                                          long maxAckAgeMillis)
        {
            StringBuilder sb = new StringBuilder();
            if (!sendLiveNow(nowMillis, maxSendAgeMillis))
            {
                appendReason(sb, "tx-stale age=" + sendAgeMillis(nowMillis) + "ms");
            }
            if (!receiveLiveNow(nowMillis, maxHeartbeatAgeMillis))
            {
                appendReason(sb, "rx-stale age=" + heartbeatAgeMillis(nowMillis) + "ms");
            }
            if (!ackLiveNow(nowMillis, maxAckAgeMillis))
            {
                appendReason(sb, "ack-stale age=" + ackAgeMillis(nowMillis) + "ms");
            }
            return sb.toString();
        }

        private static long ageMillis(long nowMillis, long tsMillis)
        {
            if (tsMillis <= 0)
            {
                return Long.MAX_VALUE;
            }
            return Math.max(0L, nowMillis - tsMillis);
        }

        private static void appendReason(StringBuilder sb, String reason)
        {
            if (sb.length() > 0)
            {
                sb.append(", ");
            }
            sb.append(reason);
        }
    }
}
