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
 * MAVLink Message: GIMBAL_MANAGER_INFORMATION (ID: 280)
 * Information about a high level gimbal manager. This message should be requested by a ground station using MAV_CMD_REQUEST_MESSAGE.
 */
public final class GimbalManagerInformationView extends MavlinkView {
    public static final int ID = 280;

    public static final int CRC = 70;

    public static final int LENGTH_V1 = 33;

    public static final int LENGTH_V2 = 33;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_CAP_FLAGS = 4;

    private static final int OFF_GIMBAL_DEVICE_ID = 32;

    private static final int OFF_ROLL_MIN = 8;

    private static final int OFF_ROLL_MAX = 12;

    private static final int OFF_PITCH_MIN = 16;

    private static final int OFF_PITCH_MAX = 20;

    private static final int OFF_YAW_MIN = 24;

    private static final int OFF_YAW_MAX = 28;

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
     * Bitmap of gimbal capability flags.
     */
    public long capFlags() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_CAP_FLAGS));
    }

    public static void writeCapFlags(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_CAP_FLAGS, (int) value);
    }

    /**
     * Gimbal device ID that this gimbal manager is responsible for. Component ID of gimbal device (or 1-6 for non-MAVLink gimbal).
     */
    public int gimbalDeviceId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GIMBAL_DEVICE_ID));
    }

    public static void writeGimbalDeviceId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) value);
    }

    /**
     * Minimum hardware roll angle (positive: rolling to the right, negative: rolling to the left)
     */
    public float rollMin() {
        return buffer.getFloat(offset + OFF_ROLL_MIN);
    }

    public static void writeRollMin(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLL_MIN, value);
    }

    /**
     * Maximum hardware roll angle (positive: rolling to the right, negative: rolling to the left)
     */
    public float rollMax() {
        return buffer.getFloat(offset + OFF_ROLL_MAX);
    }

    public static void writeRollMax(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLL_MAX, value);
    }

    /**
     * Minimum pitch angle (positive: up, negative: down)
     */
    public float pitchMin() {
        return buffer.getFloat(offset + OFF_PITCH_MIN);
    }

    public static void writePitchMin(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH_MIN, value);
    }

    /**
     * Maximum pitch angle (positive: up, negative: down)
     */
    public float pitchMax() {
        return buffer.getFloat(offset + OFF_PITCH_MAX);
    }

    public static void writePitchMax(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH_MAX, value);
    }

    /**
     * Minimum yaw angle (positive: to the right, negative: to the left)
     */
    public float yawMin() {
        return buffer.getFloat(offset + OFF_YAW_MIN);
    }

    public static void writeYawMin(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW_MIN, value);
    }

    /**
     * Maximum yaw angle (positive: to the right, negative: to the left)
     */
    public float yawMax() {
        return buffer.getFloat(offset + OFF_YAW_MAX);
    }

    public static void writeYawMax(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW_MAX, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, long capFlags,
            int gimbalDeviceId, float rollMin, float rollMax, float pitchMin, float pitchMax,
            float yawMin, float yawMax) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putInt(offset + OFF_CAP_FLAGS, (int) capFlags);
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) gimbalDeviceId);
        buffer.putFloat(offset + OFF_ROLL_MIN, rollMin);
        buffer.putFloat(offset + OFF_ROLL_MAX, rollMax);
        buffer.putFloat(offset + OFF_PITCH_MIN, pitchMin);
        buffer.putFloat(offset + OFF_PITCH_MAX, pitchMax);
        buffer.putFloat(offset + OFF_YAW_MIN, yawMin);
        buffer.putFloat(offset + OFF_YAW_MAX, yawMax);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.capFlags, payload.gimbalDeviceId, payload.rollMin, payload.rollMax, payload.pitchMin, payload.pitchMax, payload.yawMin, payload.yawMax);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, long capFlags, int gimbalDeviceId, float rollMin,
            float rollMax, float pitchMin, float pitchMax, float yawMin, float yawMax) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, capFlags, gimbalDeviceId, rollMin, rollMax, pitchMin, pitchMax, yawMin, yawMax);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeBootMs,
            long capFlags, int gimbalDeviceId, float rollMin, float rollMax, float pitchMin,
            float pitchMax, float yawMin, float yawMax) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, capFlags, gimbalDeviceId, rollMin, rollMax, pitchMin, pitchMax, yawMin, yawMax);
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
        public long timeBootMs;

        public long capFlags;

        public int gimbalDeviceId;

        public float rollMin;

        public float rollMax;

        public float pitchMin;

        public float pitchMax;

        public float yawMin;

        public float yawMax;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.capFlags = 0L;
            this.gimbalDeviceId = 0;
            this.rollMin = 0f;
            this.rollMax = 0f;
            this.pitchMin = 0f;
            this.pitchMax = 0f;
            this.yawMin = 0f;
            this.yawMax = 0f;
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
