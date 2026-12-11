package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Integer;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: SCALED_IMU2 (ID: 116)
 * The RAW IMU readings for secondary 9DOF sensor setup. This message should contain the scaled values to the described units
 */
public final class ScaledImu2View extends MavlinkView {
    public static final int ID = 116;

    public static final int CRC = 76;

    public static final int LENGTH_V1 = 22;

    public static final int LENGTH_V2 = 24;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_XACC = 4;

    private static final int OFF_YACC = 6;

    private static final int OFF_ZACC = 8;

    private static final int OFF_XGYRO = 10;

    private static final int OFF_YGYRO = 12;

    private static final int OFF_ZGYRO = 14;

    private static final int OFF_XMAG = 16;

    private static final int OFF_YMAG = 18;

    private static final int OFF_ZMAG = 20;

    private static final int OFF_TEMPERATURE = 22;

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

    /**
     * Angular speed around X axis
     */
    public short xgyro() {
        return buffer.getShort(offset + OFF_XGYRO);
    }

    public static void writeXgyro(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_XGYRO, (short) value);
    }

    /**
     * Angular speed around Y axis
     */
    public short ygyro() {
        return buffer.getShort(offset + OFF_YGYRO);
    }

    public static void writeYgyro(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_YGYRO, (short) value);
    }

    /**
     * Angular speed around Z axis
     */
    public short zgyro() {
        return buffer.getShort(offset + OFF_ZGYRO);
    }

    public static void writeZgyro(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_ZGYRO, (short) value);
    }

    /**
     * X Magnetic field
     */
    public short xmag() {
        return buffer.getShort(offset + OFF_XMAG);
    }

    public static void writeXmag(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_XMAG, (short) value);
    }

    /**
     * Y Magnetic field
     */
    public short ymag() {
        return buffer.getShort(offset + OFF_YMAG);
    }

    public static void writeYmag(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_YMAG, (short) value);
    }

    /**
     * Z Magnetic field
     */
    public short zmag() {
        return buffer.getShort(offset + OFF_ZMAG);
    }

    public static void writeZmag(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_ZMAG, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, short xacc, short yacc,
            short zacc, short xgyro, short ygyro, short zgyro, short xmag, short ymag, short zmag,
            short temperature) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putShort(offset + OFF_XACC, (short) xacc);
        buffer.putShort(offset + OFF_YACC, (short) yacc);
        buffer.putShort(offset + OFF_ZACC, (short) zacc);
        buffer.putShort(offset + OFF_XGYRO, (short) xgyro);
        buffer.putShort(offset + OFF_YGYRO, (short) ygyro);
        buffer.putShort(offset + OFF_ZGYRO, (short) zgyro);
        buffer.putShort(offset + OFF_XMAG, (short) xmag);
        buffer.putShort(offset + OFF_YMAG, (short) ymag);
        buffer.putShort(offset + OFF_ZMAG, (short) zmag);
        buffer.putShort(offset + OFF_TEMPERATURE, (short) temperature);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.xacc, payload.yacc, payload.zacc, payload.xgyro, payload.ygyro, payload.zgyro, payload.xmag, payload.ymag, payload.zmag, payload.temperature);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, short xacc, short yacc, short zacc, short xgyro,
            short ygyro, short zgyro, short xmag, short ymag, short zmag, short temperature) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, xacc, yacc, zacc, xgyro, ygyro, zgyro, xmag, ymag, zmag, temperature);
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
            short xacc, short yacc, short zacc, short xgyro, short ygyro, short zgyro, short xmag,
            short ymag, short zmag, short temperature) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, xacc, yacc, zacc, xgyro, ygyro, zgyro, xmag, ymag, zmag, temperature);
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

        public short xacc;

        public short yacc;

        public short zacc;

        public short xgyro;

        public short ygyro;

        public short zgyro;

        public short xmag;

        public short ymag;

        public short zmag;

        public short temperature;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.xacc = (short) 0;
            this.yacc = (short) 0;
            this.zacc = (short) 0;
            this.xgyro = (short) 0;
            this.ygyro = (short) 0;
            this.zgyro = (short) 0;
            this.xmag = (short) 0;
            this.ymag = (short) 0;
            this.zmag = (short) 0;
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
