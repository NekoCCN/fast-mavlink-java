package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: ISBD_LINK_STATUS (ID: 335)
 * Status of the Iridium SBD link.
 */
public final class IsbdLinkStatusView extends MavlinkView {
    public static final int ID = 335;

    public static final int CRC = 225;

    public static final int LENGTH_V1 = 24;

    public static final int LENGTH_V2 = 24;

    private static final int OFF_TIMESTAMP = 0;

    private static final int OFF_LAST_HEARTBEAT = 8;

    private static final int OFF_FAILED_SESSIONS = 16;

    private static final int OFF_SUCCESSFUL_SESSIONS = 18;

    private static final int OFF_SIGNAL_QUALITY = 20;

    private static final int OFF_RING_PENDING = 21;

    private static final int OFF_TX_SESSION_PENDING = 22;

    private static final int OFF_RX_SESSION_PENDING = 23;

    /**
     * Timestamp (UNIX Epoch time or time since system boot). The receiving end can infer timestamp format (since 1.1.1970 or since system boot) by checking for the magnitude of the number.
     */
    public long timestamp() {
        return buffer.getLong(offset + OFF_TIMESTAMP);
    }

    public static void writeTimestamp(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIMESTAMP, value);
    }

    /**
     * Timestamp of the last successful sbd session. The receiving end can infer timestamp format (since 1.1.1970 or since system boot) by checking for the magnitude of the number.
     */
    public long lastHeartbeat() {
        return buffer.getLong(offset + OFF_LAST_HEARTBEAT);
    }

    public static void writeLastHeartbeat(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_LAST_HEARTBEAT, value);
    }

    /**
     * Number of failed SBD sessions.
     */
    public int failedSessions() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_FAILED_SESSIONS));
    }

    public static void writeFailedSessions(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_FAILED_SESSIONS, (short) value);
    }

    /**
     * Number of successful SBD sessions.
     */
    public int successfulSessions() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SUCCESSFUL_SESSIONS));
    }

    public static void writeSuccessfulSessions(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SUCCESSFUL_SESSIONS, (short) value);
    }

    /**
     * Signal quality equal to the number of bars displayed on the ISU signal strength indicator. Range is 0 to 5, where 0 indicates no signal and 5 indicates maximum signal strength.
     */
    public int signalQuality() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SIGNAL_QUALITY));
    }

    public static void writeSignalQuality(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SIGNAL_QUALITY, (byte) value);
    }

    /**
     * 1: Ring call pending, 0: No call pending.
     */
    public int ringPending() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_RING_PENDING));
    }

    public static void writeRingPending(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_RING_PENDING, (byte) value);
    }

    /**
     * 1: Transmission session pending, 0: No transmission session pending.
     */
    public int txSessionPending() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TX_SESSION_PENDING));
    }

    public static void writeTxSessionPending(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TX_SESSION_PENDING, (byte) value);
    }

    /**
     * 1: Receiving session pending, 0: No receiving session pending.
     */
    public int rxSessionPending() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_RX_SESSION_PENDING));
    }

    public static void writeRxSessionPending(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_RX_SESSION_PENDING, (byte) value);
    }

    @Override
    public int getMessageId() {
        return ID;
    }

    @Override
    public int getCrcExtra() {
        return CRC;
    }

    @Override
    public int getLengthV1() {
        return LENGTH_V1;
    }

    @Override
    public int getLengthV2() {
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer (little-endian). Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, long timestamp, long lastHeartbeat,
            int failedSessions, int successfulSessions, int signalQuality, int ringPending,
            int txSessionPending, int rxSessionPending) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIMESTAMP, timestamp);
        buffer.putLong(offset + OFF_LAST_HEARTBEAT, lastHeartbeat);
        buffer.putShort(offset + OFF_FAILED_SESSIONS, (short) failedSessions);
        buffer.putShort(offset + OFF_SUCCESSFUL_SESSIONS, (short) successfulSessions);
        buffer.put(offset + OFF_SIGNAL_QUALITY, (byte) signalQuality);
        buffer.put(offset + OFF_RING_PENDING, (byte) ringPending);
        buffer.put(offset + OFF_TX_SESSION_PENDING, (byte) txSessionPending);
        buffer.put(offset + OFF_RX_SESSION_PENDING, (byte) rxSessionPending);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timestamp, payload.lastHeartbeat, payload.failedSessions, payload.successfulSessions, payload.signalQuality, payload.ringPending, payload.txSessionPending, payload.rxSessionPending);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timestamp, long lastHeartbeat, int failedSessions,
            int successfulSessions, int signalQuality, int ringPending, int txSessionPending,
            int rxSessionPending) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timestamp, lastHeartbeat, failedSessions, successfulSessions, signalQuality, ringPending, txSessionPending, rxSessionPending);
        return MavlinkPacketWriter.writeV1InPlace(buffer, offset, pktSequence, pktSysId, pktCompId, ID, CRC, LENGTH_V1);
    }

    /**
     * Writes a MAVLink V1 packet using a payload object. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, Payload payload) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, payload);
        return MavlinkPacketWriter.writeV1InPlace(buffer, offset, pktSequence, pktSysId, pktCompId, ID, CRC, LENGTH_V1);
    }

    /**
     * Writes a MAVLink V2 packet. Returns total packet length.
     */
    public static int packV2(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int pktCompatFlags, int pktIncompatFlags, boolean pktTrimExtensionZeros,
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timestamp,
            long lastHeartbeat, int failedSessions, int successfulSessions, int signalQuality,
            int ringPending, int txSessionPending, int rxSessionPending) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timestamp, lastHeartbeat, failedSessions, successfulSessions, signalQuality, ringPending, txSessionPending, rxSessionPending);
        return MavlinkPacketWriter.writeV2InPlace(buffer, offset, pktSequence, pktSysId, pktCompId, ID, CRC, LENGTH_V2, LENGTH_V1, pktTrimExtensionZeros, pktCompatFlags, pktIncompatFlags, pktSecretKey, pktLinkId, pktSignatureTimestamp);
    }

    /**
     * Writes a MAVLink V2 packet using a payload object. Returns total packet length.
     */
    public static int packV2(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int pktCompatFlags, int pktIncompatFlags, boolean pktTrimExtensionZeros,
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, Payload payload) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, payload);
        return MavlinkPacketWriter.writeV2InPlace(buffer, offset, pktSequence, pktSysId, pktCompId, ID, CRC, LENGTH_V2, LENGTH_V1, pktTrimExtensionZeros, pktCompatFlags, pktIncompatFlags, pktSecretKey, pktLinkId, pktSignatureTimestamp);
    }

    /**
     * Writes a MAVLink V1 packet using an encoder. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, MavlinkPacketWriter.Encoder encoder,
            int pktSequence, Payload payload) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, payload);
        return encoder.writeV1(buffer, offset, pktSequence, ID, CRC, LENGTH_V1);
    }

    /**
     * Writes a MAVLink V2 packet using an encoder. Returns total packet length.
     */
    public static int packV2(ByteBuffer buffer, int offset, MavlinkPacketWriter.Encoder encoder,
            int pktSequence, long pktSignatureTimestamp, Payload payload) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, payload);
        return encoder.writeV2(buffer, offset, pktSequence, ID, CRC, LENGTH_V2, LENGTH_V1, pktSignatureTimestamp);
    }

    public static final class Payload {
        public long timestamp;

        public long lastHeartbeat;

        public int failedSessions;

        public int successfulSessions;

        public int signalQuality;

        public int ringPending;

        public int txSessionPending;

        public int rxSessionPending;

        public Payload reset() {
            this.timestamp = 0L;
            this.lastHeartbeat = 0L;
            this.failedSessions = 0;
            this.successfulSessions = 0;
            this.signalQuality = 0;
            this.ringPending = 0;
            this.txSessionPending = 0;
            this.rxSessionPending = 0;
            return this;
        }
    }

    public static final class PayloadPool {
        private static final ThreadLocal<Payload> POOL = ThreadLocal.withInitial(Payload::new);

        public static Payload get() {
            return POOL.get().reset();
        }
    }
}
