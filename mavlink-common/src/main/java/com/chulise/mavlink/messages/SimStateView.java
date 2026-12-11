package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: SIM_STATE (ID: 108)
 * Status of simulation environment, if used
 */
public final class SimStateView extends MavlinkView {
    public static final int ID = 108;

    public static final int CRC = 32;

    public static final int LENGTH_V1 = 84;

    public static final int LENGTH_V2 = 92;

    private static final int OFF_Q1 = 0;

    private static final int OFF_Q2 = 4;

    private static final int OFF_Q3 = 8;

    private static final int OFF_Q4 = 12;

    private static final int OFF_ROLL = 16;

    private static final int OFF_PITCH = 20;

    private static final int OFF_YAW = 24;

    private static final int OFF_XACC = 28;

    private static final int OFF_YACC = 32;

    private static final int OFF_ZACC = 36;

    private static final int OFF_XGYRO = 40;

    private static final int OFF_YGYRO = 44;

    private static final int OFF_ZGYRO = 48;

    private static final int OFF_LAT = 52;

    private static final int OFF_LON = 56;

    private static final int OFF_ALT = 60;

    private static final int OFF_STD_DEV_HORZ = 64;

    private static final int OFF_STD_DEV_VERT = 68;

    private static final int OFF_VN = 72;

    private static final int OFF_VE = 76;

    private static final int OFF_VD = 80;

    private static final int OFF_LAT_INT = 84;

    private static final int OFF_LON_INT = 88;

    /**
     * True attitude quaternion component 1, w (1 in null-rotation)
     */
    public float q1() {
        return buffer.getFloat(offset + OFF_Q1);
    }

    public static void writeQ1(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Q1, value);
    }

    /**
     * True attitude quaternion component 2, x (0 in null-rotation)
     */
    public float q2() {
        return buffer.getFloat(offset + OFF_Q2);
    }

    public static void writeQ2(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Q2, value);
    }

    /**
     * True attitude quaternion component 3, y (0 in null-rotation)
     */
    public float q3() {
        return buffer.getFloat(offset + OFF_Q3);
    }

    public static void writeQ3(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Q3, value);
    }

    /**
     * True attitude quaternion component 4, z (0 in null-rotation)
     */
    public float q4() {
        return buffer.getFloat(offset + OFF_Q4);
    }

    public static void writeQ4(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Q4, value);
    }

    /**
     * Attitude roll expressed as Euler angles, not recommended except for human-readable outputs
     */
    public float roll() {
        return buffer.getFloat(offset + OFF_ROLL);
    }

    public static void writeRoll(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLL, value);
    }

    /**
     * Attitude pitch expressed as Euler angles, not recommended except for human-readable outputs
     */
    public float pitch() {
        return buffer.getFloat(offset + OFF_PITCH);
    }

    public static void writePitch(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH, value);
    }

    /**
     * Attitude yaw expressed as Euler angles, not recommended except for human-readable outputs
     */
    public float yaw() {
        return buffer.getFloat(offset + OFF_YAW);
    }

    public static void writeYaw(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW, value);
    }

    /**
     * X acceleration
     */
    public float xacc() {
        return buffer.getFloat(offset + OFF_XACC);
    }

    public static void writeXacc(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_XACC, value);
    }

    /**
     * Y acceleration
     */
    public float yacc() {
        return buffer.getFloat(offset + OFF_YACC);
    }

    public static void writeYacc(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YACC, value);
    }

    /**
     * Z acceleration
     */
    public float zacc() {
        return buffer.getFloat(offset + OFF_ZACC);
    }

    public static void writeZacc(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ZACC, value);
    }

    /**
     * Angular speed around X axis
     */
    public float xgyro() {
        return buffer.getFloat(offset + OFF_XGYRO);
    }

    public static void writeXgyro(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_XGYRO, value);
    }

    /**
     * Angular speed around Y axis
     */
    public float ygyro() {
        return buffer.getFloat(offset + OFF_YGYRO);
    }

    public static void writeYgyro(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YGYRO, value);
    }

    /**
     * Angular speed around Z axis
     */
    public float zgyro() {
        return buffer.getFloat(offset + OFF_ZGYRO);
    }

    public static void writeZgyro(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ZGYRO, value);
    }

    /**
     * Latitude (lower precision). Both this and the lat_int field should be set.
     */
    public float lat() {
        return buffer.getFloat(offset + OFF_LAT);
    }

    public static void writeLat(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_LAT, value);
    }

    /**
     * Longitude (lower precision). Both this and the lon_int field should be set.
     */
    public float lon() {
        return buffer.getFloat(offset + OFF_LON);
    }

    public static void writeLon(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_LON, value);
    }

    /**
     * Altitude
     */
    public float alt() {
        return buffer.getFloat(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALT, value);
    }

    /**
     * Horizontal position standard deviation
     */
    public float stdDevHorz() {
        return buffer.getFloat(offset + OFF_STD_DEV_HORZ);
    }

    public static void writeStdDevHorz(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_STD_DEV_HORZ, value);
    }

    /**
     * Vertical position standard deviation
     */
    public float stdDevVert() {
        return buffer.getFloat(offset + OFF_STD_DEV_VERT);
    }

    public static void writeStdDevVert(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_STD_DEV_VERT, value);
    }

    /**
     * True velocity in north direction in earth-fixed NED frame
     */
    public float vn() {
        return buffer.getFloat(offset + OFF_VN);
    }

    public static void writeVn(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VN, value);
    }

    /**
     * True velocity in east direction in earth-fixed NED frame
     */
    public float ve() {
        return buffer.getFloat(offset + OFF_VE);
    }

    public static void writeVe(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VE, value);
    }

    /**
     * True velocity in down direction in earth-fixed NED frame
     */
    public float vd() {
        return buffer.getFloat(offset + OFF_VD);
    }

    public static void writeVd(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VD, value);
    }

    /**
     * Latitude (higher precision). If 0, recipients should use the lat field value (otherwise this field is preferred).
     */
    public int latInt() {
        return buffer.getInt(offset + OFF_LAT_INT);
    }

    public static void writeLatInt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT_INT, (int) value);
    }

    /**
     * Longitude (higher precision). If 0, recipients should use the lon field value (otherwise this field is preferred).
     */
    public int lonInt() {
        return buffer.getInt(offset + OFF_LON_INT);
    }

    public static void writeLonInt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON_INT, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, float q1, float q2, float q3, float q4,
            float roll, float pitch, float yaw, float xacc, float yacc, float zacc, float xgyro,
            float ygyro, float zgyro, float lat, float lon, float alt, float stdDevHorz,
            float stdDevVert, float vn, float ve, float vd, int latInt, int lonInt) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putFloat(offset + OFF_Q1, q1);
        buffer.putFloat(offset + OFF_Q2, q2);
        buffer.putFloat(offset + OFF_Q3, q3);
        buffer.putFloat(offset + OFF_Q4, q4);
        buffer.putFloat(offset + OFF_ROLL, roll);
        buffer.putFloat(offset + OFF_PITCH, pitch);
        buffer.putFloat(offset + OFF_YAW, yaw);
        buffer.putFloat(offset + OFF_XACC, xacc);
        buffer.putFloat(offset + OFF_YACC, yacc);
        buffer.putFloat(offset + OFF_ZACC, zacc);
        buffer.putFloat(offset + OFF_XGYRO, xgyro);
        buffer.putFloat(offset + OFF_YGYRO, ygyro);
        buffer.putFloat(offset + OFF_ZGYRO, zgyro);
        buffer.putFloat(offset + OFF_LAT, lat);
        buffer.putFloat(offset + OFF_LON, lon);
        buffer.putFloat(offset + OFF_ALT, alt);
        buffer.putFloat(offset + OFF_STD_DEV_HORZ, stdDevHorz);
        buffer.putFloat(offset + OFF_STD_DEV_VERT, stdDevVert);
        buffer.putFloat(offset + OFF_VN, vn);
        buffer.putFloat(offset + OFF_VE, ve);
        buffer.putFloat(offset + OFF_VD, vd);
        buffer.putInt(offset + OFF_LAT_INT, (int) latInt);
        buffer.putInt(offset + OFF_LON_INT, (int) lonInt);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.q1, payload.q2, payload.q3, payload.q4, payload.roll, payload.pitch, payload.yaw, payload.xacc, payload.yacc, payload.zacc, payload.xgyro, payload.ygyro, payload.zgyro, payload.lat, payload.lon, payload.alt, payload.stdDevHorz, payload.stdDevVert, payload.vn, payload.ve, payload.vd, payload.latInt, payload.lonInt);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, float q1, float q2, float q3, float q4, float roll, float pitch,
            float yaw, float xacc, float yacc, float zacc, float xgyro, float ygyro, float zgyro,
            float lat, float lon, float alt, float stdDevHorz, float stdDevVert, float vn, float ve,
            float vd, int latInt, int lonInt) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, q1, q2, q3, q4, roll, pitch, yaw, xacc, yacc, zacc, xgyro, ygyro, zgyro, lat, lon, alt, stdDevHorz, stdDevVert, vn, ve, vd, latInt, lonInt);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, float q1, float q2,
            float q3, float q4, float roll, float pitch, float yaw, float xacc, float yacc,
            float zacc, float xgyro, float ygyro, float zgyro, float lat, float lon, float alt,
            float stdDevHorz, float stdDevVert, float vn, float ve, float vd, int latInt,
            int lonInt) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, q1, q2, q3, q4, roll, pitch, yaw, xacc, yacc, zacc, xgyro, ygyro, zgyro, lat, lon, alt, stdDevHorz, stdDevVert, vn, ve, vd, latInt, lonInt);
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
        public float q1;

        public float q2;

        public float q3;

        public float q4;

        public float roll;

        public float pitch;

        public float yaw;

        public float xacc;

        public float yacc;

        public float zacc;

        public float xgyro;

        public float ygyro;

        public float zgyro;

        public float lat;

        public float lon;

        public float alt;

        public float stdDevHorz;

        public float stdDevVert;

        public float vn;

        public float ve;

        public float vd;

        public int latInt;

        public int lonInt;

        public Payload reset() {
            this.q1 = 0f;
            this.q2 = 0f;
            this.q3 = 0f;
            this.q4 = 0f;
            this.roll = 0f;
            this.pitch = 0f;
            this.yaw = 0f;
            this.xacc = 0f;
            this.yacc = 0f;
            this.zacc = 0f;
            this.xgyro = 0f;
            this.ygyro = 0f;
            this.zgyro = 0f;
            this.lat = 0f;
            this.lon = 0f;
            this.alt = 0f;
            this.stdDevHorz = 0f;
            this.stdDevVert = 0f;
            this.vn = 0f;
            this.ve = 0f;
            this.vd = 0f;
            this.latInt = 0;
            this.lonInt = 0;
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
