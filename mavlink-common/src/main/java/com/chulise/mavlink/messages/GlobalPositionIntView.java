package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Integer;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: GLOBAL_POSITION_INT (ID: 33)
 * The filtered global position (e.g. fused GPS and accelerometers). The position is in GPS-frame (right-handed, Z-up). It is designed as scaled integer message since the resolution of float is not sufficient.
 */
public final class GlobalPositionIntView extends MavlinkView {
    public static final int ID = 33;

    public static final int CRC = 104;

    public static final int LENGTH_V1 = 28;

    public static final int LENGTH_V2 = 28;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_LAT = 4;

    private static final int OFF_LON = 8;

    private static final int OFF_ALT = 12;

    private static final int OFF_RELATIVE_ALT = 16;

    private static final int OFF_VX = 20;

    private static final int OFF_VY = 22;

    private static final int OFF_VZ = 24;

    private static final int OFF_HDG = 26;

    /**
     * Timestamp (time since system boot).
     */
    public long timeBootMs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIME_BOOT_MS));
    }

    public static void writeTimeBootMs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) value);
    }

    /**
     * Latitude, expressed
     */
    public int lat() {
        return buffer.getInt(offset + OFF_LAT);
    }

    public static void writeLat(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT, (int) value);
    }

    /**
     * Longitude, expressed
     */
    public int lon() {
        return buffer.getInt(offset + OFF_LON);
    }

    public static void writeLon(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON, (int) value);
    }

    /**
     * Altitude (MSL). Note that virtually all GPS modules provide both WGS84 and MSL.
     */
    public int alt() {
        return buffer.getInt(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALT, (int) value);
    }

    /**
     * Altitude above home
     */
    public int relativeAlt() {
        return buffer.getInt(offset + OFF_RELATIVE_ALT);
    }

    public static void writeRelativeAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_RELATIVE_ALT, (int) value);
    }

    /**
     * Ground X Speed (Latitude, positive north)
     */
    public short vx() {
        return buffer.getShort(offset + OFF_VX);
    }

    public static void writeVx(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VX, (short) value);
    }

    /**
     * Ground Y Speed (Longitude, positive east)
     */
    public short vy() {
        return buffer.getShort(offset + OFF_VY);
    }

    public static void writeVy(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VY, (short) value);
    }

    /**
     * Ground Z Speed (Altitude, positive down)
     */
    public short vz() {
        return buffer.getShort(offset + OFF_VZ);
    }

    public static void writeVz(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VZ, (short) value);
    }

    /**
     * Vehicle heading (yaw angle), 0.0..359.99 degrees. If unknown, set to: UINT16_MAX
     */
    public int hdg() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_HDG));
    }

    public static void writeHdg(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_HDG, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int lat, int lon,
            int alt, int relativeAlt, short vx, short vy, short vz, int hdg) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putInt(offset + OFF_ALT, (int) alt);
        buffer.putInt(offset + OFF_RELATIVE_ALT, (int) relativeAlt);
        buffer.putShort(offset + OFF_VX, (short) vx);
        buffer.putShort(offset + OFF_VY, (short) vy);
        buffer.putShort(offset + OFF_VZ, (short) vz);
        buffer.putShort(offset + OFF_HDG, (short) hdg);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.lat, payload.lon, payload.alt, payload.relativeAlt, payload.vx, payload.vy, payload.vz, payload.hdg);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int lat, int lon, int alt, int relativeAlt, short vx,
            short vy, short vz, int hdg) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, lat, lon, alt, relativeAlt, vx, vy, vz, hdg);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeBootMs,
            int lat, int lon, int alt, int relativeAlt, short vx, short vy, short vz, int hdg) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, lat, lon, alt, relativeAlt, vx, vy, vz, hdg);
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
        public long timeBootMs;

        public int lat;

        public int lon;

        public int alt;

        public int relativeAlt;

        public short vx;

        public short vy;

        public short vz;

        public int hdg;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.lat = 0;
            this.lon = 0;
            this.alt = 0;
            this.relativeAlt = 0;
            this.vx = (short) 0;
            this.vy = (short) 0;
            this.vz = (short) 0;
            this.hdg = 0;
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
