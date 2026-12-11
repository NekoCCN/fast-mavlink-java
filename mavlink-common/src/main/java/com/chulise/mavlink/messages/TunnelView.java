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
 * MAVLink Message: TUNNEL (ID: 385)
 * Message for transporting "arbitrary" variable-length data from one component to another (broadcast is not forbidden, but discouraged). The encoding of the data is usually extension specific, i.e. determined by the source, and is usually not documented as part of the MAVLink specification.
 */
public final class TunnelView extends MavlinkView {
    public static final int ID = 385;

    public static final int CRC = 147;

    public static final int LENGTH_V1 = 133;

    public static final int LENGTH_V2 = 133;

    private static final int OFF_TARGET_SYSTEM = 2;

    private static final int OFF_TARGET_COMPONENT = 3;

    private static final int OFF_PAYLOAD_TYPE = 0;

    private static final int OFF_PAYLOAD_LENGTH = 4;

    private static final int OFF_PAYLOAD = 5;

    /**
     * System ID (can be 0 for broadcast, but this is discouraged)
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component ID (can be 0 for broadcast, but this is discouraged)
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * A code that identifies the content of the payload (0 for unknown, which is the default). If this code is less than 32768, it is a 'registered' payload type and the corresponding code should be added to the MAV_TUNNEL_PAYLOAD_TYPE enum. Software creators can register blocks of types as needed. Codes greater than 32767 are considered local experiments and should not be checked in to any widely distributed codebase.
     */
    public int payloadType() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_PAYLOAD_TYPE));
    }

    public static void writePayloadType(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_PAYLOAD_TYPE, (short) value);
    }

    /**
     * Length of the data transported in payload
     */
    public int payloadLength() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PAYLOAD_LENGTH));
    }

    public static void writePayloadLength(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PAYLOAD_LENGTH, (byte) value);
    }

    /**
     * Variable length payload. The payload length is defined by payload_length. The entire content of this block is opaque unless you understand the encoding specified by payload_type.
     */
    public int payload(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PAYLOAD + (index * 1)));
    }

    public static void writePayload(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 128);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_PAYLOAD);
        dst.put(values, 0, limit);
    }

    public static void writePayload(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_PAYLOAD + (index * 1);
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
            int payloadType, int payloadLength, byte[] payload) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.putShort(offset + OFF_PAYLOAD_TYPE, (short) payloadType);
        buffer.put(offset + OFF_PAYLOAD_LENGTH, (byte) payloadLength);
        int limit_payload = Math.min(payload.length, 128);
        ByteBuffer dst_payload = buffer.duplicate();
        dst_payload.position(offset + OFF_PAYLOAD);
        dst_payload.put(payload, 0, limit_payload);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.payloadType, payload.payloadLength, payload.payload);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, int payloadType,
            int payloadLength, byte[] payload) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, payloadType, payloadLength, payload);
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
            int targetComponent, int payloadType, int payloadLength, byte[] payload) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, payloadType, payloadLength, payload);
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

        public int payloadType;

        public int payloadLength;

        public byte[] payload;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.payloadType = 0;
            this.payloadLength = 0;
            this.payload = null;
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
