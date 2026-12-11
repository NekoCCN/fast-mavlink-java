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
 * MAVLink Message: GIMBAL_DEVICE_ATTITUDE_STATUS (ID: 285)
 * Message reporting the status of a gimbal device.
 * 	  This message should be broadcast by a gimbal device component at a low regular rate (e.g. 5 Hz).
 * 	  For the angles encoded in the quaternion and the angular velocities holds:
 * 	  If the flag GIMBAL_DEVICE_FLAGS_YAW_IN_VEHICLE_FRAME is set, then they are relative to the vehicle heading (vehicle frame).
 * 	  If the flag GIMBAL_DEVICE_FLAGS_YAW_IN_EARTH_FRAME is set, then they are relative to absolute North (earth frame).
 * 	  If neither of these flags are set, then (for backwards compatibility) it holds:
 * 	  If the flag GIMBAL_DEVICE_FLAGS_YAW_LOCK is set, then they are relative to absolute North (earth frame),
 * 	  else they are relative to the vehicle heading (vehicle frame).
 * 	  Other conditions of the flags are not allowed.
 * 	  The quaternion and angular velocities in the other frame can be calculated from delta_yaw and delta_yaw_velocity as
 * 	  q_earth = q_delta_yaw * q_vehicle and w_earth = w_delta_yaw_velocity + w_vehicle (if not NaN).
 * 	  If neither the GIMBAL_DEVICE_FLAGS_YAW_IN_VEHICLE_FRAME nor the GIMBAL_DEVICE_FLAGS_YAW_IN_EARTH_FRAME flag is set,
 * 	  then (for backwards compatibility) the data in the delta_yaw and delta_yaw_velocity fields are to be ignored.
 * 	  New implementations should always set either GIMBAL_DEVICE_FLAGS_YAW_IN_VEHICLE_FRAME or GIMBAL_DEVICE_FLAGS_YAW_IN_EARTH_FRAME,
 * 	  and always should set delta_yaw and delta_yaw_velocity either to the proper value or NaN.
 */
public final class GimbalDeviceAttitudeStatusView extends MavlinkView {
    public static final int ID = 285;

    public static final int CRC = 137;

    public static final int LENGTH_V1 = 40;

    public static final int LENGTH_V2 = 49;

    private static final int OFF_TARGET_SYSTEM = 38;

    private static final int OFF_TARGET_COMPONENT = 39;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_FLAGS = 36;

    private static final int OFF_Q = 4;

    private static final int OFF_ANGULAR_VELOCITY_X = 20;

    private static final int OFF_ANGULAR_VELOCITY_Y = 24;

    private static final int OFF_ANGULAR_VELOCITY_Z = 28;

    private static final int OFF_FAILURE_FLAGS = 32;

    private static final int OFF_DELTA_YAW = 40;

    private static final int OFF_DELTA_YAW_VELOCITY = 44;

    private static final int OFF_GIMBAL_DEVICE_ID = 48;

    /**
     * System ID
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component ID
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * Timestamp (time since system boot).
     */
    public long timeBootMs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIME_BOOT_MS));
    }

    public static void writeTimeBootMs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) value);
    }

    /**
     * Current gimbal flags set.
     */
    public int flags() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_FLAGS));
    }

    public static void writeFlags(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_FLAGS, (short) value);
    }

    /**
     * Quaternion components, w, x, y, z (1 0 0 0 is the null-rotation). The frame is described in the message description.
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
     * X component of angular velocity (positive: rolling to the right). The frame is described in the message description. NaN if unknown.
     */
    public float angularVelocityX() {
        return buffer.getFloat(offset + OFF_ANGULAR_VELOCITY_X);
    }

    public static void writeAngularVelocityX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_X, value);
    }

    /**
     * Y component of angular velocity (positive: pitching up). The frame is described in the message description. NaN if unknown.
     */
    public float angularVelocityY() {
        return buffer.getFloat(offset + OFF_ANGULAR_VELOCITY_Y);
    }

    public static void writeAngularVelocityY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_Y, value);
    }

    /**
     * Z component of angular velocity (positive: yawing to the right). The frame is described in the message description. NaN if unknown.
     */
    public float angularVelocityZ() {
        return buffer.getFloat(offset + OFF_ANGULAR_VELOCITY_Z);
    }

    public static void writeAngularVelocityZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_Z, value);
    }

    /**
     * Failure flags (0 for no failure)
     */
    public long failureFlags() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FAILURE_FLAGS));
    }

    public static void writeFailureFlags(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FAILURE_FLAGS, (int) value);
    }

    /**
     * Yaw angle relating the quaternions in earth and body frames (see message description). NaN if unknown.
     */
    public float deltaYaw() {
        return buffer.getFloat(offset + OFF_DELTA_YAW);
    }

    public static void writeDeltaYaw(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DELTA_YAW, value);
    }

    /**
     * Yaw angular velocity relating the angular velocities in earth and body frames (see message description). NaN if unknown.
     */
    public float deltaYawVelocity() {
        return buffer.getFloat(offset + OFF_DELTA_YAW_VELOCITY);
    }

    public static void writeDeltaYawVelocity(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DELTA_YAW_VELOCITY, value);
    }

    /**
     * This field is to be used if the gimbal manager and the gimbal device are the same component and hence have the same component ID. This field is then set a number between 1-6. If the component ID is separate, this field is not required and must be set to 0.
     */
    public int gimbalDeviceId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GIMBAL_DEVICE_ID));
    }

    public static void writeGimbalDeviceId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, int targetSystem, int targetComponent,
            long timeBootMs, int flags, float[] q, float angularVelocityX, float angularVelocityY,
            float angularVelocityZ, long failureFlags, float deltaYaw, float deltaYawVelocity,
            int gimbalDeviceId) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putShort(offset + OFF_FLAGS, (short) flags);
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_X, angularVelocityX);
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_Y, angularVelocityY);
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_Z, angularVelocityZ);
        buffer.putInt(offset + OFF_FAILURE_FLAGS, (int) failureFlags);
        buffer.putFloat(offset + OFF_DELTA_YAW, deltaYaw);
        buffer.putFloat(offset + OFF_DELTA_YAW_VELOCITY, deltaYawVelocity);
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) gimbalDeviceId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.timeBootMs, payload.flags, payload.q, payload.angularVelocityX, payload.angularVelocityY, payload.angularVelocityZ, payload.failureFlags, payload.deltaYaw, payload.deltaYawVelocity, payload.gimbalDeviceId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, long timeBootMs, int flags,
            float[] q, float angularVelocityX, float angularVelocityY, float angularVelocityZ,
            long failureFlags, float deltaYaw, float deltaYawVelocity, int gimbalDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, timeBootMs, flags, q, angularVelocityX, angularVelocityY, angularVelocityZ, failureFlags, deltaYaw, deltaYawVelocity, gimbalDeviceId);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int targetSystem,
            int targetComponent, long timeBootMs, int flags, float[] q, float angularVelocityX,
            float angularVelocityY, float angularVelocityZ, long failureFlags, float deltaYaw,
            float deltaYawVelocity, int gimbalDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, timeBootMs, flags, q, angularVelocityX, angularVelocityY, angularVelocityZ, failureFlags, deltaYaw, deltaYawVelocity, gimbalDeviceId);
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
        public int targetSystem;

        public int targetComponent;

        public long timeBootMs;

        public int flags;

        public float[] q;

        public float angularVelocityX;

        public float angularVelocityY;

        public float angularVelocityZ;

        public long failureFlags;

        public float deltaYaw;

        public float deltaYawVelocity;

        public int gimbalDeviceId;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.timeBootMs = 0L;
            this.flags = 0;
            this.q = null;
            this.angularVelocityX = 0f;
            this.angularVelocityY = 0f;
            this.angularVelocityZ = 0f;
            this.failureFlags = 0L;
            this.deltaYaw = 0f;
            this.deltaYawVelocity = 0f;
            this.gimbalDeviceId = 0;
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
