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
 * MAVLink Message: VIDEO_STREAM_INFORMATION (ID: 269)
 * Information about video stream. It may be requested using MAV_CMD_REQUEST_MESSAGE, where param2 indicates the video stream id: 0 for all streams, 1 for first, 2 for second, etc.
 */
public final class VideoStreamInformationView extends MavlinkView {
    public static final int ID = 269;

    public static final int CRC = 109;

    public static final int LENGTH_V1 = 213;

    public static final int LENGTH_V2 = 215;

    private static final int OFF_STREAM_ID = 18;

    private static final int OFF_COUNT = 19;

    private static final int OFF_TYPE = 20;

    private static final int OFF_FLAGS = 8;

    private static final int OFF_FRAMERATE = 0;

    private static final int OFF_RESOLUTION_H = 10;

    private static final int OFF_RESOLUTION_V = 12;

    private static final int OFF_BITRATE = 4;

    private static final int OFF_ROTATION = 14;

    private static final int OFF_HFOV = 16;

    private static final int OFF_NAME = 21;

    private static final int OFF_URI = 53;

    private static final int OFF_ENCODING = 213;

    private static final int OFF_CAMERA_DEVICE_ID = 214;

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
     * Number of streams available.
     */
    public int count() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_COUNT));
    }

    public static void writeCount(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_COUNT, (byte) value);
    }

    /**
     * Type of stream.
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * Bitmap of stream status flags.
     */
    public int flags() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_FLAGS));
    }

    public static void writeFlags(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_FLAGS, (short) value);
    }

    /**
     * Frame rate.
     */
    public float framerate() {
        return buffer.getFloat(offset + OFF_FRAMERATE);
    }

    public static void writeFramerate(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FRAMERATE, value);
    }

    /**
     * Horizontal resolution.
     */
    public int resolutionH() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_RESOLUTION_H));
    }

    public static void writeResolutionH(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_RESOLUTION_H, (short) value);
    }

    /**
     * Vertical resolution.
     */
    public int resolutionV() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_RESOLUTION_V));
    }

    public static void writeResolutionV(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_RESOLUTION_V, (short) value);
    }

    /**
     * Bit rate.
     */
    public long bitrate() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_BITRATE));
    }

    public static void writeBitrate(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_BITRATE, (int) value);
    }

    /**
     * Video image rotation clockwise.
     */
    public int rotation() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ROTATION));
    }

    public static void writeRotation(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ROTATION, (short) value);
    }

    /**
     * Horizontal Field of view.
     */
    public int hfov() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_HFOV));
    }

    public static void writeHfov(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_HFOV, (short) value);
    }

    /**
     * Stream name.
     */
    public int name(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NAME + (index * 1)));
    }

    public static void writeName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_NAME + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Video stream URI (TCP or RTSP URI ground station should connect to) or port number (UDP port ground station should listen to).
     */
    public int uri(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_URI + (index * 1)));
    }

    public static void writeUri(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 160);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_URI);
        dst.put(values, 0, limit);
    }

    public static void writeUri(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_URI + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Encoding of stream.
     */
    public int encoding() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ENCODING));
    }

    public static void writeEncoding(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ENCODING, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, int streamId, int count, int type,
            int flags, float framerate, int resolutionH, int resolutionV, long bitrate,
            int rotation, int hfov, byte[] name, byte[] uri, int encoding, int cameraDeviceId) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_STREAM_ID, (byte) streamId);
        buffer.put(offset + OFF_COUNT, (byte) count);
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.putShort(offset + OFF_FLAGS, (short) flags);
        buffer.putFloat(offset + OFF_FRAMERATE, framerate);
        buffer.putShort(offset + OFF_RESOLUTION_H, (short) resolutionH);
        buffer.putShort(offset + OFF_RESOLUTION_V, (short) resolutionV);
        buffer.putInt(offset + OFF_BITRATE, (int) bitrate);
        buffer.putShort(offset + OFF_ROTATION, (short) rotation);
        buffer.putShort(offset + OFF_HFOV, (short) hfov);
        int limit_name = Math.min(name.length, 32);
        ByteBuffer dst_name = buffer.duplicate();
        dst_name.position(offset + OFF_NAME);
        dst_name.put(name, 0, limit_name);
        int limit_uri = Math.min(uri.length, 160);
        ByteBuffer dst_uri = buffer.duplicate();
        dst_uri.position(offset + OFF_URI);
        dst_uri.put(uri, 0, limit_uri);
        buffer.put(offset + OFF_ENCODING, (byte) encoding);
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) cameraDeviceId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.streamId, payload.count, payload.type, payload.flags, payload.framerate, payload.resolutionH, payload.resolutionV, payload.bitrate, payload.rotation, payload.hfov, payload.name, payload.uri, payload.encoding, payload.cameraDeviceId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int streamId, int count, int type, int flags, float framerate,
            int resolutionH, int resolutionV, long bitrate, int rotation, int hfov, byte[] name,
            byte[] uri, int encoding, int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, streamId, count, type, flags, framerate, resolutionH, resolutionV, bitrate, rotation, hfov, name, uri, encoding, cameraDeviceId);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int streamId, int count,
            int type, int flags, float framerate, int resolutionH, int resolutionV, long bitrate,
            int rotation, int hfov, byte[] name, byte[] uri, int encoding, int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, streamId, count, type, flags, framerate, resolutionH, resolutionV, bitrate, rotation, hfov, name, uri, encoding, cameraDeviceId);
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
        public int streamId;

        public int count;

        public int type;

        public int flags;

        public float framerate;

        public int resolutionH;

        public int resolutionV;

        public long bitrate;

        public int rotation;

        public int hfov;

        public byte[] name;

        public byte[] uri;

        public int encoding;

        public int cameraDeviceId;

        public Payload reset() {
            this.streamId = 0;
            this.count = 0;
            this.type = 0;
            this.flags = 0;
            this.framerate = 0f;
            this.resolutionH = 0;
            this.resolutionV = 0;
            this.bitrate = 0L;
            this.rotation = 0;
            this.hfov = 0;
            this.name = null;
            this.uri = null;
            this.encoding = 0;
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
