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
 * MAVLink Message: LOCAL_POSITION_NED_COV (ID: 64)
 * The filtered local position (e.g. fused computer vision and accelerometers). Coordinate frame is right-handed, Z-axis down (aeronautical frame, NED / north-east-down convention)
 */
public final class LocalPositionNedCovView extends MavlinkView {
    public static final int ID = 64;

    public static final int CRC = 191;

    public static final int LENGTH_V1 = 225;

    public static final int LENGTH_V2 = 225;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_ESTIMATOR_TYPE = 224;

    private static final int OFF_X = 8;

    private static final int OFF_Y = 12;

    private static final int OFF_Z = 16;

    private static final int OFF_VX = 20;

    private static final int OFF_VY = 24;

    private static final int OFF_VZ = 28;

    private static final int OFF_AX = 32;

    private static final int OFF_AY = 36;

    private static final int OFF_AZ = 40;

    private static final int OFF_COVARIANCE = 44;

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
     * X Position
     */
    public float x() {
        return buffer.getFloat(offset + OFF_X);
    }

    public static void writeX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_X, value);
    }

    /**
     * Y Position
     */
    public float y() {
        return buffer.getFloat(offset + OFF_Y);
    }

    public static void writeY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Y, value);
    }

    /**
     * Z Position
     */
    public float z() {
        return buffer.getFloat(offset + OFF_Z);
    }

    public static void writeZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Z, value);
    }

    /**
     * X Speed
     */
    public float vx() {
        return buffer.getFloat(offset + OFF_VX);
    }

    public static void writeVx(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VX, value);
    }

    /**
     * Y Speed
     */
    public float vy() {
        return buffer.getFloat(offset + OFF_VY);
    }

    public static void writeVy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VY, value);
    }

    /**
     * Z Speed
     */
    public float vz() {
        return buffer.getFloat(offset + OFF_VZ);
    }

    public static void writeVz(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VZ, value);
    }

    /**
     * X Acceleration
     */
    public float ax() {
        return buffer.getFloat(offset + OFF_AX);
    }

    public static void writeAx(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AX, value);
    }

    /**
     * Y Acceleration
     */
    public float ay() {
        return buffer.getFloat(offset + OFF_AY);
    }

    public static void writeAy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AY, value);
    }

    /**
     * Z Acceleration
     */
    public float az() {
        return buffer.getFloat(offset + OFF_AZ);
    }

    public static void writeAz(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AZ, value);
    }

    /**
     * Row-major representation of position, velocity and acceleration 9x9 cross-covariance matrix upper right triangle (states: x, y, z, vx, vy, vz, ax, ay, az; first nine entries are the first ROW, next eight entries are the second row, etc.). If unknown, assign NaN value to first element in the array.
     */
    public float covariance(int index) {
        return buffer.getFloat(offset + OFF_COVARIANCE + (index * 4));
    }

    public static void writeCovariance(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 45);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int estimatorType, float x,
            float y, float z, float vx, float vy, float vz, float ax, float ay, float az,
            float[] covariance) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_ESTIMATOR_TYPE, (byte) estimatorType);
        buffer.putFloat(offset + OFF_X, x);
        buffer.putFloat(offset + OFF_Y, y);
        buffer.putFloat(offset + OFF_Z, z);
        buffer.putFloat(offset + OFF_VX, vx);
        buffer.putFloat(offset + OFF_VY, vy);
        buffer.putFloat(offset + OFF_VZ, vz);
        buffer.putFloat(offset + OFF_AX, ax);
        buffer.putFloat(offset + OFF_AY, ay);
        buffer.putFloat(offset + OFF_AZ, az);
        int limit_covariance = Math.min(covariance.length, 45);
        for (int i = 0; i < limit_covariance; i++) {
            buffer.putFloat(offset + OFF_COVARIANCE + (i * 4), covariance[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.estimatorType, payload.x, payload.y, payload.z, payload.vx, payload.vy, payload.vz, payload.ax, payload.ay, payload.az, payload.covariance);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int estimatorType, float x, float y, float z, float vx,
            float vy, float vz, float ax, float ay, float az, float[] covariance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, estimatorType, x, y, z, vx, vy, vz, ax, ay, az, covariance);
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
            int estimatorType, float x, float y, float z, float vx, float vy, float vz, float ax,
            float ay, float az, float[] covariance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, estimatorType, x, y, z, vx, vy, vz, ax, ay, az, covariance);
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

        public float x;

        public float y;

        public float z;

        public float vx;

        public float vy;

        public float vz;

        public float ax;

        public float ay;

        public float az;

        public float[] covariance;

        public Payload reset() {
            this.timeUsec = 0L;
            this.estimatorType = 0;
            this.x = 0f;
            this.y = 0f;
            this.z = 0f;
            this.vx = 0f;
            this.vy = 0f;
            this.vz = 0f;
            this.ax = 0f;
            this.ay = 0f;
            this.az = 0f;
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
