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
 * MAVLink Message: GLOBAL_VISION_POSITION_ESTIMATE (ID: 101)
 * Global position/attitude estimate from a vision source.
 */
public final class GlobalVisionPositionEstimateView extends MavlinkView {
    public static final int ID = 101;

    public static final int CRC = 102;

    public static final int LENGTH_V1 = 32;

    public static final int LENGTH_V2 = 117;

    private static final int OFF_USEC = 0;

    private static final int OFF_X = 8;

    private static final int OFF_Y = 12;

    private static final int OFF_Z = 16;

    private static final int OFF_ROLL = 20;

    private static final int OFF_PITCH = 24;

    private static final int OFF_YAW = 28;

    private static final int OFF_COVARIANCE = 32;

    private static final int OFF_RESET_COUNTER = 116;

    /**
     * Timestamp (UNIX time or since system boot)
     */
    public long usec() {
        return buffer.getLong(offset + OFF_USEC);
    }

    public static void writeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_USEC, value);
    }

    /**
     * Global X position
     */
    public float x() {
        return buffer.getFloat(offset + OFF_X);
    }

    public static void writeX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_X, value);
    }

    /**
     * Global Y position
     */
    public float y() {
        return buffer.getFloat(offset + OFF_Y);
    }

    public static void writeY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Y, value);
    }

    /**
     * Global Z position
     */
    public float z() {
        return buffer.getFloat(offset + OFF_Z);
    }

    public static void writeZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Z, value);
    }

    /**
     * Roll angle
     */
    public float roll() {
        return buffer.getFloat(offset + OFF_ROLL);
    }

    public static void writeRoll(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLL, value);
    }

    /**
     * Pitch angle
     */
    public float pitch() {
        return buffer.getFloat(offset + OFF_PITCH);
    }

    public static void writePitch(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH, value);
    }

    /**
     * Yaw angle
     */
    public float yaw() {
        return buffer.getFloat(offset + OFF_YAW);
    }

    public static void writeYaw(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW, value);
    }

    /**
     * Row-major representation of pose 6x6 cross-covariance matrix upper right triangle (states: x_global, y_global, z_global, roll, pitch, yaw; first six entries are the first ROW, next five entries are the second ROW, etc.). If unknown, assign NaN value to first element in the array.
     */
    public float covariance(int index) {
        return buffer.getFloat(offset + OFF_COVARIANCE + (index * 4));
    }

    public static void writeCovariance(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 21);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_COVARIANCE + (i * 4), values[i]);
        }
    }

    public static void writeCovariance(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_COVARIANCE + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Estimate reset counter. This should be incremented when the estimate resets in any of the dimensions (position, velocity, attitude, angular speed). This is designed to be used when e.g an external SLAM system detects a loop-closure and the estimate jumps.
     */
    public int resetCounter() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_RESET_COUNTER));
    }

    public static void writeResetCounter(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_RESET_COUNTER, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long usec, float x, float y, float z,
            float roll, float pitch, float yaw, float[] covariance, int resetCounter) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_USEC, usec);
        buffer.putFloat(offset + OFF_X, x);
        buffer.putFloat(offset + OFF_Y, y);
        buffer.putFloat(offset + OFF_Z, z);
        buffer.putFloat(offset + OFF_ROLL, roll);
        buffer.putFloat(offset + OFF_PITCH, pitch);
        buffer.putFloat(offset + OFF_YAW, yaw);
        int limit_covariance = Math.min(covariance.length, 21);
        for (int i = 0; i < limit_covariance; i++) {
            buffer.putFloat(offset + OFF_COVARIANCE + (i * 4), covariance[i]);
        }
        buffer.put(offset + OFF_RESET_COUNTER, (byte) resetCounter);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.usec, payload.x, payload.y, payload.z, payload.roll, payload.pitch, payload.yaw, payload.covariance, payload.resetCounter);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long usec, float x, float y, float z, float roll, float pitch, float yaw,
            float[] covariance, int resetCounter) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, usec, x, y, z, roll, pitch, yaw, covariance, resetCounter);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long usec, float x,
            float y, float z, float roll, float pitch, float yaw, float[] covariance,
            int resetCounter) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, usec, x, y, z, roll, pitch, yaw, covariance, resetCounter);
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
        public long usec;

        public float x;

        public float y;

        public float z;

        public float roll;

        public float pitch;

        public float yaw;

        public float[] covariance;

        public int resetCounter;

        public Payload reset() {
            this.usec = 0L;
            this.x = 0f;
            this.y = 0f;
            this.z = 0f;
            this.roll = 0f;
            this.pitch = 0f;
            this.yaw = 0f;
            this.covariance = null;
            this.resetCounter = 0;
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
