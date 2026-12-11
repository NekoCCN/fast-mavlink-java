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
 * MAVLink Message: LOGGING_DATA_ACKED (ID: 267)
 * A message containing logged data which requires a LOGGING_ACK to be sent back
 */
public final class LoggingDataAckedView extends MavlinkView {
    public static final int ID = 267;

    public static final int CRC = 35;

    public static final int LENGTH_V1 = 255;

    public static final int LENGTH_V2 = 255;

    private static final int OFF_TARGET_SYSTEM = 2;

    private static final int OFF_TARGET_COMPONENT = 3;

    private static final int OFF_SEQUENCE = 0;

    private static final int OFF_LENGTH = 4;

    private static final int OFF_FIRST_MESSAGE_OFFSET = 5;

    private static final int OFF_DATA = 6;

    /**
     * system ID of the target
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * component ID of the target
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * sequence number (can wrap)
     */
    public int sequence() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SEQUENCE));
    }

    public static void writeSequence(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SEQUENCE, (short) value);
    }

    /**
     * data length
     */
    public int length() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_LENGTH));
    }

    public static void writeLength(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_LENGTH, (byte) value);
    }

    /**
     * offset into data where first message starts. This can be used for recovery, when a previous message got lost (set to UINT8_MAX if no start exists).
     */
    public int firstMessageOffset() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FIRST_MESSAGE_OFFSET));
    }

    public static void writeFirstMessageOffset(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FIRST_MESSAGE_OFFSET, (byte) value);
    }

    /**
     * logged data
     */
    public int data(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DATA + (index * 1)));
    }

    public static void writeData(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 249);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_DATA);
        dst.put(values, 0, limit);
    }

    public static void writeData(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_DATA + (index * 1);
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
            int sequence, int length, int firstMessageOffset, byte[] data) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.putShort(offset + OFF_SEQUENCE, (short) sequence);
        buffer.put(offset + OFF_LENGTH, (byte) length);
        buffer.put(offset + OFF_FIRST_MESSAGE_OFFSET, (byte) firstMessageOffset);
        int limit_data = Math.min(data.length, 249);
        ByteBuffer dst_data = buffer.duplicate();
        dst_data.position(offset + OFF_DATA);
        dst_data.put(data, 0, limit_data);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.sequence, payload.length, payload.firstMessageOffset, payload.data);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, int sequence, int length,
            int firstMessageOffset, byte[] data) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, sequence, length, firstMessageOffset, data);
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
            int targetComponent, int sequence, int length, int firstMessageOffset, byte[] data) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, sequence, length, firstMessageOffset, data);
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

        public int sequence;

        public int length;

        public int firstMessageOffset;

        public byte[] data;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.sequence = 0;
            this.length = 0;
            this.firstMessageOffset = 0;
            this.data = null;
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
