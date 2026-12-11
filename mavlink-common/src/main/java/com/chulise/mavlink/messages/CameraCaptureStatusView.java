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
 * MAVLink Message: CAMERA_CAPTURE_STATUS (ID: 262)
 * Information about the status of a capture. Can be requested with a MAV_CMD_REQUEST_MESSAGE command.
 */
public final class CameraCaptureStatusView extends MavlinkView {
    public static final int ID = 262;

    public static final int CRC = 12;

    public static final int LENGTH_V1 = 18;

    public static final int LENGTH_V2 = 23;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_IMAGE_STATUS = 16;

    private static final int OFF_VIDEO_STATUS = 17;

    private static final int OFF_IMAGE_INTERVAL = 4;

    private static final int OFF_RECORDING_TIME_MS = 8;

    private static final int OFF_AVAILABLE_CAPACITY = 12;

    private static final int OFF_IMAGE_COUNT = 18;

    private static final int OFF_CAMERA_DEVICE_ID = 22;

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
     * Current status of image capturing (0: idle, 1: capture in progress, 2: interval set but idle, 3: interval set and capture in progress)
     */
    public int imageStatus() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_IMAGE_STATUS));
    }

    public static void writeImageStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_IMAGE_STATUS, (byte) value);
    }

    /**
     * Current status of video capturing (0: idle, 1: capture in progress)
     */
    public int videoStatus() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_VIDEO_STATUS));
    }

    public static void writeVideoStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_VIDEO_STATUS, (byte) value);
    }

    /**
     * Image capture interval
     */
    public float imageInterval() {
        return buffer.getFloat(offset + OFF_IMAGE_INTERVAL);
    }

    public static void writeImageInterval(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_IMAGE_INTERVAL, value);
    }

    /**
     * Elapsed time since recording started (0: Not supported/available). A GCS should compute recording time and use non-zero values of this field to correct any discrepancy.
     */
    public long recordingTimeMs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_RECORDING_TIME_MS));
    }

    public static void writeRecordingTimeMs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_RECORDING_TIME_MS, (int) value);
    }

    /**
     * Available storage capacity.
     */
    public float availableCapacity() {
        return buffer.getFloat(offset + OFF_AVAILABLE_CAPACITY);
    }

    public static void writeAvailableCapacity(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AVAILABLE_CAPACITY, value);
    }

    /**
     * Total number of images captured ('forever', or until reset using MAV_CMD_STORAGE_FORMAT).
     */
    public int imageCount() {
        return buffer.getInt(offset + OFF_IMAGE_COUNT);
    }

    public static void writeImageCount(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_IMAGE_COUNT, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int imageStatus,
            int videoStatus, float imageInterval, long recordingTimeMs, float availableCapacity,
            int imageCount, int cameraDeviceId) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.put(offset + OFF_IMAGE_STATUS, (byte) imageStatus);
        buffer.put(offset + OFF_VIDEO_STATUS, (byte) videoStatus);
        buffer.putFloat(offset + OFF_IMAGE_INTERVAL, imageInterval);
        buffer.putInt(offset + OFF_RECORDING_TIME_MS, (int) recordingTimeMs);
        buffer.putFloat(offset + OFF_AVAILABLE_CAPACITY, availableCapacity);
        buffer.putInt(offset + OFF_IMAGE_COUNT, (int) imageCount);
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) cameraDeviceId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.imageStatus, payload.videoStatus, payload.imageInterval, payload.recordingTimeMs, payload.availableCapacity, payload.imageCount, payload.cameraDeviceId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int imageStatus, int videoStatus, float imageInterval,
            long recordingTimeMs, float availableCapacity, int imageCount, int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, imageStatus, videoStatus, imageInterval, recordingTimeMs, availableCapacity, imageCount, cameraDeviceId);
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
            int imageStatus, int videoStatus, float imageInterval, long recordingTimeMs,
            float availableCapacity, int imageCount, int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, imageStatus, videoStatus, imageInterval, recordingTimeMs, availableCapacity, imageCount, cameraDeviceId);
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

        public int imageStatus;

        public int videoStatus;

        public float imageInterval;

        public long recordingTimeMs;

        public float availableCapacity;

        public int imageCount;

        public int cameraDeviceId;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.imageStatus = 0;
            this.videoStatus = 0;
            this.imageInterval = 0f;
            this.recordingTimeMs = 0L;
            this.availableCapacity = 0f;
            this.imageCount = 0;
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
