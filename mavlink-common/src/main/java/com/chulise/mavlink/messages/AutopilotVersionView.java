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
 * MAVLink Message: AUTOPILOT_VERSION (ID: 148)
 * Version and capability of autopilot software. This should be emitted in response to a request with MAV_CMD_REQUEST_MESSAGE.
 */
public final class AutopilotVersionView extends MavlinkView {
    public static final int ID = 148;

    public static final int CRC = 178;

    public static final int LENGTH_V1 = 60;

    public static final int LENGTH_V2 = 78;

    private static final int OFF_CAPABILITIES = 0;

    private static final int OFF_FLIGHT_SW_VERSION = 16;

    private static final int OFF_MIDDLEWARE_SW_VERSION = 20;

    private static final int OFF_OS_SW_VERSION = 24;

    private static final int OFF_BOARD_VERSION = 28;

    private static final int OFF_FLIGHT_CUSTOM_VERSION = 36;

    private static final int OFF_MIDDLEWARE_CUSTOM_VERSION = 44;

    private static final int OFF_OS_CUSTOM_VERSION = 52;

    private static final int OFF_VENDOR_ID = 32;

    private static final int OFF_PRODUCT_ID = 34;

    private static final int OFF_UID = 8;

    private static final int OFF_UID2 = 60;

    /**
     * Bitmap of capabilities
     */
    public long capabilities() {
        return buffer.getLong(offset + OFF_CAPABILITIES);
    }

    public static void writeCapabilities(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_CAPABILITIES, value);
    }

    /**
     * Firmware version number.
     *         The field must be encoded as 4 bytes, where each byte (shown from MSB to LSB) is part of a semantic version: (major) (minor) (patch) (FIRMWARE_VERSION_TYPE).
     */
    public long flightSwVersion() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FLIGHT_SW_VERSION));
    }

    public static void writeFlightSwVersion(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FLIGHT_SW_VERSION, (int) value);
    }

    /**
     * Middleware version number
     */
    public long middlewareSwVersion() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_MIDDLEWARE_SW_VERSION));
    }

    public static void writeMiddlewareSwVersion(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_MIDDLEWARE_SW_VERSION, (int) value);
    }

    /**
     * Operating system version number
     */
    public long osSwVersion() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_OS_SW_VERSION));
    }

    public static void writeOsSwVersion(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_OS_SW_VERSION, (int) value);
    }

    /**
     * HW / board version (last 8 bits should be silicon ID, if any). The first 16 bits of this field specify a board type from an enumeration stored at https://github.com/PX4/PX4-Bootloader/blob/master/board_types.txt and with extensive additions at https://github.com/ArduPilot/ardupilot/blob/master/Tools/AP_Bootloader/board_types.txt
     */
    public long boardVersion() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_BOARD_VERSION));
    }

    public static void writeBoardVersion(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_BOARD_VERSION, (int) value);
    }

    /**
     * Custom version field, commonly the first 8 bytes of the git hash. This is not an unique identifier, but should allow to identify the commit using the main version number even for very large code bases.
     */
    public int flightCustomVersion(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FLIGHT_CUSTOM_VERSION + (index * 1)));
    }

    public static void writeFlightCustomVersion(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 8);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_FLIGHT_CUSTOM_VERSION);
        dst.put(values, 0, limit);
    }

    public static void writeFlightCustomVersion(ByteBuffer buffer, int offset, int index,
            byte value) {
        int addr = offset + OFF_FLIGHT_CUSTOM_VERSION + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Custom version field, commonly the first 8 bytes of the git hash. This is not an unique identifier, but should allow to identify the commit using the main version number even for very large code bases.
     */
    public int middlewareCustomVersion(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MIDDLEWARE_CUSTOM_VERSION + (index * 1)));
    }

    public static void writeMiddlewareCustomVersion(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 8);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_MIDDLEWARE_CUSTOM_VERSION);
        dst.put(values, 0, limit);
    }

    public static void writeMiddlewareCustomVersion(ByteBuffer buffer, int offset, int index,
            byte value) {
        int addr = offset + OFF_MIDDLEWARE_CUSTOM_VERSION + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Custom version field, commonly the first 8 bytes of the git hash. This is not an unique identifier, but should allow to identify the commit using the main version number even for very large code bases.
     */
    public int osCustomVersion(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_OS_CUSTOM_VERSION + (index * 1)));
    }

    public static void writeOsCustomVersion(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 8);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_OS_CUSTOM_VERSION);
        dst.put(values, 0, limit);
    }

    public static void writeOsCustomVersion(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_OS_CUSTOM_VERSION + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * ID of the board vendor
     */
    public int vendorId() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_VENDOR_ID));
    }

    public static void writeVendorId(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_VENDOR_ID, (short) value);
    }

    /**
     * ID of the product
     */
    public int productId() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_PRODUCT_ID));
    }

    public static void writeProductId(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_PRODUCT_ID, (short) value);
    }

    /**
     * UID if provided by hardware (see uid2)
     */
    public long uid() {
        return buffer.getLong(offset + OFF_UID);
    }

    public static void writeUid(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_UID, value);
    }

    /**
     * UID if provided by hardware (supersedes the uid field. If this is non-zero, use this field, otherwise use uid)
     */
    public int uid2(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_UID2 + (index * 1)));
    }

    public static void writeUid2(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 18);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_UID2);
        dst.put(values, 0, limit);
    }

    public static void writeUid2(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_UID2 + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, long capabilities, long flightSwVersion,
            long middlewareSwVersion, long osSwVersion, long boardVersion,
            byte[] flightCustomVersion, byte[] middlewareCustomVersion, byte[] osCustomVersion,
            int vendorId, int productId, long uid, byte[] uid2) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_CAPABILITIES, capabilities);
        buffer.putInt(offset + OFF_FLIGHT_SW_VERSION, (int) flightSwVersion);
        buffer.putInt(offset + OFF_MIDDLEWARE_SW_VERSION, (int) middlewareSwVersion);
        buffer.putInt(offset + OFF_OS_SW_VERSION, (int) osSwVersion);
        buffer.putInt(offset + OFF_BOARD_VERSION, (int) boardVersion);
        int limit_flightCustomVersion = Math.min(flightCustomVersion.length, 8);
        ByteBuffer dst_flightCustomVersion = buffer.duplicate();
        dst_flightCustomVersion.position(offset + OFF_FLIGHT_CUSTOM_VERSION);
        dst_flightCustomVersion.put(flightCustomVersion, 0, limit_flightCustomVersion);
        int limit_middlewareCustomVersion = Math.min(middlewareCustomVersion.length, 8);
        ByteBuffer dst_middlewareCustomVersion = buffer.duplicate();
        dst_middlewareCustomVersion.position(offset + OFF_MIDDLEWARE_CUSTOM_VERSION);
        dst_middlewareCustomVersion.put(middlewareCustomVersion, 0, limit_middlewareCustomVersion);
        int limit_osCustomVersion = Math.min(osCustomVersion.length, 8);
        ByteBuffer dst_osCustomVersion = buffer.duplicate();
        dst_osCustomVersion.position(offset + OFF_OS_CUSTOM_VERSION);
        dst_osCustomVersion.put(osCustomVersion, 0, limit_osCustomVersion);
        buffer.putShort(offset + OFF_VENDOR_ID, (short) vendorId);
        buffer.putShort(offset + OFF_PRODUCT_ID, (short) productId);
        buffer.putLong(offset + OFF_UID, uid);
        int limit_uid2 = Math.min(uid2.length, 18);
        ByteBuffer dst_uid2 = buffer.duplicate();
        dst_uid2.position(offset + OFF_UID2);
        dst_uid2.put(uid2, 0, limit_uid2);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.capabilities, payload.flightSwVersion, payload.middlewareSwVersion, payload.osSwVersion, payload.boardVersion, payload.flightCustomVersion, payload.middlewareCustomVersion, payload.osCustomVersion, payload.vendorId, payload.productId, payload.uid, payload.uid2);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long capabilities, long flightSwVersion, long middlewareSwVersion,
            long osSwVersion, long boardVersion, byte[] flightCustomVersion,
            byte[] middlewareCustomVersion, byte[] osCustomVersion, int vendorId, int productId,
            long uid, byte[] uid2) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, capabilities, flightSwVersion, middlewareSwVersion, osSwVersion, boardVersion, flightCustomVersion, middlewareCustomVersion, osCustomVersion, vendorId, productId, uid, uid2);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long capabilities,
            long flightSwVersion, long middlewareSwVersion, long osSwVersion, long boardVersion,
            byte[] flightCustomVersion, byte[] middlewareCustomVersion, byte[] osCustomVersion,
            int vendorId, int productId, long uid, byte[] uid2) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, capabilities, flightSwVersion, middlewareSwVersion, osSwVersion, boardVersion, flightCustomVersion, middlewareCustomVersion, osCustomVersion, vendorId, productId, uid, uid2);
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
        public long capabilities;

        public long flightSwVersion;

        public long middlewareSwVersion;

        public long osSwVersion;

        public long boardVersion;

        public byte[] flightCustomVersion;

        public byte[] middlewareCustomVersion;

        public byte[] osCustomVersion;

        public int vendorId;

        public int productId;

        public long uid;

        public byte[] uid2;

        public Payload reset() {
            this.capabilities = 0L;
            this.flightSwVersion = 0L;
            this.middlewareSwVersion = 0L;
            this.osSwVersion = 0L;
            this.boardVersion = 0L;
            this.flightCustomVersion = null;
            this.middlewareCustomVersion = null;
            this.osCustomVersion = null;
            this.vendorId = 0;
            this.productId = 0;
            this.uid = 0L;
            this.uid2 = null;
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
