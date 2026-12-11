package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: CAMERA_TRACKING_IMAGE_STATUS (ID: 275)
 * Camera tracking status, sent while in active tracking. Use MAV_CMD_SET_MESSAGE_INTERVAL to define message interval.
 */
public final class CameraTrackingImageStatusView extends MavlinkView {
    public static final int ID = 275;

    public static final int CRC = 126;

    public static final int LENGTH_V1 = 31;

    public static final int LENGTH_V2 = 32;

    private static final int OFF_TRACKING_STATUS = 28;

    private static final int OFF_TRACKING_MODE = 29;

    private static final int OFF_TARGET_DATA = 30;

    private static final int OFF_POINT_X = 0;

    private static final int OFF_POINT_Y = 4;

    private static final int OFF_RADIUS = 8;

    private static final int OFF_REC_TOP_X = 12;

    private static final int OFF_REC_TOP_Y = 16;

    private static final int OFF_REC_BOTTOM_X = 20;

    private static final int OFF_REC_BOTTOM_Y = 24;

    private static final int OFF_CAMERA_DEVICE_ID = 31;

    /**
     * Current tracking status
     */
    public int trackingStatus() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TRACKING_STATUS));
    }

    public static void writeTrackingStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TRACKING_STATUS, (byte) value);
    }

    /**
     * Current tracking mode
     */
    public int trackingMode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TRACKING_MODE));
    }

    public static void writeTrackingMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TRACKING_MODE, (byte) value);
    }

    /**
     * Defines location of target data
     */
    public int targetData() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_DATA));
    }

    public static void writeTargetData(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_DATA, (byte) value);
    }

    /**
     * Current tracked point x value if CAMERA_TRACKING_MODE_POINT (normalized 0..1, 0 is left, 1 is right), NAN if unknown
     */
    public float pointX() {
        return buffer.getFloat(offset + OFF_POINT_X);
    }

    public static void writePointX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_POINT_X, value);
    }

    /**
     * Current tracked point y value if CAMERA_TRACKING_MODE_POINT (normalized 0..1, 0 is top, 1 is bottom), NAN if unknown
     */
    public float pointY() {
        return buffer.getFloat(offset + OFF_POINT_Y);
    }

    public static void writePointY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_POINT_Y, value);
    }

    /**
     * Current tracked radius if CAMERA_TRACKING_MODE_POINT (normalized 0..1, 0 is image left, 1 is image right), NAN if unknown
     */
    public float radius() {
        return buffer.getFloat(offset + OFF_RADIUS);
    }

    public static void writeRadius(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_RADIUS, value);
    }

    /**
     * Current tracked rectangle top x value if CAMERA_TRACKING_MODE_RECTANGLE (normalized 0..1, 0 is left, 1 is right), NAN if unknown
     */
    public float recTopX() {
        return buffer.getFloat(offset + OFF_REC_TOP_X);
    }

    public static void writeRecTopX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_REC_TOP_X, value);
    }

    /**
     * Current tracked rectangle top y value if CAMERA_TRACKING_MODE_RECTANGLE (normalized 0..1, 0 is top, 1 is bottom), NAN if unknown
     */
    public float recTopY() {
        return buffer.getFloat(offset + OFF_REC_TOP_Y);
    }

    public static void writeRecTopY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_REC_TOP_Y, value);
    }

    /**
     * Current tracked rectangle bottom x value if CAMERA_TRACKING_MODE_RECTANGLE (normalized 0..1, 0 is left, 1 is right), NAN if unknown
     */
    public float recBottomX() {
        return buffer.getFloat(offset + OFF_REC_BOTTOM_X);
    }

    public static void writeRecBottomX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_REC_BOTTOM_X, value);
    }

    /**
     * Current tracked rectangle bottom y value if CAMERA_TRACKING_MODE_RECTANGLE (normalized 0..1, 0 is top, 1 is bottom), NAN if unknown
     */
    public float recBottomY() {
        return buffer.getFloat(offset + OFF_REC_BOTTOM_Y);
    }

    public static void writeRecBottomY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_REC_BOTTOM_Y, value);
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
    public static int pack(ByteBuffer buffer, int offset, int trackingStatus, int trackingMode,
            int targetData, float pointX, float pointY, float radius, float recTopX, float recTopY,
            float recBottomX, float recBottomY, int cameraDeviceId) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TRACKING_STATUS, (byte) trackingStatus);
        buffer.put(offset + OFF_TRACKING_MODE, (byte) trackingMode);
        buffer.put(offset + OFF_TARGET_DATA, (byte) targetData);
        buffer.putFloat(offset + OFF_POINT_X, pointX);
        buffer.putFloat(offset + OFF_POINT_Y, pointY);
        buffer.putFloat(offset + OFF_RADIUS, radius);
        buffer.putFloat(offset + OFF_REC_TOP_X, recTopX);
        buffer.putFloat(offset + OFF_REC_TOP_Y, recTopY);
        buffer.putFloat(offset + OFF_REC_BOTTOM_X, recBottomX);
        buffer.putFloat(offset + OFF_REC_BOTTOM_Y, recBottomY);
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) cameraDeviceId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.trackingStatus, payload.trackingMode, payload.targetData, payload.pointX, payload.pointY, payload.radius, payload.recTopX, payload.recTopY, payload.recBottomX, payload.recBottomY, payload.cameraDeviceId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int trackingStatus, int trackingMode, int targetData, float pointX,
            float pointY, float radius, float recTopX, float recTopY, float recBottomX,
            float recBottomY, int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, trackingStatus, trackingMode, targetData, pointX, pointY, radius, recTopX, recTopY, recBottomX, recBottomY, cameraDeviceId);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int trackingStatus,
            int trackingMode, int targetData, float pointX, float pointY, float radius,
            float recTopX, float recTopY, float recBottomX, float recBottomY, int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, trackingStatus, trackingMode, targetData, pointX, pointY, radius, recTopX, recTopY, recBottomX, recBottomY, cameraDeviceId);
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
        public int trackingStatus;

        public int trackingMode;

        public int targetData;

        public float pointX;

        public float pointY;

        public float radius;

        public float recTopX;

        public float recTopY;

        public float recBottomX;

        public float recBottomY;

        public int cameraDeviceId;

        public Payload reset() {
            this.trackingStatus = 0;
            this.trackingMode = 0;
            this.targetData = 0;
            this.pointX = 0f;
            this.pointY = 0f;
            this.radius = 0f;
            this.recTopX = 0f;
            this.recTopY = 0f;
            this.recBottomX = 0f;
            this.recBottomY = 0f;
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
