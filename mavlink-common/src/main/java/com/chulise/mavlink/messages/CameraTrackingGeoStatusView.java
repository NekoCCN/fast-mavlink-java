package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: CAMERA_TRACKING_GEO_STATUS (ID: 276)
 * Camera tracking status, sent while in active tracking. Use MAV_CMD_SET_MESSAGE_INTERVAL to define message interval.
 */
public final class CameraTrackingGeoStatusView extends MavlinkView {
    public static final int ID = 276;

    public static final int CRC = 18;

    public static final int LENGTH_V1 = 49;

    public static final int LENGTH_V2 = 50;

    private static final int OFF_TRACKING_STATUS = 48;

    private static final int OFF_LAT = 0;

    private static final int OFF_LON = 4;

    private static final int OFF_ALT = 8;

    private static final int OFF_H_ACC = 12;

    private static final int OFF_V_ACC = 16;

    private static final int OFF_VEL_N = 20;

    private static final int OFF_VEL_E = 24;

    private static final int OFF_VEL_D = 28;

    private static final int OFF_VEL_ACC = 32;

    private static final int OFF_DIST = 36;

    private static final int OFF_HDG = 40;

    private static final int OFF_HDG_ACC = 44;

    private static final int OFF_CAMERA_DEVICE_ID = 49;

    /**
     * Current tracking status
     */
    public int trackingStatus() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TRACKING_STATUS));
    }

    public static void writeTrackingStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TRACKING_STATUS, (byte) value);
    }

    /**
     * Latitude of tracked object
     */
    public int lat() {
        return buffer.getInt(offset + OFF_LAT);
    }

    public static void writeLat(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAT, (int) value);
    }

    /**
     * Longitude of tracked object
     */
    public int lon() {
        return buffer.getInt(offset + OFF_LON);
    }

    public static void writeLon(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LON, (int) value);
    }

    /**
     * Altitude of tracked object(AMSL, WGS84)
     */
    public float alt() {
        return buffer.getFloat(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALT, value);
    }

    /**
     * Horizontal accuracy. NAN if unknown
     */
    public float hAcc() {
        return buffer.getFloat(offset + OFF_H_ACC);
    }

    public static void writeHAcc(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_H_ACC, value);
    }

    /**
     * Vertical accuracy. NAN if unknown
     */
    public float vAcc() {
        return buffer.getFloat(offset + OFF_V_ACC);
    }

    public static void writeVAcc(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_V_ACC, value);
    }

    /**
     * North velocity of tracked object. NAN if unknown
     */
    public float velN() {
        return buffer.getFloat(offset + OFF_VEL_N);
    }

    public static void writeVelN(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VEL_N, value);
    }

    /**
     * East velocity of tracked object. NAN if unknown
     */
    public float velE() {
        return buffer.getFloat(offset + OFF_VEL_E);
    }

    public static void writeVelE(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VEL_E, value);
    }

    /**
     * Down velocity of tracked object. NAN if unknown
     */
    public float velD() {
        return buffer.getFloat(offset + OFF_VEL_D);
    }

    public static void writeVelD(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VEL_D, value);
    }

    /**
     * Velocity accuracy. NAN if unknown
     */
    public float velAcc() {
        return buffer.getFloat(offset + OFF_VEL_ACC);
    }

    public static void writeVelAcc(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VEL_ACC, value);
    }

    /**
     * Distance between camera and tracked object. NAN if unknown
     */
    public float dist() {
        return buffer.getFloat(offset + OFF_DIST);
    }

    public static void writeDist(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DIST, value);
    }

    /**
     * Heading in radians, in NED. NAN if unknown
     */
    public float hdg() {
        return buffer.getFloat(offset + OFF_HDG);
    }

    public static void writeHdg(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_HDG, value);
    }

    /**
     * Accuracy of heading, in NED. NAN if unknown
     */
    public float hdgAcc() {
        return buffer.getFloat(offset + OFF_HDG_ACC);
    }

    public static void writeHdgAcc(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_HDG_ACC, value);
    }

    /**
     * Camera id of a non-MAVLink camera attached to an autopilot (1-6).  0 if the component is a MAVLink camera (with its own component id).
     */
    public int cameraDeviceId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CAMERA_DEVICE_ID));
    }

    public static void writeCameraDeviceId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, int trackingStatus, int lat, int lon,
            float alt, float hAcc, float vAcc, float velN, float velE, float velD, float velAcc,
            float dist, float hdg, float hdgAcc, int cameraDeviceId) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TRACKING_STATUS, (byte) trackingStatus);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putFloat(offset + OFF_ALT, alt);
        buffer.putFloat(offset + OFF_H_ACC, hAcc);
        buffer.putFloat(offset + OFF_V_ACC, vAcc);
        buffer.putFloat(offset + OFF_VEL_N, velN);
        buffer.putFloat(offset + OFF_VEL_E, velE);
        buffer.putFloat(offset + OFF_VEL_D, velD);
        buffer.putFloat(offset + OFF_VEL_ACC, velAcc);
        buffer.putFloat(offset + OFF_DIST, dist);
        buffer.putFloat(offset + OFF_HDG, hdg);
        buffer.putFloat(offset + OFF_HDG_ACC, hdgAcc);
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) cameraDeviceId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.trackingStatus, payload.lat, payload.lon, payload.alt, payload.hAcc, payload.vAcc, payload.velN, payload.velE, payload.velD, payload.velAcc, payload.dist, payload.hdg, payload.hdgAcc, payload.cameraDeviceId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int trackingStatus, int lat, int lon, float alt, float hAcc, float vAcc,
            float velN, float velE, float velD, float velAcc, float dist, float hdg, float hdgAcc,
            int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, trackingStatus, lat, lon, alt, hAcc, vAcc, velN, velE, velD, velAcc, dist, hdg, hdgAcc, cameraDeviceId);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int trackingStatus,
            int lat, int lon, float alt, float hAcc, float vAcc, float velN, float velE, float velD,
            float velAcc, float dist, float hdg, float hdgAcc, int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, trackingStatus, lat, lon, alt, hAcc, vAcc, velN, velE, velD, velAcc, dist, hdg, hdgAcc, cameraDeviceId);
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
        public int trackingStatus;

        public int lat;

        public int lon;

        public float alt;

        public float hAcc;

        public float vAcc;

        public float velN;

        public float velE;

        public float velD;

        public float velAcc;

        public float dist;

        public float hdg;

        public float hdgAcc;

        public int cameraDeviceId;

        public Payload reset() {
            this.trackingStatus = 0;
            this.lat = 0;
            this.lon = 0;
            this.alt = 0f;
            this.hAcc = 0f;
            this.vAcc = 0f;
            this.velN = 0f;
            this.velE = 0f;
            this.velD = 0f;
            this.velAcc = 0f;
            this.dist = 0f;
            this.hdg = 0f;
            this.hdgAcc = 0f;
            this.cameraDeviceId = 0;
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
