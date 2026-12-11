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
 * MAVLink Message: OPEN_DRONE_ID_OPERATOR_ID (ID: 12905)
 * Data for filling the OpenDroneID Operator ID message, which contains the CAA (Civil Aviation Authority) issued operator ID.
 */
public final class OpenDroneIdOperatorIdView extends MavlinkView {
    public static final int ID = 12905;

    public static final int CRC = 49;

    public static final int LENGTH_V1 = 43;

    public static final int LENGTH_V2 = 43;

    private static final int OFF_TARGET_SYSTEM = 0;

    private static final int OFF_TARGET_COMPONENT = 1;

    private static final int OFF_ID_OR_MAC = 2;

    private static final int OFF_OPERATOR_ID_TYPE = 22;

    private static final int OFF_OPERATOR_ID = 23;

    /**
     * System ID (0 for broadcast).
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component ID (0 for broadcast).
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * Only used for drone ID data received from other UAs. See detailed description at https://mavlink.io/en/services/opendroneid.html.
     */
    public int idOrMac(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ID_OR_MAC + (index * 1)));
    }

    public static void writeIdOrMac(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 20);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_ID_OR_MAC);
        dst.put(values, 0, limit);
    }

    public static void writeIdOrMac(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_ID_OR_MAC + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Indicates the type of the operator_id field.
     */
    public int operatorIdType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_OPERATOR_ID_TYPE));
    }

    public static void writeOperatorIdType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_OPERATOR_ID_TYPE, (byte) value);
    }

    /**
     * Text description or numeric value expressed as ASCII characters. Shall be filled with nulls in the unused portion of the field.
     */
    public int operatorId(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_OPERATOR_ID + (index * 1)));
    }

    public static void writeOperatorId(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 20);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_OPERATOR_ID);
        dst.put(values, 0, limit);
    }

    public static void writeOperatorId(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_OPERATOR_ID + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, int targetSystem, int targetComponent,
            byte[] idOrMac, int operatorIdType, byte[] operatorId) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        int limit_idOrMac = Math.min(idOrMac.length, 20);
        ByteBuffer dst_idOrMac = buffer.duplicate();
        dst_idOrMac.position(offset + OFF_ID_OR_MAC);
        dst_idOrMac.put(idOrMac, 0, limit_idOrMac);
        buffer.put(offset + OFF_OPERATOR_ID_TYPE, (byte) operatorIdType);
        int limit_operatorId = Math.min(operatorId.length, 20);
        ByteBuffer dst_operatorId = buffer.duplicate();
        dst_operatorId.position(offset + OFF_OPERATOR_ID);
        dst_operatorId.put(operatorId, 0, limit_operatorId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.idOrMac, payload.operatorIdType, payload.operatorId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, byte[] idOrMac,
            int operatorIdType, byte[] operatorId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, idOrMac, operatorIdType, operatorId);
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
            int targetComponent, byte[] idOrMac, int operatorIdType, byte[] operatorId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, idOrMac, operatorIdType, operatorId);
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

        public byte[] idOrMac;

        public int operatorIdType;

        public byte[] operatorId;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.idOrMac = null;
            this.operatorIdType = 0;
            this.operatorId = null;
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
