package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Integer;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: ESC_INFO (ID: 290)
 * ESC information for lower rate streaming. Recommended streaming rate 1Hz. See ESC_STATUS for higher-rate ESC data.
 */
public final class EscInfoView extends MavlinkView {
    public static final int ID = 290;

    public static final int CRC = 251;

    public static final int LENGTH_V1 = 46;

    public static final int LENGTH_V2 = 46;

    private static final int OFF_INDEX = 42;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_COUNTER = 24;

    private static final int OFF_COUNT = 43;

    private static final int OFF_CONNECTION_TYPE = 44;

    private static final int OFF_INFO = 45;

    private static final int OFF_FAILURE_FLAGS = 26;

    private static final int OFF_ERROR_COUNT = 8;

    private static final int OFF_TEMPERATURE = 34;

    /**
     * Index of the first ESC in this message (ESC are indexed in motor order). minValue = 0, maxValue = 60, increment = 4.
     */
    public int index() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_INDEX));
    }

    public static void writeIndex(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_INDEX, (byte) value);
    }

    /**
     * Timestamp (UNIX Epoch time or time since system boot). The receiving end can infer timestamp format (since 1.1.1970 or since system boot) by checking for the magnitude the number.
     */
    public long timeUsec() {
        return buffer.getLong(offset + OFF_TIME_USEC);
    }

    public static void writeTimeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_USEC, value);
    }

    /**
     * Counter of data packets received.
     */
    public int counter() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_COUNTER));
    }

    public static void writeCounter(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_COUNTER, (short) value);
    }

    /**
     * Total number of ESCs in all messages of this type. Message fields with an index higher than this should be ignored because they contain invalid data.
     */
    public int count() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_COUNT));
    }

    public static void writeCount(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_COUNT, (byte) value);
    }

    /**
     * Connection type protocol for all ESC.
     */
    public int connectionType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CONNECTION_TYPE));
    }

    public static void writeConnectionType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CONNECTION_TYPE, (byte) value);
    }

    /**
     * Information regarding online/offline status of each ESC.
     */
    public int info() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_INFO));
    }

    public static void writeInfo(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_INFO, (byte) value);
    }

    /**
     * Bitmap of ESC failure flags.
     */
    public int failureFlags(int index) {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_FAILURE_FLAGS + (index * 2)));
    }

    public static void writeFailureFlags(ByteBuffer buffer, int offset, int[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putShort(offset + OFF_FAILURE_FLAGS + (i * 2), (short) values[i]);
        }
    }

    public static void writeFailureFlags(ByteBuffer buffer, int offset, int index, int value) {
        int addr = offset + OFF_FAILURE_FLAGS + (index * 2);
        buffer.putShort(addr, (short) value);
    }

    /**
     * Number of reported errors by each ESC since boot.
     */
    public long errorCount(int index) {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ERROR_COUNT + (index * 4)));
    }

    public static void writeErrorCount(ByteBuffer buffer, int offset, long[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putInt(offset + OFF_ERROR_COUNT + (i * 4), (int) values[i]);
        }
    }

    public static void writeErrorCount(ByteBuffer buffer, int offset, int index, long value) {
        int addr = offset + OFF_ERROR_COUNT + (index * 4);
        buffer.putInt(addr, (int) value);
    }

    /**
     * Temperature of each ESC. INT16_MAX: if data not supplied by ESC.
     */
    public short temperature(int index) {
        return buffer.getShort(offset + OFF_TEMPERATURE + (index * 2));
    }

    public static void writeTemperature(ByteBuffer buffer, int offset, short[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putShort(offset + OFF_TEMPERATURE + (i * 2), (short) values[i]);
        }
    }

    public static void writeTemperature(ByteBuffer buffer, int offset, int index, short value) {
        int addr = offset + OFF_TEMPERATURE + (index * 2);
        buffer.putShort(addr, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, int index, long timeUsec, int counter,
            int count, int connectionType, int info, int[] failureFlags, long[] errorCount,
            short[] temperature) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_INDEX, (byte) index);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putShort(offset + OFF_COUNTER, (short) counter);
        buffer.put(offset + OFF_COUNT, (byte) count);
        buffer.put(offset + OFF_CONNECTION_TYPE, (byte) connectionType);
        buffer.put(offset + OFF_INFO, (byte) info);
        int limit_failureFlags = Math.min(failureFlags.length, 4);
        for (int i = 0; i < limit_failureFlags; i++) {
            buffer.putShort(offset + OFF_FAILURE_FLAGS + (i * 2), (short) failureFlags[i]);
        }
        int limit_errorCount = Math.min(errorCount.length, 4);
        for (int i = 0; i < limit_errorCount; i++) {
            buffer.putInt(offset + OFF_ERROR_COUNT + (i * 4), (int) errorCount[i]);
        }
        int limit_temperature = Math.min(temperature.length, 4);
        for (int i = 0; i < limit_temperature; i++) {
            buffer.putShort(offset + OFF_TEMPERATURE + (i * 2), (short) temperature[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.index, payload.timeUsec, payload.counter, payload.count, payload.connectionType, payload.info, payload.failureFlags, payload.errorCount, payload.temperature);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int index, long timeUsec, int counter, int count, int connectionType,
            int info, int[] failureFlags, long[] errorCount, short[] temperature) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, index, timeUsec, counter, count, connectionType, info, failureFlags, errorCount, temperature);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int index,
            long timeUsec, int counter, int count, int connectionType, int info, int[] failureFlags,
            long[] errorCount, short[] temperature) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, index, timeUsec, counter, count, connectionType, info, failureFlags, errorCount, temperature);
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
        public int index;

        public long timeUsec;

        public int counter;

        public int count;

        public int connectionType;

        public int info;

        public int[] failureFlags;

        public long[] errorCount;

        public short[] temperature;

        public Payload reset() {
            this.index = 0;
            this.timeUsec = 0L;
            this.counter = 0;
            this.count = 0;
            this.connectionType = 0;
            this.info = 0;
            this.failureFlags = null;
            this.errorCount = null;
            this.temperature = null;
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
