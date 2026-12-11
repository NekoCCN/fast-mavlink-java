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
 * MAVLink Message: GLOBAL_POSITION_INT_COV (ID: 63)
 * The filtered global position (e.g. fused GPS and accelerometers). The position is in GPS-frame (right-handed, Z-up). It  is designed as scaled integer message since the resolution of float is not sufficient. NOTE: This message is intended for onboard networks / companion computers and higher-bandwidth links and optimized for accuracy and completeness. Please use the GLOBAL_POSITION_INT message for a minimal subset.
 */
public final class GlobalPositionIntCovView extends MavlinkView {
    public static final int ID = 63;

    public static final int CRC = 119;

    public static final int LENGTH_V1 = 181;

    public static final int LENGTH_V2 = 181;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_ESTIMATOR_TYPE = 180;

    private static final int OFF_LAT = 8;

    private static final int OFF_LON = 12;

    private static final int OFF_ALT = 16;

    private static final int OFF_RELATIVE_ALT = 20;

    private static final int OFF_VX = 24;

    private static final int OFF_VY = 28;

    private static final int OFF_VZ = 32;

    private static final int OFF_COVARIANCE = 36;

    /**
     * Timestamp (UNIX Epoch time or time since system boot). The receiving end can infer timestamp format (since 1.1.1970 or since system boot) by checking for the magnitude of the number.
     */
    public long timeUsec() {
        return buffer.getLong(offset + OFF_TIME_USEC);
    }

    public static void writeTimeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_USEC, value);
    }

    /**
     * Class id of the estimator this estimate originated from.
     */
    public int estimatorType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ESTIMATOR_TYPE));
    }

    public static void writeEstimatorType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ESTIMATOR_TYPE, (byte) value);
    }

    /**
     * Latitude
     */
    public int lat() {
        return buffer.getInt(offset + OFF_LAT);
    }

    public static void writeLat(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT, (int) value);
    }

    /**
     * Longitude
     */
    public int lon() {
        return buffer.getInt(offset + OFF_LON);
    }

    public static void writeLon(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON, (int) value);
    }

    /**
     * Altitude in meters above MSL
     */
    public int alt() {
        return buffer.getInt(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALT, (int) value);
    }

    /**
     * Altitude above ground
     */
    public int relativeAlt() {
        return buffer.getInt(offset + OFF_RELATIVE_ALT);
    }

    public static void writeRelativeAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_RELATIVE_ALT, (int) value);
    }

    /**
     * Ground X Speed (Latitude)
     */
    public float vx() {
        return buffer.getFloat(offset + OFF_VX);
    }

    public static void writeVx(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VX, value);
    }

    /**
     * Ground Y Speed (Longitude)
     */
    public float vy() {
        return buffer.getFloat(offset + OFF_VY);
    }

    public static void writeVy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VY, value);
    }

    /**
     * Ground Z Speed (Altitude)
     */
    public float vz() {
        return buffer.getFloat(offset + OFF_VZ);
    }

    public static void writeVz(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VZ, value);
    }

    /**
     * Row-major representation of a 6x6 position and velocity 6x6 cross-covariance matrix (states: lat, lon, alt, vx, vy, vz; first six entries are the first ROW, next six entries are the second row, etc.). If unknown, assign NaN value to first element in the array.
     */
    public float covariance(int index) {
        return buffer.getFloat(offset + OFF_COVARIANCE + (index * 4));
    }

    public static void writeCovariance(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 36);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_COVARIANCE + (i * 4), values[i]);
        }
    }

    public static void writeCovariance(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_COVARIANCE + (index * 4);
        buffer.putFloat(addr, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int estimatorType, int lat,
            int lon, int alt, int relativeAlt, float vx, float vy, float vz, float[] covariance) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_ESTIMATOR_TYPE, (byte) estimatorType);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putInt(offset + OFF_ALT, (int) alt);
        buffer.putInt(offset + OFF_RELATIVE_ALT, (int) relativeAlt);
        buffer.putFloat(offset + OFF_VX, vx);
        buffer.putFloat(offset + OFF_VY, vy);
        buffer.putFloat(offset + OFF_VZ, vz);
        int limit_covariance = Math.min(covariance.length, 36);
        for (int i = 0; i < limit_covariance; i++) {
            buffer.putFloat(offset + OFF_COVARIANCE + (i * 4), covariance[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.estimatorType, payload.lat, payload.lon, payload.alt, payload.relativeAlt, payload.vx, payload.vy, payload.vz, payload.covariance);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int estimatorType, int lat, int lon, int alt,
            int relativeAlt, float vx, float vy, float vz, float[] covariance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, estimatorType, lat, lon, alt, relativeAlt, vx, vy, vz, covariance);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeUsec,
            int estimatorType, int lat, int lon, int alt, int relativeAlt, float vx, float vy,
            float vz, float[] covariance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, estimatorType, lat, lon, alt, relativeAlt, vx, vy, vz, covariance);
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
        public long timeUsec;

        public int estimatorType;

        public int lat;

        public int lon;

        public int alt;

        public int relativeAlt;

        public float vx;

        public float vy;

        public float vz;

        public float[] covariance;

        public Payload reset() {
            this.timeUsec = 0L;
            this.estimatorType = 0;
            this.lat = 0;
            this.lon = 0;
            this.alt = 0;
            this.relativeAlt = 0;
            this.vx = 0f;
            this.vy = 0f;
            this.vz = 0f;
            this.covariance = null;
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
