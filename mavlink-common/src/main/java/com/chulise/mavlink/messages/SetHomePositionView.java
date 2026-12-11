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
 * MAVLink Message: SET_HOME_POSITION (ID: 243)
 * Sets the home position.
 *         The home position is the default position that the system will return to and land on.
 *         The position is set automatically by the system during the takeoff (and may also be set using this message).
 *         The global and local positions encode the position in the respective coordinate frames, while the q parameter encodes the orientation of the surface.
 *         Under normal conditions it describes the heading and terrain slope, which can be used by the aircraft to adjust the approach.
 *         The approach 3D vector describes the point to which the system should fly in normal flight mode and then perform a landing sequence along the vector.
 *         Note: the current home position may be emitted in a HOME_POSITION message on request (using MAV_CMD_REQUEST_MESSAGE with param1=242).
 */
public final class SetHomePositionView extends MavlinkView {
    public static final int ID = 243;

    public static final int CRC = 85;

    public static final int LENGTH_V1 = 53;

    public static final int LENGTH_V2 = 61;

    private static final int OFF_TARGET_SYSTEM = 52;

    private static final int OFF_LATITUDE = 0;

    private static final int OFF_LONGITUDE = 4;

    private static final int OFF_ALTITUDE = 8;

    private static final int OFF_X = 12;

    private static final int OFF_Y = 16;

    private static final int OFF_Z = 20;

    private static final int OFF_Q = 24;

    private static final int OFF_APPROACH_X = 40;

    private static final int OFF_APPROACH_Y = 44;

    private static final int OFF_APPROACH_Z = 48;

    private static final int OFF_TIME_USEC = 53;

    /**
     * System ID.
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Latitude (WGS84)
     */
    public int latitude() {
        return buffer.getInt(offset + OFF_LATITUDE);
    }

    public static void writeLatitude(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LATITUDE, (int) value);
    }

    /**
     * Longitude (WGS84)
     */
    public int longitude() {
        return buffer.getInt(offset + OFF_LONGITUDE);
    }

    public static void writeLongitude(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LONGITUDE, (int) value);
    }

    /**
     * Altitude (MSL). Positive for up.
     */
    public int altitude() {
        return buffer.getInt(offset + OFF_ALTITUDE);
    }

    public static void writeAltitude(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALTITUDE, (int) value);
    }

    /**
     * Local X position of this position in the local coordinate frame (NED)
     */
    public float x() {
        return buffer.getFloat(offset + OFF_X);
    }

    public static void writeX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_X, value);
    }

    /**
     * Local Y position of this position in the local coordinate frame (NED)
     */
    public float y() {
        return buffer.getFloat(offset + OFF_Y);
    }

    public static void writeY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Y, value);
    }

    /**
     * Local Z position of this position in the local coordinate frame (NED: positive "down")
     */
    public float z() {
        return buffer.getFloat(offset + OFF_Z);
    }

    public static void writeZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Z, value);
    }

    /**
     * World to surface normal and heading transformation of the takeoff position. Used to indicate the heading and slope of the ground
     */
    public float q(int index) {
        return buffer.getFloat(offset + OFF_Q + (index * 4));
    }

    public static void writeQ(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), values[i]);
        }
    }

    public static void writeQ(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_Q + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Local X position of the end of the approach vector. Multicopters should set this position based on their takeoff path. Grass-landing fixed wing aircraft should set it the same way as multicopters. Runway-landing fixed wing aircraft should set it to the opposite direction of the takeoff, assuming the takeoff happened from the threshold / touchdown zone.
     */
    public float approachX() {
        return buffer.getFloat(offset + OFF_APPROACH_X);
    }

    public static void writeApproachX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_APPROACH_X, value);
    }

    /**
     * Local Y position of the end of the approach vector. Multicopters should set this position based on their takeoff path. Grass-landing fixed wing aircraft should set it the same way as multicopters. Runway-landing fixed wing aircraft should set it to the opposite direction of the takeoff, assuming the takeoff happened from the threshold / touchdown zone.
     */
    public float approachY() {
        return buffer.getFloat(offset + OFF_APPROACH_Y);
    }

    public static void writeApproachY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_APPROACH_Y, value);
    }

    /**
     * Local Z position of the end of the approach vector. Multicopters should set this position based on their takeoff path. Grass-landing fixed wing aircraft should set it the same way as multicopters. Runway-landing fixed wing aircraft should set it to the opposite direction of the takeoff, assuming the takeoff happened from the threshold / touchdown zone.
     */
    public float approachZ() {
        return buffer.getFloat(offset + OFF_APPROACH_Z);
    }

    public static void writeApproachZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_APPROACH_Z, value);
    }

    /**
     * Timestamp (UNIX Epoch time or time since system boot). The receiving end can infer timestamp format (since 1.1.1970 or since system boot) by checking for the magnitude of the number.
     */
    public long timeUsec() {
        return buffer.getLong(offset + OFF_TIME_USEC);
    }

    public static void writeTimeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_USEC, value);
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
    public static int pack(ByteBuffer buffer, int offset, int targetSystem, int latitude,
            int longitude, int altitude, float x, float y, float z, float[] q, float approachX,
            float approachY, float approachZ, long timeUsec) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.putInt(offset + OFF_LATITUDE, (int) latitude);
        buffer.putInt(offset + OFF_LONGITUDE, (int) longitude);
        buffer.putInt(offset + OFF_ALTITUDE, (int) altitude);
        buffer.putFloat(offset + OFF_X, x);
        buffer.putFloat(offset + OFF_Y, y);
        buffer.putFloat(offset + OFF_Z, z);
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.putFloat(offset + OFF_APPROACH_X, approachX);
        buffer.putFloat(offset + OFF_APPROACH_Y, approachY);
        buffer.putFloat(offset + OFF_APPROACH_Z, approachZ);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.latitude, payload.longitude, payload.altitude, payload.x, payload.y, payload.z, payload.q, payload.approachX, payload.approachY, payload.approachZ, payload.timeUsec);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int latitude, int longitude, int altitude, float x,
            float y, float z, float[] q, float approachX, float approachY, float approachZ,
            long timeUsec) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, latitude, longitude, altitude, x, y, z, q, approachX, approachY, approachZ, timeUsec);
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
            int latitude, int longitude, int altitude, float x, float y, float z, float[] q,
            float approachX, float approachY, float approachZ, long timeUsec) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, latitude, longitude, altitude, x, y, z, q, approachX, approachY, approachZ, timeUsec);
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

        public int latitude;

        public int longitude;

        public int altitude;

        public float x;

        public float y;

        public float z;

        public float[] q;

        public float approachX;

        public float approachY;

        public float approachZ;

        public long timeUsec;

        public Payload reset() {
            this.targetSystem = 0;
            this.latitude = 0;
            this.longitude = 0;
            this.altitude = 0;
            this.x = 0f;
            this.y = 0f;
            this.z = 0f;
            this.q = null;
            this.approachX = 0f;
            this.approachY = 0f;
            this.approachZ = 0f;
            this.timeUsec = 0L;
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
