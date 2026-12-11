package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: BATTERY_INFO (ID: 372)
 * Battery information that is static, or requires infrequent update.
 *         This message should requested using MAV_CMD_REQUEST_MESSAGE and/or streamed at very low rate.
 *         BATTERY_STATUS_V2 is used for higher-rate battery status information.
 */
public final class BatteryInfoView extends MavlinkView {
    public static final int ID = 372;

    public static final int CRC = 26;

    public static final int LENGTH_V1 = 140;

    public static final int LENGTH_V2 = 140;

    private static final int OFF_ID = 44;

    private static final int OFF_BATTERY_FUNCTION = 45;

    private static final int OFF_TYPE = 46;

    private static final int OFF_STATE_OF_HEALTH = 47;

    private static final int OFF_CELLS_IN_SERIES = 48;

    private static final int OFF_CYCLE_COUNT = 40;

    private static final int OFF_WEIGHT = 42;

    private static final int OFF_DISCHARGE_MINIMUM_VOLTAGE = 0;

    private static final int OFF_CHARGING_MINIMUM_VOLTAGE = 4;

    private static final int OFF_RESTING_MINIMUM_VOLTAGE = 8;

    private static final int OFF_CHARGING_MAXIMUM_VOLTAGE = 12;

    private static final int OFF_CHARGING_MAXIMUM_CURRENT = 16;

    private static final int OFF_NOMINAL_VOLTAGE = 20;

    private static final int OFF_DISCHARGE_MAXIMUM_CURRENT = 24;

    private static final int OFF_DISCHARGE_MAXIMUM_BURST_CURRENT = 28;

    private static final int OFF_DESIGN_CAPACITY = 32;

    private static final int OFF_FULL_CHARGE_CAPACITY = 36;

    private static final int OFF_MANUFACTURE_DATE = 49;

    private static final int OFF_SERIAL_NUMBER = 58;

    private static final int OFF_NAME = 90;

    /**
     * Battery ID
     */
    public int id() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ID, (byte) value);
    }

    /**
     * Function of the battery.
     */
    public int batteryFunction() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BATTERY_FUNCTION));
    }

    public static void writeBatteryFunction(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BATTERY_FUNCTION, (byte) value);
    }

    /**
     * Type (chemistry) of the battery.
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * State of Health (SOH) estimate. Typically 100% at the time of manufacture and will decrease over time and use. -1: field not provided.
     */
    public int stateOfHealth() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_STATE_OF_HEALTH));
    }

    public static void writeStateOfHealth(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_STATE_OF_HEALTH, (byte) value);
    }

    /**
     * Number of battery cells in series. 0: field not provided.
     */
    public int cellsInSeries() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CELLS_IN_SERIES));
    }

    public static void writeCellsInSeries(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CELLS_IN_SERIES, (byte) value);
    }

    /**
     * Lifetime count of the number of charge/discharge cycles (https://en.wikipedia.org/wiki/Charge_cycle). UINT16_MAX: field not provided.
     */
    public int cycleCount() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CYCLE_COUNT));
    }

    public static void writeCycleCount(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CYCLE_COUNT, (short) value);
    }

    /**
     * Battery weight. 0: field not provided.
     */
    public int weight() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_WEIGHT));
    }

    public static void writeWeight(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_WEIGHT, (short) value);
    }

    /**
     * Minimum per-cell voltage when discharging. 0: field not provided.
     */
    public float dischargeMinimumVoltage() {
        return buffer.getFloat(offset + OFF_DISCHARGE_MINIMUM_VOLTAGE);
    }

    public static void writeDischargeMinimumVoltage(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DISCHARGE_MINIMUM_VOLTAGE, value);
    }

    /**
     * Minimum per-cell voltage when charging. 0: field not provided.
     */
    public float chargingMinimumVoltage() {
        return buffer.getFloat(offset + OFF_CHARGING_MINIMUM_VOLTAGE);
    }

    public static void writeChargingMinimumVoltage(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_CHARGING_MINIMUM_VOLTAGE, value);
    }

    /**
     * Minimum per-cell voltage when resting. 0: field not provided.
     */
    public float restingMinimumVoltage() {
        return buffer.getFloat(offset + OFF_RESTING_MINIMUM_VOLTAGE);
    }

    public static void writeRestingMinimumVoltage(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_RESTING_MINIMUM_VOLTAGE, value);
    }

    /**
     * Maximum per-cell voltage when charged. 0: field not provided.
     */
    public float chargingMaximumVoltage() {
        return buffer.getFloat(offset + OFF_CHARGING_MAXIMUM_VOLTAGE);
    }

    public static void writeChargingMaximumVoltage(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_CHARGING_MAXIMUM_VOLTAGE, value);
    }

    /**
     * Maximum pack continuous charge current. 0: field not provided.
     */
    public float chargingMaximumCurrent() {
        return buffer.getFloat(offset + OFF_CHARGING_MAXIMUM_CURRENT);
    }

    public static void writeChargingMaximumCurrent(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_CHARGING_MAXIMUM_CURRENT, value);
    }

    /**
     * Battery nominal voltage. Used for conversion between Wh and Ah. 0: field not provided.
     */
    public float nominalVoltage() {
        return buffer.getFloat(offset + OFF_NOMINAL_VOLTAGE);
    }

    public static void writeNominalVoltage(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_NOMINAL_VOLTAGE, value);
    }

    /**
     * Maximum pack discharge current. 0: field not provided.
     */
    public float dischargeMaximumCurrent() {
        return buffer.getFloat(offset + OFF_DISCHARGE_MAXIMUM_CURRENT);
    }

    public static void writeDischargeMaximumCurrent(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DISCHARGE_MAXIMUM_CURRENT, value);
    }

    /**
     * Maximum pack discharge burst current. 0: field not provided.
     */
    public float dischargeMaximumBurstCurrent() {
        return buffer.getFloat(offset + OFF_DISCHARGE_MAXIMUM_BURST_CURRENT);
    }

    public static void writeDischargeMaximumBurstCurrent(ByteBuffer buffer, int offset,
            float value) {
        buffer.putFloat(offset + OFF_DISCHARGE_MAXIMUM_BURST_CURRENT, value);
    }

    /**
     * Fully charged design capacity. 0: field not provided.
     */
    public float designCapacity() {
        return buffer.getFloat(offset + OFF_DESIGN_CAPACITY);
    }

    public static void writeDesignCapacity(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DESIGN_CAPACITY, value);
    }

    /**
     * Predicted battery capacity when fully charged (accounting for battery degradation). NAN: field not provided.
     */
    public float fullChargeCapacity() {
        return buffer.getFloat(offset + OFF_FULL_CHARGE_CAPACITY);
    }

    public static void writeFullChargeCapacity(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FULL_CHARGE_CAPACITY, value);
    }

    /**
     * Manufacture date (DDMMYYYY) in ASCII characters, 0 terminated. All 0: field not provided.
     */
    public int manufactureDate(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MANUFACTURE_DATE + (index * 1)));
    }

    public static void writeManufactureDate(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 9);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_MANUFACTURE_DATE);
        dst.put(values, 0, limit);
    }

    public static void writeManufactureDate(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_MANUFACTURE_DATE + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Serial number in ASCII characters, 0 terminated. All 0: field not provided.
     */
    public int serialNumber(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SERIAL_NUMBER + (index * 1)));
    }

    public static void writeSerialNumber(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SERIAL_NUMBER);
        dst.put(values, 0, limit);
    }

    public static void writeSerialNumber(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_SERIAL_NUMBER + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Battery device name. Formatted as manufacturer name then product name, separated with an underscore (in ASCII characters), 0 terminated. All 0: field not provided.
     */
    public int name(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NAME + (index * 1)));
    }

    public static void writeName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 50);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_NAME + (index * 1);
        buffer.put(addr, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, int id, int batteryFunction, int type,
            int stateOfHealth, int cellsInSeries, int cycleCount, int weight,
            float dischargeMinimumVoltage, float chargingMinimumVoltage,
            float restingMinimumVoltage, float chargingMaximumVoltage, float chargingMaximumCurrent,
            float nominalVoltage, float dischargeMaximumCurrent, float dischargeMaximumBurstCurrent,
            float designCapacity, float fullChargeCapacity, byte[] manufactureDate,
            byte[] serialNumber, byte[] name) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_ID, (byte) id);
        buffer.put(offset + OFF_BATTERY_FUNCTION, (byte) batteryFunction);
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.put(offset + OFF_STATE_OF_HEALTH, (byte) stateOfHealth);
        buffer.put(offset + OFF_CELLS_IN_SERIES, (byte) cellsInSeries);
        buffer.putShort(offset + OFF_CYCLE_COUNT, (short) cycleCount);
        buffer.putShort(offset + OFF_WEIGHT, (short) weight);
        buffer.putFloat(offset + OFF_DISCHARGE_MINIMUM_VOLTAGE, dischargeMinimumVoltage);
        buffer.putFloat(offset + OFF_CHARGING_MINIMUM_VOLTAGE, chargingMinimumVoltage);
        buffer.putFloat(offset + OFF_RESTING_MINIMUM_VOLTAGE, restingMinimumVoltage);
        buffer.putFloat(offset + OFF_CHARGING_MAXIMUM_VOLTAGE, chargingMaximumVoltage);
        buffer.putFloat(offset + OFF_CHARGING_MAXIMUM_CURRENT, chargingMaximumCurrent);
        buffer.putFloat(offset + OFF_NOMINAL_VOLTAGE, nominalVoltage);
        buffer.putFloat(offset + OFF_DISCHARGE_MAXIMUM_CURRENT, dischargeMaximumCurrent);
        buffer.putFloat(offset + OFF_DISCHARGE_MAXIMUM_BURST_CURRENT, dischargeMaximumBurstCurrent);
        buffer.putFloat(offset + OFF_DESIGN_CAPACITY, designCapacity);
        buffer.putFloat(offset + OFF_FULL_CHARGE_CAPACITY, fullChargeCapacity);
        int limit_manufactureDate = Math.min(manufactureDate.length, 9);
        ByteBuffer dst_manufactureDate = buffer.duplicate();
        dst_manufactureDate.position(offset + OFF_MANUFACTURE_DATE);
        dst_manufactureDate.put(manufactureDate, 0, limit_manufactureDate);
        int limit_serialNumber = Math.min(serialNumber.length, 32);
        ByteBuffer dst_serialNumber = buffer.duplicate();
        dst_serialNumber.position(offset + OFF_SERIAL_NUMBER);
        dst_serialNumber.put(serialNumber, 0, limit_serialNumber);
        int limit_name = Math.min(name.length, 50);
        ByteBuffer dst_name = buffer.duplicate();
        dst_name.position(offset + OFF_NAME);
        dst_name.put(name, 0, limit_name);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.id, payload.batteryFunction, payload.type, payload.stateOfHealth, payload.cellsInSeries, payload.cycleCount, payload.weight, payload.dischargeMinimumVoltage, payload.chargingMinimumVoltage, payload.restingMinimumVoltage, payload.chargingMaximumVoltage, payload.chargingMaximumCurrent, payload.nominalVoltage, payload.dischargeMaximumCurrent, payload.dischargeMaximumBurstCurrent, payload.designCapacity, payload.fullChargeCapacity, payload.manufactureDate, payload.serialNumber, payload.name);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int id, int batteryFunction, int type, int stateOfHealth,
            int cellsInSeries, int cycleCount, int weight, float dischargeMinimumVoltage,
            float chargingMinimumVoltage, float restingMinimumVoltage, float chargingMaximumVoltage,
            float chargingMaximumCurrent, float nominalVoltage, float dischargeMaximumCurrent,
            float dischargeMaximumBurstCurrent, float designCapacity, float fullChargeCapacity,
            byte[] manufactureDate, byte[] serialNumber, byte[] name) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, id, batteryFunction, type, stateOfHealth, cellsInSeries, cycleCount, weight, dischargeMinimumVoltage, chargingMinimumVoltage, restingMinimumVoltage, chargingMaximumVoltage, chargingMaximumCurrent, nominalVoltage, dischargeMaximumCurrent, dischargeMaximumBurstCurrent, designCapacity, fullChargeCapacity, manufactureDate, serialNumber, name);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int id,
            int batteryFunction, int type, int stateOfHealth, int cellsInSeries, int cycleCount,
            int weight, float dischargeMinimumVoltage, float chargingMinimumVoltage,
            float restingMinimumVoltage, float chargingMaximumVoltage, float chargingMaximumCurrent,
            float nominalVoltage, float dischargeMaximumCurrent, float dischargeMaximumBurstCurrent,
            float designCapacity, float fullChargeCapacity, byte[] manufactureDate,
            byte[] serialNumber, byte[] name) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, id, batteryFunction, type, stateOfHealth, cellsInSeries, cycleCount, weight, dischargeMinimumVoltage, chargingMinimumVoltage, restingMinimumVoltage, chargingMaximumVoltage, chargingMaximumCurrent, nominalVoltage, dischargeMaximumCurrent, dischargeMaximumBurstCurrent, designCapacity, fullChargeCapacity, manufactureDate, serialNumber, name);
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
        public int id;

        public int batteryFunction;

        public int type;

        public int stateOfHealth;

        public int cellsInSeries;

        public int cycleCount;

        public int weight;

        public float dischargeMinimumVoltage;

        public float chargingMinimumVoltage;

        public float restingMinimumVoltage;

        public float chargingMaximumVoltage;

        public float chargingMaximumCurrent;

        public float nominalVoltage;

        public float dischargeMaximumCurrent;

        public float dischargeMaximumBurstCurrent;

        public float designCapacity;

        public float fullChargeCapacity;

        public byte[] manufactureDate;

        public byte[] serialNumber;

        public byte[] name;

        public Payload reset() {
            this.id = 0;
            this.batteryFunction = 0;
            this.type = 0;
            this.stateOfHealth = 0;
            this.cellsInSeries = 0;
            this.cycleCount = 0;
            this.weight = 0;
            this.dischargeMinimumVoltage = 0f;
            this.chargingMinimumVoltage = 0f;
            this.restingMinimumVoltage = 0f;
            this.chargingMaximumVoltage = 0f;
            this.chargingMaximumCurrent = 0f;
            this.nominalVoltage = 0f;
            this.dischargeMaximumCurrent = 0f;
            this.dischargeMaximumBurstCurrent = 0f;
            this.designCapacity = 0f;
            this.fullChargeCapacity = 0f;
            this.manufactureDate = null;
            this.serialNumber = null;
            this.name = null;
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
