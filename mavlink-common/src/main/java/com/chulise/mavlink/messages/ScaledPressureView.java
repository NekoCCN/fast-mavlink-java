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
 * MAVLink Message: SCALED_PRESSURE (ID: 29)
 * The pressure readings for the typical setup of one absolute and differential pressure sensor. The units are as specified in each field.
 */
public final class ScaledPressureView extends MavlinkView {
    public static final int ID = 29;

    public static final int CRC = 115;

    public static final int LENGTH_V1 = 14;

    public static final int LENGTH_V2 = 16;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_PRESS_ABS = 4;

    private static final int OFF_PRESS_DIFF = 8;

    private static final int OFF_TEMPERATURE = 12;

    private static final int OFF_TEMPERATURE_PRESS_DIFF = 14;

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
     * Absolute pressure
     */
    public float pressAbs() {
        return buffer.getFloat(offset + OFF_PRESS_ABS);
    }

    public static void writePressAbs(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PRESS_ABS, value);
    }

    /**
     * Differential pressure 1
     */
    public float pressDiff() {
        return buffer.getFloat(offset + OFF_PRESS_DIFF);
    }

    public static void writePressDiff(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PRESS_DIFF, value);
    }

    /**
     * Absolute pressure temperature
     */
    public short temperature() {
        return buffer.getShort(offset + OFF_TEMPERATURE);
    }

    public static void writeTemperature(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_TEMPERATURE, (short) value);
    }

    /**
     * Differential pressure temperature (0, if not available). Report values of 0 (or 1) as 1 cdegC.
     */
    public short temperaturePressDiff() {
        return buffer.getShort(offset + OFF_TEMPERATURE_PRESS_DIFF);
    }

    public static void writeTemperaturePressDiff(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_TEMPERATURE_PRESS_DIFF, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, float pressAbs,
            float pressDiff, short temperature, short temperaturePressDiff) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putFloat(offset + OFF_PRESS_ABS, pressAbs);
        buffer.putFloat(offset + OFF_PRESS_DIFF, pressDiff);
        buffer.putShort(offset + OFF_TEMPERATURE, (short) temperature);
        buffer.putShort(offset + OFF_TEMPERATURE_PRESS_DIFF, (short) temperaturePressDiff);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.pressAbs, payload.pressDiff, payload.temperature, payload.temperaturePressDiff);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, float pressAbs, float pressDiff, short temperature,
            short temperaturePressDiff) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, pressAbs, pressDiff, temperature, temperaturePressDiff);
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
            float pressAbs, float pressDiff, short temperature, short temperaturePressDiff) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, pressAbs, pressDiff, temperature, temperaturePressDiff);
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

        public float pressAbs;

        public float pressDiff;

        public short temperature;

        public short temperaturePressDiff;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.pressAbs = 0f;
            this.pressDiff = 0f;
            this.temperature = (short) 0;
            this.temperaturePressDiff = (short) 0;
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
