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
 * MAVLink Message: RAW_IMU (ID: 27)
 * The RAW IMU readings for a 9DOF sensor, which is identified by the id (default IMU1). This message should always contain the true raw values without any scaling to allow data capture and system debugging.
 */
public final class RawImuView extends MavlinkView {
    public static final int ID = 27;

    public static final int CRC = 144;

    public static final int LENGTH_V1 = 26;

    public static final int LENGTH_V2 = 29;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_XACC = 8;

    private static final int OFF_YACC = 10;

    private static final int OFF_ZACC = 12;

    private static final int OFF_XGYRO = 14;

    private static final int OFF_YGYRO = 16;

    private static final int OFF_ZGYRO = 18;

    private static final int OFF_XMAG = 20;

    private static final int OFF_YMAG = 22;

    private static final int OFF_ZMAG = 24;

    private static final int OFF_ID = 26;

    private static final int OFF_TEMPERATURE = 27;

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
     * X acceleration (raw)
     */
    public short xacc() {
        return buffer.getShort(offset + OFF_XACC);
    }

    public static void writeXacc(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_XACC, (short) value);
    }

    /**
     * Y acceleration (raw)
     */
    public short yacc() {
        return buffer.getShort(offset + OFF_YACC);
    }

    public static void writeYacc(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_YACC, (short) value);
    }

    /**
     * Z acceleration (raw)
     */
    public short zacc() {
        return buffer.getShort(offset + OFF_ZACC);
    }

    public static void writeZacc(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_ZACC, (short) value);
    }

    /**
     * Angular speed around X axis (raw)
     */
    public short xgyro() {
        return buffer.getShort(offset + OFF_XGYRO);
    }

    public static void writeXgyro(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_XGYRO, (short) value);
    }

    /**
     * Angular speed around Y axis (raw)
     */
    public short ygyro() {
        return buffer.getShort(offset + OFF_YGYRO);
    }

    public static void writeYgyro(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_YGYRO, (short) value);
    }

    /**
     * Angular speed around Z axis (raw)
     */
    public short zgyro() {
        return buffer.getShort(offset + OFF_ZGYRO);
    }

    public static void writeZgyro(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_ZGYRO, (short) value);
    }

    /**
     * X Magnetic field (raw)
     */
    public short xmag() {
        return buffer.getShort(offset + OFF_XMAG);
    }

    public static void writeXmag(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_XMAG, (short) value);
    }

    /**
     * Y Magnetic field (raw)
     */
    public short ymag() {
        return buffer.getShort(offset + OFF_YMAG);
    }

    public static void writeYmag(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_YMAG, (short) value);
    }

    /**
     * Z Magnetic field (raw)
     */
    public short zmag() {
        return buffer.getShort(offset + OFF_ZMAG);
    }

    public static void writeZmag(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_ZMAG, (short) value);
    }

    /**
     * Id. Ids are numbered from 0 and map to IMUs numbered from 1 (e.g. IMU1 will have a message with id=0)
     */
    public int id() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ID, (byte) value);
    }

    /**
     * Temperature, 0: IMU does not provide temperature values. If the IMU is at 0C it must send 1 (0.01C).
     */
    public short temperature() {
        return buffer.getShort(offset + OFF_TEMPERATURE);
    }

    public static void writeTemperature(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_TEMPERATURE, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, short xacc, short yacc,
            short zacc, short xgyro, short ygyro, short zgyro, short xmag, short ymag, short zmag,
            int id, short temperature) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putShort(offset + OFF_XACC, (short) xacc);
        buffer.putShort(offset + OFF_YACC, (short) yacc);
        buffer.putShort(offset + OFF_ZACC, (short) zacc);
        buffer.putShort(offset + OFF_XGYRO, (short) xgyro);
        buffer.putShort(offset + OFF_YGYRO, (short) ygyro);
        buffer.putShort(offset + OFF_ZGYRO, (short) zgyro);
        buffer.putShort(offset + OFF_XMAG, (short) xmag);
        buffer.putShort(offset + OFF_YMAG, (short) ymag);
        buffer.putShort(offset + OFF_ZMAG, (short) zmag);
        buffer.put(offset + OFF_ID, (byte) id);
        buffer.putShort(offset + OFF_TEMPERATURE, (short) temperature);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.xacc, payload.yacc, payload.zacc, payload.xgyro, payload.ygyro, payload.zgyro, payload.xmag, payload.ymag, payload.zmag, payload.id, payload.temperature);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, short xacc, short yacc, short zacc, short xgyro,
            short ygyro, short zgyro, short xmag, short ymag, short zmag, int id,
            short temperature) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, xacc, yacc, zacc, xgyro, ygyro, zgyro, xmag, ymag, zmag, id, temperature);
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
            short xacc, short yacc, short zacc, short xgyro, short ygyro, short zgyro, short xmag,
            short ymag, short zmag, int id, short temperature) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, xacc, yacc, zacc, xgyro, ygyro, zgyro, xmag, ymag, zmag, id, temperature);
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

        public short xacc;

        public short yacc;

        public short zacc;

        public short xgyro;

        public short ygyro;

        public short zgyro;

        public short xmag;

        public short ymag;

        public short zmag;

        public int id;

        public short temperature;

        public Payload reset() {
            this.timeUsec = 0L;
            this.xacc = (short) 0;
            this.yacc = (short) 0;
            this.zacc = (short) 0;
            this.xgyro = (short) 0;
            this.ygyro = (short) 0;
            this.zgyro = (short) 0;
            this.xmag = (short) 0;
            this.ymag = (short) 0;
            this.zmag = (short) 0;
            this.id = 0;
            this.temperature = (short) 0;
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
