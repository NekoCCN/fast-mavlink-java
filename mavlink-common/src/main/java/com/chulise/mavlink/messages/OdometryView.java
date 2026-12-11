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
 * MAVLink Message: ODOMETRY (ID: 331)
 * Odometry message to communicate odometry information with an external interface. Fits ROS REP 147 standard for aerial vehicles (http://www.ros.org/reps/rep-0147.html).
 */
public final class OdometryView extends MavlinkView {
    public static final int ID = 331;

    public static final int CRC = 91;

    public static final int LENGTH_V1 = 230;

    public static final int LENGTH_V2 = 233;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_FRAME_ID = 228;

    private static final int OFF_CHILD_FRAME_ID = 229;

    private static final int OFF_X = 8;

    private static final int OFF_Y = 12;

    private static final int OFF_Z = 16;

    private static final int OFF_Q = 20;

    private static final int OFF_VX = 36;

    private static final int OFF_VY = 40;

    private static final int OFF_VZ = 44;

    private static final int OFF_ROLLSPEED = 48;

    private static final int OFF_PITCHSPEED = 52;

    private static final int OFF_YAWSPEED = 56;

    private static final int OFF_POSE_COVARIANCE = 60;

    private static final int OFF_VELOCITY_COVARIANCE = 144;

    private static final int OFF_RESET_COUNTER = 230;

    private static final int OFF_ESTIMATOR_TYPE = 231;

    private static final int OFF_QUALITY = 232;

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
     * Coordinate frame of reference for the pose data.
     */
    public int frameId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FRAME_ID));
    }

    public static void writeFrameId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FRAME_ID, (byte) value);
    }

    /**
     * Coordinate frame of reference for the velocity in free space (twist) data.
     */
    public int childFrameId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CHILD_FRAME_ID));
    }

    public static void writeChildFrameId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CHILD_FRAME_ID, (byte) value);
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
     * Quaternion components, w, x, y, z (1 0 0 0 is the null-rotation)
     */
    public float q(int index) {
        return buffer.getFloat(offset + OFF_Q + (index * 4));
    }

    public static void writeQ(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), values[i]);
        }
    }

    public static void writeQ(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_Q + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * X linear speed
     */
    public float vx() {
        return buffer.getFloat(offset + OFF_VX);
    }

    public static void writeVx(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VX, value);
    }

    /**
     * Y linear speed
     */
    public float vy() {
        return buffer.getFloat(offset + OFF_VY);
    }

    public static void writeVy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VY, value);
    }

    /**
     * Z linear speed
     */
    public float vz() {
        return buffer.getFloat(offset + OFF_VZ);
    }

    public static void writeVz(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VZ, value);
    }

    /**
     * Roll angular speed
     */
    public float rollspeed() {
        return buffer.getFloat(offset + OFF_ROLLSPEED);
    }

    public static void writeRollspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLLSPEED, value);
    }

    /**
     * Pitch angular speed
     */
    public float pitchspeed() {
        return buffer.getFloat(offset + OFF_PITCHSPEED);
    }

    public static void writePitchspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCHSPEED, value);
    }

    /**
     * Yaw angular speed
     */
    public float yawspeed() {
        return buffer.getFloat(offset + OFF_YAWSPEED);
    }

    public static void writeYawspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAWSPEED, value);
    }

    /**
     * Row-major representation of a 6x6 pose cross-covariance matrix upper right triangle (states: x, y, z, roll, pitch, yaw; first six entries are the first ROW, next five entries are the second ROW, etc.). If unknown, assign NaN value to first element in the array.
     */
    public float poseCovariance(int index) {
        return buffer.getFloat(offset + OFF_POSE_COVARIANCE + (index * 4));
    }

    public static void writePoseCovariance(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 21);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_POSE_COVARIANCE + (i * 4), values[i]);
        }
    }

    public static void writePoseCovariance(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_POSE_COVARIANCE + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Row-major representation of a 6x6 velocity cross-covariance matrix upper right triangle (states: vx, vy, vz, rollspeed, pitchspeed, yawspeed; first six entries are the first ROW, next five entries are the second ROW, etc.). If unknown, assign NaN value to first element in the array.
     */
    public float velocityCovariance(int index) {
        return buffer.getFloat(offset + OFF_VELOCITY_COVARIANCE + (index * 4));
    }

    public static void writeVelocityCovariance(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 21);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_VELOCITY_COVARIANCE + (i * 4), values[i]);
        }
    }

    public static void writeVelocityCovariance(ByteBuffer buffer, int offset, int index,
            float value) {
        int addr = offset + OFF_VELOCITY_COVARIANCE + (index * 4);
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

    /**
     * Type of estimator that is providing the odometry.
     */
    public int estimatorType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ESTIMATOR_TYPE));
    }

    public static void writeEstimatorType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ESTIMATOR_TYPE, (byte) value);
    }

    /**
     * Optional odometry quality metric as a percentage. -1 = odometry has failed, 0 = unknown/unset quality, 1 = worst quality, 100 = best quality
     */
    public int quality() {
        return buffer.get(offset + OFF_QUALITY);
    }

    public static void writeQuality(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_QUALITY, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int frameId,
            int childFrameId, float x, float y, float z, float[] q, float vx, float vy, float vz,
            float rollspeed, float pitchspeed, float yawspeed, float[] poseCovariance,
            float[] velocityCovariance, int resetCounter, int estimatorType, byte quality) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_FRAME_ID, (byte) frameId);
        buffer.put(offset + OFF_CHILD_FRAME_ID, (byte) childFrameId);
        buffer.putFloat(offset + OFF_X, x);
        buffer.putFloat(offset + OFF_Y, y);
        buffer.putFloat(offset + OFF_Z, z);
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.putFloat(offset + OFF_VX, vx);
        buffer.putFloat(offset + OFF_VY, vy);
        buffer.putFloat(offset + OFF_VZ, vz);
        buffer.putFloat(offset + OFF_ROLLSPEED, rollspeed);
        buffer.putFloat(offset + OFF_PITCHSPEED, pitchspeed);
        buffer.putFloat(offset + OFF_YAWSPEED, yawspeed);
        int limit_poseCovariance = Math.min(poseCovariance.length, 21);
        for (int i = 0; i < limit_poseCovariance; i++) {
            buffer.putFloat(offset + OFF_POSE_COVARIANCE + (i * 4), poseCovariance[i]);
        }
        int limit_velocityCovariance = Math.min(velocityCovariance.length, 21);
        for (int i = 0; i < limit_velocityCovariance; i++) {
            buffer.putFloat(offset + OFF_VELOCITY_COVARIANCE + (i * 4), velocityCovariance[i]);
        }
        buffer.put(offset + OFF_RESET_COUNTER, (byte) resetCounter);
        buffer.put(offset + OFF_ESTIMATOR_TYPE, (byte) estimatorType);
        buffer.put(offset + OFF_QUALITY, (byte) quality);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.frameId, payload.childFrameId, payload.x, payload.y, payload.z, payload.q, payload.vx, payload.vy, payload.vz, payload.rollspeed, payload.pitchspeed, payload.yawspeed, payload.poseCovariance, payload.velocityCovariance, payload.resetCounter, payload.estimatorType, payload.quality);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int frameId, int childFrameId, float x, float y, float z,
            float[] q, float vx, float vy, float vz, float rollspeed, float pitchspeed,
            float yawspeed, float[] poseCovariance, float[] velocityCovariance, int resetCounter,
            int estimatorType, byte quality) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, frameId, childFrameId, x, y, z, q, vx, vy, vz, rollspeed, pitchspeed, yawspeed, poseCovariance, velocityCovariance, resetCounter, estimatorType, quality);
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
            int frameId, int childFrameId, float x, float y, float z, float[] q, float vx, float vy,
            float vz, float rollspeed, float pitchspeed, float yawspeed, float[] poseCovariance,
            float[] velocityCovariance, int resetCounter, int estimatorType, byte quality) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, frameId, childFrameId, x, y, z, q, vx, vy, vz, rollspeed, pitchspeed, yawspeed, poseCovariance, velocityCovariance, resetCounter, estimatorType, quality);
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

        public int frameId;

        public int childFrameId;

        public float x;

        public float y;

        public float z;

        public float[] q;

        public float vx;

        public float vy;

        public float vz;

        public float rollspeed;

        public float pitchspeed;

        public float yawspeed;

        public float[] poseCovariance;

        public float[] velocityCovariance;

        public int resetCounter;

        public int estimatorType;

        public byte quality;

        public Payload reset() {
            this.timeUsec = 0L;
            this.frameId = 0;
            this.childFrameId = 0;
            this.x = 0f;
            this.y = 0f;
            this.z = 0f;
            this.q = null;
            this.vx = 0f;
            this.vy = 0f;
            this.vz = 0f;
            this.rollspeed = 0f;
            this.pitchspeed = 0f;
            this.yawspeed = 0f;
            this.poseCovariance = null;
            this.velocityCovariance = null;
            this.resetCounter = 0;
            this.estimatorType = 0;
            this.quality = (byte) 0;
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
