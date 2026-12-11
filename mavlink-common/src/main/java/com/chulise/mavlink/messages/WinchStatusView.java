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
 * MAVLink Message: WINCH_STATUS (ID: 9005)
 * Winch status.
 */
public final class WinchStatusView extends MavlinkView {
    public static final int ID = 9005;

    public static final int CRC = 117;

    public static final int LENGTH_V1 = 34;

    public static final int LENGTH_V2 = 34;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_LINE_LENGTH = 8;

    private static final int OFF_SPEED = 12;

    private static final int OFF_TENSION = 16;

    private static final int OFF_VOLTAGE = 20;

    private static final int OFF_CURRENT = 24;

    private static final int OFF_TEMPERATURE = 32;

    private static final int OFF_STATUS = 28;

    /**
     * Timestamp (synced to UNIX time or since system boot).
     */
    public long timeUsec() {
        return buffer.getLong(offset + OFF_TIME_USEC);
    }

    public static void writeTimeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_USEC, value);
    }

    /**
     * Length of line released. NaN if unknown
     */
    public float lineLength() {
        return buffer.getFloat(offset + OFF_LINE_LENGTH);
    }

    public static void writeLineLength(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_LINE_LENGTH, value);
    }

    /**
     * Speed line is being released or retracted. Positive values if being released, negative values if being retracted, NaN if unknown
     */
    public float speed() {
        return buffer.getFloat(offset + OFF_SPEED);
    }

    public static void writeSpeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_SPEED, value);
    }

    /**
     * Tension on the line. NaN if unknown
     */
    public float tension() {
        return buffer.getFloat(offset + OFF_TENSION);
    }

    public static void writeTension(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_TENSION, value);
    }

    /**
     * Voltage of the battery supplying the winch. NaN if unknown
     */
    public float voltage() {
        return buffer.getFloat(offset + OFF_VOLTAGE);
    }

    public static void writeVoltage(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VOLTAGE, value);
    }

    /**
     * Current draw from the winch. NaN if unknown
     */
    public float current() {
        return buffer.getFloat(offset + OFF_CURRENT);
    }

    public static void writeCurrent(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_CURRENT, value);
    }

    /**
     * Temperature of the motor. INT16_MAX if unknown
     */
    public short temperature() {
        return buffer.getShort(offset + OFF_TEMPERATURE);
    }

    public static void writeTemperature(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_TEMPERATURE, (short) value);
    }

    /**
     * Status flags
     */
    public long status() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_STATUS));
    }

    public static void writeStatus(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_STATUS, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, float lineLength,
            float speed, float tension, float voltage, float current, short temperature,
            long status) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putFloat(offset + OFF_LINE_LENGTH, lineLength);
        buffer.putFloat(offset + OFF_SPEED, speed);
        buffer.putFloat(offset + OFF_TENSION, tension);
        buffer.putFloat(offset + OFF_VOLTAGE, voltage);
        buffer.putFloat(offset + OFF_CURRENT, current);
        buffer.putShort(offset + OFF_TEMPERATURE, (short) temperature);
        buffer.putInt(offset + OFF_STATUS, (int) status);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.lineLength, payload.speed, payload.tension, payload.voltage, payload.current, payload.temperature, payload.status);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, float lineLength, float speed, float tension,
            float voltage, float current, short temperature, long status) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, lineLength, speed, tension, voltage, current, temperature, status);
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
            float lineLength, float speed, float tension, float voltage, float current,
            short temperature, long status) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, lineLength, speed, tension, voltage, current, temperature, status);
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

        public float lineLength;

        public float speed;

        public float tension;

        public float voltage;

        public float current;

        public short temperature;

        public long status;

        public Payload reset() {
            this.timeUsec = 0L;
            this.lineLength = 0f;
            this.speed = 0f;
            this.tension = 0f;
            this.voltage = 0f;
            this.current = 0f;
            this.temperature = (short) 0;
            this.status = 0L;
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
