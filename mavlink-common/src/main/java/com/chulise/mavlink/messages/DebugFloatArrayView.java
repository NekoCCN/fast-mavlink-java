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
 * MAVLink Message: DEBUG_FLOAT_ARRAY (ID: 350)
 * Large debug/prototyping array. The message uses the maximum available payload for data. The array_id and name fields are used to discriminate between messages in code and in user interfaces (respectively). Do not use in production code.
 */
public final class DebugFloatArrayView extends MavlinkView {
    public static final int ID = 350;

    public static final int CRC = 232;

    public static final int LENGTH_V1 = 20;

    public static final int LENGTH_V2 = 252;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_NAME = 10;

    private static final int OFF_ARRAY_ID = 8;

    private static final int OFF_DATA = 20;

    /**
     * Timestamp (UNIX Epoch time or time since system boot). The receiving end can infer timestamp format (since 1.1.1970 or since system boot) by checking for the magnitude of the number.
     */
    public long timeUsec() {
        return buffer.getLong(offset + OFF_TIME_USEC);
    }

    public static void writeTimeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_USEC, value);
    }

    /**
     * Name, for human-friendly display in a Ground Control Station
     */
    public int name(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NAME + (index * 1)));
    }

    public static void writeName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 10);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_NAME + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Unique ID used to discriminate between arrays
     */
    public int arrayId() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ARRAY_ID));
    }

    public static void writeArrayId(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ARRAY_ID, (short) value);
    }

    /**
     * data
     */
    public float data(int index) {
        return buffer.getFloat(offset + OFF_DATA + (index * 4));
    }

    public static void writeData(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 58);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_DATA + (i * 4), values[i]);
        }
    }

    public static void writeData(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_DATA + (index * 4);
        buffer.putFloat(addr, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, byte[] name, int arrayId,
            float[] data) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        int limit_name = Math.min(name.length, 10);
        ByteBuffer dst_name = buffer.duplicate();
        dst_name.position(offset + OFF_NAME);
        dst_name.put(name, 0, limit_name);
        buffer.putShort(offset + OFF_ARRAY_ID, (short) arrayId);
        int limit_data = Math.min(data.length, 58);
        for (int i = 0; i < limit_data; i++) {
            buffer.putFloat(offset + OFF_DATA + (i * 4), data[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.name, payload.arrayId, payload.data);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, byte[] name, int arrayId, float[] data) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, name, arrayId, data);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeUsec,
            byte[] name, int arrayId, float[] data) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, name, arrayId, data);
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
        public long timeUsec;

        public byte[] name;

        public int arrayId;

        public float[] data;

        public Payload reset() {
            this.timeUsec = 0L;
            this.name = null;
            this.arrayId = 0;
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
