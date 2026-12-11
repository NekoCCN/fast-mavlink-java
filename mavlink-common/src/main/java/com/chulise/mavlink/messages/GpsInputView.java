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
 * MAVLink Message: GPS_INPUT (ID: 232)
 * GPS sensor input message.  This is a raw sensor value sent by the GPS. This is NOT the global position estimate of the system.
 */
public final class GpsInputView extends MavlinkView {
    public static final int ID = 232;

    public static final int CRC = 151;

    public static final int LENGTH_V1 = 63;

    public static final int LENGTH_V2 = 65;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_GPS_ID = 60;

    private static final int OFF_IGNORE_FLAGS = 56;

    private static final int OFF_TIME_WEEK_MS = 8;

    private static final int OFF_TIME_WEEK = 58;

    private static final int OFF_FIX_TYPE = 61;

    private static final int OFF_LAT = 12;

    private static final int OFF_LON = 16;

    private static final int OFF_ALT = 20;

    private static final int OFF_HDOP = 24;

    private static final int OFF_VDOP = 28;

    private static final int OFF_VN = 32;

    private static final int OFF_VE = 36;

    private static final int OFF_VD = 40;

    private static final int OFF_SPEED_ACCURACY = 44;

    private static final int OFF_HORIZ_ACCURACY = 48;

    private static final int OFF_VERT_ACCURACY = 52;

    private static final int OFF_SATELLITES_VISIBLE = 62;

    private static final int OFF_YAW = 63;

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
     * ID of the GPS for multiple GPS inputs
     */
    public int gpsId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GPS_ID));
    }

    public static void writeGpsId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GPS_ID, (byte) value);
    }

    /**
     * Bitmap indicating which GPS input flags fields to ignore.  All other fields must be provided.
     */
    public int ignoreFlags() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_IGNORE_FLAGS));
    }

    public static void writeIgnoreFlags(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_IGNORE_FLAGS, (short) value);
    }

    /**
     * GPS time (from start of GPS week)
     */
    public long timeWeekMs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIME_WEEK_MS));
    }

    public static void writeTimeWeekMs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIME_WEEK_MS, (int) value);
    }

    /**
     * GPS week number
     */
    public int timeWeek() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_TIME_WEEK));
    }

    public static void writeTimeWeek(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_TIME_WEEK, (short) value);
    }

    /**
     * 0-1: no fix, 2: 2D fix, 3: 3D fix. 4: 3D with DGPS. 5: 3D with RTK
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
    public float alt() {
        return buffer.getFloat(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALT, value);
    }

    /**
     * GPS HDOP horizontal dilution of position (unitless). If unknown, set to: UINT16_MAX
     */
    public float hdop() {
        return buffer.getFloat(offset + OFF_HDOP);
    }

    public static void writeHdop(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_HDOP, value);
    }

    /**
     * GPS VDOP vertical dilution of position (unitless). If unknown, set to: UINT16_MAX
     */
    public float vdop() {
        return buffer.getFloat(offset + OFF_VDOP);
    }

    public static void writeVdop(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VDOP, value);
    }

    /**
     * GPS velocity in north direction in earth-fixed NED frame
     */
    public float vn() {
        return buffer.getFloat(offset + OFF_VN);
    }

    public static void writeVn(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VN, value);
    }

    /**
     * GPS velocity in east direction in earth-fixed NED frame
     */
    public float ve() {
        return buffer.getFloat(offset + OFF_VE);
    }

    public static void writeVe(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VE, value);
    }

    /**
     * GPS velocity in down direction in earth-fixed NED frame
     */
    public float vd() {
        return buffer.getFloat(offset + OFF_VD);
    }

    public static void writeVd(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VD, value);
    }

    /**
     * GPS speed accuracy
     */
    public float speedAccuracy() {
        return buffer.getFloat(offset + OFF_SPEED_ACCURACY);
    }

    public static void writeSpeedAccuracy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_SPEED_ACCURACY, value);
    }

    /**
     * GPS horizontal accuracy
     */
    public float horizAccuracy() {
        return buffer.getFloat(offset + OFF_HORIZ_ACCURACY);
    }

    public static void writeHorizAccuracy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_HORIZ_ACCURACY, value);
    }

    /**
     * GPS vertical accuracy
     */
    public float vertAccuracy() {
        return buffer.getFloat(offset + OFF_VERT_ACCURACY);
    }

    public static void writeVertAccuracy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VERT_ACCURACY, value);
    }

    /**
     * Number of satellites visible.
     */
    public int satellitesVisible() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SATELLITES_VISIBLE));
    }

    public static void writeSatellitesVisible(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SATELLITES_VISIBLE, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int gpsId, int ignoreFlags,
            long timeWeekMs, int timeWeek, int fixType, int lat, int lon, float alt, float hdop,
            float vdop, float vn, float ve, float vd, float speedAccuracy, float horizAccuracy,
            float vertAccuracy, int satellitesVisible, int yaw) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_GPS_ID, (byte) gpsId);
        buffer.putShort(offset + OFF_IGNORE_FLAGS, (short) ignoreFlags);
        buffer.putInt(offset + OFF_TIME_WEEK_MS, (int) timeWeekMs);
        buffer.putShort(offset + OFF_TIME_WEEK, (short) timeWeek);
        buffer.put(offset + OFF_FIX_TYPE, (byte) fixType);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putFloat(offset + OFF_ALT, alt);
        buffer.putFloat(offset + OFF_HDOP, hdop);
        buffer.putFloat(offset + OFF_VDOP, vdop);
        buffer.putFloat(offset + OFF_VN, vn);
        buffer.putFloat(offset + OFF_VE, ve);
        buffer.putFloat(offset + OFF_VD, vd);
        buffer.putFloat(offset + OFF_SPEED_ACCURACY, speedAccuracy);
        buffer.putFloat(offset + OFF_HORIZ_ACCURACY, horizAccuracy);
        buffer.putFloat(offset + OFF_VERT_ACCURACY, vertAccuracy);
        buffer.put(offset + OFF_SATELLITES_VISIBLE, (byte) satellitesVisible);
        buffer.putShort(offset + OFF_YAW, (short) yaw);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.gpsId, payload.ignoreFlags, payload.timeWeekMs, payload.timeWeek, payload.fixType, payload.lat, payload.lon, payload.alt, payload.hdop, payload.vdop, payload.vn, payload.ve, payload.vd, payload.speedAccuracy, payload.horizAccuracy, payload.vertAccuracy, payload.satellitesVisible, payload.yaw);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int gpsId, int ignoreFlags, long timeWeekMs, int timeWeek,
            int fixType, int lat, int lon, float alt, float hdop, float vdop, float vn, float ve,
            float vd, float speedAccuracy, float horizAccuracy, float vertAccuracy,
            int satellitesVisible, int yaw) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, gpsId, ignoreFlags, timeWeekMs, timeWeek, fixType, lat, lon, alt, hdop, vdop, vn, ve, vd, speedAccuracy, horizAccuracy, vertAccuracy, satellitesVisible, yaw);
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
            int gpsId, int ignoreFlags, long timeWeekMs, int timeWeek, int fixType, int lat,
            int lon, float alt, float hdop, float vdop, float vn, float ve, float vd,
            float speedAccuracy, float horizAccuracy, float vertAccuracy, int satellitesVisible,
            int yaw) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, gpsId, ignoreFlags, timeWeekMs, timeWeek, fixType, lat, lon, alt, hdop, vdop, vn, ve, vd, speedAccuracy, horizAccuracy, vertAccuracy, satellitesVisible, yaw);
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

        public int gpsId;

        public int ignoreFlags;

        public long timeWeekMs;

        public int timeWeek;

        public int fixType;

        public int lat;

        public int lon;

        public float alt;

        public float hdop;

        public float vdop;

        public float vn;

        public float ve;

        public float vd;

        public float speedAccuracy;

        public float horizAccuracy;

        public float vertAccuracy;

        public int satellitesVisible;

        public int yaw;

        public Payload reset() {
            this.timeUsec = 0L;
            this.gpsId = 0;
            this.ignoreFlags = 0;
            this.timeWeekMs = 0L;
            this.timeWeek = 0;
            this.fixType = 0;
            this.lat = 0;
            this.lon = 0;
            this.alt = 0f;
            this.hdop = 0f;
            this.vdop = 0f;
            this.vn = 0f;
            this.ve = 0f;
            this.vd = 0f;
            this.speedAccuracy = 0f;
            this.horizAccuracy = 0f;
            this.vertAccuracy = 0f;
            this.satellitesVisible = 0;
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
