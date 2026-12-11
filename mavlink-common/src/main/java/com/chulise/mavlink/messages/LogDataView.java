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
 * MAVLink Message: LOG_DATA (ID: 120)
 * Reply to LOG_REQUEST_DATA
 */
public final class LogDataView extends MavlinkView {
    public static final int ID = 120;

    public static final int CRC = 134;

    public static final int LENGTH_V1 = 97;

    public static final int LENGTH_V2 = 97;

    private static final int OFF_ID = 4;

    private static final int OFF_OFS = 0;

    private static final int OFF_COUNT = 6;

    private static final int OFF_DATA = 7;

    /**
     * Log id (from LOG_ENTRY reply)
     */
    public int id() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ID, (short) value);
    }

    /**
     * Offset into the log
     */
    public long ofs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_OFS));
    }

    public static void writeOfs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_OFS, (int) value);
    }

    /**
     * Number of bytes (zero for end of log)
     */
    public int count() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_COUNT));
    }

    public static void writeCount(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_COUNT, (byte) value);
    }

    /**
     * log data
     */
    public int data(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DATA + (index * 1)));
    }

    public static void writeData(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 90);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_DATA);
        dst.put(values, 0, limit);
    }

    public static void writeData(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_DATA + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, int id, long ofs, int count,
            byte[] data) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putShort(offset + OFF_ID, (short) id);
        buffer.putInt(offset + OFF_OFS, (int) ofs);
        buffer.put(offset + OFF_COUNT, (byte) count);
        int limit_data = Math.min(data.length, 90);
        ByteBuffer dst_data = buffer.duplicate();
        dst_data.position(offset + OFF_DATA);
        dst_data.put(data, 0, limit_data);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.id, payload.ofs, payload.count, payload.data);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int id, long ofs, int count, byte[] data) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, id, ofs, count, data);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int id, long ofs,
            int count, byte[] data) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, id, ofs, count, data);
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
        public int id;

        public long ofs;

        public int count;

        public byte[] data;

        public Payload reset() {
            this.id = 0;
            this.ofs = 0L;
            this.count = 0;
            this.data = null;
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
