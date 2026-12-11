package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: TERRAIN_REPORT (ID: 136)
 * Streamed from drone to report progress of terrain map download (initiated by TERRAIN_REQUEST), or sent as a response to a TERRAIN_CHECK request. See terrain protocol docs: https://mavlink.io/en/services/terrain.html
 */
public final class TerrainReportView extends MavlinkView {
    public static final int ID = 136;

    public static final int CRC = 1;

    public static final int LENGTH_V1 = 22;

    public static final int LENGTH_V2 = 22;

    private static final int OFF_LAT = 0;

    private static final int OFF_LON = 4;

    private static final int OFF_SPACING = 16;

    private static final int OFF_TERRAIN_HEIGHT = 8;

    private static final int OFF_CURRENT_HEIGHT = 12;

    private static final int OFF_PENDING = 18;

    private static final int OFF_LOADED = 20;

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
     * grid spacing (zero if terrain at this location unavailable)
     */
    public int spacing() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SPACING));
    }

    public static void writeSpacing(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SPACING, (short) value);
    }

    /**
     * Terrain height MSL
     */
    public float terrainHeight() {
        return buffer.getFloat(offset + OFF_TERRAIN_HEIGHT);
    }

    public static void writeTerrainHeight(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_TERRAIN_HEIGHT, value);
    }

    /**
     * Current vehicle height above lat/lon terrain height
     */
    public float currentHeight() {
        return buffer.getFloat(offset + OFF_CURRENT_HEIGHT);
    }

    public static void writeCurrentHeight(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_CURRENT_HEIGHT, value);
    }

    /**
     * Number of 4x4 terrain blocks waiting to be received or read from disk
     */
    public int pending() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_PENDING));
    }

    public static void writePending(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_PENDING, (short) value);
    }

    /**
     * Number of 4x4 terrain blocks in memory
     */
    public int loaded() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_LOADED));
    }

    public static void writeLoaded(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_LOADED, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, int lat, int lon, int spacing,
            float terrainHeight, float currentHeight, int pending, int loaded) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putShort(offset + OFF_SPACING, (short) spacing);
        buffer.putFloat(offset + OFF_TERRAIN_HEIGHT, terrainHeight);
        buffer.putFloat(offset + OFF_CURRENT_HEIGHT, currentHeight);
        buffer.putShort(offset + OFF_PENDING, (short) pending);
        buffer.putShort(offset + OFF_LOADED, (short) loaded);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.lat, payload.lon, payload.spacing, payload.terrainHeight, payload.currentHeight, payload.pending, payload.loaded);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int lat, int lon, int spacing, float terrainHeight, float currentHeight,
            int pending, int loaded) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, lat, lon, spacing, terrainHeight, currentHeight, pending, loaded);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int lat, int lon,
            int spacing, float terrainHeight, float currentHeight, int pending, int loaded) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, lat, lon, spacing, terrainHeight, currentHeight, pending, loaded);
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
        public int lat;

        public int lon;

        public int spacing;

        public float terrainHeight;

        public float currentHeight;

        public int pending;

        public int loaded;

        public Payload reset() {
            this.lat = 0;
            this.lon = 0;
            this.spacing = 0;
            this.terrainHeight = 0f;
            this.currentHeight = 0f;
            this.pending = 0;
            this.loaded = 0;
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
