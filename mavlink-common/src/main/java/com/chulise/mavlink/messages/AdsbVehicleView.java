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
 * MAVLink Message: ADSB_VEHICLE (ID: 246)
 * The location and information of an ADSB vehicle
 */
public final class AdsbVehicleView extends MavlinkView {
    public static final int ID = 246;

    public static final int CRC = 184;

    public static final int LENGTH_V1 = 38;

    public static final int LENGTH_V2 = 38;

    private static final int OFF_ICAO_ADDRESS = 0;

    private static final int OFF_LAT = 4;

    private static final int OFF_LON = 8;

    private static final int OFF_ALTITUDE_TYPE = 26;

    private static final int OFF_ALTITUDE = 12;

    private static final int OFF_HEADING = 16;

    private static final int OFF_HOR_VELOCITY = 18;

    private static final int OFF_VER_VELOCITY = 20;

    private static final int OFF_CALLSIGN = 27;

    private static final int OFF_EMITTER_TYPE = 36;

    private static final int OFF_TSLC = 37;

    private static final int OFF_FLAGS = 22;

    private static final int OFF_SQUAWK = 24;

    /**
     * ICAO address
     */
    public long icaoAddress() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ICAO_ADDRESS));
    }

    public static void writeIcaoAddress(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_ICAO_ADDRESS, (int) value);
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
     * ADSB altitude type.
     */
    public int altitudeType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ALTITUDE_TYPE));
    }

    public static void writeAltitudeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ALTITUDE_TYPE, (byte) value);
    }

    /**
     * Altitude(ASL)
     */
    public int altitude() {
        return buffer.getInt(offset + OFF_ALTITUDE);
    }

    public static void writeAltitude(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALTITUDE, (int) value);
    }

    /**
     * Course over ground
     */
    public int heading() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_HEADING));
    }

    public static void writeHeading(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_HEADING, (short) value);
    }

    /**
     * The horizontal velocity
     */
    public int horVelocity() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_HOR_VELOCITY));
    }

    public static void writeHorVelocity(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_HOR_VELOCITY, (short) value);
    }

    /**
     * The vertical velocity. Positive is up
     */
    public short verVelocity() {
        return buffer.getShort(offset + OFF_VER_VELOCITY);
    }

    public static void writeVerVelocity(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VER_VELOCITY, (short) value);
    }

    /**
     * The callsign, 8+null
     */
    public int callsign(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CALLSIGN + (index * 1)));
    }

    public static void writeCallsign(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 9);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_CALLSIGN);
        dst.put(values, 0, limit);
    }

    public static void writeCallsign(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_CALLSIGN + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * ADSB emitter type.
     */
    public int emitterType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_EMITTER_TYPE));
    }

    public static void writeEmitterType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_EMITTER_TYPE, (byte) value);
    }

    /**
     * Time since last communication in seconds
     */
    public int tslc() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TSLC));
    }

    public static void writeTslc(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TSLC, (byte) value);
    }

    /**
     * Bitmap to indicate various statuses including valid data fields
     */
    public int flags() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_FLAGS));
    }

    public static void writeFlags(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_FLAGS, (short) value);
    }

    /**
     * Squawk code. Note that the code is in decimal: e.g. 7700 (general emergency) is encoded as binary 0b0001_1110_0001_0100, not(!) as 0b0000_111_111_000_000
     */
    public int squawk() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SQUAWK));
    }

    public static void writeSquawk(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SQUAWK, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long icaoAddress, int lat, int lon,
            int altitudeType, int altitude, int heading, int horVelocity, short verVelocity,
            byte[] callsign, int emitterType, int tslc, int flags, int squawk) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_ICAO_ADDRESS, (int) icaoAddress);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.put(offset + OFF_ALTITUDE_TYPE, (byte) altitudeType);
        buffer.putInt(offset + OFF_ALTITUDE, (int) altitude);
        buffer.putShort(offset + OFF_HEADING, (short) heading);
        buffer.putShort(offset + OFF_HOR_VELOCITY, (short) horVelocity);
        buffer.putShort(offset + OFF_VER_VELOCITY, (short) verVelocity);
        int limit_callsign = Math.min(callsign.length, 9);
        ByteBuffer dst_callsign = buffer.duplicate();
        dst_callsign.position(offset + OFF_CALLSIGN);
        dst_callsign.put(callsign, 0, limit_callsign);
        buffer.put(offset + OFF_EMITTER_TYPE, (byte) emitterType);
        buffer.put(offset + OFF_TSLC, (byte) tslc);
        buffer.putShort(offset + OFF_FLAGS, (short) flags);
        buffer.putShort(offset + OFF_SQUAWK, (short) squawk);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.icaoAddress, payload.lat, payload.lon, payload.altitudeType, payload.altitude, payload.heading, payload.horVelocity, payload.verVelocity, payload.callsign, payload.emitterType, payload.tslc, payload.flags, payload.squawk);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long icaoAddress, int lat, int lon, int altitudeType, int altitude,
            int heading, int horVelocity, short verVelocity, byte[] callsign, int emitterType,
            int tslc, int flags, int squawk) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, icaoAddress, lat, lon, altitudeType, altitude, heading, horVelocity, verVelocity, callsign, emitterType, tslc, flags, squawk);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long icaoAddress,
            int lat, int lon, int altitudeType, int altitude, int heading, int horVelocity,
            short verVelocity, byte[] callsign, int emitterType, int tslc, int flags, int squawk) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, icaoAddress, lat, lon, altitudeType, altitude, heading, horVelocity, verVelocity, callsign, emitterType, tslc, flags, squawk);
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
        public long icaoAddress;

        public int lat;

        public int lon;

        public int altitudeType;

        public int altitude;

        public int heading;

        public int horVelocity;

        public short verVelocity;

        public byte[] callsign;

        public int emitterType;

        public int tslc;

        public int flags;

        public int squawk;

        public Payload reset() {
            this.icaoAddress = 0L;
            this.lat = 0;
            this.lon = 0;
            this.altitudeType = 0;
            this.altitude = 0;
            this.heading = 0;
            this.horVelocity = 0;
            this.verVelocity = (short) 0;
            this.callsign = null;
            this.emitterType = 0;
            this.tslc = 0;
            this.flags = 0;
            this.squawk = 0;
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
