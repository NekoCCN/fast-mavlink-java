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
 * MAVLink Message: GIMBAL_MANAGER_SET_ATTITUDE (ID: 282)
 * High level message to control a gimbal's attitude. This message is to be sent to the gimbal manager (e.g. from a ground station). Angles and rates can be set to NaN according to use case.
 */
public final class GimbalManagerSetAttitudeView extends MavlinkView {
    public static final int ID = 282;

    public static final int CRC = 123;

    public static final int LENGTH_V1 = 35;

    public static final int LENGTH_V2 = 35;

    private static final int OFF_TARGET_SYSTEM = 32;

    private static final int OFF_TARGET_COMPONENT = 33;

    private static final int OFF_FLAGS = 0;

    private static final int OFF_GIMBAL_DEVICE_ID = 34;

    private static final int OFF_Q = 4;

    private static final int OFF_ANGULAR_VELOCITY_X = 20;

    private static final int OFF_ANGULAR_VELOCITY_Y = 24;

    private static final int OFF_ANGULAR_VELOCITY_Z = 28;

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
     * High level gimbal manager flags to use.
     */
    public long flags() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FLAGS));
    }

    public static void writeFlags(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FLAGS, (int) value);
    }

    /**
     * Component ID of gimbal device to address (or 1-6 for non-MAVLink gimbal), 0 for all gimbal device components. Send command multiple times for more than one gimbal (but not all gimbals).
     */
    public int gimbalDeviceId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GIMBAL_DEVICE_ID));
    }

    public static void writeGimbalDeviceId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) value);
    }

    /**
     * Quaternion components, w, x, y, z (1 0 0 0 is the null-rotation, the frame is depends on whether the flag GIMBAL_MANAGER_FLAGS_YAW_LOCK is set)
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
     * X component of angular velocity, positive is rolling to the right, NaN to be ignored.
     */
    public float angularVelocityX() {
        return buffer.getFloat(offset + OFF_ANGULAR_VELOCITY_X);
    }

    public static void writeAngularVelocityX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_X, value);
    }

    /**
     * Y component of angular velocity, positive is pitching up, NaN to be ignored.
     */
    public float angularVelocityY() {
        return buffer.getFloat(offset + OFF_ANGULAR_VELOCITY_Y);
    }

    public static void writeAngularVelocityY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_Y, value);
    }

    /**
     * Z component of angular velocity, positive is yawing to the right, NaN to be ignored.
     */
    public float angularVelocityZ() {
        return buffer.getFloat(offset + OFF_ANGULAR_VELOCITY_Z);
    }

    public static void writeAngularVelocityZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_Z, value);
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
            long flags, int gimbalDeviceId, float[] q, float angularVelocityX,
            float angularVelocityY, float angularVelocityZ) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.putInt(offset + OFF_FLAGS, (int) flags);
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) gimbalDeviceId);
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_X, angularVelocityX);
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_Y, angularVelocityY);
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_Z, angularVelocityZ);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.flags, payload.gimbalDeviceId, payload.q, payload.angularVelocityX, payload.angularVelocityY, payload.angularVelocityZ);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, long flags, int gimbalDeviceId,
            float[] q, float angularVelocityX, float angularVelocityY, float angularVelocityZ) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, flags, gimbalDeviceId, q, angularVelocityX, angularVelocityY, angularVelocityZ);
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
            int targetComponent, long flags, int gimbalDeviceId, float[] q, float angularVelocityX,
            float angularVelocityY, float angularVelocityZ) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, flags, gimbalDeviceId, q, angularVelocityX, angularVelocityY, angularVelocityZ);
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

        public long flags;

        public int gimbalDeviceId;

        public float[] q;

        public float angularVelocityX;

        public float angularVelocityY;

        public float angularVelocityZ;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.flags = 0L;
            this.gimbalDeviceId = 0;
            this.q = null;
            this.angularVelocityX = 0f;
            this.angularVelocityY = 0f;
            this.angularVelocityZ = 0f;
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
