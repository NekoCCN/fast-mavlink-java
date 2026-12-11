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
 * MAVLink Message: PARAM_EXT_ACK (ID: 324)
 * Response from a PARAM_EXT_SET message.
 */
public final class ParamExtAckView extends MavlinkView {
    public static final int ID = 324;

    public static final int CRC = 132;

    public static final int LENGTH_V1 = 146;

    public static final int LENGTH_V2 = 146;

    private static final int OFF_PARAM_ID = 0;

    private static final int OFF_PARAM_VALUE = 16;

    private static final int OFF_PARAM_TYPE = 144;

    private static final int OFF_PARAM_RESULT = 145;

    /**
     * Parameter id, terminated by NULL if the length is less than 16 human-readable chars and WITHOUT null termination (NULL) byte if the length is exactly 16 chars - applications have to provide 16+1 bytes storage if the ID is stored as string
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
     * Parameter value (new value if PARAM_ACK_ACCEPTED, current value otherwise)
     */
    public int paramValue(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PARAM_VALUE + (index * 1)));
    }

    public static void writeParamValue(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 128);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_PARAM_VALUE);
        dst.put(values, 0, limit);
    }

    public static void writeParamValue(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_PARAM_VALUE + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Parameter type.
     */
    public int paramType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PARAM_TYPE));
    }

    public static void writeParamType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PARAM_TYPE, (byte) value);
    }

    /**
     * Result code.
     */
    public int paramResult() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PARAM_RESULT));
    }

    public static void writeParamResult(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PARAM_RESULT, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, byte[] paramId, byte[] paramValue,
            int paramType, int paramResult) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        int limit_paramId = Math.min(paramId.length, 16);
        ByteBuffer dst_paramId = buffer.duplicate();
        dst_paramId.position(offset + OFF_PARAM_ID);
        dst_paramId.put(paramId, 0, limit_paramId);
        int limit_paramValue = Math.min(paramValue.length, 128);
        ByteBuffer dst_paramValue = buffer.duplicate();
        dst_paramValue.position(offset + OFF_PARAM_VALUE);
        dst_paramValue.put(paramValue, 0, limit_paramValue);
        buffer.put(offset + OFF_PARAM_TYPE, (byte) paramType);
        buffer.put(offset + OFF_PARAM_RESULT, (byte) paramResult);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.paramId, payload.paramValue, payload.paramType, payload.paramResult);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, byte[] paramId, byte[] paramValue, int paramType, int paramResult) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, paramId, paramValue, paramType, paramResult);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, byte[] paramId,
            byte[] paramValue, int paramType, int paramResult) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, paramId, paramValue, paramType, paramResult);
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
        public byte[] paramId;

        public byte[] paramValue;

        public int paramType;

        public int paramResult;

        public Payload reset() {
            this.paramId = null;
            this.paramValue = null;
            this.paramType = 0;
            this.paramResult = 0;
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
