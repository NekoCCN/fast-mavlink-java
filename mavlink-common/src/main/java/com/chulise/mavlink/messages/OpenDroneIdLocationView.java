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
 * MAVLink Message: OPEN_DRONE_ID_LOCATION (ID: 12901)
 * Data for filling the OpenDroneID Location message. The float data types are 32-bit IEEE 754. The Location message provides the location, altitude, direction and speed of the aircraft.
 */
public final class OpenDroneIdLocationView extends MavlinkView {
    public static final int ID = 12901;

    public static final int CRC = 254;

    public static final int LENGTH_V1 = 59;

    public static final int LENGTH_V2 = 59;

    private static final int OFF_TARGET_SYSTEM = 30;

    private static final int OFF_TARGET_COMPONENT = 31;

    private static final int OFF_ID_OR_MAC = 32;

    private static final int OFF_STATUS = 52;

    private static final int OFF_DIRECTION = 24;

    private static final int OFF_SPEED_HORIZONTAL = 26;

    private static final int OFF_SPEED_VERTICAL = 28;

    private static final int OFF_LATITUDE = 0;

    private static final int OFF_LONGITUDE = 4;

    private static final int OFF_ALTITUDE_BAROMETRIC = 8;

    private static final int OFF_ALTITUDE_GEODETIC = 12;

    private static final int OFF_HEIGHT_REFERENCE = 53;

    private static final int OFF_HEIGHT = 16;

    private static final int OFF_HORIZONTAL_ACCURACY = 54;

    private static final int OFF_VERTICAL_ACCURACY = 55;

    private static final int OFF_BAROMETER_ACCURACY = 56;

    private static final int OFF_SPEED_ACCURACY = 57;

    private static final int OFF_TIMESTAMP = 20;

    private static final int OFF_TIMESTAMP_ACCURACY = 58;

    /**
     * System ID (0 for broadcast).
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component ID (0 for broadcast).
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * Only used for drone ID data received from other UAs. See detailed description at https://mavlink.io/en/services/opendroneid.html.
     */
    public int idOrMac(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ID_OR_MAC + (index * 1)));
    }

    public static void writeIdOrMac(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 20);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_ID_OR_MAC);
        dst.put(values, 0, limit);
    }

    public static void writeIdOrMac(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_ID_OR_MAC + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Indicates whether the unmanned aircraft is on the ground or in the air.
     */
    public int status() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_STATUS));
    }

    public static void writeStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_STATUS, (byte) value);
    }

    /**
     * Direction over ground (not heading, but direction of movement) measured clockwise from true North: 0 - 35999 centi-degrees. If unknown: 36100 centi-degrees.
     */
    public int direction() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_DIRECTION));
    }

    public static void writeDirection(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_DIRECTION, (short) value);
    }

    /**
     * Ground speed. Positive only. If unknown: 25500 cm/s. If speed is larger than 25425 cm/s, use 25425 cm/s.
     */
    public int speedHorizontal() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SPEED_HORIZONTAL));
    }

    public static void writeSpeedHorizontal(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SPEED_HORIZONTAL, (short) value);
    }

    /**
     * The vertical speed. Up is positive. If unknown: 6300 cm/s. If speed is larger than 6200 cm/s, use 6200 cm/s. If lower than -6200 cm/s, use -6200 cm/s.
     */
    public short speedVertical() {
        return buffer.getShort(offset + OFF_SPEED_VERTICAL);
    }

    public static void writeSpeedVertical(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_SPEED_VERTICAL, (short) value);
    }

    /**
     * Current latitude of the unmanned aircraft. If unknown: 0 (both Lat/Lon).
     */
    public int latitude() {
        return buffer.getInt(offset + OFF_LATITUDE);
    }

    public static void writeLatitude(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LATITUDE, (int) value);
    }

    /**
     * Current longitude of the unmanned aircraft. If unknown: 0 (both Lat/Lon).
     */
    public int longitude() {
        return buffer.getInt(offset + OFF_LONGITUDE);
    }

    public static void writeLongitude(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LONGITUDE, (int) value);
    }

    /**
     * The altitude calculated from the barometric pressure. Reference is against 29.92inHg or 1013.2mb. If unknown: -1000 m.
     */
    public float altitudeBarometric() {
        return buffer.getFloat(offset + OFF_ALTITUDE_BAROMETRIC);
    }

    public static void writeAltitudeBarometric(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALTITUDE_BAROMETRIC, value);
    }

    /**
     * The geodetic altitude as defined by WGS84. If unknown: -1000 m.
     */
    public float altitudeGeodetic() {
        return buffer.getFloat(offset + OFF_ALTITUDE_GEODETIC);
    }

    public static void writeAltitudeGeodetic(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALTITUDE_GEODETIC, value);
    }

    /**
     * Indicates the reference point for the height field.
     */
    public int heightReference() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_HEIGHT_REFERENCE));
    }

    public static void writeHeightReference(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_HEIGHT_REFERENCE, (byte) value);
    }

    /**
     * The current height of the unmanned aircraft above the take-off location or the ground as indicated by height_reference. If unknown: -1000 m.
     */
    public float height() {
        return buffer.getFloat(offset + OFF_HEIGHT);
    }

    public static void writeHeight(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_HEIGHT, value);
    }

    /**
     * The accuracy of the horizontal position.
     */
    public int horizontalAccuracy() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_HORIZONTAL_ACCURACY));
    }

    public static void writeHorizontalAccuracy(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_HORIZONTAL_ACCURACY, (byte) value);
    }

    /**
     * The accuracy of the vertical position.
     */
    public int verticalAccuracy() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_VERTICAL_ACCURACY));
    }

    public static void writeVerticalAccuracy(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_VERTICAL_ACCURACY, (byte) value);
    }

    /**
     * The accuracy of the barometric altitude.
     */
    public int barometerAccuracy() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BAROMETER_ACCURACY));
    }

    public static void writeBarometerAccuracy(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BAROMETER_ACCURACY, (byte) value);
    }

    /**
     * The accuracy of the horizontal and vertical speed.
     */
    public int speedAccuracy() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SPEED_ACCURACY));
    }

    public static void writeSpeedAccuracy(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SPEED_ACCURACY, (byte) value);
    }

    /**
     * Seconds after the full hour with reference to UTC time. Typically the GPS outputs a time-of-week value in milliseconds. First convert that to UTC and then convert for this field using ((float) (time_week_ms % (60*60*1000))) / 1000. If unknown: 0xFFFF.
     */
    public float timestamp() {
        return buffer.getFloat(offset + OFF_TIMESTAMP);
    }

    public static void writeTimestamp(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_TIMESTAMP, value);
    }

    /**
     * The accuracy of the timestamps.
     */
    public int timestampAccuracy() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TIMESTAMP_ACCURACY));
    }

    public static void writeTimestampAccuracy(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TIMESTAMP_ACCURACY, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, int targetSystem, int targetComponent,
            byte[] idOrMac, int status, int direction, int speedHorizontal, short speedVertical,
            int latitude, int longitude, float altitudeBarometric, float altitudeGeodetic,
            int heightReference, float height, int horizontalAccuracy, int verticalAccuracy,
            int barometerAccuracy, int speedAccuracy, float timestamp, int timestampAccuracy) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        int limit_idOrMac = Math.min(idOrMac.length, 20);
        ByteBuffer dst_idOrMac = buffer.duplicate();
        dst_idOrMac.position(offset + OFF_ID_OR_MAC);
        dst_idOrMac.put(idOrMac, 0, limit_idOrMac);
        buffer.put(offset + OFF_STATUS, (byte) status);
        buffer.putShort(offset + OFF_DIRECTION, (short) direction);
        buffer.putShort(offset + OFF_SPEED_HORIZONTAL, (short) speedHorizontal);
        buffer.putShort(offset + OFF_SPEED_VERTICAL, (short) speedVertical);
        buffer.putInt(offset + OFF_LATITUDE, (int) latitude);
        buffer.putInt(offset + OFF_LONGITUDE, (int) longitude);
        buffer.putFloat(offset + OFF_ALTITUDE_BAROMETRIC, altitudeBarometric);
        buffer.putFloat(offset + OFF_ALTITUDE_GEODETIC, altitudeGeodetic);
        buffer.put(offset + OFF_HEIGHT_REFERENCE, (byte) heightReference);
        buffer.putFloat(offset + OFF_HEIGHT, height);
        buffer.put(offset + OFF_HORIZONTAL_ACCURACY, (byte) horizontalAccuracy);
        buffer.put(offset + OFF_VERTICAL_ACCURACY, (byte) verticalAccuracy);
        buffer.put(offset + OFF_BAROMETER_ACCURACY, (byte) barometerAccuracy);
        buffer.put(offset + OFF_SPEED_ACCURACY, (byte) speedAccuracy);
        buffer.putFloat(offset + OFF_TIMESTAMP, timestamp);
        buffer.put(offset + OFF_TIMESTAMP_ACCURACY, (byte) timestampAccuracy);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.idOrMac, payload.status, payload.direction, payload.speedHorizontal, payload.speedVertical, payload.latitude, payload.longitude, payload.altitudeBarometric, payload.altitudeGeodetic, payload.heightReference, payload.height, payload.horizontalAccuracy, payload.verticalAccuracy, payload.barometerAccuracy, payload.speedAccuracy, payload.timestamp, payload.timestampAccuracy);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, byte[] idOrMac, int status,
            int direction, int speedHorizontal, short speedVertical, int latitude, int longitude,
            float altitudeBarometric, float altitudeGeodetic, int heightReference, float height,
            int horizontalAccuracy, int verticalAccuracy, int barometerAccuracy, int speedAccuracy,
            float timestamp, int timestampAccuracy) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, idOrMac, status, direction, speedHorizontal, speedVertical, latitude, longitude, altitudeBarometric, altitudeGeodetic, heightReference, height, horizontalAccuracy, verticalAccuracy, barometerAccuracy, speedAccuracy, timestamp, timestampAccuracy);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int targetSystem,
            int targetComponent, byte[] idOrMac, int status, int direction, int speedHorizontal,
            short speedVertical, int latitude, int longitude, float altitudeBarometric,
            float altitudeGeodetic, int heightReference, float height, int horizontalAccuracy,
            int verticalAccuracy, int barometerAccuracy, int speedAccuracy, float timestamp,
            int timestampAccuracy) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, idOrMac, status, direction, speedHorizontal, speedVertical, latitude, longitude, altitudeBarometric, altitudeGeodetic, heightReference, height, horizontalAccuracy, verticalAccuracy, barometerAccuracy, speedAccuracy, timestamp, timestampAccuracy);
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
        public int targetSystem;

        public int targetComponent;

        public byte[] idOrMac;

        public int status;

        public int direction;

        public int speedHorizontal;

        public short speedVertical;

        public int latitude;

        public int longitude;

        public float altitudeBarometric;

        public float altitudeGeodetic;

        public int heightReference;

        public float height;

        public int horizontalAccuracy;

        public int verticalAccuracy;

        public int barometerAccuracy;

        public int speedAccuracy;

        public float timestamp;

        public int timestampAccuracy;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.idOrMac = null;
            this.status = 0;
            this.direction = 0;
            this.speedHorizontal = 0;
            this.speedVertical = (short) 0;
            this.latitude = 0;
            this.longitude = 0;
            this.altitudeBarometric = 0f;
            this.altitudeGeodetic = 0f;
            this.heightReference = 0;
            this.height = 0f;
            this.horizontalAccuracy = 0;
            this.verticalAccuracy = 0;
            this.barometerAccuracy = 0;
            this.speedAccuracy = 0;
            this.timestamp = 0f;
            this.timestampAccuracy = 0;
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
