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
 * MAVLink Message: UTM_GLOBAL_POSITION (ID: 340)
 * The global position resulting from GPS and sensor fusion.
 */
public final class UtmGlobalPositionView extends MavlinkView {
    public static final int ID = 340;

    public static final int CRC = 99;

    public static final int LENGTH_V1 = 70;

    public static final int LENGTH_V2 = 70;

    private static final int OFF_TIME = 0;

    private static final int OFF_UAS_ID = 50;

    private static final int OFF_LAT = 8;

    private static final int OFF_LON = 12;

    private static final int OFF_ALT = 16;

    private static final int OFF_RELATIVE_ALT = 20;

    private static final int OFF_VX = 36;

    private static final int OFF_VY = 38;

    private static final int OFF_VZ = 40;

    private static final int OFF_H_ACC = 42;

    private static final int OFF_V_ACC = 44;

    private static final int OFF_VEL_ACC = 46;

    private static final int OFF_NEXT_LAT = 24;

    private static final int OFF_NEXT_LON = 28;

    private static final int OFF_NEXT_ALT = 32;

    private static final int OFF_UPDATE_RATE = 48;

    private static final int OFF_FLIGHT_STATE = 68;

    private static final int OFF_FLAGS = 69;

    /**
     * Time of applicability of position (microseconds since UNIX epoch).
     */
    public long time() {
        return buffer.getLong(offset + OFF_TIME);
    }

    public static void writeTime(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME, value);
    }

    /**
     * Unique UAS ID.
     */
    public int uasId(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_UAS_ID + (index * 1)));
    }

    public static void writeUasId(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 18);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_UAS_ID);
        dst.put(values, 0, limit);
    }

    public static void writeUasId(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_UAS_ID + (index * 1);
        buffer.put(addr, (byte) value);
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
     * Altitude (WGS84)
     */
    public int alt() {
        return buffer.getInt(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALT, (int) value);
    }

    /**
     * Altitude above ground
     */
    public int relativeAlt() {
        return buffer.getInt(offset + OFF_RELATIVE_ALT);
    }

    public static void writeRelativeAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_RELATIVE_ALT, (int) value);
    }

    /**
     * Ground X speed (latitude, positive north)
     */
    public short vx() {
        return buffer.getShort(offset + OFF_VX);
    }

    public static void writeVx(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VX, (short) value);
    }

    /**
     * Ground Y speed (longitude, positive east)
     */
    public short vy() {
        return buffer.getShort(offset + OFF_VY);
    }

    public static void writeVy(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VY, (short) value);
    }

    /**
     * Ground Z speed (altitude, positive down)
     */
    public short vz() {
        return buffer.getShort(offset + OFF_VZ);
    }

    public static void writeVz(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VZ, (short) value);
    }

    /**
     * Horizontal position uncertainty (standard deviation)
     */
    public int hAcc() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_H_ACC));
    }

    public static void writeHAcc(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_H_ACC, (short) value);
    }

    /**
     * Altitude uncertainty (standard deviation)
     */
    public int vAcc() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_V_ACC));
    }

    public static void writeVAcc(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_V_ACC, (short) value);
    }

    /**
     * Speed uncertainty (standard deviation)
     */
    public int velAcc() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_VEL_ACC));
    }

    public static void writeVelAcc(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_VEL_ACC, (short) value);
    }

    /**
     * Next waypoint, latitude (WGS84)
     */
    public int nextLat() {
        return buffer.getInt(offset + OFF_NEXT_LAT);
    }

    public static void writeNextLat(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_NEXT_LAT, (int) value);
    }

    /**
     * Next waypoint, longitude (WGS84)
     */
    public int nextLon() {
        return buffer.getInt(offset + OFF_NEXT_LON);
    }

    public static void writeNextLon(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_NEXT_LON, (int) value);
    }

    /**
     * Next waypoint, altitude (WGS84)
     */
    public int nextAlt() {
        return buffer.getInt(offset + OFF_NEXT_ALT);
    }

    public static void writeNextAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_NEXT_ALT, (int) value);
    }

    /**
     * Time until next update. Set to 0 if unknown or in data driven mode.
     */
    public int updateRate() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_UPDATE_RATE));
    }

    public static void writeUpdateRate(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_UPDATE_RATE, (short) value);
    }

    /**
     * Flight state
     */
    public int flightState() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FLIGHT_STATE));
    }

    public static void writeFlightState(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FLIGHT_STATE, (byte) value);
    }

    /**
     * Bitwise OR combination of the data available flags.
     */
    public int flags() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FLAGS));
    }

    public static void writeFlags(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FLAGS, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long time, byte[] uasId, int lat, int lon,
            int alt, int relativeAlt, short vx, short vy, short vz, int hAcc, int vAcc, int velAcc,
            int nextLat, int nextLon, int nextAlt, int updateRate, int flightState, int flags) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME, time);
        int limit_uasId = Math.min(uasId.length, 18);
        ByteBuffer dst_uasId = buffer.duplicate();
        dst_uasId.position(offset + OFF_UAS_ID);
        dst_uasId.put(uasId, 0, limit_uasId);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putInt(offset + OFF_ALT, (int) alt);
        buffer.putInt(offset + OFF_RELATIVE_ALT, (int) relativeAlt);
        buffer.putShort(offset + OFF_VX, (short) vx);
        buffer.putShort(offset + OFF_VY, (short) vy);
        buffer.putShort(offset + OFF_VZ, (short) vz);
        buffer.putShort(offset + OFF_H_ACC, (short) hAcc);
        buffer.putShort(offset + OFF_V_ACC, (short) vAcc);
        buffer.putShort(offset + OFF_VEL_ACC, (short) velAcc);
        buffer.putInt(offset + OFF_NEXT_LAT, (int) nextLat);
        buffer.putInt(offset + OFF_NEXT_LON, (int) nextLon);
        buffer.putInt(offset + OFF_NEXT_ALT, (int) nextAlt);
        buffer.putShort(offset + OFF_UPDATE_RATE, (short) updateRate);
        buffer.put(offset + OFF_FLIGHT_STATE, (byte) flightState);
        buffer.put(offset + OFF_FLAGS, (byte) flags);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.time, payload.uasId, payload.lat, payload.lon, payload.alt, payload.relativeAlt, payload.vx, payload.vy, payload.vz, payload.hAcc, payload.vAcc, payload.velAcc, payload.nextLat, payload.nextLon, payload.nextAlt, payload.updateRate, payload.flightState, payload.flags);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long time, byte[] uasId, int lat, int lon, int alt, int relativeAlt,
            short vx, short vy, short vz, int hAcc, int vAcc, int velAcc, int nextLat, int nextLon,
            int nextAlt, int updateRate, int flightState, int flags) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, time, uasId, lat, lon, alt, relativeAlt, vx, vy, vz, hAcc, vAcc, velAcc, nextLat, nextLon, nextAlt, updateRate, flightState, flags);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long time, byte[] uasId,
            int lat, int lon, int alt, int relativeAlt, short vx, short vy, short vz, int hAcc,
            int vAcc, int velAcc, int nextLat, int nextLon, int nextAlt, int updateRate,
            int flightState, int flags) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, time, uasId, lat, lon, alt, relativeAlt, vx, vy, vz, hAcc, vAcc, velAcc, nextLat, nextLon, nextAlt, updateRate, flightState, flags);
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
        public long time;

        public byte[] uasId;

        public int lat;

        public int lon;

        public int alt;

        public int relativeAlt;

        public short vx;

        public short vy;

        public short vz;

        public int hAcc;

        public int vAcc;

        public int velAcc;

        public int nextLat;

        public int nextLon;

        public int nextAlt;

        public int updateRate;

        public int flightState;

        public int flags;

        public Payload reset() {
            this.time = 0L;
            this.uasId = null;
            this.lat = 0;
            this.lon = 0;
            this.alt = 0;
            this.relativeAlt = 0;
            this.vx = (short) 0;
            this.vy = (short) 0;
            this.vz = (short) 0;
            this.hAcc = 0;
            this.vAcc = 0;
            this.velAcc = 0;
            this.nextLat = 0;
            this.nextLon = 0;
            this.nextAlt = 0;
            this.updateRate = 0;
            this.flightState = 0;
            this.flags = 0;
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
