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
 * MAVLink Message: BATTERY_STATUS (ID: 147)
 * Battery information. Updates GCS with flight controller battery status. Smart batteries also use this message, but may additionally send BATTERY_INFO.
 */
public final class BatteryStatusView extends MavlinkView {
    public static final int ID = 147;

    public static final int CRC = 154;

    public static final int LENGTH_V1 = 36;

    public static final int LENGTH_V2 = 54;

    private static final int OFF_ID = 32;

    private static final int OFF_BATTERY_FUNCTION = 33;

    private static final int OFF_TYPE = 34;

    private static final int OFF_TEMPERATURE = 8;

    private static final int OFF_VOLTAGES = 10;

    private static final int OFF_CURRENT_BATTERY = 30;

    private static final int OFF_CURRENT_CONSUMED = 0;

    private static final int OFF_ENERGY_CONSUMED = 4;

    private static final int OFF_BATTERY_REMAINING = 35;

    private static final int OFF_TIME_REMAINING = 36;

    private static final int OFF_CHARGE_STATE = 40;

    private static final int OFF_VOLTAGES_EXT = 41;

    private static final int OFF_MODE = 49;

    private static final int OFF_FAULT_BITMASK = 50;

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
     * Temperature of the battery. INT16_MAX for unknown temperature.
     */
    public short temperature() {
        return buffer.getShort(offset + OFF_TEMPERATURE);
    }

    public static void writeTemperature(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_TEMPERATURE, (short) value);
    }

    /**
     * Battery voltage of cells 1 to 10 (see voltages_ext for cells 11-14). Cells in this field above the valid cell count for this battery should have the UINT16_MAX value. If individual cell voltages are unknown or not measured for this battery, then the overall battery voltage should be filled in cell 0, with all others set to UINT16_MAX. If the voltage of the battery is greater than (UINT16_MAX - 1), then cell 0 should be set to (UINT16_MAX - 1), and cell 1 to the remaining voltage. This can be extended to multiple cells if the total voltage is greater than 2 * (UINT16_MAX - 1).
     */
    public int voltages(int index) {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_VOLTAGES + (index * 2)));
    }

    public static void writeVoltages(ByteBuffer buffer, int offset, int[] values) {
        int limit = Math.min(values.length, 10);
        for (int i = 0; i < limit; i++) {
            buffer.putShort(offset + OFF_VOLTAGES + (i * 2), (short) values[i]);
        }
    }

    public static void writeVoltages(ByteBuffer buffer, int offset, int index, int value) {
        int addr = offset + OFF_VOLTAGES + (index * 2);
        buffer.putShort(addr, (short) value);
    }

    /**
     * Battery current, -1: autopilot does not measure the current
     */
    public short currentBattery() {
        return buffer.getShort(offset + OFF_CURRENT_BATTERY);
    }

    public static void writeCurrentBattery(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_CURRENT_BATTERY, (short) value);
    }

    /**
     * Consumed charge, -1: autopilot does not provide consumption estimate
     */
    public int currentConsumed() {
        return buffer.getInt(offset + OFF_CURRENT_CONSUMED);
    }

    public static void writeCurrentConsumed(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_CURRENT_CONSUMED, (int) value);
    }

    /**
     * Consumed energy, -1: autopilot does not provide energy consumption estimate
     */
    public int energyConsumed() {
        return buffer.getInt(offset + OFF_ENERGY_CONSUMED);
    }

    public static void writeEnergyConsumed(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_ENERGY_CONSUMED, (int) value);
    }

    /**
     * Remaining battery energy. Values: [0-100], -1: autopilot does not estimate the remaining battery.
     */
    public int batteryRemaining() {
        return buffer.get(offset + OFF_BATTERY_REMAINING);
    }

    public static void writeBatteryRemaining(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_BATTERY_REMAINING, (byte) value);
    }

    /**
     * Remaining battery time, 0: autopilot does not provide remaining battery time estimate
     */
    public int timeRemaining() {
        return buffer.getInt(offset + OFF_TIME_REMAINING);
    }

    public static void writeTimeRemaining(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_TIME_REMAINING, (int) value);
    }

    /**
     * State for extent of discharge, provided by autopilot for warning or external reactions
     */
    public int chargeState() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CHARGE_STATE));
    }

    public static void writeChargeState(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CHARGE_STATE, (byte) value);
    }

    /**
     * Battery voltages for cells 11 to 14. Cells above the valid cell count for this battery should have a value of 0, where zero indicates not supported (note, this is different than for the voltages field and allows empty byte truncation). If the measured value is 0 then 1 should be sent instead.
     */
    public int voltagesExt(int index) {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_VOLTAGES_EXT + (index * 2)));
    }

    public static void writeVoltagesExt(ByteBuffer buffer, int offset, int[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putShort(offset + OFF_VOLTAGES_EXT + (i * 2), (short) values[i]);
        }
    }

    public static void writeVoltagesExt(ByteBuffer buffer, int offset, int index, int value) {
        int addr = offset + OFF_VOLTAGES_EXT + (index * 2);
        buffer.putShort(addr, (short) value);
    }

    /**
     * Battery mode. Default (0) is that battery mode reporting is not supported or battery is in normal-use mode.
     */
    public int mode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MODE));
    }

    public static void writeMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MODE, (byte) value);
    }

    /**
     * Fault/health indications. These should be set when charge_state is MAV_BATTERY_CHARGE_STATE_FAILED or MAV_BATTERY_CHARGE_STATE_UNHEALTHY (if not, fault reporting is not supported).
     */
    public long faultBitmask() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FAULT_BITMASK));
    }

    public static void writeFaultBitmask(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FAULT_BITMASK, (int) value);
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
            short temperature, int[] voltages, short currentBattery, int currentConsumed,
            int energyConsumed, byte batteryRemaining, int timeRemaining, int chargeState,
            int[] voltagesExt, int mode, long faultBitmask) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_ID, (byte) id);
        buffer.put(offset + OFF_BATTERY_FUNCTION, (byte) batteryFunction);
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.putShort(offset + OFF_TEMPERATURE, (short) temperature);
        int limit_voltages = Math.min(voltages.length, 10);
        for (int i = 0; i < limit_voltages; i++) {
            buffer.putShort(offset + OFF_VOLTAGES + (i * 2), (short) voltages[i]);
        }
        buffer.putShort(offset + OFF_CURRENT_BATTERY, (short) currentBattery);
        buffer.putInt(offset + OFF_CURRENT_CONSUMED, (int) currentConsumed);
        buffer.putInt(offset + OFF_ENERGY_CONSUMED, (int) energyConsumed);
        buffer.put(offset + OFF_BATTERY_REMAINING, (byte) batteryRemaining);
        buffer.putInt(offset + OFF_TIME_REMAINING, (int) timeRemaining);
        buffer.put(offset + OFF_CHARGE_STATE, (byte) chargeState);
        int limit_voltagesExt = Math.min(voltagesExt.length, 4);
        for (int i = 0; i < limit_voltagesExt; i++) {
            buffer.putShort(offset + OFF_VOLTAGES_EXT + (i * 2), (short) voltagesExt[i]);
        }
        buffer.put(offset + OFF_MODE, (byte) mode);
        buffer.putInt(offset + OFF_FAULT_BITMASK, (int) faultBitmask);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.id, payload.batteryFunction, payload.type, payload.temperature, payload.voltages, payload.currentBattery, payload.currentConsumed, payload.energyConsumed, payload.batteryRemaining, payload.timeRemaining, payload.chargeState, payload.voltagesExt, payload.mode, payload.faultBitmask);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int id, int batteryFunction, int type, short temperature, int[] voltages,
            short currentBattery, int currentConsumed, int energyConsumed, byte batteryRemaining,
            int timeRemaining, int chargeState, int[] voltagesExt, int mode, long faultBitmask) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, id, batteryFunction, type, temperature, voltages, currentBattery, currentConsumed, energyConsumed, batteryRemaining, timeRemaining, chargeState, voltagesExt, mode, faultBitmask);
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
            int batteryFunction, int type, short temperature, int[] voltages, short currentBattery,
            int currentConsumed, int energyConsumed, byte batteryRemaining, int timeRemaining,
            int chargeState, int[] voltagesExt, int mode, long faultBitmask) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, id, batteryFunction, type, temperature, voltages, currentBattery, currentConsumed, energyConsumed, batteryRemaining, timeRemaining, chargeState, voltagesExt, mode, faultBitmask);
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

        public short temperature;

        public int[] voltages;

        public short currentBattery;

        public int currentConsumed;

        public int energyConsumed;

        public byte batteryRemaining;

        public int timeRemaining;

        public int chargeState;

        public int[] voltagesExt;

        public int mode;

        public long faultBitmask;

        public Payload reset() {
            this.id = 0;
            this.batteryFunction = 0;
            this.type = 0;
            this.temperature = (short) 0;
            this.voltages = null;
            this.currentBattery = (short) 0;
            this.currentConsumed = 0;
            this.energyConsumed = 0;
            this.batteryRemaining = (byte) 0;
            this.timeRemaining = 0;
            this.chargeState = 0;
            this.voltagesExt = null;
            this.mode = 0;
            this.faultBitmask = 0L;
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
