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
 * MAVLink Message: PARAM_MAP_RC (ID: 50)
 * Bind a RC channel to a parameter. The parameter should change according to the RC channel value.
 */
public final class ParamMapRcView extends MavlinkView {
    public static final int ID = 50;

    public static final int CRC = 78;

    public static final int LENGTH_V1 = 37;

    public static final int LENGTH_V2 = 37;

    private static final int OFF_TARGET_SYSTEM = 18;

    private static final int OFF_TARGET_COMPONENT = 19;

    private static final int OFF_PARAM_ID = 20;

    private static final int OFF_PARAM_INDEX = 16;

    private static final int OFF_PARAMETER_RC_CHANNEL_INDEX = 36;

    private static final int OFF_PARAM_VALUE0 = 0;

    private static final int OFF_SCALE = 4;

    private static final int OFF_PARAM_VALUE_MIN = 8;

    private static final int OFF_PARAM_VALUE_MAX = 12;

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
     * Parameter index. Send -1 to use the param ID field as identifier (else the param id will be ignored), send -2 to disable any existing map for this rc_channel_index.
     */
    public short paramIndex() {
        return buffer.getShort(offset + OFF_PARAM_INDEX);
    }

    public static void writeParamIndex(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_PARAM_INDEX, (short) value);
    }

    /**
     * Index of parameter RC channel. Not equal to the RC channel id. Typically corresponds to a potentiometer-knob on the RC.
     */
    public int parameterRcChannelIndex() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PARAMETER_RC_CHANNEL_INDEX));
    }

    public static void writeParameterRcChannelIndex(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PARAMETER_RC_CHANNEL_INDEX, (byte) value);
    }

    /**
     * Initial parameter value
     */
    public float paramValue0() {
        return buffer.getFloat(offset + OFF_PARAM_VALUE0);
    }

    public static void writeParamValue0(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM_VALUE0, value);
    }

    /**
     * Scale, maps the RC range [-1, 1] to a parameter value
     */
    public float scale() {
        return buffer.getFloat(offset + OFF_SCALE);
    }

    public static void writeScale(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_SCALE, value);
    }

    /**
     * Minimum param value. The protocol does not define if this overwrites an onboard minimum value. (Depends on implementation)
     */
    public float paramValueMin() {
        return buffer.getFloat(offset + OFF_PARAM_VALUE_MIN);
    }

    public static void writeParamValueMin(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM_VALUE_MIN, value);
    }

    /**
     * Maximum param value. The protocol does not define if this overwrites an onboard maximum value. (Depends on implementation)
     */
    public float paramValueMax() {
        return buffer.getFloat(offset + OFF_PARAM_VALUE_MAX);
    }

    public static void writeParamValueMax(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM_VALUE_MAX, value);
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
            byte[] paramId, short paramIndex, int parameterRcChannelIndex, float paramValue0,
            float scale, float paramValueMin, float paramValueMax) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        int limit_paramId = Math.min(paramId.length, 16);
        ByteBuffer dst_paramId = buffer.duplicate();
        dst_paramId.position(offset + OFF_PARAM_ID);
        dst_paramId.put(paramId, 0, limit_paramId);
        buffer.putShort(offset + OFF_PARAM_INDEX, (short) paramIndex);
        buffer.put(offset + OFF_PARAMETER_RC_CHANNEL_INDEX, (byte) parameterRcChannelIndex);
        buffer.putFloat(offset + OFF_PARAM_VALUE0, paramValue0);
        buffer.putFloat(offset + OFF_SCALE, scale);
        buffer.putFloat(offset + OFF_PARAM_VALUE_MIN, paramValueMin);
        buffer.putFloat(offset + OFF_PARAM_VALUE_MAX, paramValueMax);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.paramId, payload.paramIndex, payload.parameterRcChannelIndex, payload.paramValue0, payload.scale, payload.paramValueMin, payload.paramValueMax);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, byte[] paramId, short paramIndex,
            int parameterRcChannelIndex, float paramValue0, float scale, float paramValueMin,
            float paramValueMax) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, paramId, paramIndex, parameterRcChannelIndex, paramValue0, scale, paramValueMin, paramValueMax);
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
            int targetComponent, byte[] paramId, short paramIndex, int parameterRcChannelIndex,
            float paramValue0, float scale, float paramValueMin, float paramValueMax) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, paramId, paramIndex, parameterRcChannelIndex, paramValue0, scale, paramValueMin, paramValueMax);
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

        public int parameterRcChannelIndex;

        public float paramValue0;

        public float scale;

        public float paramValueMin;

        public float paramValueMax;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.paramId = null;
            this.paramIndex = (short) 0;
            this.parameterRcChannelIndex = 0;
            this.paramValue0 = 0f;
            this.scale = 0f;
            this.paramValueMin = 0f;
            this.paramValueMax = 0f;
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
