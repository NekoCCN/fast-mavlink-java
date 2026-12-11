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
 * MAVLink Message: GIMBAL_MANAGER_SET_MANUAL_CONTROL (ID: 288)
 * High level message to control a gimbal manually. The angles or angular rates are unitless; the actual rates will depend on internal gimbal manager settings/configuration (e.g. set by parameters). This message is to be sent to the gimbal manager (e.g. from a ground station). Angles and rates can be set to NaN according to use case.
 */
public final class GimbalManagerSetManualControlView extends MavlinkView {
    public static final int ID = 288;

    public static final int CRC = 20;

    public static final int LENGTH_V1 = 23;

    public static final int LENGTH_V2 = 23;

    private static final int OFF_TARGET_SYSTEM = 20;

    private static final int OFF_TARGET_COMPONENT = 21;

    private static final int OFF_FLAGS = 0;

    private static final int OFF_GIMBAL_DEVICE_ID = 22;

    private static final int OFF_PITCH = 4;

    private static final int OFF_YAW = 8;

    private static final int OFF_PITCH_RATE = 12;

    private static final int OFF_YAW_RATE = 16;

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
     * High level gimbal manager flags.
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
     * Pitch angle unitless (-1..1, positive: up, negative: down, NaN to be ignored).
     */
    public float pitch() {
        return buffer.getFloat(offset + OFF_PITCH);
    }

    public static void writePitch(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH, value);
    }

    /**
     * Yaw angle unitless (-1..1, positive: to the right, negative: to the left, NaN to be ignored).
     */
    public float yaw() {
        return buffer.getFloat(offset + OFF_YAW);
    }

    public static void writeYaw(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW, value);
    }

    /**
     * Pitch angular rate unitless (-1..1, positive: up, negative: down, NaN to be ignored).
     */
    public float pitchRate() {
        return buffer.getFloat(offset + OFF_PITCH_RATE);
    }

    public static void writePitchRate(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH_RATE, value);
    }

    /**
     * Yaw angular rate unitless (-1..1, positive: to the right, negative: to the left, NaN to be ignored).
     */
    public float yawRate() {
        return buffer.getFloat(offset + OFF_YAW_RATE);
    }

    public static void writeYawRate(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW_RATE, value);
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
            long flags, int gimbalDeviceId, float pitch, float yaw, float pitchRate,
            float yawRate) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.putInt(offset + OFF_FLAGS, (int) flags);
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) gimbalDeviceId);
        buffer.putFloat(offset + OFF_PITCH, pitch);
        buffer.putFloat(offset + OFF_YAW, yaw);
        buffer.putFloat(offset + OFF_PITCH_RATE, pitchRate);
        buffer.putFloat(offset + OFF_YAW_RATE, yawRate);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.flags, payload.gimbalDeviceId, payload.pitch, payload.yaw, payload.pitchRate, payload.yawRate);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, long flags, int gimbalDeviceId,
            float pitch, float yaw, float pitchRate, float yawRate) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, flags, gimbalDeviceId, pitch, yaw, pitchRate, yawRate);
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
            int targetComponent, long flags, int gimbalDeviceId, float pitch, float yaw,
            float pitchRate, float yawRate) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, flags, gimbalDeviceId, pitch, yaw, pitchRate, yawRate);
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

        public float pitch;

        public float yaw;

        public float pitchRate;

        public float yawRate;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.flags = 0L;
            this.gimbalDeviceId = 0;
            this.pitch = 0f;
            this.yaw = 0f;
            this.pitchRate = 0f;
            this.yawRate = 0f;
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
