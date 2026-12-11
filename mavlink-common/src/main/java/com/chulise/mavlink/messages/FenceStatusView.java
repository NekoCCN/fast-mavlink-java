package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Integer;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: FENCE_STATUS (ID: 162)
 * Status of geo-fencing. Sent in extended status stream when fencing enabled.
 */
public final class FenceStatusView extends MavlinkView {
    public static final int ID = 162;

    public static final int CRC = 189;

    public static final int LENGTH_V1 = 8;

    public static final int LENGTH_V2 = 9;

    private static final int OFF_BREACH_STATUS = 6;

    private static final int OFF_BREACH_COUNT = 4;

    private static final int OFF_BREACH_TYPE = 7;

    private static final int OFF_BREACH_TIME = 0;

    private static final int OFF_BREACH_MITIGATION = 8;

    /**
     * Breach status (0 if currently inside fence, 1 if outside).
     */
    public int breachStatus() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BREACH_STATUS));
    }

    public static void writeBreachStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BREACH_STATUS, (byte) value);
    }

    /**
     * Number of fence breaches.
     */
    public int breachCount() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_BREACH_COUNT));
    }

    public static void writeBreachCount(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_BREACH_COUNT, (short) value);
    }

    /**
     * Last breach type.
     */
    public int breachType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BREACH_TYPE));
    }

    public static void writeBreachType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BREACH_TYPE, (byte) value);
    }

    /**
     * Time (since boot) of last breach.
     */
    public long breachTime() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_BREACH_TIME));
    }

    public static void writeBreachTime(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_BREACH_TIME, (int) value);
    }

    /**
     * Active action to prevent fence breach
     */
    public int breachMitigation() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BREACH_MITIGATION));
    }

    public static void writeBreachMitigation(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BREACH_MITIGATION, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, int breachStatus, int breachCount,
            int breachType, long breachTime, int breachMitigation) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_BREACH_STATUS, (byte) breachStatus);
        buffer.putShort(offset + OFF_BREACH_COUNT, (short) breachCount);
        buffer.put(offset + OFF_BREACH_TYPE, (byte) breachType);
        buffer.putInt(offset + OFF_BREACH_TIME, (int) breachTime);
        buffer.put(offset + OFF_BREACH_MITIGATION, (byte) breachMitigation);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.breachStatus, payload.breachCount, payload.breachType, payload.breachTime, payload.breachMitigation);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int breachStatus, int breachCount, int breachType, long breachTime,
            int breachMitigation) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, breachStatus, breachCount, breachType, breachTime, breachMitigation);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int breachStatus,
            int breachCount, int breachType, long breachTime, int breachMitigation) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, breachStatus, breachCount, breachType, breachTime, breachMitigation);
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
        public int breachStatus;

        public int breachCount;

        public int breachType;

        public long breachTime;

        public int breachMitigation;

        public Payload reset() {
            this.breachStatus = 0;
            this.breachCount = 0;
            this.breachType = 0;
            this.breachTime = 0L;
            this.breachMitigation = 0;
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
