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
 * MAVLink Message: CAMERA_IMAGE_CAPTURED (ID: 263)
 * Information about a captured image. This is emitted every time a message is captured.
 *         MAV_CMD_REQUEST_MESSAGE can be used to (re)request this message for a specific sequence number or range of sequence numbers:
 *         MAV_CMD_REQUEST_MESSAGE.param2 indicates the sequence number the first image to send, or set to -1 to send the message for all sequence numbers.
 *         MAV_CMD_REQUEST_MESSAGE.param3 is used to specify a range of messages to send:
 *         set to 0 (default) to send just the the message for the sequence number in param 2,
 *         set to -1 to send the message for the sequence number in param 2 and all the following sequence numbers,
 *         set to the sequence number of the final message in the range.
 */
public final class CameraImageCapturedView extends MavlinkView {
    public static final int ID = 263;

    public static final int CRC = 133;

    public static final int LENGTH_V1 = 255;

    public static final int LENGTH_V2 = 255;

    private static final int OFF_TIME_BOOT_MS = 8;

    private static final int OFF_TIME_UTC = 0;

    private static final int OFF_CAMERA_ID = 48;

    private static final int OFF_LAT = 12;

    private static final int OFF_LON = 16;

    private static final int OFF_ALT = 20;

    private static final int OFF_RELATIVE_ALT = 24;

    private static final int OFF_Q = 28;

    private static final int OFF_IMAGE_INDEX = 44;

    private static final int OFF_CAPTURE_RESULT = 49;

    private static final int OFF_FILE_URL = 50;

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
     * Timestamp (time since UNIX epoch) in UTC. 0 for unknown.
     */
    public long timeUtc() {
        return buffer.getLong(offset + OFF_TIME_UTC);
    }

    public static void writeTimeUtc(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_UTC, value);
    }

    /**
     * Camera id of a non-MAVLink camera attached to an autopilot (1-6).  0 if the component is a MAVLink camera (with its own component id). Field name is usually camera_device_id.
     */
    public int cameraId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CAMERA_ID));
    }

    public static void writeCameraId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CAMERA_ID, (byte) value);
    }

    /**
     * Latitude where image was taken
     */
    public int lat() {
        return buffer.getInt(offset + OFF_LAT);
    }

    public static void writeLat(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT, (int) value);
    }

    /**
     * Longitude where capture was taken
     */
    public int lon() {
        return buffer.getInt(offset + OFF_LON);
    }

    public static void writeLon(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON, (int) value);
    }

    /**
     * Altitude (MSL) where image was taken
     */
    public int alt() {
        return buffer.getInt(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALT, (int) value);
    }

    /**
     * Altitude above ground
     */
    public int relativeAlt() {
        return buffer.getInt(offset + OFF_RELATIVE_ALT);
    }

    public static void writeRelativeAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_RELATIVE_ALT, (int) value);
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
     * Zero based index of this image (i.e. a new image will have index CAMERA_CAPTURE_STATUS.image count -1)
     */
    public int imageIndex() {
        return buffer.getInt(offset + OFF_IMAGE_INDEX);
    }

    public static void writeImageIndex(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_IMAGE_INDEX, (int) value);
    }

    /**
     * Image was captured successfully (MAV_BOOL_TRUE). Values not equal to 0 or 1 are invalid.
     */
    public int captureResult() {
        return buffer.get(offset + OFF_CAPTURE_RESULT);
    }

    public static void writeCaptureResult(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_CAPTURE_RESULT, (byte) value);
    }

    /**
     * URL of image taken. Either local storage or http://foo.jpg if camera provides an HTTP interface.
     */
    public int fileUrl(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FILE_URL + (index * 1)));
    }

    public static void writeFileUrl(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 205);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_FILE_URL);
        dst.put(values, 0, limit);
    }

    public static void writeFileUrl(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_FILE_URL + (index * 1);
        buffer.put(addr, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, long timeUtc,
            int cameraId, int lat, int lon, int alt, int relativeAlt, float[] q, int imageIndex,
            byte captureResult, byte[] fileUrl) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putLong(offset + OFF_TIME_UTC, timeUtc);
        buffer.put(offset + OFF_CAMERA_ID, (byte) cameraId);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putInt(offset + OFF_ALT, (int) alt);
        buffer.putInt(offset + OFF_RELATIVE_ALT, (int) relativeAlt);
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.putInt(offset + OFF_IMAGE_INDEX, (int) imageIndex);
        buffer.put(offset + OFF_CAPTURE_RESULT, (byte) captureResult);
        int limit_fileUrl = Math.min(fileUrl.length, 205);
        ByteBuffer dst_fileUrl = buffer.duplicate();
        dst_fileUrl.position(offset + OFF_FILE_URL);
        dst_fileUrl.put(fileUrl, 0, limit_fileUrl);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.timeUtc, payload.cameraId, payload.lat, payload.lon, payload.alt, payload.relativeAlt, payload.q, payload.imageIndex, payload.captureResult, payload.fileUrl);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, long timeUtc, int cameraId, int lat, int lon, int alt,
            int relativeAlt, float[] q, int imageIndex, byte captureResult, byte[] fileUrl) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, timeUtc, cameraId, lat, lon, alt, relativeAlt, q, imageIndex, captureResult, fileUrl);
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
            long timeUtc, int cameraId, int lat, int lon, int alt, int relativeAlt, float[] q,
            int imageIndex, byte captureResult, byte[] fileUrl) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, timeUtc, cameraId, lat, lon, alt, relativeAlt, q, imageIndex, captureResult, fileUrl);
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

        public long timeUtc;

        public int cameraId;

        public int lat;

        public int lon;

        public int alt;

        public int relativeAlt;

        public float[] q;

        public int imageIndex;

        public byte captureResult;

        public byte[] fileUrl;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.timeUtc = 0L;
            this.cameraId = 0;
            this.lat = 0;
            this.lon = 0;
            this.alt = 0;
            this.relativeAlt = 0;
            this.q = null;
            this.imageIndex = 0;
            this.captureResult = (byte) 0;
            this.fileUrl = null;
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
