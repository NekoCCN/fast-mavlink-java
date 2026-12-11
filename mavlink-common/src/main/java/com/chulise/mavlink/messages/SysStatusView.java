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
 * MAVLink Message: SYS_STATUS (ID: 1)
 * Sensor and subsystem status information. Provides a compact representation of sensor/subsystem status and a few other basic statistics.
 */
public final class SysStatusView extends MavlinkView {
    public static final int ID = 1;

    public static final int CRC = 124;

    public static final int LENGTH_V1 = 31;

    public static final int LENGTH_V2 = 43;

    private static final int OFF_ONBOARD_CONTROL_SENSORS_PRESENT = 0;

    private static final int OFF_ONBOARD_CONTROL_SENSORS_ENABLED = 4;

    private static final int OFF_ONBOARD_CONTROL_SENSORS_HEALTH = 8;

    private static final int OFF_LOAD = 12;

    private static final int OFF_VOLTAGE_BATTERY = 14;

    private static final int OFF_CURRENT_BATTERY = 16;

    private static final int OFF_BATTERY_REMAINING = 30;

    private static final int OFF_DROP_RATE_COMM = 18;

    private static final int OFF_ERRORS_COMM = 20;

    private static final int OFF_ERRORS_COUNT1 = 22;

    private static final int OFF_ERRORS_COUNT2 = 24;

    private static final int OFF_ERRORS_COUNT3 = 26;

    private static final int OFF_ERRORS_COUNT4 = 28;

    private static final int OFF_ONBOARD_CONTROL_SENSORS_PRESENT_EXTENDED = 31;

    private static final int OFF_ONBOARD_CONTROL_SENSORS_ENABLED_EXTENDED = 35;

    private static final int OFF_ONBOARD_CONTROL_SENSORS_HEALTH_EXTENDED = 39;

    /**
     * Bitmap showing which onboard controllers and sensors are present. Value of 0: not present. Value of 1: present.
     */
    public long onboardControlSensorsPresent() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ONBOARD_CONTROL_SENSORS_PRESENT));
    }

    public static void writeOnboardControlSensorsPresent(ByteBuffer buffer, int offset,
            long value) {
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_PRESENT, (int) value);
    }

    /**
     * Bitmap showing which onboard controllers and sensors are enabled:  Value of 0: not enabled. Value of 1: enabled.
     */
    public long onboardControlSensorsEnabled() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ONBOARD_CONTROL_SENSORS_ENABLED));
    }

    public static void writeOnboardControlSensorsEnabled(ByteBuffer buffer, int offset,
            long value) {
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_ENABLED, (int) value);
    }

    /**
     * Bitmap showing which onboard controllers and sensors have an error (or are operational). Value of 0: error. Value of 1: healthy.
     */
    public long onboardControlSensorsHealth() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ONBOARD_CONTROL_SENSORS_HEALTH));
    }

    public static void writeOnboardControlSensorsHealth(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_HEALTH, (int) value);
    }

    /**
     * Maximum usage in percent of the mainloop time. Values: [0-1000] - should always be below 1000
     */
    public int load() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_LOAD));
    }

    public static void writeLoad(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_LOAD, (short) value);
    }

    /**
     * Battery voltage, UINT16_MAX: Voltage not sent by autopilot
     */
    public int voltageBattery() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_VOLTAGE_BATTERY));
    }

    public static void writeVoltageBattery(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_VOLTAGE_BATTERY, (short) value);
    }

    /**
     * Battery current, -1: Current not sent by autopilot
     */
    public short currentBattery() {
        return buffer.getShort(offset + OFF_CURRENT_BATTERY);
    }

    public static void writeCurrentBattery(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_CURRENT_BATTERY, (short) value);
    }

    /**
     * Battery energy remaining, -1: Battery remaining energy not sent by autopilot
     */
    public int batteryRemaining() {
        return buffer.get(offset + OFF_BATTERY_REMAINING);
    }

    public static void writeBatteryRemaining(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_BATTERY_REMAINING, (byte) value);
    }

    /**
     * Communication drop rate, (UART, I2C, SPI, CAN), dropped packets on all links (packets that were corrupted on reception on the MAV)
     */
    public int dropRateComm() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_DROP_RATE_COMM));
    }

    public static void writeDropRateComm(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_DROP_RATE_COMM, (short) value);
    }

    /**
     * Communication errors (UART, I2C, SPI, CAN), dropped packets on all links (packets that were corrupted on reception on the MAV)
     */
    public int errorsComm() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ERRORS_COMM));
    }

    public static void writeErrorsComm(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ERRORS_COMM, (short) value);
    }

    /**
     * Autopilot-specific errors
     */
    public int errorsCount1() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ERRORS_COUNT1));
    }

    public static void writeErrorsCount1(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ERRORS_COUNT1, (short) value);
    }

    /**
     * Autopilot-specific errors
     */
    public int errorsCount2() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ERRORS_COUNT2));
    }

    public static void writeErrorsCount2(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ERRORS_COUNT2, (short) value);
    }

    /**
     * Autopilot-specific errors
     */
    public int errorsCount3() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ERRORS_COUNT3));
    }

    public static void writeErrorsCount3(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ERRORS_COUNT3, (short) value);
    }

    /**
     * Autopilot-specific errors
     */
    public int errorsCount4() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ERRORS_COUNT4));
    }

    public static void writeErrorsCount4(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ERRORS_COUNT4, (short) value);
    }

    /**
     * Bitmap showing which onboard controllers and sensors are present. Value of 0: not present. Value of 1: present.
     */
    public long onboardControlSensorsPresentExtended() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ONBOARD_CONTROL_SENSORS_PRESENT_EXTENDED));
    }

    public static void writeOnboardControlSensorsPresentExtended(ByteBuffer buffer, int offset,
            long value) {
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_PRESENT_EXTENDED, (int) value);
    }

    /**
     * Bitmap showing which onboard controllers and sensors are enabled:  Value of 0: not enabled. Value of 1: enabled.
     */
    public long onboardControlSensorsEnabledExtended() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ONBOARD_CONTROL_SENSORS_ENABLED_EXTENDED));
    }

    public static void writeOnboardControlSensorsEnabledExtended(ByteBuffer buffer, int offset,
            long value) {
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_ENABLED_EXTENDED, (int) value);
    }

    /**
     * Bitmap showing which onboard controllers and sensors have an error (or are operational). Value of 0: error. Value of 1: healthy.
     */
    public long onboardControlSensorsHealthExtended() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ONBOARD_CONTROL_SENSORS_HEALTH_EXTENDED));
    }

    public static void writeOnboardControlSensorsHealthExtended(ByteBuffer buffer, int offset,
            long value) {
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_HEALTH_EXTENDED, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, long onboardControlSensorsPresent,
            long onboardControlSensorsEnabled, long onboardControlSensorsHealth, int load,
            int voltageBattery, short currentBattery, byte batteryRemaining, int dropRateComm,
            int errorsComm, int errorsCount1, int errorsCount2, int errorsCount3, int errorsCount4,
            long onboardControlSensorsPresentExtended, long onboardControlSensorsEnabledExtended,
            long onboardControlSensorsHealthExtended) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_PRESENT, (int) onboardControlSensorsPresent);
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_ENABLED, (int) onboardControlSensorsEnabled);
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_HEALTH, (int) onboardControlSensorsHealth);
        buffer.putShort(offset + OFF_LOAD, (short) load);
        buffer.putShort(offset + OFF_VOLTAGE_BATTERY, (short) voltageBattery);
        buffer.putShort(offset + OFF_CURRENT_BATTERY, (short) currentBattery);
        buffer.put(offset + OFF_BATTERY_REMAINING, (byte) batteryRemaining);
        buffer.putShort(offset + OFF_DROP_RATE_COMM, (short) dropRateComm);
        buffer.putShort(offset + OFF_ERRORS_COMM, (short) errorsComm);
        buffer.putShort(offset + OFF_ERRORS_COUNT1, (short) errorsCount1);
        buffer.putShort(offset + OFF_ERRORS_COUNT2, (short) errorsCount2);
        buffer.putShort(offset + OFF_ERRORS_COUNT3, (short) errorsCount3);
        buffer.putShort(offset + OFF_ERRORS_COUNT4, (short) errorsCount4);
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_PRESENT_EXTENDED, (int) onboardControlSensorsPresentExtended);
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_ENABLED_EXTENDED, (int) onboardControlSensorsEnabledExtended);
        buffer.putInt(offset + OFF_ONBOARD_CONTROL_SENSORS_HEALTH_EXTENDED, (int) onboardControlSensorsHealthExtended);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.onboardControlSensorsPresent, payload.onboardControlSensorsEnabled, payload.onboardControlSensorsHealth, payload.load, payload.voltageBattery, payload.currentBattery, payload.batteryRemaining, payload.dropRateComm, payload.errorsComm, payload.errorsCount1, payload.errorsCount2, payload.errorsCount3, payload.errorsCount4, payload.onboardControlSensorsPresentExtended, payload.onboardControlSensorsEnabledExtended, payload.onboardControlSensorsHealthExtended);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long onboardControlSensorsPresent, long onboardControlSensorsEnabled,
            long onboardControlSensorsHealth, int load, int voltageBattery, short currentBattery,
            byte batteryRemaining, int dropRateComm, int errorsComm, int errorsCount1,
            int errorsCount2, int errorsCount3, int errorsCount4,
            long onboardControlSensorsPresentExtended, long onboardControlSensorsEnabledExtended,
            long onboardControlSensorsHealthExtended) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, onboardControlSensorsPresent, onboardControlSensorsEnabled, onboardControlSensorsHealth, load, voltageBattery, currentBattery, batteryRemaining, dropRateComm, errorsComm, errorsCount1, errorsCount2, errorsCount3, errorsCount4, onboardControlSensorsPresentExtended, onboardControlSensorsEnabledExtended, onboardControlSensorsHealthExtended);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp,
            long onboardControlSensorsPresent, long onboardControlSensorsEnabled,
            long onboardControlSensorsHealth, int load, int voltageBattery, short currentBattery,
            byte batteryRemaining, int dropRateComm, int errorsComm, int errorsCount1,
            int errorsCount2, int errorsCount3, int errorsCount4,
            long onboardControlSensorsPresentExtended, long onboardControlSensorsEnabledExtended,
            long onboardControlSensorsHealthExtended) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, onboardControlSensorsPresent, onboardControlSensorsEnabled, onboardControlSensorsHealth, load, voltageBattery, currentBattery, batteryRemaining, dropRateComm, errorsComm, errorsCount1, errorsCount2, errorsCount3, errorsCount4, onboardControlSensorsPresentExtended, onboardControlSensorsEnabledExtended, onboardControlSensorsHealthExtended);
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
        public long onboardControlSensorsPresent;

        public long onboardControlSensorsEnabled;

        public long onboardControlSensorsHealth;

        public int load;

        public int voltageBattery;

        public short currentBattery;

        public byte batteryRemaining;

        public int dropRateComm;

        public int errorsComm;

        public int errorsCount1;

        public int errorsCount2;

        public int errorsCount3;

        public int errorsCount4;

        public long onboardControlSensorsPresentExtended;

        public long onboardControlSensorsEnabledExtended;

        public long onboardControlSensorsHealthExtended;

        public Payload reset() {
            this.onboardControlSensorsPresent = 0L;
            this.onboardControlSensorsEnabled = 0L;
            this.onboardControlSensorsHealth = 0L;
            this.load = 0;
            this.voltageBattery = 0;
            this.currentBattery = (short) 0;
            this.batteryRemaining = (byte) 0;
            this.dropRateComm = 0;
            this.errorsComm = 0;
            this.errorsCount1 = 0;
            this.errorsCount2 = 0;
            this.errorsCount3 = 0;
            this.errorsCount4 = 0;
            this.onboardControlSensorsPresentExtended = 0L;
            this.onboardControlSensorsEnabledExtended = 0L;
            this.onboardControlSensorsHealthExtended = 0L;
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
