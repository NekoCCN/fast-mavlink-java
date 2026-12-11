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
 * MAVLink Message: ILLUMINATOR_STATUS (ID: 440)
 * Illuminator status
 */
public final class IlluminatorStatusView extends MavlinkView {
    public static final int ID = 440;

    public static final int CRC = 66;

    public static final int LENGTH_V1 = 35;

    public static final int LENGTH_V2 = 35;

    private static final int OFF_UPTIME_MS = 0;

    private static final int OFF_ENABLE = 32;

    private static final int OFF_MODE_BITMASK = 33;

    private static final int OFF_ERROR_STATUS = 4;

    private static final int OFF_MODE = 34;

    private static final int OFF_BRIGHTNESS = 8;

    private static final int OFF_STROBE_PERIOD = 12;

    private static final int OFF_STROBE_DUTY_CYCLE = 16;

    private static final int OFF_TEMP_C = 20;

    private static final int OFF_MIN_STROBE_PERIOD = 24;

    private static final int OFF_MAX_STROBE_PERIOD = 28;

    /**
     * Time since the start-up of the illuminator in ms
     */
    public long uptimeMs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_UPTIME_MS));
    }

    public static void writeUptimeMs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_UPTIME_MS, (int) value);
    }

    /**
     * 0: Illuminators OFF, 1: Illuminators ON
     */
    public int enable() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ENABLE));
    }

    public static void writeEnable(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ENABLE, (byte) value);
    }

    /**
     * Supported illuminator modes
     */
    public int modeBitmask() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MODE_BITMASK));
    }

    public static void writeModeBitmask(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MODE_BITMASK, (byte) value);
    }

    /**
     * Errors
     */
    public long errorStatus() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ERROR_STATUS));
    }

    public static void writeErrorStatus(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_ERROR_STATUS, (int) value);
    }

    /**
     * Illuminator mode
     */
    public int mode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MODE));
    }

    public static void writeMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MODE, (byte) value);
    }

    /**
     * Illuminator brightness
     */
    public float brightness() {
        return buffer.getFloat(offset + OFF_BRIGHTNESS);
    }

    public static void writeBrightness(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_BRIGHTNESS, value);
    }

    /**
     * Illuminator strobing period in seconds
     */
    public float strobePeriod() {
        return buffer.getFloat(offset + OFF_STROBE_PERIOD);
    }

    public static void writeStrobePeriod(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_STROBE_PERIOD, value);
    }

    /**
     * Illuminator strobing duty cycle
     */
    public float strobeDutyCycle() {
        return buffer.getFloat(offset + OFF_STROBE_DUTY_CYCLE);
    }

    public static void writeStrobeDutyCycle(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_STROBE_DUTY_CYCLE, value);
    }

    /**
     * Temperature in Celsius
     */
    public float tempC() {
        return buffer.getFloat(offset + OFF_TEMP_C);
    }

    public static void writeTempC(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_TEMP_C, value);
    }

    /**
     * Minimum strobing period in seconds
     */
    public float minStrobePeriod() {
        return buffer.getFloat(offset + OFF_MIN_STROBE_PERIOD);
    }

    public static void writeMinStrobePeriod(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MIN_STROBE_PERIOD, value);
    }

    /**
     * Maximum strobing period in seconds
     */
    public float maxStrobePeriod() {
        return buffer.getFloat(offset + OFF_MAX_STROBE_PERIOD);
    }

    public static void writeMaxStrobePeriod(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MAX_STROBE_PERIOD, value);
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
    public static int pack(ByteBuffer buffer, int offset, long uptimeMs, int enable,
            int modeBitmask, long errorStatus, int mode, float brightness, float strobePeriod,
            float strobeDutyCycle, float tempC, float minStrobePeriod, float maxStrobePeriod) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_UPTIME_MS, (int) uptimeMs);
        buffer.put(offset + OFF_ENABLE, (byte) enable);
        buffer.put(offset + OFF_MODE_BITMASK, (byte) modeBitmask);
        buffer.putInt(offset + OFF_ERROR_STATUS, (int) errorStatus);
        buffer.put(offset + OFF_MODE, (byte) mode);
        buffer.putFloat(offset + OFF_BRIGHTNESS, brightness);
        buffer.putFloat(offset + OFF_STROBE_PERIOD, strobePeriod);
        buffer.putFloat(offset + OFF_STROBE_DUTY_CYCLE, strobeDutyCycle);
        buffer.putFloat(offset + OFF_TEMP_C, tempC);
        buffer.putFloat(offset + OFF_MIN_STROBE_PERIOD, minStrobePeriod);
        buffer.putFloat(offset + OFF_MAX_STROBE_PERIOD, maxStrobePeriod);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.uptimeMs, payload.enable, payload.modeBitmask, payload.errorStatus, payload.mode, payload.brightness, payload.strobePeriod, payload.strobeDutyCycle, payload.tempC, payload.minStrobePeriod, payload.maxStrobePeriod);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long uptimeMs, int enable, int modeBitmask, long errorStatus, int mode,
            float brightness, float strobePeriod, float strobeDutyCycle, float tempC,
            float minStrobePeriod, float maxStrobePeriod) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, uptimeMs, enable, modeBitmask, errorStatus, mode, brightness, strobePeriod, strobeDutyCycle, tempC, minStrobePeriod, maxStrobePeriod);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long uptimeMs,
            int enable, int modeBitmask, long errorStatus, int mode, float brightness,
            float strobePeriod, float strobeDutyCycle, float tempC, float minStrobePeriod,
            float maxStrobePeriod) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, uptimeMs, enable, modeBitmask, errorStatus, mode, brightness, strobePeriod, strobeDutyCycle, tempC, minStrobePeriod, maxStrobePeriod);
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
        public long uptimeMs;

        public int enable;

        public int modeBitmask;

        public long errorStatus;

        public int mode;

        public float brightness;

        public float strobePeriod;

        public float strobeDutyCycle;

        public float tempC;

        public float minStrobePeriod;

        public float maxStrobePeriod;

        public Payload reset() {
            this.uptimeMs = 0L;
            this.enable = 0;
            this.modeBitmask = 0;
            this.errorStatus = 0L;
            this.mode = 0;
            this.brightness = 0f;
            this.strobePeriod = 0f;
            this.strobeDutyCycle = 0f;
            this.tempC = 0f;
            this.minStrobePeriod = 0f;
            this.maxStrobePeriod = 0f;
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
