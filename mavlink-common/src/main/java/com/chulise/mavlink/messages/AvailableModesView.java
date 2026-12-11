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
 * MAVLink Message: AVAILABLE_MODES (ID: 435)
 * Information about a flight mode.
 *
 *         The message can be enumerated to get information for all modes, or requested for a particular mode, using MAV_CMD_REQUEST_MESSAGE.
 *         Specify 0 in param2 to request that the message is emitted for all available modes or the specific index for just one mode.
 *         The modes must be available/settable for the current vehicle/frame type.
 *         Each mode should only be emitted once (even if it is both standard and custom).
 *         Note that the current mode should be emitted in CURRENT_MODE, and that if the mode list can change then AVAILABLE_MODES_MONITOR must be emitted on first change and subsequently streamed.
 *         See https://mavlink.io/en/services/standard_modes.html
 */
public final class AvailableModesView extends MavlinkView {
    public static final int ID = 435;

    public static final int CRC = 134;

    public static final int LENGTH_V1 = 46;

    public static final int LENGTH_V2 = 46;

    private static final int OFF_NUMBER_MODES = 8;

    private static final int OFF_MODE_INDEX = 9;

    private static final int OFF_STANDARD_MODE = 10;

    private static final int OFF_CUSTOM_MODE = 0;

    private static final int OFF_PROPERTIES = 4;

    private static final int OFF_MODE_NAME = 11;

    /**
     * The total number of available modes for the current vehicle type.
     */
    public int numberModes() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NUMBER_MODES));
    }

    public static void writeNumberModes(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_NUMBER_MODES, (byte) value);
    }

    /**
     * The current mode index within number_modes, indexed from 1. The index is not guaranteed to be persistent, and may change between reboots or if the set of modes change.
     */
    public int modeIndex() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MODE_INDEX));
    }

    public static void writeModeIndex(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MODE_INDEX, (byte) value);
    }

    /**
     * Standard mode.
     */
    public int standardMode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_STANDARD_MODE));
    }

    public static void writeStandardMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_STANDARD_MODE, (byte) value);
    }

    /**
     * A bitfield for use for autopilot-specific flags
     */
    public long customMode() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_CUSTOM_MODE));
    }

    public static void writeCustomMode(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_CUSTOM_MODE, (int) value);
    }

    /**
     * Mode properties.
     */
    public long properties() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_PROPERTIES));
    }

    public static void writeProperties(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_PROPERTIES, (int) value);
    }

    /**
     * Name of custom mode, with null termination character. Should be omitted for standard modes.
     */
    public int modeName(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MODE_NAME + (index * 1)));
    }

    public static void writeModeName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 35);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_MODE_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeModeName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_MODE_NAME + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, int numberModes, int modeIndex,
            int standardMode, long customMode, long properties, byte[] modeName) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_NUMBER_MODES, (byte) numberModes);
        buffer.put(offset + OFF_MODE_INDEX, (byte) modeIndex);
        buffer.put(offset + OFF_STANDARD_MODE, (byte) standardMode);
        buffer.putInt(offset + OFF_CUSTOM_MODE, (int) customMode);
        buffer.putInt(offset + OFF_PROPERTIES, (int) properties);
        int limit_modeName = Math.min(modeName.length, 35);
        ByteBuffer dst_modeName = buffer.duplicate();
        dst_modeName.position(offset + OFF_MODE_NAME);
        dst_modeName.put(modeName, 0, limit_modeName);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.numberModes, payload.modeIndex, payload.standardMode, payload.customMode, payload.properties, payload.modeName);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int numberModes, int modeIndex, int standardMode, long customMode,
            long properties, byte[] modeName) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, numberModes, modeIndex, standardMode, customMode, properties, modeName);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int numberModes,
            int modeIndex, int standardMode, long customMode, long properties, byte[] modeName) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, numberModes, modeIndex, standardMode, customMode, properties, modeName);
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
        public int numberModes;

        public int modeIndex;

        public int standardMode;

        public long customMode;

        public long properties;

        public byte[] modeName;

        public Payload reset() {
            this.numberModes = 0;
            this.modeIndex = 0;
            this.standardMode = 0;
            this.customMode = 0L;
            this.properties = 0L;
            this.modeName = null;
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
