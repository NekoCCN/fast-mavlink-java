package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Integer;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: LOG_ENTRY (ID: 118)
 * Reply to LOG_REQUEST_LIST
 */
public final class LogEntryView extends MavlinkView {
    public static final int ID = 118;

    public static final int CRC = 56;

    public static final int LENGTH_V1 = 14;

    public static final int LENGTH_V2 = 14;

    private static final int OFF_ID = 8;

    private static final int OFF_NUM_LOGS = 10;

    private static final int OFF_LAST_LOG_NUM = 12;

    private static final int OFF_TIME_UTC = 0;

    private static final int OFF_SIZE = 4;

    /**
     * Log id
     */
    public int id() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ID, (short) value);
    }

    /**
     * Total number of logs
     */
    public int numLogs() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_NUM_LOGS));
    }

    public static void writeNumLogs(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_NUM_LOGS, (short) value);
    }

    /**
     * High log number
     */
    public int lastLogNum() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_LAST_LOG_NUM));
    }

    public static void writeLastLogNum(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_LAST_LOG_NUM, (short) value);
    }

    /**
     * UTC timestamp of log since 1970, or 0 if not available
     */
    public long timeUtc() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIME_UTC));
    }

    public static void writeTimeUtc(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIME_UTC, (int) value);
    }

    /**
     * Size of the log (may be approximate)
     */
    public long size() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_SIZE));
    }

    public static void writeSize(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_SIZE, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, int id, int numLogs, int lastLogNum,
            long timeUtc, long size) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putShort(offset + OFF_ID, (short) id);
        buffer.putShort(offset + OFF_NUM_LOGS, (short) numLogs);
        buffer.putShort(offset + OFF_LAST_LOG_NUM, (short) lastLogNum);
        buffer.putInt(offset + OFF_TIME_UTC, (int) timeUtc);
        buffer.putInt(offset + OFF_SIZE, (int) size);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.id, payload.numLogs, payload.lastLogNum, payload.timeUtc, payload.size);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int id, int numLogs, int lastLogNum, long timeUtc, long size) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, id, numLogs, lastLogNum, timeUtc, size);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int id, int numLogs,
            int lastLogNum, long timeUtc, long size) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, id, numLogs, lastLogNum, timeUtc, size);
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

        public int numLogs;

        public int lastLogNum;

        public long timeUtc;

        public long size;

        public Payload reset() {
            this.id = 0;
            this.numLogs = 0;
            this.lastLogNum = 0;
            this.timeUtc = 0L;
            this.size = 0L;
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
