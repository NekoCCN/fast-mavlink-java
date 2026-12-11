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
 * MAVLink Message: CAMERA_FOV_STATUS (ID: 271)
 * Information about the field of view of a camera. Can be requested with a MAV_CMD_REQUEST_MESSAGE command.
 */
public final class CameraFovStatusView extends MavlinkView {
    public static final int ID = 271;

    public static final int CRC = 22;

    public static final int LENGTH_V1 = 52;

    public static final int LENGTH_V2 = 53;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_LAT_CAMERA = 4;

    private static final int OFF_LON_CAMERA = 8;

    private static final int OFF_ALT_CAMERA = 12;

    private static final int OFF_LAT_IMAGE = 16;

    private static final int OFF_LON_IMAGE = 20;

    private static final int OFF_ALT_IMAGE = 24;

    private static final int OFF_Q = 28;

    private static final int OFF_HFOV = 44;

    private static final int OFF_VFOV = 48;

    private static final int OFF_CAMERA_DEVICE_ID = 52;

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
     * Latitude of camera (INT32_MAX if unknown).
     */
    public int latCamera() {
        return buffer.getInt(offset + OFF_LAT_CAMERA);
    }

    public static void writeLatCamera(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT_CAMERA, (int) value);
    }

    /**
     * Longitude of camera (INT32_MAX if unknown).
     */
    public int lonCamera() {
        return buffer.getInt(offset + OFF_LON_CAMERA);
    }

    public static void writeLonCamera(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON_CAMERA, (int) value);
    }

    /**
     * Altitude (MSL) of camera (INT32_MAX if unknown).
     */
    public int altCamera() {
        return buffer.getInt(offset + OFF_ALT_CAMERA);
    }

    public static void writeAltCamera(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALT_CAMERA, (int) value);
    }

    /**
     * Latitude of center of image (INT32_MAX if unknown, INT32_MIN if at infinity, not intersecting with horizon).
     */
    public int latImage() {
        return buffer.getInt(offset + OFF_LAT_IMAGE);
    }

    public static void writeLatImage(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT_IMAGE, (int) value);
    }

    /**
     * Longitude of center of image (INT32_MAX if unknown, INT32_MIN if at infinity, not intersecting with horizon).
     */
    public int lonImage() {
        return buffer.getInt(offset + OFF_LON_IMAGE);
    }

    public static void writeLonImage(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON_IMAGE, (int) value);
    }

    /**
     * Altitude (MSL) of center of image (INT32_MAX if unknown, INT32_MIN if at infinity, not intersecting with horizon).
     */
    public int altImage() {
        return buffer.getInt(offset + OFF_ALT_IMAGE);
    }

    public static void writeAltImage(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALT_IMAGE, (int) value);
    }

    /**
     * Quaternion of camera orientation (w, x, y, z order, zero-rotation is 1, 0, 0, 0)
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
     * Horizontal field of view (NaN if unknown).
     */
    public float hfov() {
        return buffer.getFloat(offset + OFF_HFOV);
    }

    public static void writeHfov(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_HFOV, value);
    }

    /**
     * Vertical field of view (NaN if unknown).
     */
    public float vfov() {
        return buffer.getFloat(offset + OFF_VFOV);
    }

    public static void writeVfov(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VFOV, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int latCamera,
            int lonCamera, int altCamera, int latImage, int lonImage, int altImage, float[] q,
            float hfov, float vfov, int cameraDeviceId) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putInt(offset + OFF_LAT_CAMERA, (int) latCamera);
        buffer.putInt(offset + OFF_LON_CAMERA, (int) lonCamera);
        buffer.putInt(offset + OFF_ALT_CAMERA, (int) altCamera);
        buffer.putInt(offset + OFF_LAT_IMAGE, (int) latImage);
        buffer.putInt(offset + OFF_LON_IMAGE, (int) lonImage);
        buffer.putInt(offset + OFF_ALT_IMAGE, (int) altImage);
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.putFloat(offset + OFF_HFOV, hfov);
        buffer.putFloat(offset + OFF_VFOV, vfov);
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) cameraDeviceId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.latCamera, payload.lonCamera, payload.altCamera, payload.latImage, payload.lonImage, payload.altImage, payload.q, payload.hfov, payload.vfov, payload.cameraDeviceId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int latCamera, int lonCamera, int altCamera,
            int latImage, int lonImage, int altImage, float[] q, float hfov, float vfov,
            int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, latCamera, lonCamera, altCamera, latImage, lonImage, altImage, q, hfov, vfov, cameraDeviceId);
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
            int latCamera, int lonCamera, int altCamera, int latImage, int lonImage, int altImage,
            float[] q, float hfov, float vfov, int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, latCamera, lonCamera, altCamera, latImage, lonImage, altImage, q, hfov, vfov, cameraDeviceId);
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

        public int latCamera;

        public int lonCamera;

        public int altCamera;

        public int latImage;

        public int lonImage;

        public int altImage;

        public float[] q;

        public float hfov;

        public float vfov;

        public int cameraDeviceId;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.latCamera = 0;
            this.lonCamera = 0;
            this.altCamera = 0;
            this.latImage = 0;
            this.lonImage = 0;
            this.altImage = 0;
            this.q = null;
            this.hfov = 0f;
            this.vfov = 0f;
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
