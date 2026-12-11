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
 * MAVLink Message: UAVCAN_NODE_INFO (ID: 311)
 * General information describing a particular UAVCAN node. Please refer to the definition of the UAVCAN service "uavcan.protocol.GetNodeInfo" for the background information. This message should be emitted by the system whenever a new node appears online, or an existing node reboots. Additionally, it can be emitted upon request from the other end of the MAVLink channel (see MAV_CMD_UAVCAN_GET_NODE_INFO). It is also not prohibited to emit this message unconditionally at a low frequency. The UAVCAN specification is available at http://uavcan.org.
 */
public final class UavcanNodeInfoView extends MavlinkView {
    public static final int ID = 311;

    public static final int CRC = 95;

    public static final int LENGTH_V1 = 116;

    public static final int LENGTH_V2 = 116;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_UPTIME_SEC = 8;

    private static final int OFF_NAME = 16;

    private static final int OFF_HW_VERSION_MAJOR = 96;

    private static final int OFF_HW_VERSION_MINOR = 97;

    private static final int OFF_HW_UNIQUE_ID = 98;

    private static final int OFF_SW_VERSION_MAJOR = 114;

    private static final int OFF_SW_VERSION_MINOR = 115;

    private static final int OFF_SW_VCS_COMMIT = 12;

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
     * Node name string. For example, "sapog.px4.io".
     */
    public int name(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NAME + (index * 1)));
    }

    public static void writeName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 80);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_NAME + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Hardware major version number.
     */
    public int hwVersionMajor() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_HW_VERSION_MAJOR));
    }

    public static void writeHwVersionMajor(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_HW_VERSION_MAJOR, (byte) value);
    }

    /**
     * Hardware minor version number.
     */
    public int hwVersionMinor() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_HW_VERSION_MINOR));
    }

    public static void writeHwVersionMinor(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_HW_VERSION_MINOR, (byte) value);
    }

    /**
     * Hardware unique 128-bit ID.
     */
    public int hwUniqueId(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_HW_UNIQUE_ID + (index * 1)));
    }

    public static void writeHwUniqueId(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 16);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_HW_UNIQUE_ID);
        dst.put(values, 0, limit);
    }

    public static void writeHwUniqueId(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_HW_UNIQUE_ID + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Software major version number.
     */
    public int swVersionMajor() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SW_VERSION_MAJOR));
    }

    public static void writeSwVersionMajor(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SW_VERSION_MAJOR, (byte) value);
    }

    /**
     * Software minor version number.
     */
    public int swVersionMinor() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SW_VERSION_MINOR));
    }

    public static void writeSwVersionMinor(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SW_VERSION_MINOR, (byte) value);
    }

    /**
     * Version control system (VCS) revision identifier (e.g. git short commit hash). 0 if unknown.
     */
    public long swVcsCommit() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_SW_VCS_COMMIT));
    }

    public static void writeSwVcsCommit(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_SW_VCS_COMMIT, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, long uptimeSec,
            byte[] name, int hwVersionMajor, int hwVersionMinor, byte[] hwUniqueId,
            int swVersionMajor, int swVersionMinor, long swVcsCommit) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putInt(offset + OFF_UPTIME_SEC, (int) uptimeSec);
        int limit_name = Math.min(name.length, 80);
        ByteBuffer dst_name = buffer.duplicate();
        dst_name.position(offset + OFF_NAME);
        dst_name.put(name, 0, limit_name);
        buffer.put(offset + OFF_HW_VERSION_MAJOR, (byte) hwVersionMajor);
        buffer.put(offset + OFF_HW_VERSION_MINOR, (byte) hwVersionMinor);
        int limit_hwUniqueId = Math.min(hwUniqueId.length, 16);
        ByteBuffer dst_hwUniqueId = buffer.duplicate();
        dst_hwUniqueId.position(offset + OFF_HW_UNIQUE_ID);
        dst_hwUniqueId.put(hwUniqueId, 0, limit_hwUniqueId);
        buffer.put(offset + OFF_SW_VERSION_MAJOR, (byte) swVersionMajor);
        buffer.put(offset + OFF_SW_VERSION_MINOR, (byte) swVersionMinor);
        buffer.putInt(offset + OFF_SW_VCS_COMMIT, (int) swVcsCommit);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.uptimeSec, payload.name, payload.hwVersionMajor, payload.hwVersionMinor, payload.hwUniqueId, payload.swVersionMajor, payload.swVersionMinor, payload.swVcsCommit);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, long uptimeSec, byte[] name, int hwVersionMajor,
            int hwVersionMinor, byte[] hwUniqueId, int swVersionMajor, int swVersionMinor,
            long swVcsCommit) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, uptimeSec, name, hwVersionMajor, hwVersionMinor, hwUniqueId, swVersionMajor, swVersionMinor, swVcsCommit);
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
            long uptimeSec, byte[] name, int hwVersionMajor, int hwVersionMinor, byte[] hwUniqueId,
            int swVersionMajor, int swVersionMinor, long swVcsCommit) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, uptimeSec, name, hwVersionMajor, hwVersionMinor, hwUniqueId, swVersionMajor, swVersionMinor, swVcsCommit);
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

        public byte[] name;

        public int hwVersionMajor;

        public int hwVersionMinor;

        public byte[] hwUniqueId;

        public int swVersionMajor;

        public int swVersionMinor;

        public long swVcsCommit;

        public Payload reset() {
            this.timeUsec = 0L;
            this.uptimeSec = 0L;
            this.name = null;
            this.hwVersionMajor = 0;
            this.hwVersionMinor = 0;
            this.hwUniqueId = null;
            this.swVersionMajor = 0;
            this.swVersionMinor = 0;
            this.swVcsCommit = 0L;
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
