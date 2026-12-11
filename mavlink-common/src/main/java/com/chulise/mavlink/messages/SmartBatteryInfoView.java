package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Integer;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: SMART_BATTERY_INFO (ID: 370)
 * Smart Battery information (static/infrequent update). Use for updates from: smart battery to flight stack, flight stack to GCS. Use BATTERY_STATUS for the frequent battery updates.
 */
public final class SmartBatteryInfoView extends MavlinkView {
    public static final int ID = 370;

    public static final int CRC = 75;

    public static final int LENGTH_V1 = 87;

    public static final int LENGTH_V2 = 109;

    private static final int OFF_ID = 18;

    private static final int OFF_BATTERY_FUNCTION = 19;

    private static final int OFF_TYPE = 20;

    private static final int OFF_CAPACITY_FULL_SPECIFICATION = 0;

    private static final int OFF_CAPACITY_FULL = 4;

    private static final int OFF_CYCLE_COUNT = 8;

    private static final int OFF_SERIAL_NUMBER = 21;

    private static final int OFF_DEVICE_NAME = 37;

    private static final int OFF_WEIGHT = 10;

    private static final int OFF_DISCHARGE_MINIMUM_VOLTAGE = 12;

    private static final int OFF_CHARGING_MINIMUM_VOLTAGE = 14;

    private static final int OFF_RESTING_MINIMUM_VOLTAGE = 16;

    private static final int OFF_CHARGING_MAXIMUM_VOLTAGE = 87;

    private static final int OFF_CELLS_IN_SERIES = 89;

    private static final int OFF_DISCHARGE_MAXIMUM_CURRENT = 90;

    private static final int OFF_DISCHARGE_MAXIMUM_BURST_CURRENT = 94;

    private static final int OFF_MANUFACTURE_DATE = 98;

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
     * Function of the battery
     */
    public int batteryFunction() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BATTERY_FUNCTION));
    }

    public static void writeBatteryFunction(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BATTERY_FUNCTION, (byte) value);
    }

    /**
     * Type (chemistry) of the battery
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * Capacity when full according to manufacturer, -1: field not provided.
     */
    public int capacityFullSpecification() {
        return buffer.getInt(offset + OFF_CAPACITY_FULL_SPECIFICATION);
    }

    public static void writeCapacityFullSpecification(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_CAPACITY_FULL_SPECIFICATION, (int) value);
    }

    /**
     * Capacity when full (accounting for battery degradation), -1: field not provided.
     */
    public int capacityFull() {
        return buffer.getInt(offset + OFF_CAPACITY_FULL);
    }

    public static void writeCapacityFull(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_CAPACITY_FULL, (int) value);
    }

    /**
     * Charge/discharge cycle count. UINT16_MAX: field not provided.
     */
    public int cycleCount() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CYCLE_COUNT));
    }

    public static void writeCycleCount(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CYCLE_COUNT, (short) value);
    }

    /**
     * Serial number in ASCII characters, 0 terminated. All 0: field not provided.
     */
    public int serialNumber(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SERIAL_NUMBER + (index * 1)));
    }

    public static void writeSerialNumber(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 16);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SERIAL_NUMBER);
        dst.put(values, 0, limit);
    }

    public static void writeSerialNumber(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_SERIAL_NUMBER + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Static device name in ASCII characters, 0 terminated. All 0: field not provided. Encode as manufacturer name then product name separated using an underscore.
     */
    public int deviceName(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DEVICE_NAME + (index * 1)));
    }

    public static void writeDeviceName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 50);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_DEVICE_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeDeviceName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_DEVICE_NAME + (index * 1);
        buffer.put(addr, (byte) value);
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
     * Minimum per-cell voltage when discharging. If not supplied set to UINT16_MAX value.
     */
    public int dischargeMinimumVoltage() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_DISCHARGE_MINIMUM_VOLTAGE));
    }

    public static void writeDischargeMinimumVoltage(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_DISCHARGE_MINIMUM_VOLTAGE, (short) value);
    }

    /**
     * Minimum per-cell voltage when charging. If not supplied set to UINT16_MAX value.
     */
    public int chargingMinimumVoltage() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHARGING_MINIMUM_VOLTAGE));
    }

    public static void writeChargingMinimumVoltage(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHARGING_MINIMUM_VOLTAGE, (short) value);
    }

    /**
     * Minimum per-cell voltage when resting. If not supplied set to UINT16_MAX value.
     */
    public int restingMinimumVoltage() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_RESTING_MINIMUM_VOLTAGE));
    }

    public static void writeRestingMinimumVoltage(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_RESTING_MINIMUM_VOLTAGE, (short) value);
    }

    /**
     * Maximum per-cell voltage when charged. 0: field not provided.
     */
    public int chargingMaximumVoltage() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHARGING_MAXIMUM_VOLTAGE));
    }

    public static void writeChargingMaximumVoltage(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHARGING_MAXIMUM_VOLTAGE, (short) value);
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
     * Maximum pack discharge current. 0: field not provided.
     */
    public long dischargeMaximumCurrent() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_DISCHARGE_MAXIMUM_CURRENT));
    }

    public static void writeDischargeMaximumCurrent(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_DISCHARGE_MAXIMUM_CURRENT, (int) value);
    }

    /**
     * Maximum pack discharge burst current. 0: field not provided.
     */
    public long dischargeMaximumBurstCurrent() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_DISCHARGE_MAXIMUM_BURST_CURRENT));
    }

    public static void writeDischargeMaximumBurstCurrent(ByteBuffer buffer, int offset,
            long value) {
        buffer.putInt(offset + OFF_DISCHARGE_MAXIMUM_BURST_CURRENT, (int) value);
    }

    /**
     * Manufacture date (DD/MM/YYYY) in ASCII characters, 0 terminated. All 0: field not provided.
     */
    public int manufactureDate(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MANUFACTURE_DATE + (index * 1)));
    }

    public static void writeManufactureDate(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 11);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_MANUFACTURE_DATE);
        dst.put(values, 0, limit);
    }

    public static void writeManufactureDate(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_MANUFACTURE_DATE + (index * 1);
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
            int capacityFullSpecification, int capacityFull, int cycleCount, byte[] serialNumber,
            byte[] deviceName, int weight, int dischargeMinimumVoltage, int chargingMinimumVoltage,
            int restingMinimumVoltage, int chargingMaximumVoltage, int cellsInSeries,
            long dischargeMaximumCurrent, long dischargeMaximumBurstCurrent,
            byte[] manufactureDate) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_ID, (byte) id);
        buffer.put(offset + OFF_BATTERY_FUNCTION, (byte) batteryFunction);
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.putInt(offset + OFF_CAPACITY_FULL_SPECIFICATION, (int) capacityFullSpecification);
        buffer.putInt(offset + OFF_CAPACITY_FULL, (int) capacityFull);
        buffer.putShort(offset + OFF_CYCLE_COUNT, (short) cycleCount);
        int limit_serialNumber = Math.min(serialNumber.length, 16);
        ByteBuffer dst_serialNumber = buffer.duplicate();
        dst_serialNumber.position(offset + OFF_SERIAL_NUMBER);
        dst_serialNumber.put(serialNumber, 0, limit_serialNumber);
        int limit_deviceName = Math.min(deviceName.length, 50);
        ByteBuffer dst_deviceName = buffer.duplicate();
        dst_deviceName.position(offset + OFF_DEVICE_NAME);
        dst_deviceName.put(deviceName, 0, limit_deviceName);
        buffer.putShort(offset + OFF_WEIGHT, (short) weight);
        buffer.putShort(offset + OFF_DISCHARGE_MINIMUM_VOLTAGE, (short) dischargeMinimumVoltage);
        buffer.putShort(offset + OFF_CHARGING_MINIMUM_VOLTAGE, (short) chargingMinimumVoltage);
        buffer.putShort(offset + OFF_RESTING_MINIMUM_VOLTAGE, (short) restingMinimumVoltage);
        buffer.putShort(offset + OFF_CHARGING_MAXIMUM_VOLTAGE, (short) chargingMaximumVoltage);
        buffer.put(offset + OFF_CELLS_IN_SERIES, (byte) cellsInSeries);
        buffer.putInt(offset + OFF_DISCHARGE_MAXIMUM_CURRENT, (int) dischargeMaximumCurrent);
        buffer.putInt(offset + OFF_DISCHARGE_MAXIMUM_BURST_CURRENT, (int) dischargeMaximumBurstCurrent);
        int limit_manufactureDate = Math.min(manufactureDate.length, 11);
        ByteBuffer dst_manufactureDate = buffer.duplicate();
        dst_manufactureDate.position(offset + OFF_MANUFACTURE_DATE);
        dst_manufactureDate.put(manufactureDate, 0, limit_manufactureDate);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.id, payload.batteryFunction, payload.type, payload.capacityFullSpecification, payload.capacityFull, payload.cycleCount, payload.serialNumber, payload.deviceName, payload.weight, payload.dischargeMinimumVoltage, payload.chargingMinimumVoltage, payload.restingMinimumVoltage, payload.chargingMaximumVoltage, payload.cellsInSeries, payload.dischargeMaximumCurrent, payload.dischargeMaximumBurstCurrent, payload.manufactureDate);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int id, int batteryFunction, int type, int capacityFullSpecification,
            int capacityFull, int cycleCount, byte[] serialNumber, byte[] deviceName, int weight,
            int dischargeMinimumVoltage, int chargingMinimumVoltage, int restingMinimumVoltage,
            int chargingMaximumVoltage, int cellsInSeries, long dischargeMaximumCurrent,
            long dischargeMaximumBurstCurrent, byte[] manufactureDate) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, id, batteryFunction, type, capacityFullSpecification, capacityFull, cycleCount, serialNumber, deviceName, weight, dischargeMinimumVoltage, chargingMinimumVoltage, restingMinimumVoltage, chargingMaximumVoltage, cellsInSeries, dischargeMaximumCurrent, dischargeMaximumBurstCurrent, manufactureDate);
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
            int batteryFunction, int type, int capacityFullSpecification, int capacityFull,
            int cycleCount, byte[] serialNumber, byte[] deviceName, int weight,
            int dischargeMinimumVoltage, int chargingMinimumVoltage, int restingMinimumVoltage,
            int chargingMaximumVoltage, int cellsInSeries, long dischargeMaximumCurrent,
            long dischargeMaximumBurstCurrent, byte[] manufactureDate) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, id, batteryFunction, type, capacityFullSpecification, capacityFull, cycleCount, serialNumber, deviceName, weight, dischargeMinimumVoltage, chargingMinimumVoltage, restingMinimumVoltage, chargingMaximumVoltage, cellsInSeries, dischargeMaximumCurrent, dischargeMaximumBurstCurrent, manufactureDate);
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

        public int capacityFullSpecification;

        public int capacityFull;

        public int cycleCount;

        public byte[] serialNumber;

        public byte[] deviceName;

        public int weight;

        public int dischargeMinimumVoltage;

        public int chargingMinimumVoltage;

        public int restingMinimumVoltage;

        public int chargingMaximumVoltage;

        public int cellsInSeries;

        public long dischargeMaximumCurrent;

        public long dischargeMaximumBurstCurrent;

        public byte[] manufactureDate;

        public Payload reset() {
            this.id = 0;
            this.batteryFunction = 0;
            this.type = 0;
            this.capacityFullSpecification = 0;
            this.capacityFull = 0;
            this.cycleCount = 0;
            this.serialNumber = null;
            this.deviceName = null;
            this.weight = 0;
            this.dischargeMinimumVoltage = 0;
            this.chargingMinimumVoltage = 0;
            this.restingMinimumVoltage = 0;
            this.chargingMaximumVoltage = 0;
            this.cellsInSeries = 0;
            this.dischargeMaximumCurrent = 0L;
            this.dischargeMaximumBurstCurrent = 0L;
            this.manufactureDate = null;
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
