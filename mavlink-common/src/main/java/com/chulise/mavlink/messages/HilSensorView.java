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
 * MAVLink Message: HIL_SENSOR (ID: 107)
 * The IMU readings in SI units in NED body frame
 */
public final class HilSensorView extends MavlinkView {
    public static final int ID = 107;

    public static final int CRC = 108;

    public static final int LENGTH_V1 = 64;

    public static final int LENGTH_V2 = 65;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_XACC = 8;

    private static final int OFF_YACC = 12;

    private static final int OFF_ZACC = 16;

    private static final int OFF_XGYRO = 20;

    private static final int OFF_YGYRO = 24;

    private static final int OFF_ZGYRO = 28;

    private static final int OFF_XMAG = 32;

    private static final int OFF_YMAG = 36;

    private static final int OFF_ZMAG = 40;

    private static final int OFF_ABS_PRESSURE = 44;

    private static final int OFF_DIFF_PRESSURE = 48;

    private static final int OFF_PRESSURE_ALT = 52;

    private static final int OFF_TEMPERATURE = 56;

    private static final int OFF_FIELDS_UPDATED = 60;

    private static final int OFF_ID = 64;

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
     * Angular speed around X axis in body frame
     */
    public float xgyro() {
        return buffer.getFloat(offset + OFF_XGYRO);
    }

    public static void writeXgyro(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_XGYRO, value);
    }

    /**
     * Angular speed around Y axis in body frame
     */
    public float ygyro() {
        return buffer.getFloat(offset + OFF_YGYRO);
    }

    public static void writeYgyro(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YGYRO, value);
    }

    /**
     * Angular speed around Z axis in body frame
     */
    public float zgyro() {
        return buffer.getFloat(offset + OFF_ZGYRO);
    }

    public static void writeZgyro(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ZGYRO, value);
    }

    /**
     * X Magnetic field
     */
    public float xmag() {
        return buffer.getFloat(offset + OFF_XMAG);
    }

    public static void writeXmag(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_XMAG, value);
    }

    /**
     * Y Magnetic field
     */
    public float ymag() {
        return buffer.getFloat(offset + OFF_YMAG);
    }

    public static void writeYmag(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YMAG, value);
    }

    /**
     * Z Magnetic field
     */
    public float zmag() {
        return buffer.getFloat(offset + OFF_ZMAG);
    }

    public static void writeZmag(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ZMAG, value);
    }

    /**
     * Absolute pressure
     */
    public float absPressure() {
        return buffer.getFloat(offset + OFF_ABS_PRESSURE);
    }

    public static void writeAbsPressure(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ABS_PRESSURE, value);
    }

    /**
     * Differential pressure (airspeed)
     */
    public float diffPressure() {
        return buffer.getFloat(offset + OFF_DIFF_PRESSURE);
    }

    public static void writeDiffPressure(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DIFF_PRESSURE, value);
    }

    /**
     * Altitude calculated from pressure
     */
    public float pressureAlt() {
        return buffer.getFloat(offset + OFF_PRESSURE_ALT);
    }

    public static void writePressureAlt(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PRESSURE_ALT, value);
    }

    /**
     * Temperature
     */
    public float temperature() {
        return buffer.getFloat(offset + OFF_TEMPERATURE);
    }

    public static void writeTemperature(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_TEMPERATURE, value);
    }

    /**
     * Bitmap for fields that have updated since last message
     */
    public long fieldsUpdated() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FIELDS_UPDATED));
    }

    public static void writeFieldsUpdated(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FIELDS_UPDATED, (int) value);
    }

    /**
     * Sensor ID (zero indexed). Used for multiple sensor inputs
     */
    public int id() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ID, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, float xacc, float yacc,
            float zacc, float xgyro, float ygyro, float zgyro, float xmag, float ymag, float zmag,
            float absPressure, float diffPressure, float pressureAlt, float temperature,
            long fieldsUpdated, int id) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putFloat(offset + OFF_XACC, xacc);
        buffer.putFloat(offset + OFF_YACC, yacc);
        buffer.putFloat(offset + OFF_ZACC, zacc);
        buffer.putFloat(offset + OFF_XGYRO, xgyro);
        buffer.putFloat(offset + OFF_YGYRO, ygyro);
        buffer.putFloat(offset + OFF_ZGYRO, zgyro);
        buffer.putFloat(offset + OFF_XMAG, xmag);
        buffer.putFloat(offset + OFF_YMAG, ymag);
        buffer.putFloat(offset + OFF_ZMAG, zmag);
        buffer.putFloat(offset + OFF_ABS_PRESSURE, absPressure);
        buffer.putFloat(offset + OFF_DIFF_PRESSURE, diffPressure);
        buffer.putFloat(offset + OFF_PRESSURE_ALT, pressureAlt);
        buffer.putFloat(offset + OFF_TEMPERATURE, temperature);
        buffer.putInt(offset + OFF_FIELDS_UPDATED, (int) fieldsUpdated);
        buffer.put(offset + OFF_ID, (byte) id);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.xacc, payload.yacc, payload.zacc, payload.xgyro, payload.ygyro, payload.zgyro, payload.xmag, payload.ymag, payload.zmag, payload.absPressure, payload.diffPressure, payload.pressureAlt, payload.temperature, payload.fieldsUpdated, payload.id);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, float xacc, float yacc, float zacc, float xgyro,
            float ygyro, float zgyro, float xmag, float ymag, float zmag, float absPressure,
            float diffPressure, float pressureAlt, float temperature, long fieldsUpdated, int id) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, xacc, yacc, zacc, xgyro, ygyro, zgyro, xmag, ymag, zmag, absPressure, diffPressure, pressureAlt, temperature, fieldsUpdated, id);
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
            float xacc, float yacc, float zacc, float xgyro, float ygyro, float zgyro, float xmag,
            float ymag, float zmag, float absPressure, float diffPressure, float pressureAlt,
            float temperature, long fieldsUpdated, int id) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, xacc, yacc, zacc, xgyro, ygyro, zgyro, xmag, ymag, zmag, absPressure, diffPressure, pressureAlt, temperature, fieldsUpdated, id);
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

        public float xacc;

        public float yacc;

        public float zacc;

        public float xgyro;

        public float ygyro;

        public float zgyro;

        public float xmag;

        public float ymag;

        public float zmag;

        public float absPressure;

        public float diffPressure;

        public float pressureAlt;

        public float temperature;

        public long fieldsUpdated;

        public int id;

        public Payload reset() {
            this.timeUsec = 0L;
            this.xacc = 0f;
            this.yacc = 0f;
            this.zacc = 0f;
            this.xgyro = 0f;
            this.ygyro = 0f;
            this.zgyro = 0f;
            this.xmag = 0f;
            this.ymag = 0f;
            this.zmag = 0f;
            this.absPressure = 0f;
            this.diffPressure = 0f;
            this.pressureAlt = 0f;
            this.temperature = 0f;
            this.fieldsUpdated = 0L;
            this.id = 0;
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
