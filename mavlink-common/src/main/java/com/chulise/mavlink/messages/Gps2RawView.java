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
 * MAVLink Message: GPS2_RAW (ID: 124)
 * Second GPS data.
 */
public final class Gps2RawView extends MavlinkView {
    public static final int ID = 124;

    public static final int CRC = 87;

    public static final int LENGTH_V1 = 35;

    public static final int LENGTH_V2 = 57;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_FIX_TYPE = 32;

    private static final int OFF_LAT = 8;

    private static final int OFF_LON = 12;

    private static final int OFF_ALT = 16;

    private static final int OFF_EPH = 24;

    private static final int OFF_EPV = 26;

    private static final int OFF_VEL = 28;

    private static final int OFF_COG = 30;

    private static final int OFF_SATELLITES_VISIBLE = 33;

    private static final int OFF_DGPS_NUMCH = 34;

    private static final int OFF_DGPS_AGE = 20;

    private static final int OFF_YAW = 35;

    private static final int OFF_ALT_ELLIPSOID = 37;

    private static final int OFF_H_ACC = 41;

    private static final int OFF_V_ACC = 45;

    private static final int OFF_VEL_ACC = 49;

    private static final int OFF_HDG_ACC = 53;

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
     * GPS fix type.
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
     * Course over ground (NOT heading, but direction of movement): 0.0..359.99 degrees. If unknown, set to: UINT16_MAX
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
     * Number of DGPS satellites
     */
    public int dgpsNumch() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DGPS_NUMCH));
    }

    public static void writeDgpsNumch(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_DGPS_NUMCH, (byte) value);
    }

    /**
     * Age of DGPS info
     */
    public long dgpsAge() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_DGPS_AGE));
    }

    public static void writeDgpsAge(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_DGPS_AGE, (int) value);
    }

    /**
     * Yaw in earth frame from north. Use 0 if this GPS does not provide yaw. Use UINT16_MAX if this GPS is configured to provide yaw and is currently unable to provide it. Use 36000 for north.
     */
    public int yaw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_YAW));
    }

    public static void writeYaw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_YAW, (short) value);
    }

    /**
     * Altitude (above WGS84, EGM96 ellipsoid). Positive for up.
     */
    public int altEllipsoid() {
        return buffer.getInt(offset + OFF_ALT_ELLIPSOID);
    }

    public static void writeAltEllipsoid(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALT_ELLIPSOID, (int) value);
    }

    /**
     * Position uncertainty.
     */
    public long hAcc() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_H_ACC));
    }

    public static void writeHAcc(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_H_ACC, (int) value);
    }

    /**
     * Altitude uncertainty.
     */
    public long vAcc() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_V_ACC));
    }

    public static void writeVAcc(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_V_ACC, (int) value);
    }

    /**
     * Speed uncertainty.
     */
    public long velAcc() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_VEL_ACC));
    }

    public static void writeVelAcc(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_VEL_ACC, (int) value);
    }

    /**
     * Heading / track uncertainty
     */
    public long hdgAcc() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_HDG_ACC));
    }

    public static void writeHdgAcc(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_HDG_ACC, (int) value);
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
            int lon, int alt, int eph, int epv, int vel, int cog, int satellitesVisible,
            int dgpsNumch, long dgpsAge, int yaw, int altEllipsoid, long hAcc, long vAcc,
            long velAcc, long hdgAcc) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_FIX_TYPE, (byte) fixType);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putInt(offset + OFF_ALT, (int) alt);
        buffer.putShort(offset + OFF_EPH, (short) eph);
        buffer.putShort(offset + OFF_EPV, (short) epv);
        buffer.putShort(offset + OFF_VEL, (short) vel);
        buffer.putShort(offset + OFF_COG, (short) cog);
        buffer.put(offset + OFF_SATELLITES_VISIBLE, (byte) satellitesVisible);
        buffer.put(offset + OFF_DGPS_NUMCH, (byte) dgpsNumch);
        buffer.putInt(offset + OFF_DGPS_AGE, (int) dgpsAge);
        buffer.putShort(offset + OFF_YAW, (short) yaw);
        buffer.putInt(offset + OFF_ALT_ELLIPSOID, (int) altEllipsoid);
        buffer.putInt(offset + OFF_H_ACC, (int) hAcc);
        buffer.putInt(offset + OFF_V_ACC, (int) vAcc);
        buffer.putInt(offset + OFF_VEL_ACC, (int) velAcc);
        buffer.putInt(offset + OFF_HDG_ACC, (int) hdgAcc);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.fixType, payload.lat, payload.lon, payload.alt, payload.eph, payload.epv, payload.vel, payload.cog, payload.satellitesVisible, payload.dgpsNumch, payload.dgpsAge, payload.yaw, payload.altEllipsoid, payload.hAcc, payload.vAcc, payload.velAcc, payload.hdgAcc);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int fixType, int lat, int lon, int alt, int eph, int epv,
            int vel, int cog, int satellitesVisible, int dgpsNumch, long dgpsAge, int yaw,
            int altEllipsoid, long hAcc, long vAcc, long velAcc, long hdgAcc) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, fixType, lat, lon, alt, eph, epv, vel, cog, satellitesVisible, dgpsNumch, dgpsAge, yaw, altEllipsoid, hAcc, vAcc, velAcc, hdgAcc);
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
            int fixType, int lat, int lon, int alt, int eph, int epv, int vel, int cog,
            int satellitesVisible, int dgpsNumch, long dgpsAge, int yaw, int altEllipsoid,
            long hAcc, long vAcc, long velAcc, long hdgAcc) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, fixType, lat, lon, alt, eph, epv, vel, cog, satellitesVisible, dgpsNumch, dgpsAge, yaw, altEllipsoid, hAcc, vAcc, velAcc, hdgAcc);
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

        public int cog;

        public int satellitesVisible;

        public int dgpsNumch;

        public long dgpsAge;

        public int yaw;

        public int altEllipsoid;

        public long hAcc;

        public long vAcc;

        public long velAcc;

        public long hdgAcc;

        public Payload reset() {
            this.timeUsec = 0L;
            this.fixType = 0;
            this.lat = 0;
            this.lon = 0;
            this.alt = 0;
            this.eph = 0;
            this.epv = 0;
            this.vel = 0;
            this.cog = 0;
            this.satellitesVisible = 0;
            this.dgpsNumch = 0;
            this.dgpsAge = 0L;
            this.yaw = 0;
            this.altEllipsoid = 0;
            this.hAcc = 0L;
            this.vAcc = 0L;
            this.velAcc = 0L;
            this.hdgAcc = 0L;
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
