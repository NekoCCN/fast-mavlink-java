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
 * MAVLink Message: CAMERA_THERMAL_RANGE (ID: 277)
 * Camera absolute thermal range. This can be streamed when the associated VIDEO_STREAM_STATUS `flag` field bit VIDEO_STREAM_STATUS_FLAGS_THERMAL_RANGE_ENABLED is set, but a GCS may choose to only request it for the current active stream. Use MAV_CMD_SET_MESSAGE_INTERVAL to define message interval (param3 indicates the stream id of the current camera, or 0 for all streams, param4 indicates the target camera_device_id for autopilot-attached cameras or 0 for MAVLink cameras).
 */
public final class CameraThermalRangeView extends MavlinkView {
    public static final int ID = 277;

    public static final int CRC = 62;

    public static final int LENGTH_V1 = 30;

    public static final int LENGTH_V2 = 30;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_STREAM_ID = 28;

    private static final int OFF_CAMERA_DEVICE_ID = 29;

    private static final int OFF_MAX = 4;

    private static final int OFF_MAX_POINT_X = 8;

    private static final int OFF_MAX_POINT_Y = 12;

    private static final int OFF_MIN = 16;

    private static final int OFF_MIN_POINT_X = 20;

    private static final int OFF_MIN_POINT_Y = 24;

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
     * Video Stream ID (1 for first, 2 for second, etc.)
     */
    public int streamId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_STREAM_ID));
    }

    public static void writeStreamId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_STREAM_ID, (byte) value);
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

    /**
     * Temperature max.
     */
    public float max() {
        return buffer.getFloat(offset + OFF_MAX);
    }

    public static void writeMax(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MAX, value);
    }

    /**
     * Temperature max point x value (normalized 0..1, 0 is left, 1 is right), NAN if unknown.
     */
    public float maxPointX() {
        return buffer.getFloat(offset + OFF_MAX_POINT_X);
    }

    public static void writeMaxPointX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MAX_POINT_X, value);
    }

    /**
     * Temperature max point y value (normalized 0..1, 0 is top, 1 is bottom), NAN if unknown.
     */
    public float maxPointY() {
        return buffer.getFloat(offset + OFF_MAX_POINT_Y);
    }

    public static void writeMaxPointY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MAX_POINT_Y, value);
    }

    /**
     * Temperature min.
     */
    public float min() {
        return buffer.getFloat(offset + OFF_MIN);
    }

    public static void writeMin(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MIN, value);
    }

    /**
     * Temperature min point x value (normalized 0..1, 0 is left, 1 is right), NAN if unknown.
     */
    public float minPointX() {
        return buffer.getFloat(offset + OFF_MIN_POINT_X);
    }

    public static void writeMinPointX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MIN_POINT_X, value);
    }

    /**
     * Temperature min point y value (normalized 0..1, 0 is top, 1 is bottom), NAN if unknown.
     */
    public float minPointY() {
        return buffer.getFloat(offset + OFF_MIN_POINT_Y);
    }

    public static void writeMinPointY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MIN_POINT_Y, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int streamId,
            int cameraDeviceId, float max, float maxPointX, float maxPointY, float min,
            float minPointX, float minPointY) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.put(offset + OFF_STREAM_ID, (byte) streamId);
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) cameraDeviceId);
        buffer.putFloat(offset + OFF_MAX, max);
        buffer.putFloat(offset + OFF_MAX_POINT_X, maxPointX);
        buffer.putFloat(offset + OFF_MAX_POINT_Y, maxPointY);
        buffer.putFloat(offset + OFF_MIN, min);
        buffer.putFloat(offset + OFF_MIN_POINT_X, minPointX);
        buffer.putFloat(offset + OFF_MIN_POINT_Y, minPointY);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.streamId, payload.cameraDeviceId, payload.max, payload.maxPointX, payload.maxPointY, payload.min, payload.minPointX, payload.minPointY);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int streamId, int cameraDeviceId, float max,
            float maxPointX, float maxPointY, float min, float minPointX, float minPointY) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, streamId, cameraDeviceId, max, maxPointX, maxPointY, min, minPointX, minPointY);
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
            int streamId, int cameraDeviceId, float max, float maxPointX, float maxPointY,
            float min, float minPointX, float minPointY) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, streamId, cameraDeviceId, max, maxPointX, maxPointY, min, minPointX, minPointY);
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

        public int streamId;

        public int cameraDeviceId;

        public float max;

        public float maxPointX;

        public float maxPointY;

        public float min;

        public float minPointX;

        public float minPointY;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.streamId = 0;
            this.cameraDeviceId = 0;
            this.max = 0f;
            this.maxPointX = 0f;
            this.maxPointY = 0f;
            this.min = 0f;
            this.minPointX = 0f;
            this.minPointY = 0f;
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
