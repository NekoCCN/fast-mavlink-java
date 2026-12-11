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
 * MAVLink Message: COMMAND_LONG (ID: 76)
 * Send a command with up to seven parameters to the MAV. COMMAND_INT is generally preferred when sending MAV_CMD commands that include positional information; it offers higher precision and allows the MAV_FRAME to be specified (which may otherwise be ambiguous, particularly for altitude). The command microservice is documented at https://mavlink.io/en/services/command.html
 */
public final class CommandLongView extends MavlinkView {
    public static final int ID = 76;

    public static final int CRC = 152;

    public static final int LENGTH_V1 = 33;

    public static final int LENGTH_V2 = 33;

    private static final int OFF_TARGET_SYSTEM = 30;

    private static final int OFF_TARGET_COMPONENT = 31;

    private static final int OFF_COMMAND = 28;

    private static final int OFF_CONFIRMATION = 32;

    private static final int OFF_PARAM1 = 0;

    private static final int OFF_PARAM2 = 4;

    private static final int OFF_PARAM3 = 8;

    private static final int OFF_PARAM4 = 12;

    private static final int OFF_PARAM5 = 16;

    private static final int OFF_PARAM6 = 20;

    private static final int OFF_PARAM7 = 24;

    /**
     * System which should execute the command
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component which should execute the command, 0 for all components
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * Command ID (of command to send).
     */
    public int command() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_COMMAND));
    }

    public static void writeCommand(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_COMMAND, (short) value);
    }

    /**
     * 0: First transmission of this command. 1-255: Confirmation transmissions (e.g. for kill command)
     */
    public int confirmation() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CONFIRMATION));
    }

    public static void writeConfirmation(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CONFIRMATION, (byte) value);
    }

    /**
     * Parameter 1 (for the specific command).
     */
    public float param1() {
        return buffer.getFloat(offset + OFF_PARAM1);
    }

    public static void writeParam1(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM1, value);
    }

    /**
     * Parameter 2 (for the specific command).
     */
    public float param2() {
        return buffer.getFloat(offset + OFF_PARAM2);
    }

    public static void writeParam2(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM2, value);
    }

    /**
     * Parameter 3 (for the specific command).
     */
    public float param3() {
        return buffer.getFloat(offset + OFF_PARAM3);
    }

    public static void writeParam3(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM3, value);
    }

    /**
     * Parameter 4 (for the specific command).
     */
    public float param4() {
        return buffer.getFloat(offset + OFF_PARAM4);
    }

    public static void writeParam4(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM4, value);
    }

    /**
     * Parameter 5 (for the specific command).
     */
    public float param5() {
        return buffer.getFloat(offset + OFF_PARAM5);
    }

    public static void writeParam5(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM5, value);
    }

    /**
     * Parameter 6 (for the specific command).
     */
    public float param6() {
        return buffer.getFloat(offset + OFF_PARAM6);
    }

    public static void writeParam6(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM6, value);
    }

    /**
     * Parameter 7 (for the specific command).
     */
    public float param7() {
        return buffer.getFloat(offset + OFF_PARAM7);
    }

    public static void writeParam7(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM7, value);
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
    public static int pack(ByteBuffer buffer, int offset, int targetSystem, int targetComponent,
            int command, int confirmation, float param1, float param2, float param3, float param4,
            float param5, float param6, float param7) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.putShort(offset + OFF_COMMAND, (short) command);
        buffer.put(offset + OFF_CONFIRMATION, (byte) confirmation);
        buffer.putFloat(offset + OFF_PARAM1, param1);
        buffer.putFloat(offset + OFF_PARAM2, param2);
        buffer.putFloat(offset + OFF_PARAM3, param3);
        buffer.putFloat(offset + OFF_PARAM4, param4);
        buffer.putFloat(offset + OFF_PARAM5, param5);
        buffer.putFloat(offset + OFF_PARAM6, param6);
        buffer.putFloat(offset + OFF_PARAM7, param7);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.command, payload.confirmation, payload.param1, payload.param2, payload.param3, payload.param4, payload.param5, payload.param6, payload.param7);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, int command, int confirmation,
            float param1, float param2, float param3, float param4, float param5, float param6,
            float param7) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, command, confirmation, param1, param2, param3, param4, param5, param6, param7);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int targetSystem,
            int targetComponent, int command, int confirmation, float param1, float param2,
            float param3, float param4, float param5, float param6, float param7) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, command, confirmation, param1, param2, param3, param4, param5, param6, param7);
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
        public int targetSystem;

        public int targetComponent;

        public int command;

        public int confirmation;

        public float param1;

        public float param2;

        public float param3;

        public float param4;

        public float param5;

        public float param6;

        public float param7;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.command = 0;
            this.confirmation = 0;
            this.param1 = 0f;
            this.param2 = 0f;
            this.param3 = 0f;
            this.param4 = 0f;
            this.param5 = 0f;
            this.param6 = 0f;
            this.param7 = 0f;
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
