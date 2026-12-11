package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: STATUSTEXT (ID: 253)
 * Status text message. These messages are printed in yellow in the COMM console of QGroundControl. WARNING: They consume quite some bandwidth, so use only for important status and error messages. If implemented wisely, these messages are buffered on the MCU and sent only at a limited rate (e.g. 10 Hz).
 */
public final class StatustextView extends MavlinkView {
    public static final int ID = 253;

    public static final int CRC = 83;

    public static final int LENGTH_V1 = 51;

    public static final int LENGTH_V2 = 54;

    private static final int OFF_SEVERITY = 0;

    private static final int OFF_TEXT = 1;

    private static final int OFF_ID = 51;

    private static final int OFF_CHUNK_SEQ = 53;

    /**
     * Severity of status. Relies on the definitions within RFC-5424.
     */
    public int severity() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SEVERITY));
    }

    public static void writeSeverity(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SEVERITY, (byte) value);
    }

    /**
     * Status text message, without null termination character. UTF-8 encoded.
     */
    public int text(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TEXT + (index * 1)));
    }

    public static void writeText(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 50);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_TEXT);
        dst.put(values, 0, limit);
    }

    public static void writeText(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_TEXT + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Unique (opaque) identifier for this statustext message.  May be used to reassemble a logical long-statustext message from a sequence of chunks.  A value of zero indicates this is the only chunk in the sequence and the message can be emitted immediately.
     */
    public int id() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ID, (short) value);
    }

    /**
     * This chunk's sequence number; indexing is from zero.  Any null character in the text field is taken to mean this was the last chunk.
     */
    public int chunkSeq() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CHUNK_SEQ));
    }

    public static void writeChunkSeq(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CHUNK_SEQ, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, int severity, byte[] text, int id,
            int chunkSeq) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_SEVERITY, (byte) severity);
        int limit_text = Math.min(text.length, 50);
        ByteBuffer dst_text = buffer.duplicate();
        dst_text.position(offset + OFF_TEXT);
        dst_text.put(text, 0, limit_text);
        buffer.putShort(offset + OFF_ID, (short) id);
        buffer.put(offset + OFF_CHUNK_SEQ, (byte) chunkSeq);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.severity, payload.text, payload.id, payload.chunkSeq);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int severity, byte[] text, int id, int chunkSeq) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, severity, text, id, chunkSeq);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int severity,
            byte[] text, int id, int chunkSeq) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, severity, text, id, chunkSeq);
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
        public int severity;

        public byte[] text;

        public int id;

        public int chunkSeq;

        public Payload reset() {
            this.severity = 0;
            this.text = null;
            this.id = 0;
            this.chunkSeq = 0;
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
