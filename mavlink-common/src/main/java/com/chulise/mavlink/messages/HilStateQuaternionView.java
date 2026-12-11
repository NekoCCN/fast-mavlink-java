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
 * MAVLink Message: HIL_STATE_QUATERNION (ID: 115)
 * Sent from simulation to autopilot, avoids in contrast to HIL_STATE singularities. This packet is useful for high throughput applications such as hardware in the loop simulations.
 */
public final class HilStateQuaternionView extends MavlinkView {
    public static final int ID = 115;

    public static final int CRC = 4;

    public static final int LENGTH_V1 = 64;

    public static final int LENGTH_V2 = 64;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_ATTITUDE_QUATERNION = 8;

    private static final int OFF_ROLLSPEED = 24;

    private static final int OFF_PITCHSPEED = 28;

    private static final int OFF_YAWSPEED = 32;

    private static final int OFF_LAT = 36;

    private static final int OFF_LON = 40;

    private static final int OFF_ALT = 44;

    private static final int OFF_VX = 48;

    private static final int OFF_VY = 50;

    private static final int OFF_VZ = 52;

    private static final int OFF_IND_AIRSPEED = 54;

    private static final int OFF_TRUE_AIRSPEED = 56;

    private static final int OFF_XACC = 58;

    private static final int OFF_YACC = 60;

    private static final int OFF_ZACC = 62;

    /**
     * Timestamp (UNIX Epoch time or time since system boot). The receiving end can infer timestamp format (since 1.1.1970 or since system boot) by checking for the magnitude of the number.
     */
    public long timeUsec() {
        return buffer.getLong(offset + OFF_TIME_USEC);
    }

    public static void writeTimeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_USEC, value);
    }

    /**
     * Vehicle attitude expressed as normalized quaternion in w, x, y, z order (with 1 0 0 0 being the null-rotation)
     */
    public float attitudeQuaternion(int index) {
        return buffer.getFloat(offset + OFF_ATTITUDE_QUATERNION + (index * 4));
    }

    public static void writeAttitudeQuaternion(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_ATTITUDE_QUATERNION + (i * 4), values[i]);
        }
    }

    public static void writeAttitudeQuaternion(ByteBuffer buffer, int offset, int index,
            float value) {
        int addr = offset + OFF_ATTITUDE_QUATERNION + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Body frame roll / phi angular speed
     */
    public float rollspeed() {
        return buffer.getFloat(offset + OFF_ROLLSPEED);
    }

    public static void writeRollspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLLSPEED, value);
    }

    /**
     * Body frame pitch / theta angular speed
     */
    public float pitchspeed() {
        return buffer.getFloat(offset + OFF_PITCHSPEED);
    }

    public static void writePitchspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCHSPEED, value);
    }

    /**
     * Body frame yaw / psi angular speed
     */
    public float yawspeed() {
        return buffer.getFloat(offset + OFF_YAWSPEED);
    }

    public static void writeYawspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAWSPEED, value);
    }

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
     * Altitude
     */
    public int alt() {
        return buffer.getInt(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ALT, (int) value);
    }

    /**
     * Ground X Speed (Latitude)
     */
    public short vx() {
        return buffer.getShort(offset + OFF_VX);
    }

    public static void writeVx(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VX, (short) value);
    }

    /**
     * Ground Y Speed (Longitude)
     */
    public short vy() {
        return buffer.getShort(offset + OFF_VY);
    }

    public static void writeVy(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VY, (short) value);
    }

    /**
     * Ground Z Speed (Altitude)
     */
    public short vz() {
        return buffer.getShort(offset + OFF_VZ);
    }

    public static void writeVz(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_VZ, (short) value);
    }

    /**
     * Indicated airspeed
     */
    public int indAirspeed() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_IND_AIRSPEED));
    }

    public static void writeIndAirspeed(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_IND_AIRSPEED, (short) value);
    }

    /**
     * True airspeed
     */
    public int trueAirspeed() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_TRUE_AIRSPEED));
    }

    public static void writeTrueAirspeed(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_TRUE_AIRSPEED, (short) value);
    }

    /**
     * X acceleration
     */
    public short xacc() {
        return buffer.getShort(offset + OFF_XACC);
    }

    public static void writeXacc(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_XACC, (short) value);
    }

    /**
     * Y acceleration
     */
    public short yacc() {
        return buffer.getShort(offset + OFF_YACC);
    }

    public static void writeYacc(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_YACC, (short) value);
    }

    /**
     * Z acceleration
     */
    public short zacc() {
        return buffer.getShort(offset + OFF_ZACC);
    }

    public static void writeZacc(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_ZACC, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, float[] attitudeQuaternion,
            float rollspeed, float pitchspeed, float yawspeed, int lat, int lon, int alt, short vx,
            short vy, short vz, int indAirspeed, int trueAirspeed, short xacc, short yacc,
            short zacc) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        int limit_attitudeQuaternion = Math.min(attitudeQuaternion.length, 4);
        for (int i = 0; i < limit_attitudeQuaternion; i++) {
            buffer.putFloat(offset + OFF_ATTITUDE_QUATERNION + (i * 4), attitudeQuaternion[i]);
        }
        buffer.putFloat(offset + OFF_ROLLSPEED, rollspeed);
        buffer.putFloat(offset + OFF_PITCHSPEED, pitchspeed);
        buffer.putFloat(offset + OFF_YAWSPEED, yawspeed);
        buffer.putInt(offset + OFF_LAT, (int) lat);
        buffer.putInt(offset + OFF_LON, (int) lon);
        buffer.putInt(offset + OFF_ALT, (int) alt);
        buffer.putShort(offset + OFF_VX, (short) vx);
        buffer.putShort(offset + OFF_VY, (short) vy);
        buffer.putShort(offset + OFF_VZ, (short) vz);
        buffer.putShort(offset + OFF_IND_AIRSPEED, (short) indAirspeed);
        buffer.putShort(offset + OFF_TRUE_AIRSPEED, (short) trueAirspeed);
        buffer.putShort(offset + OFF_XACC, (short) xacc);
        buffer.putShort(offset + OFF_YACC, (short) yacc);
        buffer.putShort(offset + OFF_ZACC, (short) zacc);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.attitudeQuaternion, payload.rollspeed, payload.pitchspeed, payload.yawspeed, payload.lat, payload.lon, payload.alt, payload.vx, payload.vy, payload.vz, payload.indAirspeed, payload.trueAirspeed, payload.xacc, payload.yacc, payload.zacc);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, float[] attitudeQuaternion, float rollspeed,
            float pitchspeed, float yawspeed, int lat, int lon, int alt, short vx, short vy,
            short vz, int indAirspeed, int trueAirspeed, short xacc, short yacc, short zacc) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, attitudeQuaternion, rollspeed, pitchspeed, yawspeed, lat, lon, alt, vx, vy, vz, indAirspeed, trueAirspeed, xacc, yacc, zacc);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeUsec,
            float[] attitudeQuaternion, float rollspeed, float pitchspeed, float yawspeed, int lat,
            int lon, int alt, short vx, short vy, short vz, int indAirspeed, int trueAirspeed,
            short xacc, short yacc, short zacc) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, attitudeQuaternion, rollspeed, pitchspeed, yawspeed, lat, lon, alt, vx, vy, vz, indAirspeed, trueAirspeed, xacc, yacc, zacc);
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
        public long timeUsec;

        public float[] attitudeQuaternion;

        public float rollspeed;

        public float pitchspeed;

        public float yawspeed;

        public int lat;

        public int lon;

        public int alt;

        public short vx;

        public short vy;

        public short vz;

        public int indAirspeed;

        public int trueAirspeed;

        public short xacc;

        public short yacc;

        public short zacc;

        public Payload reset() {
            this.timeUsec = 0L;
            this.attitudeQuaternion = null;
            this.rollspeed = 0f;
            this.pitchspeed = 0f;
            this.yawspeed = 0f;
            this.lat = 0;
            this.lon = 0;
            this.alt = 0;
            this.vx = (short) 0;
            this.vy = (short) 0;
            this.vz = (short) 0;
            this.indAirspeed = 0;
            this.trueAirspeed = 0;
            this.xacc = (short) 0;
            this.yacc = (short) 0;
            this.zacc = (short) 0;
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
