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
 * MAVLink Message: FUEL_STATUS (ID: 371)
 * Fuel status.
 *         This message provides "generic" fuel level information for  in a GCS and for triggering failsafes in an autopilot.
 *         The fuel type and associated units for fields in this message are defined in the enum MAV_FUEL_TYPE.
 *
 *         The reported `consumed_fuel` and `remaining_fuel` must only be supplied if measured: they must not be inferred from the `maximum_fuel` and the other value.
 *         A recipient can assume that if these fields are supplied they are accurate.
 *         If not provided, the recipient can infer `remaining_fuel` from `maximum_fuel` and `consumed_fuel` on the assumption that the fuel was initially at its maximum (this is what battery monitors assume).
 *         Note however that this is an assumption, and the UI should prompt the user appropriately (i.e. notify user that they should fill the tank before boot).
 *
 *         This kind of information may also be sent in fuel-specific messages such as BATTERY_STATUS_V2.
 *         If both messages are sent for the same fuel system, the ids and corresponding information must match.
 *
 *         This should be streamed (nominally at 0.1 Hz).
 */
public final class FuelStatusView extends MavlinkView {
    public static final int ID = 371;

    public static final int CRC = 10;

    public static final int LENGTH_V1 = 26;

    public static final int LENGTH_V2 = 26;

    private static final int OFF_ID = 24;

    private static final int OFF_MAXIMUM_FUEL = 0;

    private static final int OFF_CONSUMED_FUEL = 4;

    private static final int OFF_REMAINING_FUEL = 8;

    private static final int OFF_PERCENT_REMAINING = 25;

    private static final int OFF_FLOW_RATE = 12;

    private static final int OFF_TEMPERATURE = 16;

    private static final int OFF_FUEL_TYPE = 20;

    /**
     * Fuel ID. Must match ID of other messages for same fuel system, such as BATTERY_STATUS_V2.
     */
    public int id() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ID, (byte) value);
    }

    /**
     * Capacity when full. Must be provided.
     */
    public float maximumFuel() {
        return buffer.getFloat(offset + OFF_MAXIMUM_FUEL);
    }

    public static void writeMaximumFuel(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MAXIMUM_FUEL, value);
    }

    /**
     * Consumed fuel (measured). This value should not be inferred: if not measured set to NaN. NaN: field not provided.
     */
    public float consumedFuel() {
        return buffer.getFloat(offset + OFF_CONSUMED_FUEL);
    }

    public static void writeConsumedFuel(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_CONSUMED_FUEL, value);
    }

    /**
     * Remaining fuel until empty (measured). The value should not be inferred: if not measured set to NaN. NaN: field not provided.
     */
    public float remainingFuel() {
        return buffer.getFloat(offset + OFF_REMAINING_FUEL);
    }

    public static void writeRemainingFuel(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_REMAINING_FUEL, value);
    }

    /**
     * Percentage of remaining fuel, relative to full. Values: [0-100], UINT8_MAX: field not provided.
     */
    public int percentRemaining() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PERCENT_REMAINING));
    }

    public static void writePercentRemaining(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PERCENT_REMAINING, (byte) value);
    }

    /**
     * Positive value when emptying/using, and negative if filling/replacing. NaN: field not provided.
     */
    public float flowRate() {
        return buffer.getFloat(offset + OFF_FLOW_RATE);
    }

    public static void writeFlowRate(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FLOW_RATE, value);
    }

    /**
     * Fuel temperature. NaN: field not provided.
     */
    public float temperature() {
        return buffer.getFloat(offset + OFF_TEMPERATURE);
    }

    public static void writeTemperature(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_TEMPERATURE, value);
    }

    /**
     * Fuel type. Defines units for fuel capacity and consumption fields above.
     */
    public long fuelType() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FUEL_TYPE));
    }

    public static void writeFuelType(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FUEL_TYPE, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, int id, float maximumFuel,
            float consumedFuel, float remainingFuel, int percentRemaining, float flowRate,
            float temperature, long fuelType) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_ID, (byte) id);
        buffer.putFloat(offset + OFF_MAXIMUM_FUEL, maximumFuel);
        buffer.putFloat(offset + OFF_CONSUMED_FUEL, consumedFuel);
        buffer.putFloat(offset + OFF_REMAINING_FUEL, remainingFuel);
        buffer.put(offset + OFF_PERCENT_REMAINING, (byte) percentRemaining);
        buffer.putFloat(offset + OFF_FLOW_RATE, flowRate);
        buffer.putFloat(offset + OFF_TEMPERATURE, temperature);
        buffer.putInt(offset + OFF_FUEL_TYPE, (int) fuelType);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.id, payload.maximumFuel, payload.consumedFuel, payload.remainingFuel, payload.percentRemaining, payload.flowRate, payload.temperature, payload.fuelType);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int id, float maximumFuel, float consumedFuel, float remainingFuel,
            int percentRemaining, float flowRate, float temperature, long fuelType) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, id, maximumFuel, consumedFuel, remainingFuel, percentRemaining, flowRate, temperature, fuelType);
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
            float maximumFuel, float consumedFuel, float remainingFuel, int percentRemaining,
            float flowRate, float temperature, long fuelType) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, id, maximumFuel, consumedFuel, remainingFuel, percentRemaining, flowRate, temperature, fuelType);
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

        public float maximumFuel;

        public float consumedFuel;

        public float remainingFuel;

        public int percentRemaining;

        public float flowRate;

        public float temperature;

        public long fuelType;

        public Payload reset() {
            this.id = 0;
            this.maximumFuel = 0f;
            this.consumedFuel = 0f;
            this.remainingFuel = 0f;
            this.percentRemaining = 0;
            this.flowRate = 0f;
            this.temperature = 0f;
            this.fuelType = 0L;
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
