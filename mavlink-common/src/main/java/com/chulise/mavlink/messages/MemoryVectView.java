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
 * MAVLink Message: MEMORY_VECT (ID: 249)
 * Send raw controller memory. The use of this message is discouraged for normal packets, but a quite efficient way for testing new messages and getting experimental debug output.
 */
public final class MemoryVectView extends MavlinkView {
    public static final int ID = 249;

    public static final int CRC = 204;

    public static final int LENGTH_V1 = 36;

    public static final int LENGTH_V2 = 36;

    private static final int OFF_ADDRESS = 0;

    private static final int OFF_VER = 2;

    private static final int OFF_TYPE = 3;

    private static final int OFF_VALUE = 4;

    /**
     * Starting address of the debug variables
     */
    public int address() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ADDRESS));
    }

    public static void writeAddress(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ADDRESS, (short) value);
    }

    /**
     * Version code of the type variable. 0=unknown, type ignored and assumed int16_t. 1=as below
     */
    public int ver() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_VER));
    }

    public static void writeVer(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_VER, (byte) value);
    }

    /**
     * Type code of the memory variables. for ver = 1: 0=16 x int16_t, 1=16 x uint16_t, 2=16 x Q15, 3=16 x 1Q14
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * Memory contents at specified address
     */
    public int value(int index) {
        return buffer.get(offset + OFF_VALUE + (index * 1));
    }

    public static void writeValue(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_VALUE);
        dst.put(values, 0, limit);
    }

    public static void writeValue(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_VALUE + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, int address, int ver, int type,
            byte[] value) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putShort(offset + OFF_ADDRESS, (short) address);
        buffer.put(offset + OFF_VER, (byte) ver);
        buffer.put(offset + OFF_TYPE, (byte) type);
        int limit_value = Math.min(value.length, 32);
        ByteBuffer dst_value = buffer.duplicate();
        dst_value.position(offset + OFF_VALUE);
        dst_value.put(value, 0, limit_value);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.address, payload.ver, payload.type, payload.value);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int address, int ver, int type, byte[] value) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, address, ver, type, value);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int address, int ver,
            int type, byte[] value) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, address, ver, type, value);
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
        public int address;

        public int ver;

        public int type;

        public byte[] value;

        public Payload reset() {
            this.address = 0;
            this.ver = 0;
            this.type = 0;
            this.value = null;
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
