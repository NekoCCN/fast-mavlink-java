package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Integer;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: RC_CHANNELS_SCALED (ID: 34)
 * The scaled values of the RC channels received: (-100%) -10000, (0%) 0, (100%) 10000. Channels that are inactive should be set to INT16_MAX.
 */
public final class RcChannelsScaledView extends MavlinkView {
    public static final int ID = 34;

    public static final int CRC = 237;

    public static final int LENGTH_V1 = 22;

    public static final int LENGTH_V2 = 22;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_PORT = 20;

    private static final int OFF_CHAN1_SCALED = 4;

    private static final int OFF_CHAN2_SCALED = 6;

    private static final int OFF_CHAN3_SCALED = 8;

    private static final int OFF_CHAN4_SCALED = 10;

    private static final int OFF_CHAN5_SCALED = 12;

    private static final int OFF_CHAN6_SCALED = 14;

    private static final int OFF_CHAN7_SCALED = 16;

    private static final int OFF_CHAN8_SCALED = 18;

    private static final int OFF_RSSI = 21;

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
     * Servo output port (set of 8 outputs = 1 port). Flight stacks running on Pixhawk should use: 0 = MAIN, 1 = AUX.
     */
    public int port() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PORT));
    }

    public static void writePort(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PORT, (byte) value);
    }

    /**
     * RC channel 1 value scaled.
     */
    public short chan1Scaled() {
        return buffer.getShort(offset + OFF_CHAN1_SCALED);
    }

    public static void writeChan1Scaled(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_CHAN1_SCALED, (short) value);
    }

    /**
     * RC channel 2 value scaled.
     */
    public short chan2Scaled() {
        return buffer.getShort(offset + OFF_CHAN2_SCALED);
    }

    public static void writeChan2Scaled(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_CHAN2_SCALED, (short) value);
    }

    /**
     * RC channel 3 value scaled.
     */
    public short chan3Scaled() {
        return buffer.getShort(offset + OFF_CHAN3_SCALED);
    }

    public static void writeChan3Scaled(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_CHAN3_SCALED, (short) value);
    }

    /**
     * RC channel 4 value scaled.
     */
    public short chan4Scaled() {
        return buffer.getShort(offset + OFF_CHAN4_SCALED);
    }

    public static void writeChan4Scaled(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_CHAN4_SCALED, (short) value);
    }

    /**
     * RC channel 5 value scaled.
     */
    public short chan5Scaled() {
        return buffer.getShort(offset + OFF_CHAN5_SCALED);
    }

    public static void writeChan5Scaled(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_CHAN5_SCALED, (short) value);
    }

    /**
     * RC channel 6 value scaled.
     */
    public short chan6Scaled() {
        return buffer.getShort(offset + OFF_CHAN6_SCALED);
    }

    public static void writeChan6Scaled(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_CHAN6_SCALED, (short) value);
    }

    /**
     * RC channel 7 value scaled.
     */
    public short chan7Scaled() {
        return buffer.getShort(offset + OFF_CHAN7_SCALED);
    }

    public static void writeChan7Scaled(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_CHAN7_SCALED, (short) value);
    }

    /**
     * RC channel 8 value scaled.
     */
    public short chan8Scaled() {
        return buffer.getShort(offset + OFF_CHAN8_SCALED);
    }

    public static void writeChan8Scaled(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_CHAN8_SCALED, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int port,
            short chan1Scaled, short chan2Scaled, short chan3Scaled, short chan4Scaled,
            short chan5Scaled, short chan6Scaled, short chan7Scaled, short chan8Scaled, int rssi) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.put(offset + OFF_PORT, (byte) port);
        buffer.putShort(offset + OFF_CHAN1_SCALED, (short) chan1Scaled);
        buffer.putShort(offset + OFF_CHAN2_SCALED, (short) chan2Scaled);
        buffer.putShort(offset + OFF_CHAN3_SCALED, (short) chan3Scaled);
        buffer.putShort(offset + OFF_CHAN4_SCALED, (short) chan4Scaled);
        buffer.putShort(offset + OFF_CHAN5_SCALED, (short) chan5Scaled);
        buffer.putShort(offset + OFF_CHAN6_SCALED, (short) chan6Scaled);
        buffer.putShort(offset + OFF_CHAN7_SCALED, (short) chan7Scaled);
        buffer.putShort(offset + OFF_CHAN8_SCALED, (short) chan8Scaled);
        buffer.put(offset + OFF_RSSI, (byte) rssi);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.port, payload.chan1Scaled, payload.chan2Scaled, payload.chan3Scaled, payload.chan4Scaled, payload.chan5Scaled, payload.chan6Scaled, payload.chan7Scaled, payload.chan8Scaled, payload.rssi);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int port, short chan1Scaled, short chan2Scaled,
            short chan3Scaled, short chan4Scaled, short chan5Scaled, short chan6Scaled,
            short chan7Scaled, short chan8Scaled, int rssi) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, port, chan1Scaled, chan2Scaled, chan3Scaled, chan4Scaled, chan5Scaled, chan6Scaled, chan7Scaled, chan8Scaled, rssi);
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
            int port, short chan1Scaled, short chan2Scaled, short chan3Scaled, short chan4Scaled,
            short chan5Scaled, short chan6Scaled, short chan7Scaled, short chan8Scaled, int rssi) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, port, chan1Scaled, chan2Scaled, chan3Scaled, chan4Scaled, chan5Scaled, chan6Scaled, chan7Scaled, chan8Scaled, rssi);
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

        public int port;

        public short chan1Scaled;

        public short chan2Scaled;

        public short chan3Scaled;

        public short chan4Scaled;

        public short chan5Scaled;

        public short chan6Scaled;

        public short chan7Scaled;

        public short chan8Scaled;

        public int rssi;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.port = 0;
            this.chan1Scaled = (short) 0;
            this.chan2Scaled = (short) 0;
            this.chan3Scaled = (short) 0;
            this.chan4Scaled = (short) 0;
            this.chan5Scaled = (short) 0;
            this.chan6Scaled = (short) 0;
            this.chan7Scaled = (short) 0;
            this.chan8Scaled = (short) 0;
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
