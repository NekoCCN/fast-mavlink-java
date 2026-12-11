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
 * MAVLink Message: CAMERA_INFORMATION (ID: 259)
 * Information about a camera. Can be requested with a MAV_CMD_REQUEST_MESSAGE command.
 */
public final class CameraInformationView extends MavlinkView {
    public static final int ID = 259;

    public static final int CRC = 92;

    public static final int LENGTH_V1 = 235;

    public static final int LENGTH_V2 = 237;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_VENDOR_NAME = 30;

    private static final int OFF_MODEL_NAME = 62;

    private static final int OFF_FIRMWARE_VERSION = 4;

    private static final int OFF_FOCAL_LENGTH = 8;

    private static final int OFF_SENSOR_SIZE_H = 12;

    private static final int OFF_SENSOR_SIZE_V = 16;

    private static final int OFF_RESOLUTION_H = 24;

    private static final int OFF_RESOLUTION_V = 26;

    private static final int OFF_LENS_ID = 94;

    private static final int OFF_FLAGS = 20;

    private static final int OFF_CAM_DEFINITION_VERSION = 28;

    private static final int OFF_CAM_DEFINITION_URI = 95;

    private static final int OFF_GIMBAL_DEVICE_ID = 235;

    private static final int OFF_CAMERA_DEVICE_ID = 236;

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
     * Name of the camera vendor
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
     * Name of the camera model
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
     * Version of the camera firmware, encoded as: `(Dev & 0xff) << 24 + (Patch & 0xff) << 16 + (Minor & 0xff) << 8 + (Major & 0xff)`. Use 0 if not known.
     */
    public long firmwareVersion() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FIRMWARE_VERSION));
    }

    public static void writeFirmwareVersion(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FIRMWARE_VERSION, (int) value);
    }

    /**
     * Focal length. Use NaN if not known.
     */
    public float focalLength() {
        return buffer.getFloat(offset + OFF_FOCAL_LENGTH);
    }

    public static void writeFocalLength(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FOCAL_LENGTH, value);
    }

    /**
     * Image sensor size horizontal. Use NaN if not known.
     */
    public float sensorSizeH() {
        return buffer.getFloat(offset + OFF_SENSOR_SIZE_H);
    }

    public static void writeSensorSizeH(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_SENSOR_SIZE_H, value);
    }

    /**
     * Image sensor size vertical. Use NaN if not known.
     */
    public float sensorSizeV() {
        return buffer.getFloat(offset + OFF_SENSOR_SIZE_V);
    }

    public static void writeSensorSizeV(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_SENSOR_SIZE_V, value);
    }

    /**
     * Horizontal image resolution. Use 0 if not known.
     */
    public int resolutionH() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_RESOLUTION_H));
    }

    public static void writeResolutionH(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_RESOLUTION_H, (short) value);
    }

    /**
     * Vertical image resolution. Use 0 if not known.
     */
    public int resolutionV() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_RESOLUTION_V));
    }

    public static void writeResolutionV(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_RESOLUTION_V, (short) value);
    }

    /**
     * Reserved for a lens ID.  Use 0 if not known.
     */
    public int lensId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_LENS_ID));
    }

    public static void writeLensId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_LENS_ID, (byte) value);
    }

    /**
     * Bitmap of camera capability flags.
     */
    public long flags() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FLAGS));
    }

    public static void writeFlags(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FLAGS, (int) value);
    }

    /**
     * Camera definition version (iteration).  Use 0 if not known.
     */
    public int camDefinitionVersion() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CAM_DEFINITION_VERSION));
    }

    public static void writeCamDefinitionVersion(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CAM_DEFINITION_VERSION, (short) value);
    }

    /**
     * Camera definition URI (if any, otherwise only basic functions will be available). HTTP- (http://) and MAVLink FTP- (mavlinkftp://) formatted URIs are allowed (and both must be supported by any GCS that implements the Camera Protocol). The definition file may be xz compressed, which will be indicated by the file extension .xml.xz (a GCS that implements the protocol must support decompressing the file). The string needs to be zero terminated.  Use a zero-length string if not known.
     */
    public int camDefinitionUri(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CAM_DEFINITION_URI + (index * 1)));
    }

    public static void writeCamDefinitionUri(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 140);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_CAM_DEFINITION_URI);
        dst.put(values, 0, limit);
    }

    public static void writeCamDefinitionUri(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_CAM_DEFINITION_URI + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Gimbal id of a gimbal associated with this camera. This is the component id of the gimbal device, or 1-6 for non mavlink gimbals. Use 0 if no gimbal is associated with the camera.
     */
    public int gimbalDeviceId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GIMBAL_DEVICE_ID));
    }

    public static void writeGimbalDeviceId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) value);
    }

    /**
     * Camera id of a non-MAVLink camera attached to an autopilot (1-6).  0 if the component is a MAVLink camera (with its own component id).
     */
    public int cameraDeviceId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CAMERA_DEVICE_ID));
    }

    public static void writeCameraDeviceId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) value);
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
            byte[] modelName, long firmwareVersion, float focalLength, float sensorSizeH,
            float sensorSizeV, int resolutionH, int resolutionV, int lensId, long flags,
            int camDefinitionVersion, byte[] camDefinitionUri, int gimbalDeviceId,
            int cameraDeviceId) {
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
        buffer.putInt(offset + OFF_FIRMWARE_VERSION, (int) firmwareVersion);
        buffer.putFloat(offset + OFF_FOCAL_LENGTH, focalLength);
        buffer.putFloat(offset + OFF_SENSOR_SIZE_H, sensorSizeH);
        buffer.putFloat(offset + OFF_SENSOR_SIZE_V, sensorSizeV);
        buffer.putShort(offset + OFF_RESOLUTION_H, (short) resolutionH);
        buffer.putShort(offset + OFF_RESOLUTION_V, (short) resolutionV);
        buffer.put(offset + OFF_LENS_ID, (byte) lensId);
        buffer.putInt(offset + OFF_FLAGS, (int) flags);
        buffer.putShort(offset + OFF_CAM_DEFINITION_VERSION, (short) camDefinitionVersion);
        int limit_camDefinitionUri = Math.min(camDefinitionUri.length, 140);
        ByteBuffer dst_camDefinitionUri = buffer.duplicate();
        dst_camDefinitionUri.position(offset + OFF_CAM_DEFINITION_URI);
        dst_camDefinitionUri.put(camDefinitionUri, 0, limit_camDefinitionUri);
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) gimbalDeviceId);
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) cameraDeviceId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.vendorName, payload.modelName, payload.firmwareVersion, payload.focalLength, payload.sensorSizeH, payload.sensorSizeV, payload.resolutionH, payload.resolutionV, payload.lensId, payload.flags, payload.camDefinitionVersion, payload.camDefinitionUri, payload.gimbalDeviceId, payload.cameraDeviceId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, byte[] vendorName, byte[] modelName,
            long firmwareVersion, float focalLength, float sensorSizeH, float sensorSizeV,
            int resolutionH, int resolutionV, int lensId, long flags, int camDefinitionVersion,
            byte[] camDefinitionUri, int gimbalDeviceId, int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, vendorName, modelName, firmwareVersion, focalLength, sensorSizeH, sensorSizeV, resolutionH, resolutionV, lensId, flags, camDefinitionVersion, camDefinitionUri, gimbalDeviceId, cameraDeviceId);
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
            byte[] vendorName, byte[] modelName, long firmwareVersion, float focalLength,
            float sensorSizeH, float sensorSizeV, int resolutionH, int resolutionV, int lensId,
            long flags, int camDefinitionVersion, byte[] camDefinitionUri, int gimbalDeviceId,
            int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, vendorName, modelName, firmwareVersion, focalLength, sensorSizeH, sensorSizeV, resolutionH, resolutionV, lensId, flags, camDefinitionVersion, camDefinitionUri, gimbalDeviceId, cameraDeviceId);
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

        public long firmwareVersion;

        public float focalLength;

        public float sensorSizeH;

        public float sensorSizeV;

        public int resolutionH;

        public int resolutionV;

        public int lensId;

        public long flags;

        public int camDefinitionVersion;

        public byte[] camDefinitionUri;

        public int gimbalDeviceId;

        public int cameraDeviceId;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.vendorName = null;
            this.modelName = null;
            this.firmwareVersion = 0L;
            this.focalLength = 0f;
            this.sensorSizeH = 0f;
            this.sensorSizeV = 0f;
            this.resolutionH = 0;
            this.resolutionV = 0;
            this.lensId = 0;
            this.flags = 0L;
            this.camDefinitionVersion = 0;
            this.camDefinitionUri = null;
            this.gimbalDeviceId = 0;
            this.cameraDeviceId = 0;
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
