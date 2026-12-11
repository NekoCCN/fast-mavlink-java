package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: RAW_PRESSURE (ID: 28)
 * The RAW pressure readings for the typical setup of one absolute pressure and one differential pressure sensor. The sensor values should be the raw, UNSCALED ADC values.
 */
public final class RawPressureView extends MavlinkView {
    public static final int ID = 28;

    public static final int CRC = 67;

    public static final int LENGTH_V1 = 16;

    public static final int LENGTH_V2 = 16;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_PRESS_ABS = 8;

    private static final int OFF_PRESS_DIFF1 = 10;

    private static final int OFF_PRESS_DIFF2 = 12;

    private static final int OFF_TEMPERATURE = 14;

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
     * Absolute pressure (raw)
     */
    public short pressAbs() {
        return buffer.getShort(offset + OFF_PRESS_ABS);
    }

    public static void writePressAbs(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_PRESS_ABS, (short) value);
    }

    /**
     * Differential pressure 1 (raw, 0 if nonexistent)
     */
    public short pressDiff1() {
        return buffer.getShort(offset + OFF_PRESS_DIFF1);
    }

    public static void writePressDiff1(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_PRESS_DIFF1, (short) value);
    }

    /**
     * Differential pressure 2 (raw, 0 if nonexistent)
     */
    public short pressDiff2() {
        return buffer.getShort(offset + OFF_PRESS_DIFF2);
    }

    public static void writePressDiff2(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_PRESS_DIFF2, (short) value);
    }

    /**
     * Raw Temperature measurement (raw)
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, short pressAbs,
            short pressDiff1, short pressDiff2, short temperature) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putShort(offset + OFF_PRESS_ABS, (short) pressAbs);
        buffer.putShort(offset + OFF_PRESS_DIFF1, (short) pressDiff1);
        buffer.putShort(offset + OFF_PRESS_DIFF2, (short) pressDiff2);
        buffer.putShort(offset + OFF_TEMPERATURE, (short) temperature);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.pressAbs, payload.pressDiff1, payload.pressDiff2, payload.temperature);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, short pressAbs, short pressDiff1, short pressDiff2,
            short temperature) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, pressAbs, pressDiff1, pressDiff2, temperature);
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
            short pressAbs, short pressDiff1, short pressDiff2, short temperature) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, pressAbs, pressDiff1, pressDiff2, temperature);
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

        public short pressAbs;

        public short pressDiff1;

        public short pressDiff2;

        public short temperature;

        public Payload reset() {
            this.timeUsec = 0L;
            this.pressAbs = (short) 0;
            this.pressDiff1 = (short) 0;
            this.pressDiff2 = (short) 0;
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
