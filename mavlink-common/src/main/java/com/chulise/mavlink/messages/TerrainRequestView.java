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
 * MAVLink Message: TERRAIN_REQUEST (ID: 133)
 * Request for terrain data and terrain status. See terrain protocol docs: https://mavlink.io/en/services/terrain.html
 */
public final class TerrainRequestView extends MavlinkView {
    public static final int ID = 133;

    public static final int CRC = 6;

    public static final int LENGTH_V1 = 18;

    public static final int LENGTH_V2 = 18;

    private static final int OFF_LAT = 8;

    private static final int OFF_LON = 12;

    private static final int OFF_GRID_SPACING = 16;

    private static final int OFF_MASK = 0;

    /**
     * Latitude of SW corner of first grid
     */
    public int lat() {
        return buffer.getInt(offset + OFF_LAT);
    }

    public static void writeLat(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT, (int) value);
    }

    /**
     * Longitude of SW corner of first grid
     */
    public int lon() {
        return buffer.getInt(offset + OFF_LON);
    }

    public static void writeLon(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON, (int) value);
    }

    /**
     * Grid spacing
     */
    public int gridSpacing() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_GRID_SPACING));
    }

    public static void writeGridSpacing(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_GRID_SPACING, (short) value);
    }

    /**
     * Bitmask of requested 4x4 grids (row major 8x7 array of grids, 56 bits)
     */
    public long mask() {
        return buffer.getLong(offset + OFF_MASK);
    }

    public static void writeMask(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_MASK, value);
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
    public static int pack(ByteBuffer buffer, int offset, int lat, int lon, int gridSpacing,
            long mask) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putShort(offset + OFF_GRID_SPACING, (short) gridSpacing);
        buffer.putLong(offset + OFF_MASK, mask);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.lat, payload.lon, payload.gridSpacing, payload.mask);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int lat, int lon, int gridSpacing, long mask) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, lat, lon, gridSpacing, mask);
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
            int gridSpacing, long mask) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, lat, lon, gridSpacing, mask);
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

        public int gridSpacing;

        public long mask;

        public Payload reset() {
            this.lat = 0;
            this.lon = 0;
            this.gridSpacing = 0;
            this.mask = 0L;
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
