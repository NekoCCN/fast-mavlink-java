package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Integer;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: COLLISION (ID: 247)
 * Information about a potential collision
 */
public final class CollisionView extends MavlinkView {
    public static final int ID = 247;

    public static final int CRC = 81;

    public static final int LENGTH_V1 = 19;

    public static final int LENGTH_V2 = 19;

    private static final int OFF_SRC = 16;

    private static final int OFF_ID = 0;

    private static final int OFF_ACTION = 17;

    private static final int OFF_THREAT_LEVEL = 18;

    private static final int OFF_TIME_TO_MINIMUM_DELTA = 4;

    private static final int OFF_ALTITUDE_MINIMUM_DELTA = 8;

    private static final int OFF_HORIZONTAL_MINIMUM_DELTA = 12;

    /**
     * Collision data source
     */
    public int src() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SRC));
    }

    public static void writeSrc(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SRC, (byte) value);
    }

    /**
     * Unique identifier, domain based on src field
     */
    public long id() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_ID, (int) value);
    }

    /**
     * Action that is being taken to avoid this collision
     */
    public int action() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ACTION));
    }

    public static void writeAction(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ACTION, (byte) value);
    }

    /**
     * How concerned the aircraft is about this collision
     */
    public int threatLevel() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_THREAT_LEVEL));
    }

    public static void writeThreatLevel(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_THREAT_LEVEL, (byte) value);
    }

    /**
     * Estimated time until collision occurs
     */
    public float timeToMinimumDelta() {
        return buffer.getFloat(offset + OFF_TIME_TO_MINIMUM_DELTA);
    }

    public static void writeTimeToMinimumDelta(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_TIME_TO_MINIMUM_DELTA, value);
    }

    /**
     * Closest vertical distance between vehicle and object
     */
    public float altitudeMinimumDelta() {
        return buffer.getFloat(offset + OFF_ALTITUDE_MINIMUM_DELTA);
    }

    public static void writeAltitudeMinimumDelta(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALTITUDE_MINIMUM_DELTA, value);
    }

    /**
     * Closest horizontal distance between vehicle and object
     */
    public float horizontalMinimumDelta() {
        return buffer.getFloat(offset + OFF_HORIZONTAL_MINIMUM_DELTA);
    }

    public static void writeHorizontalMinimumDelta(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_HORIZONTAL_MINIMUM_DELTA, value);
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
    public static int pack(ByteBuffer buffer, int offset, int src, long id, int action,
            int threatLevel, float timeToMinimumDelta, float altitudeMinimumDelta,
            float horizontalMinimumDelta) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_SRC, (byte) src);
        buffer.putInt(offset + OFF_ID, (int) id);
        buffer.put(offset + OFF_ACTION, (byte) action);
        buffer.put(offset + OFF_THREAT_LEVEL, (byte) threatLevel);
        buffer.putFloat(offset + OFF_TIME_TO_MINIMUM_DELTA, timeToMinimumDelta);
        buffer.putFloat(offset + OFF_ALTITUDE_MINIMUM_DELTA, altitudeMinimumDelta);
        buffer.putFloat(offset + OFF_HORIZONTAL_MINIMUM_DELTA, horizontalMinimumDelta);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.src, payload.id, payload.action, payload.threatLevel, payload.timeToMinimumDelta, payload.altitudeMinimumDelta, payload.horizontalMinimumDelta);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int src, long id, int action, int threatLevel, float timeToMinimumDelta,
            float altitudeMinimumDelta, float horizontalMinimumDelta) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, src, id, action, threatLevel, timeToMinimumDelta, altitudeMinimumDelta, horizontalMinimumDelta);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int src, long id,
            int action, int threatLevel, float timeToMinimumDelta, float altitudeMinimumDelta,
            float horizontalMinimumDelta) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, src, id, action, threatLevel, timeToMinimumDelta, altitudeMinimumDelta, horizontalMinimumDelta);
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
        public int src;

        public long id;

        public int action;

        public int threatLevel;

        public float timeToMinimumDelta;

        public float altitudeMinimumDelta;

        public float horizontalMinimumDelta;

        public Payload reset() {
            this.src = 0;
            this.id = 0L;
            this.action = 0;
            this.threatLevel = 0;
            this.timeToMinimumDelta = 0f;
            this.altitudeMinimumDelta = 0f;
            this.horizontalMinimumDelta = 0f;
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
