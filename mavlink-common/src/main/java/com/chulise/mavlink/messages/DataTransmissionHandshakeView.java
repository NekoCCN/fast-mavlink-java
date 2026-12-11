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
 * MAVLink Message: DATA_TRANSMISSION_HANDSHAKE (ID: 130)
 * Handshake message to initiate, control and stop image streaming when using the Image Transmission Protocol: https://mavlink.io/en/services/image_transmission.html.
 */
public final class DataTransmissionHandshakeView extends MavlinkView {
    public static final int ID = 130;

    public static final int CRC = 29;

    public static final int LENGTH_V1 = 13;

    public static final int LENGTH_V2 = 13;

    private static final int OFF_TYPE = 10;

    private static final int OFF_SIZE = 0;

    private static final int OFF_WIDTH = 4;

    private static final int OFF_HEIGHT = 6;

    private static final int OFF_PACKETS = 8;

    private static final int OFF_PAYLOAD = 11;

    private static final int OFF_JPG_QUALITY = 12;

    /**
     * Type of requested/acknowledged data.
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * total data size (set on ACK only).
     */
    public long size() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_SIZE));
    }

    public static void writeSize(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_SIZE, (int) value);
    }

    /**
     * Width of a matrix or image.
     */
    public int width() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_WIDTH));
    }

    public static void writeWidth(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_WIDTH, (short) value);
    }

    /**
     * Height of a matrix or image.
     */
    public int height() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_HEIGHT));
    }

    public static void writeHeight(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_HEIGHT, (short) value);
    }

    /**
     * Number of packets being sent (set on ACK only).
     */
    public int packets() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_PACKETS));
    }

    public static void writePackets(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_PACKETS, (short) value);
    }

    /**
     * Payload size per packet (normally 253 byte, see DATA field size in message ENCAPSULATED_DATA) (set on ACK only).
     */
    public int payload() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PAYLOAD));
    }

    public static void writePayload(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PAYLOAD, (byte) value);
    }

    /**
     * JPEG quality. Values: [1-100].
     */
    public int jpgQuality() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_JPG_QUALITY));
    }

    public static void writeJpgQuality(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_JPG_QUALITY, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, int type, long size, int width,
            int height, int packets, int payload, int jpgQuality) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.putInt(offset + OFF_SIZE, (int) size);
        buffer.putShort(offset + OFF_WIDTH, (short) width);
        buffer.putShort(offset + OFF_HEIGHT, (short) height);
        buffer.putShort(offset + OFF_PACKETS, (short) packets);
        buffer.put(offset + OFF_PAYLOAD, (byte) payload);
        buffer.put(offset + OFF_JPG_QUALITY, (byte) jpgQuality);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.type, payload.size, payload.width, payload.height, payload.packets, payload.payload, payload.jpgQuality);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int type, long size, int width, int height, int packets, int payload,
            int jpgQuality) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, type, size, width, height, packets, payload, jpgQuality);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int type, long size,
            int width, int height, int packets, int payload, int jpgQuality) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, type, size, width, height, packets, payload, jpgQuality);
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
        public int type;

        public long size;

        public int width;

        public int height;

        public int packets;

        public int payload;

        public int jpgQuality;

        public Payload reset() {
            this.type = 0;
            this.size = 0L;
            this.width = 0;
            this.height = 0;
            this.packets = 0;
            this.payload = 0;
            this.jpgQuality = 0;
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
