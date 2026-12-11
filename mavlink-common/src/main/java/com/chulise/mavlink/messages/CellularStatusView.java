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
 * MAVLink Message: CELLULAR_STATUS (ID: 334)
 * Report current used cellular network status
 */
public final class CellularStatusView extends MavlinkView {
    public static final int ID = 334;

    public static final int CRC = 72;

    public static final int LENGTH_V1 = 10;

    public static final int LENGTH_V2 = 10;

    private static final int OFF_STATUS = 6;

    private static final int OFF_FAILURE_REASON = 7;

    private static final int OFF_TYPE = 8;

    private static final int OFF_QUALITY = 9;

    private static final int OFF_MCC = 0;

    private static final int OFF_MNC = 2;

    private static final int OFF_LAC = 4;

    /**
     * Cellular modem status
     */
    public int status() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_STATUS));
    }

    public static void writeStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_STATUS, (byte) value);
    }

    /**
     * Failure reason when status in in CELLULAR_STATUS_FLAG_FAILED
     */
    public int failureReason() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FAILURE_REASON));
    }

    public static void writeFailureReason(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FAILURE_REASON, (byte) value);
    }

    /**
     * Cellular network radio type: gsm, cdma, lte...
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * Signal quality in percent. If unknown, set to UINT8_MAX
     */
    public int quality() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_QUALITY));
    }

    public static void writeQuality(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_QUALITY, (byte) value);
    }

    /**
     * Mobile country code. If unknown, set to UINT16_MAX
     */
    public int mcc() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_MCC));
    }

    public static void writeMcc(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_MCC, (short) value);
    }

    /**
     * Mobile network code. If unknown, set to UINT16_MAX
     */
    public int mnc() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_MNC));
    }

    public static void writeMnc(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_MNC, (short) value);
    }

    /**
     * Location area code. If unknown, set to 0
     */
    public int lac() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_LAC));
    }

    public static void writeLac(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_LAC, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, int status, int failureReason, int type,
            int quality, int mcc, int mnc, int lac) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_STATUS, (byte) status);
        buffer.put(offset + OFF_FAILURE_REASON, (byte) failureReason);
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.put(offset + OFF_QUALITY, (byte) quality);
        buffer.putShort(offset + OFF_MCC, (short) mcc);
        buffer.putShort(offset + OFF_MNC, (short) mnc);
        buffer.putShort(offset + OFF_LAC, (short) lac);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.status, payload.failureReason, payload.type, payload.quality, payload.mcc, payload.mnc, payload.lac);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int status, int failureReason, int type, int quality, int mcc, int mnc,
            int lac) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, status, failureReason, type, quality, mcc, mnc, lac);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int status,
            int failureReason, int type, int quality, int mcc, int mnc, int lac) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, status, failureReason, type, quality, mcc, mnc, lac);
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
        public int status;

        public int failureReason;

        public int type;

        public int quality;

        public int mcc;

        public int mnc;

        public int lac;

        public Payload reset() {
            this.status = 0;
            this.failureReason = 0;
            this.type = 0;
            this.quality = 0;
            this.mcc = 0;
            this.mnc = 0;
            this.lac = 0;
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
