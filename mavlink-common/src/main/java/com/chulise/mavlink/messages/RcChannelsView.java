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
 * MAVLink Message: RC_CHANNELS (ID: 65)
 * The PPM values of the RC channels received. The standard PPM modulation is as follows: 1000 microseconds: 0%, 2000 microseconds: 100%.  A value of UINT16_MAX implies the channel is unused. Individual receivers/transmitters might violate this specification.
 */
public final class RcChannelsView extends MavlinkView {
    public static final int ID = 65;

    public static final int CRC = 118;

    public static final int LENGTH_V1 = 42;

    public static final int LENGTH_V2 = 42;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_CHANCOUNT = 40;

    private static final int OFF_CHAN1_RAW = 4;

    private static final int OFF_CHAN2_RAW = 6;

    private static final int OFF_CHAN3_RAW = 8;

    private static final int OFF_CHAN4_RAW = 10;

    private static final int OFF_CHAN5_RAW = 12;

    private static final int OFF_CHAN6_RAW = 14;

    private static final int OFF_CHAN7_RAW = 16;

    private static final int OFF_CHAN8_RAW = 18;

    private static final int OFF_CHAN9_RAW = 20;

    private static final int OFF_CHAN10_RAW = 22;

    private static final int OFF_CHAN11_RAW = 24;

    private static final int OFF_CHAN12_RAW = 26;

    private static final int OFF_CHAN13_RAW = 28;

    private static final int OFF_CHAN14_RAW = 30;

    private static final int OFF_CHAN15_RAW = 32;

    private static final int OFF_CHAN16_RAW = 34;

    private static final int OFF_CHAN17_RAW = 36;

    private static final int OFF_CHAN18_RAW = 38;

    private static final int OFF_RSSI = 41;

    /**
     * Timestamp (time since system boot).
     */
    public long timeBootMs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIME_BOOT_MS));
    }

    public static void writeTimeBootMs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) value);
    }

    /**
     * Total number of RC channels being received. This can be larger than 18, indicating that more channels are available but not given in this message. This value should be 0 when no RC channels are available.
     */
    public int chancount() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CHANCOUNT));
    }

    public static void writeChancount(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CHANCOUNT, (byte) value);
    }

    /**
     * RC channel 1 value.
     */
    public int chan1Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN1_RAW));
    }

    public static void writeChan1Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN1_RAW, (short) value);
    }

    /**
     * RC channel 2 value.
     */
    public int chan2Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN2_RAW));
    }

    public static void writeChan2Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN2_RAW, (short) value);
    }

    /**
     * RC channel 3 value.
     */
    public int chan3Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN3_RAW));
    }

    public static void writeChan3Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN3_RAW, (short) value);
    }

    /**
     * RC channel 4 value.
     */
    public int chan4Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN4_RAW));
    }

    public static void writeChan4Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN4_RAW, (short) value);
    }

    /**
     * RC channel 5 value.
     */
    public int chan5Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN5_RAW));
    }

    public static void writeChan5Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN5_RAW, (short) value);
    }

    /**
     * RC channel 6 value.
     */
    public int chan6Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN6_RAW));
    }

    public static void writeChan6Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN6_RAW, (short) value);
    }

    /**
     * RC channel 7 value.
     */
    public int chan7Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN7_RAW));
    }

    public static void writeChan7Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN7_RAW, (short) value);
    }

    /**
     * RC channel 8 value.
     */
    public int chan8Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN8_RAW));
    }

    public static void writeChan8Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN8_RAW, (short) value);
    }

    /**
     * RC channel 9 value.
     */
    public int chan9Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN9_RAW));
    }

    public static void writeChan9Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN9_RAW, (short) value);
    }

    /**
     * RC channel 10 value.
     */
    public int chan10Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN10_RAW));
    }

    public static void writeChan10Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN10_RAW, (short) value);
    }

    /**
     * RC channel 11 value.
     */
    public int chan11Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN11_RAW));
    }

    public static void writeChan11Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN11_RAW, (short) value);
    }

    /**
     * RC channel 12 value.
     */
    public int chan12Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN12_RAW));
    }

    public static void writeChan12Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN12_RAW, (short) value);
    }

    /**
     * RC channel 13 value.
     */
    public int chan13Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN13_RAW));
    }

    public static void writeChan13Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN13_RAW, (short) value);
    }

    /**
     * RC channel 14 value.
     */
    public int chan14Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN14_RAW));
    }

    public static void writeChan14Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN14_RAW, (short) value);
    }

    /**
     * RC channel 15 value.
     */
    public int chan15Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN15_RAW));
    }

    public static void writeChan15Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN15_RAW, (short) value);
    }

    /**
     * RC channel 16 value.
     */
    public int chan16Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN16_RAW));
    }

    public static void writeChan16Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN16_RAW, (short) value);
    }

    /**
     * RC channel 17 value.
     */
    public int chan17Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN17_RAW));
    }

    public static void writeChan17Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN17_RAW, (short) value);
    }

    /**
     * RC channel 18 value.
     */
    public int chan18Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CHAN18_RAW));
    }

    public static void writeChan18Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CHAN18_RAW, (short) value);
    }

    /**
     * Receive signal strength indicator in device-dependent units/scale. Values: [0-254], UINT8_MAX: invalid/unknown.
     */
    public int rssi() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_RSSI));
    }

    public static void writeRssi(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_RSSI, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int chancount,
            int chan1Raw, int chan2Raw, int chan3Raw, int chan4Raw, int chan5Raw, int chan6Raw,
            int chan7Raw, int chan8Raw, int chan9Raw, int chan10Raw, int chan11Raw, int chan12Raw,
            int chan13Raw, int chan14Raw, int chan15Raw, int chan16Raw, int chan17Raw,
            int chan18Raw, int rssi) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.put(offset + OFF_CHANCOUNT, (byte) chancount);
        buffer.putShort(offset + OFF_CHAN1_RAW, (short) chan1Raw);
        buffer.putShort(offset + OFF_CHAN2_RAW, (short) chan2Raw);
        buffer.putShort(offset + OFF_CHAN3_RAW, (short) chan3Raw);
        buffer.putShort(offset + OFF_CHAN4_RAW, (short) chan4Raw);
        buffer.putShort(offset + OFF_CHAN5_RAW, (short) chan5Raw);
        buffer.putShort(offset + OFF_CHAN6_RAW, (short) chan6Raw);
        buffer.putShort(offset + OFF_CHAN7_RAW, (short) chan7Raw);
        buffer.putShort(offset + OFF_CHAN8_RAW, (short) chan8Raw);
        buffer.putShort(offset + OFF_CHAN9_RAW, (short) chan9Raw);
        buffer.putShort(offset + OFF_CHAN10_RAW, (short) chan10Raw);
        buffer.putShort(offset + OFF_CHAN11_RAW, (short) chan11Raw);
        buffer.putShort(offset + OFF_CHAN12_RAW, (short) chan12Raw);
        buffer.putShort(offset + OFF_CHAN13_RAW, (short) chan13Raw);
        buffer.putShort(offset + OFF_CHAN14_RAW, (short) chan14Raw);
        buffer.putShort(offset + OFF_CHAN15_RAW, (short) chan15Raw);
        buffer.putShort(offset + OFF_CHAN16_RAW, (short) chan16Raw);
        buffer.putShort(offset + OFF_CHAN17_RAW, (short) chan17Raw);
        buffer.putShort(offset + OFF_CHAN18_RAW, (short) chan18Raw);
        buffer.put(offset + OFF_RSSI, (byte) rssi);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.chancount, payload.chan1Raw, payload.chan2Raw, payload.chan3Raw, payload.chan4Raw, payload.chan5Raw, payload.chan6Raw, payload.chan7Raw, payload.chan8Raw, payload.chan9Raw, payload.chan10Raw, payload.chan11Raw, payload.chan12Raw, payload.chan13Raw, payload.chan14Raw, payload.chan15Raw, payload.chan16Raw, payload.chan17Raw, payload.chan18Raw, payload.rssi);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int chancount, int chan1Raw, int chan2Raw, int chan3Raw,
            int chan4Raw, int chan5Raw, int chan6Raw, int chan7Raw, int chan8Raw, int chan9Raw,
            int chan10Raw, int chan11Raw, int chan12Raw, int chan13Raw, int chan14Raw,
            int chan15Raw, int chan16Raw, int chan17Raw, int chan18Raw, int rssi) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, chancount, chan1Raw, chan2Raw, chan3Raw, chan4Raw, chan5Raw, chan6Raw, chan7Raw, chan8Raw, chan9Raw, chan10Raw, chan11Raw, chan12Raw, chan13Raw, chan14Raw, chan15Raw, chan16Raw, chan17Raw, chan18Raw, rssi);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeBootMs,
            int chancount, int chan1Raw, int chan2Raw, int chan3Raw, int chan4Raw, int chan5Raw,
            int chan6Raw, int chan7Raw, int chan8Raw, int chan9Raw, int chan10Raw, int chan11Raw,
            int chan12Raw, int chan13Raw, int chan14Raw, int chan15Raw, int chan16Raw,
            int chan17Raw, int chan18Raw, int rssi) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, chancount, chan1Raw, chan2Raw, chan3Raw, chan4Raw, chan5Raw, chan6Raw, chan7Raw, chan8Raw, chan9Raw, chan10Raw, chan11Raw, chan12Raw, chan13Raw, chan14Raw, chan15Raw, chan16Raw, chan17Raw, chan18Raw, rssi);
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
        public long timeBootMs;

        public int chancount;

        public int chan1Raw;

        public int chan2Raw;

        public int chan3Raw;

        public int chan4Raw;

        public int chan5Raw;

        public int chan6Raw;

        public int chan7Raw;

        public int chan8Raw;

        public int chan9Raw;

        public int chan10Raw;

        public int chan11Raw;

        public int chan12Raw;

        public int chan13Raw;

        public int chan14Raw;

        public int chan15Raw;

        public int chan16Raw;

        public int chan17Raw;

        public int chan18Raw;

        public int rssi;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.chancount = 0;
            this.chan1Raw = 0;
            this.chan2Raw = 0;
            this.chan3Raw = 0;
            this.chan4Raw = 0;
            this.chan5Raw = 0;
            this.chan6Raw = 0;
            this.chan7Raw = 0;
            this.chan8Raw = 0;
            this.chan9Raw = 0;
            this.chan10Raw = 0;
            this.chan11Raw = 0;
            this.chan12Raw = 0;
            this.chan13Raw = 0;
            this.chan14Raw = 0;
            this.chan15Raw = 0;
            this.chan16Raw = 0;
            this.chan17Raw = 0;
            this.chan18Raw = 0;
            this.rssi = 0;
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
