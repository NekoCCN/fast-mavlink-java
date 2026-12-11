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
 * MAVLink Message: PARAM_ERROR (ID: 345)
 * Parameter set/get error. Returned from a MAVLink node in response to an error in the parameter protocol, for example failing to set a parameter because it does not exist.
 */
public final class ParamErrorView extends MavlinkView {
    public static final int ID = 345;

    public static final int CRC = 209;

    public static final int LENGTH_V1 = 21;

    public static final int LENGTH_V2 = 21;

    private static final int OFF_TARGET_SYSTEM = 2;

    private static final int OFF_TARGET_COMPONENT = 3;

    private static final int OFF_PARAM_ID = 4;

    private static final int OFF_PARAM_INDEX = 0;

    private static final int OFF_ERROR = 20;

    /**
     * System ID
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component ID
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * Parameter id. Terminated by NULL if the length is less than 16 human-readable chars and WITHOUT null termination (NULL) byte if the length is exactly 16 chars - applications have to provide 16+1 bytes storage if the ID is stored as string
     */
    public int paramId(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PARAM_ID + (index * 1)));
    }

    public static void writeParamId(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 16);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_PARAM_ID);
        dst.put(values, 0, limit);
    }

    public static void writeParamId(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_PARAM_ID + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Parameter index. Will be -1 if the param ID field should be used as an identifier (else the param id will be ignored)
     */
    public short paramIndex() {
        return buffer.getShort(offset + OFF_PARAM_INDEX);
    }

    public static void writeParamIndex(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_PARAM_INDEX, (short) value);
    }

    /**
     * Error being returned to client.
     */
    public int error() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ERROR));
    }

    public static void writeError(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ERROR, (byte) value);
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
            byte[] paramId, short paramIndex, int error) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        int limit_paramId = Math.min(paramId.length, 16);
        ByteBuffer dst_paramId = buffer.duplicate();
        dst_paramId.position(offset + OFF_PARAM_ID);
        dst_paramId.put(paramId, 0, limit_paramId);
        buffer.putShort(offset + OFF_PARAM_INDEX, (short) paramIndex);
        buffer.put(offset + OFF_ERROR, (byte) error);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.paramId, payload.paramIndex, payload.error);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, byte[] paramId, short paramIndex,
            int error) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, paramId, paramIndex, error);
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
            int targetComponent, byte[] paramId, short paramIndex, int error) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, paramId, paramIndex, error);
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

        public byte[] paramId;

        public short paramIndex;

        public int error;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.paramId = null;
            this.paramIndex = (short) 0;
            this.error = 0;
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
