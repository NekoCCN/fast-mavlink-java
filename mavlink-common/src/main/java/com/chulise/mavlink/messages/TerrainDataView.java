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
 * MAVLink Message: TERRAIN_DATA (ID: 134)
 * Terrain data sent from GCS. The lat/lon and grid_spacing must be the same as a lat/lon from a TERRAIN_REQUEST. See terrain protocol docs: https://mavlink.io/en/services/terrain.html
 */
public final class TerrainDataView extends MavlinkView {
    public static final int ID = 134;

    public static final int CRC = 229;

    public static final int LENGTH_V1 = 43;

    public static final int LENGTH_V2 = 43;

    private static final int OFF_LAT = 0;

    private static final int OFF_LON = 4;

    private static final int OFF_GRID_SPACING = 8;

    private static final int OFF_GRIDBIT = 42;

    private static final int OFF_DATA = 10;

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
     * bit within the terrain request mask
     */
    public int gridbit() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GRIDBIT));
    }

    public static void writeGridbit(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GRIDBIT, (byte) value);
    }

    /**
     * Terrain data MSL
     */
    public short data(int index) {
        return buffer.getShort(offset + OFF_DATA + (index * 2));
    }

    public static void writeData(ByteBuffer buffer, int offset, short[] values) {
        int limit = Math.min(values.length, 16);
        for (int i = 0; i < limit; i++) {
            buffer.putShort(offset + OFF_DATA + (i * 2), (short) values[i]);
        }
    }

    public static void writeData(ByteBuffer buffer, int offset, int index, short value) {
        int addr = offset + OFF_DATA + (index * 2);
        buffer.putShort(addr, (short) value);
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
            int gridbit, short[] data) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putShort(offset + OFF_GRID_SPACING, (short) gridSpacing);
        buffer.put(offset + OFF_GRIDBIT, (byte) gridbit);
        int limit_data = Math.min(data.length, 16);
        for (int i = 0; i < limit_data; i++) {
            buffer.putShort(offset + OFF_DATA + (i * 2), (short) data[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.lat, payload.lon, payload.gridSpacing, payload.gridbit, payload.data);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int lat, int lon, int gridSpacing, int gridbit, short[] data) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, lat, lon, gridSpacing, gridbit, data);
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
            int gridSpacing, int gridbit, short[] data) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, lat, lon, gridSpacing, gridbit, data);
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

        public int gridbit;

        public short[] data;

        public Payload reset() {
            this.lat = 0;
            this.lon = 0;
            this.gridSpacing = 0;
            this.gridbit = 0;
            this.data = null;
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
