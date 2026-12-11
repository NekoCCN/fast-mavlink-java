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
 * MAVLink Message: HIGH_LATENCY2 (ID: 235)
 * Message appropriate for high latency connections like Iridium (version 2)
 */
public final class HighLatency2View extends MavlinkView {
    public static final int ID = 235;

    public static final int CRC = 179;

    public static final int LENGTH_V1 = 42;

    public static final int LENGTH_V2 = 42;

    private static final int OFF_TIMESTAMP = 0;

    private static final int OFF_TYPE = 24;

    private static final int OFF_AUTOPILOT = 25;

    private static final int OFF_CUSTOM_MODE = 12;

    private static final int OFF_LATITUDE = 4;

    private static final int OFF_LONGITUDE = 8;

    private static final int OFF_ALTITUDE = 14;

    private static final int OFF_TARGET_ALTITUDE = 16;

    private static final int OFF_HEADING = 26;

    private static final int OFF_TARGET_HEADING = 27;

    private static final int OFF_TARGET_DISTANCE = 18;

    private static final int OFF_THROTTLE = 28;

    private static final int OFF_AIRSPEED = 29;

    private static final int OFF_AIRSPEED_SP = 30;

    private static final int OFF_GROUNDSPEED = 31;

    private static final int OFF_WINDSPEED = 32;

    private static final int OFF_WIND_HEADING = 33;

    private static final int OFF_EPH = 34;

    private static final int OFF_EPV = 35;

    private static final int OFF_TEMPERATURE_AIR = 36;

    private static final int OFF_CLIMB_RATE = 37;

    private static final int OFF_BATTERY = 38;

    private static final int OFF_WP_NUM = 20;

    private static final int OFF_FAILURE_FLAGS = 22;

    private static final int OFF_CUSTOM0 = 39;

    private static final int OFF_CUSTOM1 = 40;

    private static final int OFF_CUSTOM2 = 41;

    /**
     * Timestamp (milliseconds since boot or Unix epoch)
     */
    public long timestamp() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIMESTAMP));
    }

    public static void writeTimestamp(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIMESTAMP, (int) value);
    }

    /**
     * Type of the MAV (quadrotor, helicopter, etc.)
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * Autopilot type / class. Use MAV_AUTOPILOT_INVALID for components that are not flight controllers.
     */
    public int autopilot() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_AUTOPILOT));
    }

    public static void writeAutopilot(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_AUTOPILOT, (byte) value);
    }

    /**
     * A bitfield for use for autopilot-specific flags (2 byte version).
     */
    public int customMode() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CUSTOM_MODE));
    }

    public static void writeCustomMode(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CUSTOM_MODE, (short) value);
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
    public short altitude() {
        return buffer.getShort(offset + OFF_ALTITUDE);
    }

    public static void writeAltitude(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_ALTITUDE, (short) value);
    }

    /**
     * Altitude setpoint
     */
    public short targetAltitude() {
        return buffer.getShort(offset + OFF_TARGET_ALTITUDE);
    }

    public static void writeTargetAltitude(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_TARGET_ALTITUDE, (short) value);
    }

    /**
     * Heading
     */
    public int heading() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_HEADING));
    }

    public static void writeHeading(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_HEADING, (byte) value);
    }

    /**
     * Heading setpoint
     */
    public int targetHeading() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_HEADING));
    }

    public static void writeTargetHeading(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_HEADING, (byte) value);
    }

    /**
     * Distance to target waypoint or position
     */
    public int targetDistance() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_TARGET_DISTANCE));
    }

    public static void writeTargetDistance(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_TARGET_DISTANCE, (short) value);
    }

    /**
     * Throttle
     */
    public int throttle() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_THROTTLE));
    }

    public static void writeThrottle(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_THROTTLE, (byte) value);
    }

    /**
     * Airspeed
     */
    public int airspeed() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_AIRSPEED));
    }

    public static void writeAirspeed(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_AIRSPEED, (byte) value);
    }

    /**
     * Airspeed setpoint
     */
    public int airspeedSp() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_AIRSPEED_SP));
    }

    public static void writeAirspeedSp(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_AIRSPEED_SP, (byte) value);
    }

    /**
     * Groundspeed
     */
    public int groundspeed() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GROUNDSPEED));
    }

    public static void writeGroundspeed(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GROUNDSPEED, (byte) value);
    }

    /**
     * Windspeed
     */
    public int windspeed() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_WINDSPEED));
    }

    public static void writeWindspeed(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_WINDSPEED, (byte) value);
    }

    /**
     * Wind heading
     */
    public int windHeading() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_WIND_HEADING));
    }

    public static void writeWindHeading(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_WIND_HEADING, (byte) value);
    }

    /**
     * Maximum error horizontal position since last message
     */
    public int eph() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_EPH));
    }

    public static void writeEph(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_EPH, (byte) value);
    }

    /**
     * Maximum error vertical position since last message
     */
    public int epv() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_EPV));
    }

    public static void writeEpv(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_EPV, (byte) value);
    }

    /**
     * Air temperature
     */
    public int temperatureAir() {
        return buffer.get(offset + OFF_TEMPERATURE_AIR);
    }

    public static void writeTemperatureAir(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_TEMPERATURE_AIR, (byte) value);
    }

    /**
     * Maximum climb rate magnitude since last message
     */
    public int climbRate() {
        return buffer.get(offset + OFF_CLIMB_RATE);
    }

    public static void writeClimbRate(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_CLIMB_RATE, (byte) value);
    }

    /**
     * Battery level (-1 if field not provided).
     */
    public int battery() {
        return buffer.get(offset + OFF_BATTERY);
    }

    public static void writeBattery(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_BATTERY, (byte) value);
    }

    /**
     * Current waypoint number
     */
    public int wpNum() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_WP_NUM));
    }

    public static void writeWpNum(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_WP_NUM, (short) value);
    }

    /**
     * Bitmap of failure flags.
     */
    public int failureFlags() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_FAILURE_FLAGS));
    }

    public static void writeFailureFlags(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_FAILURE_FLAGS, (short) value);
    }

    /**
     * Field for custom payload.
     */
    public int custom0() {
        return buffer.get(offset + OFF_CUSTOM0);
    }

    public static void writeCustom0(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_CUSTOM0, (byte) value);
    }

    /**
     * Field for custom payload.
     */
    public int custom1() {
        return buffer.get(offset + OFF_CUSTOM1);
    }

    public static void writeCustom1(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_CUSTOM1, (byte) value);
    }

    /**
     * Field for custom payload.
     */
    public int custom2() {
        return buffer.get(offset + OFF_CUSTOM2);
    }

    public static void writeCustom2(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_CUSTOM2, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timestamp, int type, int autopilot,
            int customMode, int latitude, int longitude, short altitude, short targetAltitude,
            int heading, int targetHeading, int targetDistance, int throttle, int airspeed,
            int airspeedSp, int groundspeed, int windspeed, int windHeading, int eph, int epv,
            byte temperatureAir, byte climbRate, byte battery, int wpNum, int failureFlags,
            byte custom0, byte custom1, byte custom2) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIMESTAMP, (int) timestamp);
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.put(offset + OFF_AUTOPILOT, (byte) autopilot);
        buffer.putShort(offset + OFF_CUSTOM_MODE, (short) customMode);
        buffer.putInt(offset + OFF_LATITUDE, (int) latitude);
        buffer.putInt(offset + OFF_LONGITUDE, (int) longitude);
        buffer.putShort(offset + OFF_ALTITUDE, (short) altitude);
        buffer.putShort(offset + OFF_TARGET_ALTITUDE, (short) targetAltitude);
        buffer.put(offset + OFF_HEADING, (byte) heading);
        buffer.put(offset + OFF_TARGET_HEADING, (byte) targetHeading);
        buffer.putShort(offset + OFF_TARGET_DISTANCE, (short) targetDistance);
        buffer.put(offset + OFF_THROTTLE, (byte) throttle);
        buffer.put(offset + OFF_AIRSPEED, (byte) airspeed);
        buffer.put(offset + OFF_AIRSPEED_SP, (byte) airspeedSp);
        buffer.put(offset + OFF_GROUNDSPEED, (byte) groundspeed);
        buffer.put(offset + OFF_WINDSPEED, (byte) windspeed);
        buffer.put(offset + OFF_WIND_HEADING, (byte) windHeading);
        buffer.put(offset + OFF_EPH, (byte) eph);
        buffer.put(offset + OFF_EPV, (byte) epv);
        buffer.put(offset + OFF_TEMPERATURE_AIR, (byte) temperatureAir);
        buffer.put(offset + OFF_CLIMB_RATE, (byte) climbRate);
        buffer.put(offset + OFF_BATTERY, (byte) battery);
        buffer.putShort(offset + OFF_WP_NUM, (short) wpNum);
        buffer.putShort(offset + OFF_FAILURE_FLAGS, (short) failureFlags);
        buffer.put(offset + OFF_CUSTOM0, (byte) custom0);
        buffer.put(offset + OFF_CUSTOM1, (byte) custom1);
        buffer.put(offset + OFF_CUSTOM2, (byte) custom2);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timestamp, payload.type, payload.autopilot, payload.customMode, payload.latitude, payload.longitude, payload.altitude, payload.targetAltitude, payload.heading, payload.targetHeading, payload.targetDistance, payload.throttle, payload.airspeed, payload.airspeedSp, payload.groundspeed, payload.windspeed, payload.windHeading, payload.eph, payload.epv, payload.temperatureAir, payload.climbRate, payload.battery, payload.wpNum, payload.failureFlags, payload.custom0, payload.custom1, payload.custom2);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timestamp, int type, int autopilot, int customMode, int latitude,
            int longitude, short altitude, short targetAltitude, int heading, int targetHeading,
            int targetDistance, int throttle, int airspeed, int airspeedSp, int groundspeed,
            int windspeed, int windHeading, int eph, int epv, byte temperatureAir, byte climbRate,
            byte battery, int wpNum, int failureFlags, byte custom0, byte custom1, byte custom2) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timestamp, type, autopilot, customMode, latitude, longitude, altitude, targetAltitude, heading, targetHeading, targetDistance, throttle, airspeed, airspeedSp, groundspeed, windspeed, windHeading, eph, epv, temperatureAir, climbRate, battery, wpNum, failureFlags, custom0, custom1, custom2);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timestamp,
            int type, int autopilot, int customMode, int latitude, int longitude, short altitude,
            short targetAltitude, int heading, int targetHeading, int targetDistance, int throttle,
            int airspeed, int airspeedSp, int groundspeed, int windspeed, int windHeading, int eph,
            int epv, byte temperatureAir, byte climbRate, byte battery, int wpNum, int failureFlags,
            byte custom0, byte custom1, byte custom2) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timestamp, type, autopilot, customMode, latitude, longitude, altitude, targetAltitude, heading, targetHeading, targetDistance, throttle, airspeed, airspeedSp, groundspeed, windspeed, windHeading, eph, epv, temperatureAir, climbRate, battery, wpNum, failureFlags, custom0, custom1, custom2);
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
        public long timestamp;

        public int type;

        public int autopilot;

        public int customMode;

        public int latitude;

        public int longitude;

        public short altitude;

        public short targetAltitude;

        public int heading;

        public int targetHeading;

        public int targetDistance;

        public int throttle;

        public int airspeed;

        public int airspeedSp;

        public int groundspeed;

        public int windspeed;

        public int windHeading;

        public int eph;

        public int epv;

        public byte temperatureAir;

        public byte climbRate;

        public byte battery;

        public int wpNum;

        public int failureFlags;

        public byte custom0;

        public byte custom1;

        public byte custom2;

        public Payload reset() {
            this.timestamp = 0L;
            this.type = 0;
            this.autopilot = 0;
            this.customMode = 0;
            this.latitude = 0;
            this.longitude = 0;
            this.altitude = (short) 0;
            this.targetAltitude = (short) 0;
            this.heading = 0;
            this.targetHeading = 0;
            this.targetDistance = 0;
            this.throttle = 0;
            this.airspeed = 0;
            this.airspeedSp = 0;
            this.groundspeed = 0;
            this.windspeed = 0;
            this.windHeading = 0;
            this.eph = 0;
            this.epv = 0;
            this.temperatureAir = (byte) 0;
            this.climbRate = (byte) 0;
            this.battery = (byte) 0;
            this.wpNum = 0;
            this.failureFlags = 0;
            this.custom0 = (byte) 0;
            this.custom1 = (byte) 0;
            this.custom2 = (byte) 0;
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
