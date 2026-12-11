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
 * MAVLink Message: HIGH_LATENCY (ID: 234)
 * Message appropriate for high latency connections like Iridium
 */
public final class HighLatencyView extends MavlinkView {
    public static final int ID = 234;

    public static final int CRC = 150;

    public static final int LENGTH_V1 = 40;

    public static final int LENGTH_V2 = 40;

    private static final int OFF_BASE_MODE = 26;

    private static final int OFF_CUSTOM_MODE = 0;

    private static final int OFF_LANDED_STATE = 27;

    private static final int OFF_ROLL = 12;

    private static final int OFF_PITCH = 14;

    private static final int OFF_HEADING = 16;

    private static final int OFF_THROTTLE = 28;

    private static final int OFF_HEADING_SP = 18;

    private static final int OFF_LATITUDE = 4;

    private static final int OFF_LONGITUDE = 8;

    private static final int OFF_ALTITUDE_AMSL = 20;

    private static final int OFF_ALTITUDE_SP = 22;

    private static final int OFF_AIRSPEED = 29;

    private static final int OFF_AIRSPEED_SP = 30;

    private static final int OFF_GROUNDSPEED = 31;

    private static final int OFF_CLIMB_RATE = 32;

    private static final int OFF_GPS_NSAT = 33;

    private static final int OFF_GPS_FIX_TYPE = 34;

    private static final int OFF_BATTERY_REMAINING = 35;

    private static final int OFF_TEMPERATURE = 36;

    private static final int OFF_TEMPERATURE_AIR = 37;

    private static final int OFF_FAILSAFE = 38;

    private static final int OFF_WP_NUM = 39;

    private static final int OFF_WP_DISTANCE = 24;

    /**
     * Bitmap of enabled system modes.
     */
    public int baseMode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BASE_MODE));
    }

    public static void writeBaseMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BASE_MODE, (byte) value);
    }

    /**
     * A bitfield for use for autopilot-specific flags.
     */
    public long customMode() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_CUSTOM_MODE));
    }

    public static void writeCustomMode(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_CUSTOM_MODE, (int) value);
    }

    /**
     * The landed state. Is set to MAV_LANDED_STATE_UNDEFINED if landed state is unknown.
     */
    public int landedState() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_LANDED_STATE));
    }

    public static void writeLandedState(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_LANDED_STATE, (byte) value);
    }

    /**
     * roll
     */
    public short roll() {
        return buffer.getShort(offset + OFF_ROLL);
    }

    public static void writeRoll(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_ROLL, (short) value);
    }

    /**
     * pitch
     */
    public short pitch() {
        return buffer.getShort(offset + OFF_PITCH);
    }

    public static void writePitch(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_PITCH, (short) value);
    }

    /**
     * heading
     */
    public int heading() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_HEADING));
    }

    public static void writeHeading(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_HEADING, (short) value);
    }

    /**
     * throttle (percentage)
     */
    public int throttle() {
        return buffer.get(offset + OFF_THROTTLE);
    }

    public static void writeThrottle(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_THROTTLE, (byte) value);
    }

    /**
     * heading setpoint
     */
    public short headingSp() {
        return buffer.getShort(offset + OFF_HEADING_SP);
    }

    public static void writeHeadingSp(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_HEADING_SP, (short) value);
    }

    /**
     * Latitude
     */
    public int latitude() {
        return buffer.getInt(offset + OFF_LATITUDE);
    }

    public static void writeLatitude(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LATITUDE, (int) value);
    }

    /**
     * Longitude
     */
    public int longitude() {
        return buffer.getInt(offset + OFF_LONGITUDE);
    }

    public static void writeLongitude(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LONGITUDE, (int) value);
    }

    /**
     * Altitude above mean sea level
     */
    public short altitudeAmsl() {
        return buffer.getShort(offset + OFF_ALTITUDE_AMSL);
    }

    public static void writeAltitudeAmsl(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_ALTITUDE_AMSL, (short) value);
    }

    /**
     * Altitude setpoint relative to the home position
     */
    public short altitudeSp() {
        return buffer.getShort(offset + OFF_ALTITUDE_SP);
    }

    public static void writeAltitudeSp(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_ALTITUDE_SP, (short) value);
    }

    /**
     * airspeed
     */
    public int airspeed() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_AIRSPEED));
    }

    public static void writeAirspeed(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_AIRSPEED, (byte) value);
    }

    /**
     * airspeed setpoint
     */
    public int airspeedSp() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_AIRSPEED_SP));
    }

    public static void writeAirspeedSp(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_AIRSPEED_SP, (byte) value);
    }

    /**
     * groundspeed
     */
    public int groundspeed() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GROUNDSPEED));
    }

    public static void writeGroundspeed(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GROUNDSPEED, (byte) value);
    }

    /**
     * climb rate
     */
    public int climbRate() {
        return buffer.get(offset + OFF_CLIMB_RATE);
    }

    public static void writeClimbRate(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_CLIMB_RATE, (byte) value);
    }

    /**
     * Number of satellites visible. If unknown, set to UINT8_MAX
     */
    public int gpsNsat() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GPS_NSAT));
    }

    public static void writeGpsNsat(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GPS_NSAT, (byte) value);
    }

    /**
     * GPS Fix type.
     */
    public int gpsFixType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GPS_FIX_TYPE));
    }

    public static void writeGpsFixType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GPS_FIX_TYPE, (byte) value);
    }

    /**
     * Remaining battery (percentage)
     */
    public int batteryRemaining() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BATTERY_REMAINING));
    }

    public static void writeBatteryRemaining(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BATTERY_REMAINING, (byte) value);
    }

    /**
     * Autopilot temperature (degrees C)
     */
    public int temperature() {
        return buffer.get(offset + OFF_TEMPERATURE);
    }

    public static void writeTemperature(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_TEMPERATURE, (byte) value);
    }

    /**
     * Air temperature (degrees C) from airspeed sensor
     */
    public int temperatureAir() {
        return buffer.get(offset + OFF_TEMPERATURE_AIR);
    }

    public static void writeTemperatureAir(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_TEMPERATURE_AIR, (byte) value);
    }

    /**
     * failsafe (each bit represents a failsafe where 0=ok, 1=failsafe active (bit0:RC, bit1:batt, bit2:GPS, bit3:GCS, bit4:fence)
     */
    public int failsafe() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FAILSAFE));
    }

    public static void writeFailsafe(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FAILSAFE, (byte) value);
    }

    /**
     * current waypoint number
     */
    public int wpNum() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_WP_NUM));
    }

    public static void writeWpNum(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_WP_NUM, (byte) value);
    }

    /**
     * distance to target
     */
    public int wpDistance() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_WP_DISTANCE));
    }

    public static void writeWpDistance(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_WP_DISTANCE, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, int baseMode, long customMode,
            int landedState, short roll, short pitch, int heading, byte throttle, short headingSp,
            int latitude, int longitude, short altitudeAmsl, short altitudeSp, int airspeed,
            int airspeedSp, int groundspeed, byte climbRate, int gpsNsat, int gpsFixType,
            int batteryRemaining, byte temperature, byte temperatureAir, int failsafe, int wpNum,
            int wpDistance) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_BASE_MODE, (byte) baseMode);
        buffer.putInt(offset + OFF_CUSTOM_MODE, (int) customMode);
        buffer.put(offset + OFF_LANDED_STATE, (byte) landedState);
        buffer.putShort(offset + OFF_ROLL, (short) roll);
        buffer.putShort(offset + OFF_PITCH, (short) pitch);
        buffer.putShort(offset + OFF_HEADING, (short) heading);
        buffer.put(offset + OFF_THROTTLE, (byte) throttle);
        buffer.putShort(offset + OFF_HEADING_SP, (short) headingSp);
        buffer.putInt(offset + OFF_LATITUDE, (int) latitude);
        buffer.putInt(offset + OFF_LONGITUDE, (int) longitude);
        buffer.putShort(offset + OFF_ALTITUDE_AMSL, (short) altitudeAmsl);
        buffer.putShort(offset + OFF_ALTITUDE_SP, (short) altitudeSp);
        buffer.put(offset + OFF_AIRSPEED, (byte) airspeed);
        buffer.put(offset + OFF_AIRSPEED_SP, (byte) airspeedSp);
        buffer.put(offset + OFF_GROUNDSPEED, (byte) groundspeed);
        buffer.put(offset + OFF_CLIMB_RATE, (byte) climbRate);
        buffer.put(offset + OFF_GPS_NSAT, (byte) gpsNsat);
        buffer.put(offset + OFF_GPS_FIX_TYPE, (byte) gpsFixType);
        buffer.put(offset + OFF_BATTERY_REMAINING, (byte) batteryRemaining);
        buffer.put(offset + OFF_TEMPERATURE, (byte) temperature);
        buffer.put(offset + OFF_TEMPERATURE_AIR, (byte) temperatureAir);
        buffer.put(offset + OFF_FAILSAFE, (byte) failsafe);
        buffer.put(offset + OFF_WP_NUM, (byte) wpNum);
        buffer.putShort(offset + OFF_WP_DISTANCE, (short) wpDistance);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.baseMode, payload.customMode, payload.landedState, payload.roll, payload.pitch, payload.heading, payload.throttle, payload.headingSp, payload.latitude, payload.longitude, payload.altitudeAmsl, payload.altitudeSp, payload.airspeed, payload.airspeedSp, payload.groundspeed, payload.climbRate, payload.gpsNsat, payload.gpsFixType, payload.batteryRemaining, payload.temperature, payload.temperatureAir, payload.failsafe, payload.wpNum, payload.wpDistance);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int baseMode, long customMode, int landedState, short roll, short pitch,
            int heading, byte throttle, short headingSp, int latitude, int longitude,
            short altitudeAmsl, short altitudeSp, int airspeed, int airspeedSp, int groundspeed,
            byte climbRate, int gpsNsat, int gpsFixType, int batteryRemaining, byte temperature,
            byte temperatureAir, int failsafe, int wpNum, int wpDistance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, baseMode, customMode, landedState, roll, pitch, heading, throttle, headingSp, latitude, longitude, altitudeAmsl, altitudeSp, airspeed, airspeedSp, groundspeed, climbRate, gpsNsat, gpsFixType, batteryRemaining, temperature, temperatureAir, failsafe, wpNum, wpDistance);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int baseMode,
            long customMode, int landedState, short roll, short pitch, int heading, byte throttle,
            short headingSp, int latitude, int longitude, short altitudeAmsl, short altitudeSp,
            int airspeed, int airspeedSp, int groundspeed, byte climbRate, int gpsNsat,
            int gpsFixType, int batteryRemaining, byte temperature, byte temperatureAir,
            int failsafe, int wpNum, int wpDistance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, baseMode, customMode, landedState, roll, pitch, heading, throttle, headingSp, latitude, longitude, altitudeAmsl, altitudeSp, airspeed, airspeedSp, groundspeed, climbRate, gpsNsat, gpsFixType, batteryRemaining, temperature, temperatureAir, failsafe, wpNum, wpDistance);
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
        public int baseMode;

        public long customMode;

        public int landedState;

        public short roll;

        public short pitch;

        public int heading;

        public byte throttle;

        public short headingSp;

        public int latitude;

        public int longitude;

        public short altitudeAmsl;

        public short altitudeSp;

        public int airspeed;

        public int airspeedSp;

        public int groundspeed;

        public byte climbRate;

        public int gpsNsat;

        public int gpsFixType;

        public int batteryRemaining;

        public byte temperature;

        public byte temperatureAir;

        public int failsafe;

        public int wpNum;

        public int wpDistance;

        public Payload reset() {
            this.baseMode = 0;
            this.customMode = 0L;
            this.landedState = 0;
            this.roll = (short) 0;
            this.pitch = (short) 0;
            this.heading = 0;
            this.throttle = (byte) 0;
            this.headingSp = (short) 0;
            this.latitude = 0;
            this.longitude = 0;
            this.altitudeAmsl = (short) 0;
            this.altitudeSp = (short) 0;
            this.airspeed = 0;
            this.airspeedSp = 0;
            this.groundspeed = 0;
            this.climbRate = (byte) 0;
            this.gpsNsat = 0;
            this.gpsFixType = 0;
            this.batteryRemaining = 0;
            this.temperature = (byte) 0;
            this.temperatureAir = (byte) 0;
            this.failsafe = 0;
            this.wpNum = 0;
            this.wpDistance = 0;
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
