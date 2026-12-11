package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: FOLLOW_TARGET (ID: 144)
 * Current motion information from a designated system
 */
public final class FollowTargetView extends MavlinkView {
    public static final int ID = 144;

    public static final int CRC = 127;

    public static final int LENGTH_V1 = 93;

    public static final int LENGTH_V2 = 93;

    private static final int OFF_TIMESTAMP = 0;

    private static final int OFF_EST_CAPABILITIES = 92;

    private static final int OFF_LAT = 16;

    private static final int OFF_LON = 20;

    private static final int OFF_ALT = 24;

    private static final int OFF_VEL = 28;

    private static final int OFF_ACC = 40;

    private static final int OFF_ATTITUDE_Q = 52;

    private static final int OFF_RATES = 68;

    private static final int OFF_POSITION_COV = 80;

    private static final int OFF_CUSTOM_STATE = 8;

    /**
     * Timestamp (time since system boot).
     */
    public long timestamp() {
        return buffer.getLong(offset + OFF_TIMESTAMP);
    }

    public static void writeTimestamp(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIMESTAMP, value);
    }

    /**
     * bit positions for tracker reporting capabilities (POS = 0, VEL = 1, ACCEL = 2, ATT + RATES = 3)
     */
    public int estCapabilities() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_EST_CAPABILITIES));
    }

    public static void writeEstCapabilities(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_EST_CAPABILITIES, (byte) value);
    }

    /**
     * Latitude (WGS84)
     */
    public int lat() {
        return buffer.getInt(offset + OFF_LAT);
    }

    public static void writeLat(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT, (int) value);
    }

    /**
     * Longitude (WGS84)
     */
    public int lon() {
        return buffer.getInt(offset + OFF_LON);
    }

    public static void writeLon(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON, (int) value);
    }

    /**
     * Altitude (MSL)
     */
    public float alt() {
        return buffer.getFloat(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALT, value);
    }

    /**
     * target velocity (0,0,0) for unknown
     */
    public float vel(int index) {
        return buffer.getFloat(offset + OFF_VEL + (index * 4));
    }

    public static void writeVel(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 3);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_VEL + (i * 4), values[i]);
        }
    }

    public static void writeVel(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_VEL + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * linear target acceleration (0,0,0) for unknown
     */
    public float acc(int index) {
        return buffer.getFloat(offset + OFF_ACC + (index * 4));
    }

    public static void writeAcc(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 3);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_ACC + (i * 4), values[i]);
        }
    }

    public static void writeAcc(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_ACC + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * (0 0 0 0 for unknown)
     */
    public float attitudeQ(int index) {
        return buffer.getFloat(offset + OFF_ATTITUDE_Q + (index * 4));
    }

    public static void writeAttitudeQ(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_ATTITUDE_Q + (i * 4), values[i]);
        }
    }

    public static void writeAttitudeQ(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_ATTITUDE_Q + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * (0 0 0 for unknown)
     */
    public float rates(int index) {
        return buffer.getFloat(offset + OFF_RATES + (index * 4));
    }

    public static void writeRates(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 3);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_RATES + (i * 4), values[i]);
        }
    }

    public static void writeRates(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_RATES + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * eph epv
     */
    public float positionCov(int index) {
        return buffer.getFloat(offset + OFF_POSITION_COV + (index * 4));
    }

    public static void writePositionCov(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 3);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_POSITION_COV + (i * 4), values[i]);
        }
    }

    public static void writePositionCov(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_POSITION_COV + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * button states or switches of a tracker device
     */
    public long customState() {
        return buffer.getLong(offset + OFF_CUSTOM_STATE);
    }

    public static void writeCustomState(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_CUSTOM_STATE, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timestamp, int estCapabilities,
            int lat, int lon, float alt, float[] vel, float[] acc, float[] attitudeQ, float[] rates,
            float[] positionCov, long customState) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIMESTAMP, timestamp);
        buffer.put(offset + OFF_EST_CAPABILITIES, (byte) estCapabilities);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putFloat(offset + OFF_ALT, alt);
        int limit_vel = Math.min(vel.length, 3);
        for (int i = 0; i < limit_vel; i++) {
            buffer.putFloat(offset + OFF_VEL + (i * 4), vel[i]);
        }
        int limit_acc = Math.min(acc.length, 3);
        for (int i = 0; i < limit_acc; i++) {
            buffer.putFloat(offset + OFF_ACC + (i * 4), acc[i]);
        }
        int limit_attitudeQ = Math.min(attitudeQ.length, 4);
        for (int i = 0; i < limit_attitudeQ; i++) {
            buffer.putFloat(offset + OFF_ATTITUDE_Q + (i * 4), attitudeQ[i]);
        }
        int limit_rates = Math.min(rates.length, 3);
        for (int i = 0; i < limit_rates; i++) {
            buffer.putFloat(offset + OFF_RATES + (i * 4), rates[i]);
        }
        int limit_positionCov = Math.min(positionCov.length, 3);
        for (int i = 0; i < limit_positionCov; i++) {
            buffer.putFloat(offset + OFF_POSITION_COV + (i * 4), positionCov[i]);
        }
        buffer.putLong(offset + OFF_CUSTOM_STATE, customState);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timestamp, payload.estCapabilities, payload.lat, payload.lon, payload.alt, payload.vel, payload.acc, payload.attitudeQ, payload.rates, payload.positionCov, payload.customState);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timestamp, int estCapabilities, int lat, int lon, float alt,
            float[] vel, float[] acc, float[] attitudeQ, float[] rates, float[] positionCov,
            long customState) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timestamp, estCapabilities, lat, lon, alt, vel, acc, attitudeQ, rates, positionCov, customState);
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
            int estCapabilities, int lat, int lon, float alt, float[] vel, float[] acc,
            float[] attitudeQ, float[] rates, float[] positionCov, long customState) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timestamp, estCapabilities, lat, lon, alt, vel, acc, attitudeQ, rates, positionCov, customState);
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

        public int estCapabilities;

        public int lat;

        public int lon;

        public float alt;

        public float[] vel;

        public float[] acc;

        public float[] attitudeQ;

        public float[] rates;

        public float[] positionCov;

        public long customState;

        public Payload reset() {
            this.timestamp = 0L;
            this.estCapabilities = 0;
            this.lat = 0;
            this.lon = 0;
            this.alt = 0f;
            this.vel = null;
            this.acc = null;
            this.attitudeQ = null;
            this.rates = null;
            this.positionCov = null;
            this.customState = 0L;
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
