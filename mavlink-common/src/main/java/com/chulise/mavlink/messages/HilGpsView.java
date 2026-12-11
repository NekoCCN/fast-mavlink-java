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
 * MAVLink Message: HIL_GPS (ID: 113)
 * The global position, as returned by the Global Positioning System (GPS). This is
 *                  NOT the global position estimate of the system, but rather a RAW sensor value. See message GLOBAL_POSITION_INT for the global position estimate.
 */
public final class HilGpsView extends MavlinkView {
    public static final int ID = 113;

    public static final int CRC = 124;

    public static final int LENGTH_V1 = 36;

    public static final int LENGTH_V2 = 39;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_FIX_TYPE = 34;

    private static final int OFF_LAT = 8;

    private static final int OFF_LON = 12;

    private static final int OFF_ALT = 16;

    private static final int OFF_EPH = 20;

    private static final int OFF_EPV = 22;

    private static final int OFF_VEL = 24;

    private static final int OFF_VN = 26;

    private static final int OFF_VE = 28;

    private static final int OFF_VD = 30;

    private static final int OFF_COG = 32;

    private static final int OFF_SATELLITES_VISIBLE = 35;

    private static final int OFF_ID = 36;

    private static final int OFF_YAW = 37;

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
     * 0-1: no fix, 2: 2D fix, 3: 3D fix. Some applications will not use the value of this field unless it is at least two, so always correctly fill in the fix.
     */
    public int fixType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FIX_TYPE));
    }

    public static void writeFixType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FIX_TYPE, (byte) value);
    }

    /**
     * Latitude (WGS84)
     */
    public int lat() {
        return buffer.getInt(offset + OFF_LAT);
    }

    public static void writeLat(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT, (int) value);
    }

    /**
     * Longitude (WGS84)
     */
    public int lon() {
        return buffer.getInt(offset + OFF_LON);
    }

    public static void writeLon(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON, (int) value);
    }

    /**
     * Altitude (MSL). Positive for up.
     */
    public int alt() {
        return buffer.getInt(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALT, (int) value);
    }

    /**
     * GPS HDOP horizontal dilution of position (unitless * 100). If unknown, set to: UINT16_MAX
     */
    public int eph() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_EPH));
    }

    public static void writeEph(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_EPH, (short) value);
    }

    /**
     * GPS VDOP vertical dilution of position (unitless * 100). If unknown, set to: UINT16_MAX
     */
    public int epv() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_EPV));
    }

    public static void writeEpv(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_EPV, (short) value);
    }

    /**
     * GPS ground speed. If unknown, set to: UINT16_MAX
     */
    public int vel() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_VEL));
    }

    public static void writeVel(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_VEL, (short) value);
    }

    /**
     * GPS velocity in north direction in earth-fixed NED frame
     */
    public short vn() {
        return buffer.getShort(offset + OFF_VN);
    }

    public static void writeVn(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VN, (short) value);
    }

    /**
     * GPS velocity in east direction in earth-fixed NED frame
     */
    public short ve() {
        return buffer.getShort(offset + OFF_VE);
    }

    public static void writeVe(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VE, (short) value);
    }

    /**
     * GPS velocity in down direction in earth-fixed NED frame
     */
    public short vd() {
        return buffer.getShort(offset + OFF_VD);
    }

    public static void writeVd(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VD, (short) value);
    }

    /**
     * Course over ground (NOT heading, but direction of movement), 0.0..359.99 degrees. If unknown, set to: UINT16_MAX
     */
    public int cog() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_COG));
    }

    public static void writeCog(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_COG, (short) value);
    }

    /**
     * Number of satellites visible. If unknown, set to UINT8_MAX
     */
    public int satellitesVisible() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SATELLITES_VISIBLE));
    }

    public static void writeSatellitesVisible(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SATELLITES_VISIBLE, (byte) value);
    }

    /**
     * GPS ID (zero indexed). Used for multiple GPS inputs
     */
    public int id() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ID, (byte) value);
    }

    /**
     * Yaw of vehicle relative to Earth's North, zero means not available, use 36000 for north
     */
    public int yaw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_YAW));
    }

    public static void writeYaw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_YAW, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int fixType, int lat,
            int lon, int alt, int eph, int epv, int vel, short vn, short ve, short vd, int cog,
            int satellitesVisible, int id, int yaw) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_FIX_TYPE, (byte) fixType);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putInt(offset + OFF_ALT, (int) alt);
        buffer.putShort(offset + OFF_EPH, (short) eph);
        buffer.putShort(offset + OFF_EPV, (short) epv);
        buffer.putShort(offset + OFF_VEL, (short) vel);
        buffer.putShort(offset + OFF_VN, (short) vn);
        buffer.putShort(offset + OFF_VE, (short) ve);
        buffer.putShort(offset + OFF_VD, (short) vd);
        buffer.putShort(offset + OFF_COG, (short) cog);
        buffer.put(offset + OFF_SATELLITES_VISIBLE, (byte) satellitesVisible);
        buffer.put(offset + OFF_ID, (byte) id);
        buffer.putShort(offset + OFF_YAW, (short) yaw);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.fixType, payload.lat, payload.lon, payload.alt, payload.eph, payload.epv, payload.vel, payload.vn, payload.ve, payload.vd, payload.cog, payload.satellitesVisible, payload.id, payload.yaw);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int fixType, int lat, int lon, int alt, int eph, int epv,
            int vel, short vn, short ve, short vd, int cog, int satellitesVisible, int id,
            int yaw) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, fixType, lat, lon, alt, eph, epv, vel, vn, ve, vd, cog, satellitesVisible, id, yaw);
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
            int fixType, int lat, int lon, int alt, int eph, int epv, int vel, short vn, short ve,
            short vd, int cog, int satellitesVisible, int id, int yaw) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, fixType, lat, lon, alt, eph, epv, vel, vn, ve, vd, cog, satellitesVisible, id, yaw);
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

        public int fixType;

        public int lat;

        public int lon;

        public int alt;

        public int eph;

        public int epv;

        public int vel;

        public short vn;

        public short ve;

        public short vd;

        public int cog;

        public int satellitesVisible;

        public int id;

        public int yaw;

        public Payload reset() {
            this.timeUsec = 0L;
            this.fixType = 0;
            this.lat = 0;
            this.lon = 0;
            this.alt = 0;
            this.eph = 0;
            this.epv = 0;
            this.vel = 0;
            this.vn = (short) 0;
            this.ve = (short) 0;
            this.vd = (short) 0;
            this.cog = 0;
            this.satellitesVisible = 0;
            this.id = 0;
            this.yaw = 0;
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
