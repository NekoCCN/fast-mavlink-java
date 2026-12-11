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
 * MAVLink Message: ESC_STATUS (ID: 291)
 * ESC information for higher rate streaming. Recommended streaming rate is ~10 Hz. Information that changes more slowly is sent in ESC_INFO. It should typically only be streamed on high-bandwidth links (i.e. to a companion computer).
 */
public final class EscStatusView extends MavlinkView {
    public static final int ID = 291;

    public static final int CRC = 10;

    public static final int LENGTH_V1 = 57;

    public static final int LENGTH_V2 = 57;

    private static final int OFF_INDEX = 56;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_RPM = 8;

    private static final int OFF_VOLTAGE = 24;

    private static final int OFF_CURRENT = 40;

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
     * Reported motor RPM from each ESC (negative for reverse rotation).
     */
    public int rpm(int index) {
        return buffer.getInt(offset + OFF_RPM + (index * 4));
    }

    public static void writeRpm(ByteBuffer buffer, int offset, int[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putInt(offset + OFF_RPM + (i * 4), (int) values[i]);
        }
    }

    public static void writeRpm(ByteBuffer buffer, int offset, int index, int value) {
        int addr = offset + OFF_RPM + (index * 4);
        buffer.putInt(addr, (int) value);
    }

    /**
     * Voltage measured from each ESC.
     */
    public float voltage(int index) {
        return buffer.getFloat(offset + OFF_VOLTAGE + (index * 4));
    }

    public static void writeVoltage(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_VOLTAGE + (i * 4), values[i]);
        }
    }

    public static void writeVoltage(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_VOLTAGE + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Current measured from each ESC.
     */
    public float current(int index) {
        return buffer.getFloat(offset + OFF_CURRENT + (index * 4));
    }

    public static void writeCurrent(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_CURRENT + (i * 4), values[i]);
        }
    }

    public static void writeCurrent(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_CURRENT + (index * 4);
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
    public static int pack(ByteBuffer buffer, int offset, int index, long timeUsec, int[] rpm,
            float[] voltage, float[] current) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_INDEX, (byte) index);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        int limit_rpm = Math.min(rpm.length, 4);
        for (int i = 0; i < limit_rpm; i++) {
            buffer.putInt(offset + OFF_RPM + (i * 4), (int) rpm[i]);
        }
        int limit_voltage = Math.min(voltage.length, 4);
        for (int i = 0; i < limit_voltage; i++) {
            buffer.putFloat(offset + OFF_VOLTAGE + (i * 4), voltage[i]);
        }
        int limit_current = Math.min(current.length, 4);
        for (int i = 0; i < limit_current; i++) {
            buffer.putFloat(offset + OFF_CURRENT + (i * 4), current[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.index, payload.timeUsec, payload.rpm, payload.voltage, payload.current);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int index, long timeUsec, int[] rpm, float[] voltage, float[] current) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, index, timeUsec, rpm, voltage, current);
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
            long timeUsec, int[] rpm, float[] voltage, float[] current) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, index, timeUsec, rpm, voltage, current);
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

        public int[] rpm;

        public float[] voltage;

        public float[] current;

        public Payload reset() {
            this.index = 0;
            this.timeUsec = 0L;
            this.rpm = null;
            this.voltage = null;
            this.current = null;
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
