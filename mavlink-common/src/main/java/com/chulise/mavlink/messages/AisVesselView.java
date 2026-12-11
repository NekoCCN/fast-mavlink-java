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
 * MAVLink Message: AIS_VESSEL (ID: 301)
 * The location and information of an AIS vessel
 */
public final class AisVesselView extends MavlinkView {
    public static final int ID = 301;

    public static final int CRC = 243;

    public static final int LENGTH_V1 = 58;

    public static final int LENGTH_V2 = 58;

    private static final int OFF_MMSI = 0;

    private static final int OFF_LAT = 4;

    private static final int OFF_LON = 8;

    private static final int OFF_COG = 12;

    private static final int OFF_HEADING = 14;

    private static final int OFF_VELOCITY = 16;

    private static final int OFF_TURN_RATE = 26;

    private static final int OFF_NAVIGATIONAL_STATUS = 27;

    private static final int OFF_TYPE = 28;

    private static final int OFF_DIMENSION_BOW = 18;

    private static final int OFF_DIMENSION_STERN = 20;

    private static final int OFF_DIMENSION_PORT = 29;

    private static final int OFF_DIMENSION_STARBOARD = 30;

    private static final int OFF_CALLSIGN = 31;

    private static final int OFF_NAME = 38;

    private static final int OFF_TSLC = 22;

    private static final int OFF_FLAGS = 24;

    /**
     * Mobile Marine Service Identifier, 9 decimal digits
     */
    public long mmsi() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_MMSI));
    }

    public static void writeMmsi(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_MMSI, (int) value);
    }

    /**
     * Latitude
     */
    public int lat() {
        return buffer.getInt(offset + OFF_LAT);
    }

    public static void writeLat(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT, (int) value);
    }

    /**
     * Longitude
     */
    public int lon() {
        return buffer.getInt(offset + OFF_LON);
    }

    public static void writeLon(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON, (int) value);
    }

    /**
     * Course over ground
     */
    public int cog() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_COG));
    }

    public static void writeCog(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_COG, (short) value);
    }

    /**
     * True heading
     */
    public int heading() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_HEADING));
    }

    public static void writeHeading(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_HEADING, (short) value);
    }

    /**
     * Speed over ground
     */
    public int velocity() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_VELOCITY));
    }

    public static void writeVelocity(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_VELOCITY, (short) value);
    }

    /**
     * Turn rate, 0.1 degrees per second
     */
    public int turnRate() {
        return buffer.get(offset + OFF_TURN_RATE);
    }

    public static void writeTurnRate(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_TURN_RATE, (byte) value);
    }

    /**
     * Navigational status
     */
    public int navigationalStatus() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NAVIGATIONAL_STATUS));
    }

    public static void writeNavigationalStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_NAVIGATIONAL_STATUS, (byte) value);
    }

    /**
     * Type of vessels
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * Distance from lat/lon location to bow
     */
    public int dimensionBow() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_DIMENSION_BOW));
    }

    public static void writeDimensionBow(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_DIMENSION_BOW, (short) value);
    }

    /**
     * Distance from lat/lon location to stern
     */
    public int dimensionStern() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_DIMENSION_STERN));
    }

    public static void writeDimensionStern(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_DIMENSION_STERN, (short) value);
    }

    /**
     * Distance from lat/lon location to port side
     */
    public int dimensionPort() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DIMENSION_PORT));
    }

    public static void writeDimensionPort(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_DIMENSION_PORT, (byte) value);
    }

    /**
     * Distance from lat/lon location to starboard side
     */
    public int dimensionStarboard() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DIMENSION_STARBOARD));
    }

    public static void writeDimensionStarboard(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_DIMENSION_STARBOARD, (byte) value);
    }

    /**
     * The vessel callsign
     */
    public int callsign(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CALLSIGN + (index * 1)));
    }

    public static void writeCallsign(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 7);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_CALLSIGN);
        dst.put(values, 0, limit);
    }

    public static void writeCallsign(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_CALLSIGN + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * The vessel name
     */
    public int name(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NAME + (index * 1)));
    }

    public static void writeName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 20);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_NAME + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Time since last communication in seconds
     */
    public int tslc() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_TSLC));
    }

    public static void writeTslc(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_TSLC, (short) value);
    }

    /**
     * Bitmask to indicate various statuses including valid data fields
     */
    public int flags() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_FLAGS));
    }

    public static void writeFlags(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_FLAGS, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long mmsi, int lat, int lon, int cog,
            int heading, int velocity, byte turnRate, int navigationalStatus, int type,
            int dimensionBow, int dimensionStern, int dimensionPort, int dimensionStarboard,
            byte[] callsign, byte[] name, int tslc, int flags) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_MMSI, (int) mmsi);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putShort(offset + OFF_COG, (short) cog);
        buffer.putShort(offset + OFF_HEADING, (short) heading);
        buffer.putShort(offset + OFF_VELOCITY, (short) velocity);
        buffer.put(offset + OFF_TURN_RATE, (byte) turnRate);
        buffer.put(offset + OFF_NAVIGATIONAL_STATUS, (byte) navigationalStatus);
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.putShort(offset + OFF_DIMENSION_BOW, (short) dimensionBow);
        buffer.putShort(offset + OFF_DIMENSION_STERN, (short) dimensionStern);
        buffer.put(offset + OFF_DIMENSION_PORT, (byte) dimensionPort);
        buffer.put(offset + OFF_DIMENSION_STARBOARD, (byte) dimensionStarboard);
        int limit_callsign = Math.min(callsign.length, 7);
        ByteBuffer dst_callsign = buffer.duplicate();
        dst_callsign.position(offset + OFF_CALLSIGN);
        dst_callsign.put(callsign, 0, limit_callsign);
        int limit_name = Math.min(name.length, 20);
        ByteBuffer dst_name = buffer.duplicate();
        dst_name.position(offset + OFF_NAME);
        dst_name.put(name, 0, limit_name);
        buffer.putShort(offset + OFF_TSLC, (short) tslc);
        buffer.putShort(offset + OFF_FLAGS, (short) flags);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.mmsi, payload.lat, payload.lon, payload.cog, payload.heading, payload.velocity, payload.turnRate, payload.navigationalStatus, payload.type, payload.dimensionBow, payload.dimensionStern, payload.dimensionPort, payload.dimensionStarboard, payload.callsign, payload.name, payload.tslc, payload.flags);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long mmsi, int lat, int lon, int cog, int heading, int velocity,
            byte turnRate, int navigationalStatus, int type, int dimensionBow, int dimensionStern,
            int dimensionPort, int dimensionStarboard, byte[] callsign, byte[] name, int tslc,
            int flags) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, mmsi, lat, lon, cog, heading, velocity, turnRate, navigationalStatus, type, dimensionBow, dimensionStern, dimensionPort, dimensionStarboard, callsign, name, tslc, flags);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long mmsi, int lat,
            int lon, int cog, int heading, int velocity, byte turnRate, int navigationalStatus,
            int type, int dimensionBow, int dimensionStern, int dimensionPort,
            int dimensionStarboard, byte[] callsign, byte[] name, int tslc, int flags) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, mmsi, lat, lon, cog, heading, velocity, turnRate, navigationalStatus, type, dimensionBow, dimensionStern, dimensionPort, dimensionStarboard, callsign, name, tslc, flags);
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
        public long mmsi;

        public int lat;

        public int lon;

        public int cog;

        public int heading;

        public int velocity;

        public byte turnRate;

        public int navigationalStatus;

        public int type;

        public int dimensionBow;

        public int dimensionStern;

        public int dimensionPort;

        public int dimensionStarboard;

        public byte[] callsign;

        public byte[] name;

        public int tslc;

        public int flags;

        public Payload reset() {
            this.mmsi = 0L;
            this.lat = 0;
            this.lon = 0;
            this.cog = 0;
            this.heading = 0;
            this.velocity = 0;
            this.turnRate = (byte) 0;
            this.navigationalStatus = 0;
            this.type = 0;
            this.dimensionBow = 0;
            this.dimensionStern = 0;
            this.dimensionPort = 0;
            this.dimensionStarboard = 0;
            this.callsign = null;
            this.name = null;
            this.tslc = 0;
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
