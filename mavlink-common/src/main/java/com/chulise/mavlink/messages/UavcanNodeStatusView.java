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
 * MAVLink Message: UAVCAN_NODE_STATUS (ID: 310)
 * General status information of an UAVCAN node. Please refer to the definition of the UAVCAN message "uavcan.protocol.NodeStatus" for the background information. The UAVCAN specification is available at http://uavcan.org.
 */
public final class UavcanNodeStatusView extends MavlinkView {
    public static final int ID = 310;

    public static final int CRC = 28;

    public static final int LENGTH_V1 = 17;

    public static final int LENGTH_V2 = 17;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_UPTIME_SEC = 8;

    private static final int OFF_HEALTH = 14;

    private static final int OFF_MODE = 15;

    private static final int OFF_SUB_MODE = 16;

    private static final int OFF_VENDOR_SPECIFIC_STATUS_CODE = 12;

    /**
     * Timestamp (UNIX Epoch time or time since system boot). The receiving end can infer timestamp format (since 1.1.1970 or since system boot) by checking for the magnitude of the number.
     */
    public long timeUsec() {
        return buffer.getLong(offset + OFF_TIME_USEC);
    }

    public static void writeTimeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_USEC, value);
    }

    /**
     * Time since the start-up of the node.
     */
    public long uptimeSec() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_UPTIME_SEC));
    }

    public static void writeUptimeSec(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_UPTIME_SEC, (int) value);
    }

    /**
     * Generalized node health status.
     */
    public int health() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_HEALTH));
    }

    public static void writeHealth(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_HEALTH, (byte) value);
    }

    /**
     * Generalized operating mode.
     */
    public int mode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MODE));
    }

    public static void writeMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MODE, (byte) value);
    }

    /**
     * Not used currently.
     */
    public int subMode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SUB_MODE));
    }

    public static void writeSubMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SUB_MODE, (byte) value);
    }

    /**
     * Vendor-specific status information.
     */
    public int vendorSpecificStatusCode() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_VENDOR_SPECIFIC_STATUS_CODE));
    }

    public static void writeVendorSpecificStatusCode(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_VENDOR_SPECIFIC_STATUS_CODE, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, long uptimeSec, int health,
            int mode, int subMode, int vendorSpecificStatusCode) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putInt(offset + OFF_UPTIME_SEC, (int) uptimeSec);
        buffer.put(offset + OFF_HEALTH, (byte) health);
        buffer.put(offset + OFF_MODE, (byte) mode);
        buffer.put(offset + OFF_SUB_MODE, (byte) subMode);
        buffer.putShort(offset + OFF_VENDOR_SPECIFIC_STATUS_CODE, (short) vendorSpecificStatusCode);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.uptimeSec, payload.health, payload.mode, payload.subMode, payload.vendorSpecificStatusCode);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, long uptimeSec, int health, int mode, int subMode,
            int vendorSpecificStatusCode) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, uptimeSec, health, mode, subMode, vendorSpecificStatusCode);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeUsec,
            long uptimeSec, int health, int mode, int subMode, int vendorSpecificStatusCode) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, uptimeSec, health, mode, subMode, vendorSpecificStatusCode);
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
        public long timeUsec;

        public long uptimeSec;

        public int health;

        public int mode;

        public int subMode;

        public int vendorSpecificStatusCode;

        public Payload reset() {
            this.timeUsec = 0L;
            this.uptimeSec = 0L;
            this.health = 0;
            this.mode = 0;
            this.subMode = 0;
            this.vendorSpecificStatusCode = 0;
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
