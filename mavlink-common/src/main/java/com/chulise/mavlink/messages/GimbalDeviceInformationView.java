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
 * MAVLink Message: GIMBAL_DEVICE_INFORMATION (ID: 283)
 * Information about a low level gimbal. This message should be requested by the gimbal manager or a ground station using MAV_CMD_REQUEST_MESSAGE. The maximum angles and rates are the limits by hardware. However, the limits by software used are likely different/smaller and dependent on mode/settings/etc..
 */
public final class GimbalDeviceInformationView extends MavlinkView {
    public static final int ID = 283;

    public static final int CRC = 74;

    public static final int LENGTH_V1 = 144;

    public static final int LENGTH_V2 = 145;

    private static final int OFF_TIME_BOOT_MS = 8;

    private static final int OFF_VENDOR_NAME = 48;

    private static final int OFF_MODEL_NAME = 80;

    private static final int OFF_CUSTOM_NAME = 112;

    private static final int OFF_FIRMWARE_VERSION = 12;

    private static final int OFF_HARDWARE_VERSION = 16;

    private static final int OFF_UID = 0;

    private static final int OFF_CAP_FLAGS = 44;

    private static final int OFF_CUSTOM_CAP_FLAGS = 46;

    private static final int OFF_ROLL_MIN = 20;

    private static final int OFF_ROLL_MAX = 24;

    private static final int OFF_PITCH_MIN = 28;

    private static final int OFF_PITCH_MAX = 32;

    private static final int OFF_YAW_MIN = 36;

    private static final int OFF_YAW_MAX = 40;

    private static final int OFF_GIMBAL_DEVICE_ID = 144;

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
     * Name of the gimbal vendor.
     */
    public int vendorName(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_VENDOR_NAME + (index * 1)));
    }

    public static void writeVendorName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_VENDOR_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeVendorName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_VENDOR_NAME + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Name of the gimbal model.
     */
    public int modelName(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MODEL_NAME + (index * 1)));
    }

    public static void writeModelName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_MODEL_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeModelName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_MODEL_NAME + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Custom name of the gimbal given to it by the user.
     */
    public int customName(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CUSTOM_NAME + (index * 1)));
    }

    public static void writeCustomName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_CUSTOM_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeCustomName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_CUSTOM_NAME + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Version of the gimbal firmware, encoded as: `(Dev & 0xff) << 24 + (Patch & 0xff) << 16 + (Minor & 0xff) << 8 + (Major & 0xff)`.
     */
    public long firmwareVersion() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FIRMWARE_VERSION));
    }

    public static void writeFirmwareVersion(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FIRMWARE_VERSION, (int) value);
    }

    /**
     * Version of the gimbal hardware, encoded as: `(Dev & 0xff) << 24 + (Patch & 0xff) << 16 + (Minor & 0xff) << 8 + (Major & 0xff)`.
     */
    public long hardwareVersion() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_HARDWARE_VERSION));
    }

    public static void writeHardwareVersion(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_HARDWARE_VERSION, (int) value);
    }

    /**
     * UID of gimbal hardware (0 if unknown).
     */
    public long uid() {
        return buffer.getLong(offset + OFF_UID);
    }

    public static void writeUid(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_UID, value);
    }

    /**
     * Bitmap of gimbal capability flags.
     */
    public int capFlags() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CAP_FLAGS));
    }

    public static void writeCapFlags(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CAP_FLAGS, (short) value);
    }

    /**
     * Bitmap for use for gimbal-specific capability flags.
     */
    public int customCapFlags() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CUSTOM_CAP_FLAGS));
    }

    public static void writeCustomCapFlags(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CUSTOM_CAP_FLAGS, (short) value);
    }

    /**
     * Minimum hardware roll angle (positive: rolling to the right, negative: rolling to the left). NAN if unknown.
     */
    public float rollMin() {
        return buffer.getFloat(offset + OFF_ROLL_MIN);
    }

    public static void writeRollMin(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLL_MIN, value);
    }

    /**
     * Maximum hardware roll angle (positive: rolling to the right, negative: rolling to the left). NAN if unknown.
     */
    public float rollMax() {
        return buffer.getFloat(offset + OFF_ROLL_MAX);
    }

    public static void writeRollMax(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLL_MAX, value);
    }

    /**
     * Minimum hardware pitch angle (positive: up, negative: down). NAN if unknown.
     */
    public float pitchMin() {
        return buffer.getFloat(offset + OFF_PITCH_MIN);
    }

    public static void writePitchMin(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH_MIN, value);
    }

    /**
     * Maximum hardware pitch angle (positive: up, negative: down). NAN if unknown.
     */
    public float pitchMax() {
        return buffer.getFloat(offset + OFF_PITCH_MAX);
    }

    public static void writePitchMax(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH_MAX, value);
    }

    /**
     * Minimum hardware yaw angle (positive: to the right, negative: to the left). NAN if unknown.
     */
    public float yawMin() {
        return buffer.getFloat(offset + OFF_YAW_MIN);
    }

    public static void writeYawMin(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW_MIN, value);
    }

    /**
     * Maximum hardware yaw angle (positive: to the right, negative: to the left). NAN if unknown.
     */
    public float yawMax() {
        return buffer.getFloat(offset + OFF_YAW_MAX);
    }

    public static void writeYawMax(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW_MAX, value);
    }

    /**
     * This field is to be used if the gimbal manager and the gimbal device are the same component and hence have the same component ID. This field is then set to a number between 1-6. If the component ID is separate, this field is not required and must be set to 0.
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, byte[] vendorName,
            byte[] modelName, byte[] customName, long firmwareVersion, long hardwareVersion,
            long uid, int capFlags, int customCapFlags, float rollMin, float rollMax,
            float pitchMin, float pitchMax, float yawMin, float yawMax, int gimbalDeviceId) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        int limit_vendorName = Math.min(vendorName.length, 32);
        ByteBuffer dst_vendorName = buffer.duplicate();
        dst_vendorName.position(offset + OFF_VENDOR_NAME);
        dst_vendorName.put(vendorName, 0, limit_vendorName);
        int limit_modelName = Math.min(modelName.length, 32);
        ByteBuffer dst_modelName = buffer.duplicate();
        dst_modelName.position(offset + OFF_MODEL_NAME);
        dst_modelName.put(modelName, 0, limit_modelName);
        int limit_customName = Math.min(customName.length, 32);
        ByteBuffer dst_customName = buffer.duplicate();
        dst_customName.position(offset + OFF_CUSTOM_NAME);
        dst_customName.put(customName, 0, limit_customName);
        buffer.putInt(offset + OFF_FIRMWARE_VERSION, (int) firmwareVersion);
        buffer.putInt(offset + OFF_HARDWARE_VERSION, (int) hardwareVersion);
        buffer.putLong(offset + OFF_UID, uid);
        buffer.putShort(offset + OFF_CAP_FLAGS, (short) capFlags);
        buffer.putShort(offset + OFF_CUSTOM_CAP_FLAGS, (short) customCapFlags);
        buffer.putFloat(offset + OFF_ROLL_MIN, rollMin);
        buffer.putFloat(offset + OFF_ROLL_MAX, rollMax);
        buffer.putFloat(offset + OFF_PITCH_MIN, pitchMin);
        buffer.putFloat(offset + OFF_PITCH_MAX, pitchMax);
        buffer.putFloat(offset + OFF_YAW_MIN, yawMin);
        buffer.putFloat(offset + OFF_YAW_MAX, yawMax);
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) gimbalDeviceId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.vendorName, payload.modelName, payload.customName, payload.firmwareVersion, payload.hardwareVersion, payload.uid, payload.capFlags, payload.customCapFlags, payload.rollMin, payload.rollMax, payload.pitchMin, payload.pitchMax, payload.yawMin, payload.yawMax, payload.gimbalDeviceId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, byte[] vendorName, byte[] modelName, byte[] customName,
            long firmwareVersion, long hardwareVersion, long uid, int capFlags, int customCapFlags,
            float rollMin, float rollMax, float pitchMin, float pitchMax, float yawMin,
            float yawMax, int gimbalDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, vendorName, modelName, customName, firmwareVersion, hardwareVersion, uid, capFlags, customCapFlags, rollMin, rollMax, pitchMin, pitchMax, yawMin, yawMax, gimbalDeviceId);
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
            byte[] vendorName, byte[] modelName, byte[] customName, long firmwareVersion,
            long hardwareVersion, long uid, int capFlags, int customCapFlags, float rollMin,
            float rollMax, float pitchMin, float pitchMax, float yawMin, float yawMax,
            int gimbalDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, vendorName, modelName, customName, firmwareVersion, hardwareVersion, uid, capFlags, customCapFlags, rollMin, rollMax, pitchMin, pitchMax, yawMin, yawMax, gimbalDeviceId);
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

        public byte[] vendorName;

        public byte[] modelName;

        public byte[] customName;

        public long firmwareVersion;

        public long hardwareVersion;

        public long uid;

        public int capFlags;

        public int customCapFlags;

        public float rollMin;

        public float rollMax;

        public float pitchMin;

        public float pitchMax;

        public float yawMin;

        public float yawMax;

        public int gimbalDeviceId;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.vendorName = null;
            this.modelName = null;
            this.customName = null;
            this.firmwareVersion = 0L;
            this.hardwareVersion = 0L;
            this.uid = 0L;
            this.capFlags = 0;
            this.customCapFlags = 0;
            this.rollMin = 0f;
            this.rollMax = 0f;
            this.pitchMin = 0f;
            this.pitchMax = 0f;
            this.yawMin = 0f;
            this.yawMax = 0f;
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
