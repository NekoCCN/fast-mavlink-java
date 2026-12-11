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
 * MAVLink Message: PARAM_VALUE (ID: 22)
 * Emit the value of a onboard parameter. The inclusion of param_count and param_index in the message allows the recipient to keep track of received parameters and allows him to re-request missing parameters after a loss or timeout. The parameter microservice is documented at https://mavlink.io/en/services/parameter.html
 */
public final class ParamValueView extends MavlinkView {
    public static final int ID = 22;

    public static final int CRC = 220;

    public static final int LENGTH_V1 = 25;

    public static final int LENGTH_V2 = 25;

    private static final int OFF_PARAM_ID = 8;

    private static final int OFF_PARAM_VALUE = 0;

    private static final int OFF_PARAM_TYPE = 24;

    private static final int OFF_PARAM_COUNT = 4;

    private static final int OFF_PARAM_INDEX = 6;

    /**
     * Onboard parameter id, terminated by NULL if the length is less than 16 human-readable chars and WITHOUT null termination (NULL) byte if the length is exactly 16 chars - applications have to provide 16+1 bytes storage if the ID is stored as string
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
     * Onboard parameter value
     */
    public float paramValue() {
        return buffer.getFloat(offset + OFF_PARAM_VALUE);
    }

    public static void writeParamValue(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM_VALUE, value);
    }

    /**
     * Onboard parameter type.
     */
    public int paramType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PARAM_TYPE));
    }

    public static void writeParamType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PARAM_TYPE, (byte) value);
    }

    /**
     * Total number of onboard parameters
     */
    public int paramCount() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_PARAM_COUNT));
    }

    public static void writeParamCount(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_PARAM_COUNT, (short) value);
    }

    /**
     * Index of this onboard parameter
     */
    public int paramIndex() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_PARAM_INDEX));
    }

    public static void writeParamIndex(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_PARAM_INDEX, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, byte[] paramId, float paramValue,
            int paramType, int paramCount, int paramIndex) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        int limit_paramId = Math.min(paramId.length, 16);
        ByteBuffer dst_paramId = buffer.duplicate();
        dst_paramId.position(offset + OFF_PARAM_ID);
        dst_paramId.put(paramId, 0, limit_paramId);
        buffer.putFloat(offset + OFF_PARAM_VALUE, paramValue);
        buffer.put(offset + OFF_PARAM_TYPE, (byte) paramType);
        buffer.putShort(offset + OFF_PARAM_COUNT, (short) paramCount);
        buffer.putShort(offset + OFF_PARAM_INDEX, (short) paramIndex);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.paramId, payload.paramValue, payload.paramType, payload.paramCount, payload.paramIndex);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, byte[] paramId, float paramValue, int paramType, int paramCount,
            int paramIndex) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, paramId, paramValue, paramType, paramCount, paramIndex);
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
            float paramValue, int paramType, int paramCount, int paramIndex) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, paramId, paramValue, paramType, paramCount, paramIndex);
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

        public float paramValue;

        public int paramType;

        public int paramCount;

        public int paramIndex;

        public Payload reset() {
            this.paramId = null;
            this.paramValue = 0f;
            this.paramType = 0;
            this.paramCount = 0;
            this.paramIndex = 0;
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
