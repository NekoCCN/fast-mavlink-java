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
 * MAVLink Message: EFI_STATUS (ID: 225)
 * EFI status output
 */
public final class EfiStatusView extends MavlinkView {
    public static final int ID = 225;

    public static final int CRC = 208;

    public static final int LENGTH_V1 = 65;

    public static final int LENGTH_V2 = 73;

    private static final int OFF_HEALTH = 64;

    private static final int OFF_ECU_INDEX = 0;

    private static final int OFF_RPM = 4;

    private static final int OFF_FUEL_CONSUMED = 8;

    private static final int OFF_FUEL_FLOW = 12;

    private static final int OFF_ENGINE_LOAD = 16;

    private static final int OFF_THROTTLE_POSITION = 20;

    private static final int OFF_SPARK_DWELL_TIME = 24;

    private static final int OFF_BAROMETRIC_PRESSURE = 28;

    private static final int OFF_INTAKE_MANIFOLD_PRESSURE = 32;

    private static final int OFF_INTAKE_MANIFOLD_TEMPERATURE = 36;

    private static final int OFF_CYLINDER_HEAD_TEMPERATURE = 40;

    private static final int OFF_IGNITION_TIMING = 44;

    private static final int OFF_INJECTION_TIME = 48;

    private static final int OFF_EXHAUST_GAS_TEMPERATURE = 52;

    private static final int OFF_THROTTLE_OUT = 56;

    private static final int OFF_PT_COMPENSATION = 60;

    private static final int OFF_IGNITION_VOLTAGE = 65;

    private static final int OFF_FUEL_PRESSURE = 69;

    /**
     * EFI health status
     */
    public int health() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_HEALTH));
    }

    public static void writeHealth(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_HEALTH, (byte) value);
    }

    /**
     * ECU index
     */
    public float ecuIndex() {
        return buffer.getFloat(offset + OFF_ECU_INDEX);
    }

    public static void writeEcuIndex(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ECU_INDEX, value);
    }

    /**
     * RPM
     */
    public float rpm() {
        return buffer.getFloat(offset + OFF_RPM);
    }

    public static void writeRpm(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_RPM, value);
    }

    /**
     * Fuel consumed
     */
    public float fuelConsumed() {
        return buffer.getFloat(offset + OFF_FUEL_CONSUMED);
    }

    public static void writeFuelConsumed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FUEL_CONSUMED, value);
    }

    /**
     * Fuel flow rate
     */
    public float fuelFlow() {
        return buffer.getFloat(offset + OFF_FUEL_FLOW);
    }

    public static void writeFuelFlow(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FUEL_FLOW, value);
    }

    /**
     * Engine load
     */
    public float engineLoad() {
        return buffer.getFloat(offset + OFF_ENGINE_LOAD);
    }

    public static void writeEngineLoad(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ENGINE_LOAD, value);
    }

    /**
     * Throttle position
     */
    public float throttlePosition() {
        return buffer.getFloat(offset + OFF_THROTTLE_POSITION);
    }

    public static void writeThrottlePosition(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_THROTTLE_POSITION, value);
    }

    /**
     * Spark dwell time
     */
    public float sparkDwellTime() {
        return buffer.getFloat(offset + OFF_SPARK_DWELL_TIME);
    }

    public static void writeSparkDwellTime(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_SPARK_DWELL_TIME, value);
    }

    /**
     * Barometric pressure
     */
    public float barometricPressure() {
        return buffer.getFloat(offset + OFF_BAROMETRIC_PRESSURE);
    }

    public static void writeBarometricPressure(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_BAROMETRIC_PRESSURE, value);
    }

    /**
     * Intake manifold pressure(
     */
    public float intakeManifoldPressure() {
        return buffer.getFloat(offset + OFF_INTAKE_MANIFOLD_PRESSURE);
    }

    public static void writeIntakeManifoldPressure(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_INTAKE_MANIFOLD_PRESSURE, value);
    }

    /**
     * Intake manifold temperature
     */
    public float intakeManifoldTemperature() {
        return buffer.getFloat(offset + OFF_INTAKE_MANIFOLD_TEMPERATURE);
    }

    public static void writeIntakeManifoldTemperature(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_INTAKE_MANIFOLD_TEMPERATURE, value);
    }

    /**
     * Cylinder head temperature
     */
    public float cylinderHeadTemperature() {
        return buffer.getFloat(offset + OFF_CYLINDER_HEAD_TEMPERATURE);
    }

    public static void writeCylinderHeadTemperature(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_CYLINDER_HEAD_TEMPERATURE, value);
    }

    /**
     * Ignition timing (Crank angle degrees)
     */
    public float ignitionTiming() {
        return buffer.getFloat(offset + OFF_IGNITION_TIMING);
    }

    public static void writeIgnitionTiming(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_IGNITION_TIMING, value);
    }

    /**
     * Injection time
     */
    public float injectionTime() {
        return buffer.getFloat(offset + OFF_INJECTION_TIME);
    }

    public static void writeInjectionTime(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_INJECTION_TIME, value);
    }

    /**
     * Exhaust gas temperature
     */
    public float exhaustGasTemperature() {
        return buffer.getFloat(offset + OFF_EXHAUST_GAS_TEMPERATURE);
    }

    public static void writeExhaustGasTemperature(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_EXHAUST_GAS_TEMPERATURE, value);
    }

    /**
     * Output throttle
     */
    public float throttleOut() {
        return buffer.getFloat(offset + OFF_THROTTLE_OUT);
    }

    public static void writeThrottleOut(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_THROTTLE_OUT, value);
    }

    /**
     * Pressure/temperature compensation
     */
    public float ptCompensation() {
        return buffer.getFloat(offset + OFF_PT_COMPENSATION);
    }

    public static void writePtCompensation(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PT_COMPENSATION, value);
    }

    /**
     * Supply voltage to EFI sparking system.  Zero in this value means "unknown", so if the supply voltage really is zero volts use 0.0001 instead.
     */
    public float ignitionVoltage() {
        return buffer.getFloat(offset + OFF_IGNITION_VOLTAGE);
    }

    public static void writeIgnitionVoltage(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_IGNITION_VOLTAGE, value);
    }

    /**
     * Fuel pressure. Zero in this value means "unknown", so if the fuel pressure really is zero kPa use 0.0001 instead.
     */
    public float fuelPressure() {
        return buffer.getFloat(offset + OFF_FUEL_PRESSURE);
    }

    public static void writeFuelPressure(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FUEL_PRESSURE, value);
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
    public static int pack(ByteBuffer buffer, int offset, int health, float ecuIndex, float rpm,
            float fuelConsumed, float fuelFlow, float engineLoad, float throttlePosition,
            float sparkDwellTime, float barometricPressure, float intakeManifoldPressure,
            float intakeManifoldTemperature, float cylinderHeadTemperature, float ignitionTiming,
            float injectionTime, float exhaustGasTemperature, float throttleOut,
            float ptCompensation, float ignitionVoltage, float fuelPressure) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_HEALTH, (byte) health);
        buffer.putFloat(offset + OFF_ECU_INDEX, ecuIndex);
        buffer.putFloat(offset + OFF_RPM, rpm);
        buffer.putFloat(offset + OFF_FUEL_CONSUMED, fuelConsumed);
        buffer.putFloat(offset + OFF_FUEL_FLOW, fuelFlow);
        buffer.putFloat(offset + OFF_ENGINE_LOAD, engineLoad);
        buffer.putFloat(offset + OFF_THROTTLE_POSITION, throttlePosition);
        buffer.putFloat(offset + OFF_SPARK_DWELL_TIME, sparkDwellTime);
        buffer.putFloat(offset + OFF_BAROMETRIC_PRESSURE, barometricPressure);
        buffer.putFloat(offset + OFF_INTAKE_MANIFOLD_PRESSURE, intakeManifoldPressure);
        buffer.putFloat(offset + OFF_INTAKE_MANIFOLD_TEMPERATURE, intakeManifoldTemperature);
        buffer.putFloat(offset + OFF_CYLINDER_HEAD_TEMPERATURE, cylinderHeadTemperature);
        buffer.putFloat(offset + OFF_IGNITION_TIMING, ignitionTiming);
        buffer.putFloat(offset + OFF_INJECTION_TIME, injectionTime);
        buffer.putFloat(offset + OFF_EXHAUST_GAS_TEMPERATURE, exhaustGasTemperature);
        buffer.putFloat(offset + OFF_THROTTLE_OUT, throttleOut);
        buffer.putFloat(offset + OFF_PT_COMPENSATION, ptCompensation);
        buffer.putFloat(offset + OFF_IGNITION_VOLTAGE, ignitionVoltage);
        buffer.putFloat(offset + OFF_FUEL_PRESSURE, fuelPressure);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.health, payload.ecuIndex, payload.rpm, payload.fuelConsumed, payload.fuelFlow, payload.engineLoad, payload.throttlePosition, payload.sparkDwellTime, payload.barometricPressure, payload.intakeManifoldPressure, payload.intakeManifoldTemperature, payload.cylinderHeadTemperature, payload.ignitionTiming, payload.injectionTime, payload.exhaustGasTemperature, payload.throttleOut, payload.ptCompensation, payload.ignitionVoltage, payload.fuelPressure);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int health, float ecuIndex, float rpm, float fuelConsumed,
            float fuelFlow, float engineLoad, float throttlePosition, float sparkDwellTime,
            float barometricPressure, float intakeManifoldPressure, float intakeManifoldTemperature,
            float cylinderHeadTemperature, float ignitionTiming, float injectionTime,
            float exhaustGasTemperature, float throttleOut, float ptCompensation,
            float ignitionVoltage, float fuelPressure) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, health, ecuIndex, rpm, fuelConsumed, fuelFlow, engineLoad, throttlePosition, sparkDwellTime, barometricPressure, intakeManifoldPressure, intakeManifoldTemperature, cylinderHeadTemperature, ignitionTiming, injectionTime, exhaustGasTemperature, throttleOut, ptCompensation, ignitionVoltage, fuelPressure);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int health,
            float ecuIndex, float rpm, float fuelConsumed, float fuelFlow, float engineLoad,
            float throttlePosition, float sparkDwellTime, float barometricPressure,
            float intakeManifoldPressure, float intakeManifoldTemperature,
            float cylinderHeadTemperature, float ignitionTiming, float injectionTime,
            float exhaustGasTemperature, float throttleOut, float ptCompensation,
            float ignitionVoltage, float fuelPressure) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, health, ecuIndex, rpm, fuelConsumed, fuelFlow, engineLoad, throttlePosition, sparkDwellTime, barometricPressure, intakeManifoldPressure, intakeManifoldTemperature, cylinderHeadTemperature, ignitionTiming, injectionTime, exhaustGasTemperature, throttleOut, ptCompensation, ignitionVoltage, fuelPressure);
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
        public int health;

        public float ecuIndex;

        public float rpm;

        public float fuelConsumed;

        public float fuelFlow;

        public float engineLoad;

        public float throttlePosition;

        public float sparkDwellTime;

        public float barometricPressure;

        public float intakeManifoldPressure;

        public float intakeManifoldTemperature;

        public float cylinderHeadTemperature;

        public float ignitionTiming;

        public float injectionTime;

        public float exhaustGasTemperature;

        public float throttleOut;

        public float ptCompensation;

        public float ignitionVoltage;

        public float fuelPressure;

        public Payload reset() {
            this.health = 0;
            this.ecuIndex = 0f;
            this.rpm = 0f;
            this.fuelConsumed = 0f;
            this.fuelFlow = 0f;
            this.engineLoad = 0f;
            this.throttlePosition = 0f;
            this.sparkDwellTime = 0f;
            this.barometricPressure = 0f;
            this.intakeManifoldPressure = 0f;
            this.intakeManifoldTemperature = 0f;
            this.cylinderHeadTemperature = 0f;
            this.ignitionTiming = 0f;
            this.injectionTime = 0f;
            this.exhaustGasTemperature = 0f;
            this.throttleOut = 0f;
            this.ptCompensation = 0f;
            this.ignitionVoltage = 0f;
            this.fuelPressure = 0f;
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
