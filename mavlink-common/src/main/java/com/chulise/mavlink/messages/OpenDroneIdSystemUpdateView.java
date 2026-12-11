package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Integer;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: OPEN_DRONE_ID_SYSTEM_UPDATE (ID: 12919)
 * Update the data in the OPEN_DRONE_ID_SYSTEM message with new location information. This can be sent to update the location information for the operator when no other information in the SYSTEM message has changed. This message allows for efficient operation on radio links which have limited uplink bandwidth while meeting requirements for update frequency of the operator location.
 */
public final class OpenDroneIdSystemUpdateView extends MavlinkView {
    public static final int ID = 12919;

    public static final int CRC = 7;

    public static final int LENGTH_V1 = 18;

    public static final int LENGTH_V2 = 18;

    private static final int OFF_TARGET_SYSTEM = 16;

    private static final int OFF_TARGET_COMPONENT = 17;

    private static final int OFF_OPERATOR_LATITUDE = 0;

    private static final int OFF_OPERATOR_LONGITUDE = 4;

    private static final int OFF_OPERATOR_ALTITUDE_GEO = 8;

    private static final int OFF_TIMESTAMP = 12;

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
            int operatorLatitude, int operatorLongitude, float operatorAltitudeGeo,
            long timestamp) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.putInt(offset + OFF_OPERATOR_LATITUDE, (int) operatorLatitude);
        buffer.putInt(offset + OFF_OPERATOR_LONGITUDE, (int) operatorLongitude);
        buffer.putFloat(offset + OFF_OPERATOR_ALTITUDE_GEO, operatorAltitudeGeo);
        buffer.putInt(offset + OFF_TIMESTAMP, (int) timestamp);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.operatorLatitude, payload.operatorLongitude, payload.operatorAltitudeGeo, payload.timestamp);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, int operatorLatitude,
            int operatorLongitude, float operatorAltitudeGeo, long timestamp) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, operatorLatitude, operatorLongitude, operatorAltitudeGeo, timestamp);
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
            int targetComponent, int operatorLatitude, int operatorLongitude,
            float operatorAltitudeGeo, long timestamp) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, operatorLatitude, operatorLongitude, operatorAltitudeGeo, timestamp);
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

        public int operatorLatitude;

        public int operatorLongitude;

        public float operatorAltitudeGeo;

        public long timestamp;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.operatorLatitude = 0;
            this.operatorLongitude = 0;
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
