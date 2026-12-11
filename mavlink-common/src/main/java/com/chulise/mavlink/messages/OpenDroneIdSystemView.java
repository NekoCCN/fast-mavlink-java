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
 * MAVLink Message: OPEN_DRONE_ID_SYSTEM (ID: 12904)
 * Data for filling the OpenDroneID System message. The System Message contains general system information including the operator location/altitude and possible aircraft group and/or category/class information.
 */
public final class OpenDroneIdSystemView extends MavlinkView {
    public static final int ID = 12904;

    public static final int CRC = 77;

    public static final int LENGTH_V1 = 54;

    public static final int LENGTH_V2 = 54;

    private static final int OFF_TARGET_SYSTEM = 28;

    private static final int OFF_TARGET_COMPONENT = 29;

    private static final int OFF_ID_OR_MAC = 30;

    private static final int OFF_OPERATOR_LOCATION_TYPE = 50;

    private static final int OFF_CLASSIFICATION_TYPE = 51;

    private static final int OFF_OPERATOR_LATITUDE = 0;

    private static final int OFF_OPERATOR_LONGITUDE = 4;

    private static final int OFF_AREA_COUNT = 24;

    private static final int OFF_AREA_RADIUS = 26;

    private static final int OFF_AREA_CEILING = 8;

    private static final int OFF_AREA_FLOOR = 12;

    private static final int OFF_CATEGORY_EU = 52;

    private static final int OFF_CLASS_EU = 53;

    private static final int OFF_OPERATOR_ALTITUDE_GEO = 16;

    private static final int OFF_TIMESTAMP = 20;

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
     * Specifies the operator location type.
     */
    public int operatorLocationType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_OPERATOR_LOCATION_TYPE));
    }

    public static void writeOperatorLocationType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_OPERATOR_LOCATION_TYPE, (byte) value);
    }

    /**
     * Specifies the classification type of the UA.
     */
    public int classificationType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CLASSIFICATION_TYPE));
    }

    public static void writeClassificationType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CLASSIFICATION_TYPE, (byte) value);
    }

    /**
     * Latitude of the operator. If unknown: 0 (both Lat/Lon).
     */
    public int operatorLatitude() {
        return buffer.getInt(offset + OFF_OPERATOR_LATITUDE);
    }

    public static void writeOperatorLatitude(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_OPERATOR_LATITUDE, (int) value);
    }

    /**
     * Longitude of the operator. If unknown: 0 (both Lat/Lon).
     */
    public int operatorLongitude() {
        return buffer.getInt(offset + OFF_OPERATOR_LONGITUDE);
    }

    public static void writeOperatorLongitude(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_OPERATOR_LONGITUDE, (int) value);
    }

    /**
     * Number of aircraft in the area, group or formation (default 1). Used only for swarms/multiple UA.
     */
    public int areaCount() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_AREA_COUNT));
    }

    public static void writeAreaCount(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_AREA_COUNT, (short) value);
    }

    /**
     * Radius of the cylindrical area of the group or formation (default 0). Used only for swarms/multiple UA.
     */
    public int areaRadius() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_AREA_RADIUS));
    }

    public static void writeAreaRadius(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_AREA_RADIUS, (short) value);
    }

    /**
     * Area Operations Ceiling relative to WGS84. If unknown: -1000 m. Used only for swarms/multiple UA.
     */
    public float areaCeiling() {
        return buffer.getFloat(offset + OFF_AREA_CEILING);
    }

    public static void writeAreaCeiling(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AREA_CEILING, value);
    }

    /**
     * Area Operations Floor relative to WGS84. If unknown: -1000 m. Used only for swarms/multiple UA.
     */
    public float areaFloor() {
        return buffer.getFloat(offset + OFF_AREA_FLOOR);
    }

    public static void writeAreaFloor(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AREA_FLOOR, value);
    }

    /**
     * When classification_type is MAV_ODID_CLASSIFICATION_TYPE_EU, specifies the category of the UA.
     */
    public int categoryEu() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CATEGORY_EU));
    }

    public static void writeCategoryEu(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CATEGORY_EU, (byte) value);
    }

    /**
     * When classification_type is MAV_ODID_CLASSIFICATION_TYPE_EU, specifies the class of the UA.
     */
    public int classEu() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CLASS_EU));
    }

    public static void writeClassEu(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CLASS_EU, (byte) value);
    }

    /**
     * Geodetic altitude of the operator relative to WGS84. If unknown: -1000 m.
     */
    public float operatorAltitudeGeo() {
        return buffer.getFloat(offset + OFF_OPERATOR_ALTITUDE_GEO);
    }

    public static void writeOperatorAltitudeGeo(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_OPERATOR_ALTITUDE_GEO, value);
    }

    /**
     * 32 bit Unix Timestamp in seconds since 00:00:00 01/01/2019.
     */
    public long timestamp() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIMESTAMP));
    }

    public static void writeTimestamp(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIMESTAMP, (int) value);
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
            byte[] idOrMac, int operatorLocationType, int classificationType, int operatorLatitude,
            int operatorLongitude, int areaCount, int areaRadius, float areaCeiling,
            float areaFloor, int categoryEu, int classEu, float operatorAltitudeGeo,
            long timestamp) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        int limit_idOrMac = Math.min(idOrMac.length, 20);
        ByteBuffer dst_idOrMac = buffer.duplicate();
        dst_idOrMac.position(offset + OFF_ID_OR_MAC);
        dst_idOrMac.put(idOrMac, 0, limit_idOrMac);
        buffer.put(offset + OFF_OPERATOR_LOCATION_TYPE, (byte) operatorLocationType);
        buffer.put(offset + OFF_CLASSIFICATION_TYPE, (byte) classificationType);
        buffer.putInt(offset + OFF_OPERATOR_LATITUDE, (int) operatorLatitude);
        buffer.putInt(offset + OFF_OPERATOR_LONGITUDE, (int) operatorLongitude);
        buffer.putShort(offset + OFF_AREA_COUNT, (short) areaCount);
        buffer.putShort(offset + OFF_AREA_RADIUS, (short) areaRadius);
        buffer.putFloat(offset + OFF_AREA_CEILING, areaCeiling);
        buffer.putFloat(offset + OFF_AREA_FLOOR, areaFloor);
        buffer.put(offset + OFF_CATEGORY_EU, (byte) categoryEu);
        buffer.put(offset + OFF_CLASS_EU, (byte) classEu);
        buffer.putFloat(offset + OFF_OPERATOR_ALTITUDE_GEO, operatorAltitudeGeo);
        buffer.putInt(offset + OFF_TIMESTAMP, (int) timestamp);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.idOrMac, payload.operatorLocationType, payload.classificationType, payload.operatorLatitude, payload.operatorLongitude, payload.areaCount, payload.areaRadius, payload.areaCeiling, payload.areaFloor, payload.categoryEu, payload.classEu, payload.operatorAltitudeGeo, payload.timestamp);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, byte[] idOrMac,
            int operatorLocationType, int classificationType, int operatorLatitude,
            int operatorLongitude, int areaCount, int areaRadius, float areaCeiling,
            float areaFloor, int categoryEu, int classEu, float operatorAltitudeGeo,
            long timestamp) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, idOrMac, operatorLocationType, classificationType, operatorLatitude, operatorLongitude, areaCount, areaRadius, areaCeiling, areaFloor, categoryEu, classEu, operatorAltitudeGeo, timestamp);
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
            int targetComponent, byte[] idOrMac, int operatorLocationType, int classificationType,
            int operatorLatitude, int operatorLongitude, int areaCount, int areaRadius,
            float areaCeiling, float areaFloor, int categoryEu, int classEu,
            float operatorAltitudeGeo, long timestamp) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, idOrMac, operatorLocationType, classificationType, operatorLatitude, operatorLongitude, areaCount, areaRadius, areaCeiling, areaFloor, categoryEu, classEu, operatorAltitudeGeo, timestamp);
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

        public int operatorLocationType;

        public int classificationType;

        public int operatorLatitude;

        public int operatorLongitude;

        public int areaCount;

        public int areaRadius;

        public float areaCeiling;

        public float areaFloor;

        public int categoryEu;

        public int classEu;

        public float operatorAltitudeGeo;

        public long timestamp;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.idOrMac = null;
            this.operatorLocationType = 0;
            this.classificationType = 0;
            this.operatorLatitude = 0;
            this.operatorLongitude = 0;
            this.areaCount = 0;
            this.areaRadius = 0;
            this.areaCeiling = 0f;
            this.areaFloor = 0f;
            this.categoryEu = 0;
            this.classEu = 0;
            this.operatorAltitudeGeo = 0f;
            this.timestamp = 0L;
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
