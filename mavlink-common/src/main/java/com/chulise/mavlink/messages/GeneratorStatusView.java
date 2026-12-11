package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Integer;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: GENERATOR_STATUS (ID: 373)
 * Telemetry of power generation system. Alternator or mechanical generator.
 */
public final class GeneratorStatusView extends MavlinkView {
    public static final int ID = 373;

    public static final int CRC = 117;

    public static final int LENGTH_V1 = 42;

    public static final int LENGTH_V2 = 42;

    private static final int OFF_STATUS = 0;

    private static final int OFF_GENERATOR_SPEED = 36;

    private static final int OFF_BATTERY_CURRENT = 8;

    private static final int OFF_LOAD_CURRENT = 12;

    private static final int OFF_POWER_GENERATED = 16;

    private static final int OFF_BUS_VOLTAGE = 20;

    private static final int OFF_RECTIFIER_TEMPERATURE = 38;

    private static final int OFF_BAT_CURRENT_SETPOINT = 24;

    private static final int OFF_GENERATOR_TEMPERATURE = 40;

    private static final int OFF_RUNTIME = 28;

    private static final int OFF_TIME_UNTIL_MAINTENANCE = 32;

    /**
     * Status flags.
     */
    public long status() {
        return buffer.getLong(offset + OFF_STATUS);
    }

    public static void writeStatus(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_STATUS, value);
    }

    /**
     * Speed of electrical generator or alternator. UINT16_MAX: field not provided.
     */
    public int generatorSpeed() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_GENERATOR_SPEED));
    }

    public static void writeGeneratorSpeed(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_GENERATOR_SPEED, (short) value);
    }

    /**
     * Current into/out of battery. Positive for out. Negative for in. NaN: field not provided.
     */
    public float batteryCurrent() {
        return buffer.getFloat(offset + OFF_BATTERY_CURRENT);
    }

    public static void writeBatteryCurrent(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_BATTERY_CURRENT, value);
    }

    /**
     * Current going to the UAV. If battery current not available this is the DC current from the generator. Positive for out. Negative for in. NaN: field not provided
     */
    public float loadCurrent() {
        return buffer.getFloat(offset + OFF_LOAD_CURRENT);
    }

    public static void writeLoadCurrent(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_LOAD_CURRENT, value);
    }

    /**
     * The power being generated. NaN: field not provided
     */
    public float powerGenerated() {
        return buffer.getFloat(offset + OFF_POWER_GENERATED);
    }

    public static void writePowerGenerated(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_POWER_GENERATED, value);
    }

    /**
     * Voltage of the bus seen at the generator, or battery bus if battery bus is controlled by generator and at a different voltage to main bus.
     */
    public float busVoltage() {
        return buffer.getFloat(offset + OFF_BUS_VOLTAGE);
    }

    public static void writeBusVoltage(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_BUS_VOLTAGE, value);
    }

    /**
     * The temperature of the rectifier or power converter. INT16_MAX: field not provided.
     */
    public short rectifierTemperature() {
        return buffer.getShort(offset + OFF_RECTIFIER_TEMPERATURE);
    }

    public static void writeRectifierTemperature(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_RECTIFIER_TEMPERATURE, (short) value);
    }

    /**
     * The target battery current. Positive for out. Negative for in. NaN: field not provided
     */
    public float batCurrentSetpoint() {
        return buffer.getFloat(offset + OFF_BAT_CURRENT_SETPOINT);
    }

    public static void writeBatCurrentSetpoint(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_BAT_CURRENT_SETPOINT, value);
    }

    /**
     * The temperature of the mechanical motor, fuel cell core or generator. INT16_MAX: field not provided.
     */
    public short generatorTemperature() {
        return buffer.getShort(offset + OFF_GENERATOR_TEMPERATURE);
    }

    public static void writeGeneratorTemperature(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_GENERATOR_TEMPERATURE, (short) value);
    }

    /**
     * Seconds this generator has run since it was rebooted. UINT32_MAX: field not provided.
     */
    public long runtime() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_RUNTIME));
    }

    public static void writeRuntime(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_RUNTIME, (int) value);
    }

    /**
     * Seconds until this generator requires maintenance.  A negative value indicates maintenance is past-due. INT32_MAX: field not provided.
     */
    public int timeUntilMaintenance() {
        return buffer.getInt(offset + OFF_TIME_UNTIL_MAINTENANCE);
    }

    public static void writeTimeUntilMaintenance(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_TIME_UNTIL_MAINTENANCE, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, long status, int generatorSpeed,
            float batteryCurrent, float loadCurrent, float powerGenerated, float busVoltage,
            short rectifierTemperature, float batCurrentSetpoint, short generatorTemperature,
            long runtime, int timeUntilMaintenance) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_STATUS, status);
        buffer.putShort(offset + OFF_GENERATOR_SPEED, (short) generatorSpeed);
        buffer.putFloat(offset + OFF_BATTERY_CURRENT, batteryCurrent);
        buffer.putFloat(offset + OFF_LOAD_CURRENT, loadCurrent);
        buffer.putFloat(offset + OFF_POWER_GENERATED, powerGenerated);
        buffer.putFloat(offset + OFF_BUS_VOLTAGE, busVoltage);
        buffer.putShort(offset + OFF_RECTIFIER_TEMPERATURE, (short) rectifierTemperature);
        buffer.putFloat(offset + OFF_BAT_CURRENT_SETPOINT, batCurrentSetpoint);
        buffer.putShort(offset + OFF_GENERATOR_TEMPERATURE, (short) generatorTemperature);
        buffer.putInt(offset + OFF_RUNTIME, (int) runtime);
        buffer.putInt(offset + OFF_TIME_UNTIL_MAINTENANCE, (int) timeUntilMaintenance);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.status, payload.generatorSpeed, payload.batteryCurrent, payload.loadCurrent, payload.powerGenerated, payload.busVoltage, payload.rectifierTemperature, payload.batCurrentSetpoint, payload.generatorTemperature, payload.runtime, payload.timeUntilMaintenance);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long status, int generatorSpeed, float batteryCurrent, float loadCurrent,
            float powerGenerated, float busVoltage, short rectifierTemperature,
            float batCurrentSetpoint, short generatorTemperature, long runtime,
            int timeUntilMaintenance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, status, generatorSpeed, batteryCurrent, loadCurrent, powerGenerated, busVoltage, rectifierTemperature, batCurrentSetpoint, generatorTemperature, runtime, timeUntilMaintenance);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long status,
            int generatorSpeed, float batteryCurrent, float loadCurrent, float powerGenerated,
            float busVoltage, short rectifierTemperature, float batCurrentSetpoint,
            short generatorTemperature, long runtime, int timeUntilMaintenance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, status, generatorSpeed, batteryCurrent, loadCurrent, powerGenerated, busVoltage, rectifierTemperature, batCurrentSetpoint, generatorTemperature, runtime, timeUntilMaintenance);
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
        public long status;

        public int generatorSpeed;

        public float batteryCurrent;

        public float loadCurrent;

        public float powerGenerated;

        public float busVoltage;

        public short rectifierTemperature;

        public float batCurrentSetpoint;

        public short generatorTemperature;

        public long runtime;

        public int timeUntilMaintenance;

        public Payload reset() {
            this.status = 0L;
            this.generatorSpeed = 0;
            this.batteryCurrent = 0f;
            this.loadCurrent = 0f;
            this.powerGenerated = 0f;
            this.busVoltage = 0f;
            this.rectifierTemperature = (short) 0;
            this.batCurrentSetpoint = 0f;
            this.generatorTemperature = (short) 0;
            this.runtime = 0L;
            this.timeUntilMaintenance = 0;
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
