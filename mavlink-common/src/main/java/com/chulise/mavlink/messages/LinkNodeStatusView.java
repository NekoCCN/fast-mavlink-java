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
 * MAVLink Message: LINK_NODE_STATUS (ID: 8)
 * Status generated in each node in the communication chain and injected into MAVLink stream.
 */
public final class LinkNodeStatusView extends MavlinkView {
    public static final int ID = 8;

    public static final int CRC = 117;

    public static final int LENGTH_V1 = 36;

    public static final int LENGTH_V2 = 36;

    private static final int OFF_TIMESTAMP = 0;

    private static final int OFF_TX_BUF = 34;

    private static final int OFF_RX_BUF = 35;

    private static final int OFF_TX_RATE = 8;

    private static final int OFF_RX_RATE = 12;

    private static final int OFF_RX_PARSE_ERR = 28;

    private static final int OFF_TX_OVERFLOWS = 30;

    private static final int OFF_RX_OVERFLOWS = 32;

    private static final int OFF_MESSAGES_SENT = 16;

    private static final int OFF_MESSAGES_RECEIVED = 20;

    private static final int OFF_MESSAGES_LOST = 24;

    /**
     * Timestamp (time since system boot).
     */
    public long timestamp() {
        return buffer.getLong(offset + OFF_TIMESTAMP);
    }

    public static void writeTimestamp(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIMESTAMP, value);
    }

    /**
     * Remaining free transmit buffer space
     */
    public int txBuf() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TX_BUF));
    }

    public static void writeTxBuf(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TX_BUF, (byte) value);
    }

    /**
     * Remaining free receive buffer space
     */
    public int rxBuf() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_RX_BUF));
    }

    public static void writeRxBuf(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_RX_BUF, (byte) value);
    }

    /**
     * Transmit rate
     */
    public long txRate() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TX_RATE));
    }

    public static void writeTxRate(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TX_RATE, (int) value);
    }

    /**
     * Receive rate
     */
    public long rxRate() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_RX_RATE));
    }

    public static void writeRxRate(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_RX_RATE, (int) value);
    }

    /**
     * Number of bytes that could not be parsed correctly.
     */
    public int rxParseErr() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_RX_PARSE_ERR));
    }

    public static void writeRxParseErr(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_RX_PARSE_ERR, (short) value);
    }

    /**
     * Transmit buffer overflows. This number wraps around as it reaches UINT16_MAX
     */
    public int txOverflows() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_TX_OVERFLOWS));
    }

    public static void writeTxOverflows(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_TX_OVERFLOWS, (short) value);
    }

    /**
     * Receive buffer overflows. This number wraps around as it reaches UINT16_MAX
     */
    public int rxOverflows() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_RX_OVERFLOWS));
    }

    public static void writeRxOverflows(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_RX_OVERFLOWS, (short) value);
    }

    /**
     * Messages sent
     */
    public long messagesSent() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_MESSAGES_SENT));
    }

    public static void writeMessagesSent(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_MESSAGES_SENT, (int) value);
    }

    /**
     * Messages received (estimated from counting seq)
     */
    public long messagesReceived() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_MESSAGES_RECEIVED));
    }

    public static void writeMessagesReceived(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_MESSAGES_RECEIVED, (int) value);
    }

    /**
     * Messages lost (estimated from counting seq)
     */
    public long messagesLost() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_MESSAGES_LOST));
    }

    public static void writeMessagesLost(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_MESSAGES_LOST, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timestamp, int txBuf, int rxBuf,
            long txRate, long rxRate, int rxParseErr, int txOverflows, int rxOverflows,
            long messagesSent, long messagesReceived, long messagesLost) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIMESTAMP, timestamp);
        buffer.put(offset + OFF_TX_BUF, (byte) txBuf);
        buffer.put(offset + OFF_RX_BUF, (byte) rxBuf);
        buffer.putInt(offset + OFF_TX_RATE, (int) txRate);
        buffer.putInt(offset + OFF_RX_RATE, (int) rxRate);
        buffer.putShort(offset + OFF_RX_PARSE_ERR, (short) rxParseErr);
        buffer.putShort(offset + OFF_TX_OVERFLOWS, (short) txOverflows);
        buffer.putShort(offset + OFF_RX_OVERFLOWS, (short) rxOverflows);
        buffer.putInt(offset + OFF_MESSAGES_SENT, (int) messagesSent);
        buffer.putInt(offset + OFF_MESSAGES_RECEIVED, (int) messagesReceived);
        buffer.putInt(offset + OFF_MESSAGES_LOST, (int) messagesLost);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timestamp, payload.txBuf, payload.rxBuf, payload.txRate, payload.rxRate, payload.rxParseErr, payload.txOverflows, payload.rxOverflows, payload.messagesSent, payload.messagesReceived, payload.messagesLost);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timestamp, int txBuf, int rxBuf, long txRate, long rxRate,
            int rxParseErr, int txOverflows, int rxOverflows, long messagesSent,
            long messagesReceived, long messagesLost) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timestamp, txBuf, rxBuf, txRate, rxRate, rxParseErr, txOverflows, rxOverflows, messagesSent, messagesReceived, messagesLost);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timestamp,
            int txBuf, int rxBuf, long txRate, long rxRate, int rxParseErr, int txOverflows,
            int rxOverflows, long messagesSent, long messagesReceived, long messagesLost) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timestamp, txBuf, rxBuf, txRate, rxRate, rxParseErr, txOverflows, rxOverflows, messagesSent, messagesReceived, messagesLost);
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
        public long timestamp;

        public int txBuf;

        public int rxBuf;

        public long txRate;

        public long rxRate;

        public int rxParseErr;

        public int txOverflows;

        public int rxOverflows;

        public long messagesSent;

        public long messagesReceived;

        public long messagesLost;

        public Payload reset() {
            this.timestamp = 0L;
            this.txBuf = 0;
            this.rxBuf = 0;
            this.txRate = 0L;
            this.rxRate = 0L;
            this.rxParseErr = 0;
            this.txOverflows = 0;
            this.rxOverflows = 0;
            this.messagesSent = 0L;
            this.messagesReceived = 0L;
            this.messagesLost = 0L;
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
