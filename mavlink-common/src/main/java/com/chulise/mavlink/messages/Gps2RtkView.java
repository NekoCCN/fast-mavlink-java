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
 * MAVLink Message: GPS2_RTK (ID: 128)
 * RTK GPS data. Gives information on the relative baseline calculation the GPS is reporting
 */
public final class Gps2RtkView extends MavlinkView {
    public static final int ID = 128;

    public static final int CRC = 226;

    public static final int LENGTH_V1 = 35;

    public static final int LENGTH_V2 = 35;

    private static final int OFF_TIME_LAST_BASELINE_MS = 0;

    private static final int OFF_RTK_RECEIVER_ID = 30;

    private static final int OFF_WN = 28;

    private static final int OFF_TOW = 4;

    private static final int OFF_RTK_HEALTH = 31;

    private static final int OFF_RTK_RATE = 32;

    private static final int OFF_NSATS = 33;

    private static final int OFF_BASELINE_COORDS_TYPE = 34;

    private static final int OFF_BASELINE_A_MM = 8;

    private static final int OFF_BASELINE_B_MM = 12;

    private static final int OFF_BASELINE_C_MM = 16;

    private static final int OFF_ACCURACY = 20;

    private static final int OFF_IAR_NUM_HYPOTHESES = 24;

    /**
     * Time since boot of last baseline message received.
     */
    public long timeLastBaselineMs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIME_LAST_BASELINE_MS));
    }

    public static void writeTimeLastBaselineMs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIME_LAST_BASELINE_MS, (int) value);
    }

    /**
     * Identification of connected RTK receiver.
     */
    public int rtkReceiverId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_RTK_RECEIVER_ID));
    }

    public static void writeRtkReceiverId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_RTK_RECEIVER_ID, (byte) value);
    }

    /**
     * GPS Week Number of last baseline
     */
    public int wn() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_WN));
    }

    public static void writeWn(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_WN, (short) value);
    }

    /**
     * GPS Time of Week of last baseline
     */
    public long tow() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TOW));
    }

    public static void writeTow(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TOW, (int) value);
    }

    /**
     * GPS-specific health report for RTK data.
     */
    public int rtkHealth() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_RTK_HEALTH));
    }

    public static void writeRtkHealth(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_RTK_HEALTH, (byte) value);
    }

    /**
     * Rate of baseline messages being received by GPS
     */
    public int rtkRate() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_RTK_RATE));
    }

    public static void writeRtkRate(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_RTK_RATE, (byte) value);
    }

    /**
     * Current number of sats used for RTK calculation.
     */
    public int nsats() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NSATS));
    }

    public static void writeNsats(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_NSATS, (byte) value);
    }

    /**
     * Coordinate system of baseline
     */
    public int baselineCoordsType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BASELINE_COORDS_TYPE));
    }

    public static void writeBaselineCoordsType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BASELINE_COORDS_TYPE, (byte) value);
    }

    /**
     * Current baseline in ECEF x or NED north component.
     */
    public int baselineAMm() {
        return buffer.getInt(offset + OFF_BASELINE_A_MM);
    }

    public static void writeBaselineAMm(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_BASELINE_A_MM, (int) value);
    }

    /**
     * Current baseline in ECEF y or NED east component.
     */
    public int baselineBMm() {
        return buffer.getInt(offset + OFF_BASELINE_B_MM);
    }

    public static void writeBaselineBMm(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_BASELINE_B_MM, (int) value);
    }

    /**
     * Current baseline in ECEF z or NED down component.
     */
    public int baselineCMm() {
        return buffer.getInt(offset + OFF_BASELINE_C_MM);
    }

    public static void writeBaselineCMm(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_BASELINE_C_MM, (int) value);
    }

    /**
     * Current estimate of baseline accuracy.
     */
    public long accuracy() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ACCURACY));
    }

    public static void writeAccuracy(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_ACCURACY, (int) value);
    }

    /**
     * Current number of integer ambiguity hypotheses.
     */
    public int iarNumHypotheses() {
        return buffer.getInt(offset + OFF_IAR_NUM_HYPOTHESES);
    }

    public static void writeIarNumHypotheses(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_IAR_NUM_HYPOTHESES, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeLastBaselineMs,
            int rtkReceiverId, int wn, long tow, int rtkHealth, int rtkRate, int nsats,
            int baselineCoordsType, int baselineAMm, int baselineBMm, int baselineCMm,
            long accuracy, int iarNumHypotheses) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_LAST_BASELINE_MS, (int) timeLastBaselineMs);
        buffer.put(offset + OFF_RTK_RECEIVER_ID, (byte) rtkReceiverId);
        buffer.putShort(offset + OFF_WN, (short) wn);
        buffer.putInt(offset + OFF_TOW, (int) tow);
        buffer.put(offset + OFF_RTK_HEALTH, (byte) rtkHealth);
        buffer.put(offset + OFF_RTK_RATE, (byte) rtkRate);
        buffer.put(offset + OFF_NSATS, (byte) nsats);
        buffer.put(offset + OFF_BASELINE_COORDS_TYPE, (byte) baselineCoordsType);
        buffer.putInt(offset + OFF_BASELINE_A_MM, (int) baselineAMm);
        buffer.putInt(offset + OFF_BASELINE_B_MM, (int) baselineBMm);
        buffer.putInt(offset + OFF_BASELINE_C_MM, (int) baselineCMm);
        buffer.putInt(offset + OFF_ACCURACY, (int) accuracy);
        buffer.putInt(offset + OFF_IAR_NUM_HYPOTHESES, (int) iarNumHypotheses);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeLastBaselineMs, payload.rtkReceiverId, payload.wn, payload.tow, payload.rtkHealth, payload.rtkRate, payload.nsats, payload.baselineCoordsType, payload.baselineAMm, payload.baselineBMm, payload.baselineCMm, payload.accuracy, payload.iarNumHypotheses);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeLastBaselineMs, int rtkReceiverId, int wn, long tow,
            int rtkHealth, int rtkRate, int nsats, int baselineCoordsType, int baselineAMm,
            int baselineBMm, int baselineCMm, long accuracy, int iarNumHypotheses) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeLastBaselineMs, rtkReceiverId, wn, tow, rtkHealth, rtkRate, nsats, baselineCoordsType, baselineAMm, baselineBMm, baselineCMm, accuracy, iarNumHypotheses);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeLastBaselineMs,
            int rtkReceiverId, int wn, long tow, int rtkHealth, int rtkRate, int nsats,
            int baselineCoordsType, int baselineAMm, int baselineBMm, int baselineCMm,
            long accuracy, int iarNumHypotheses) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeLastBaselineMs, rtkReceiverId, wn, tow, rtkHealth, rtkRate, nsats, baselineCoordsType, baselineAMm, baselineBMm, baselineCMm, accuracy, iarNumHypotheses);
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
        public long timeLastBaselineMs;

        public int rtkReceiverId;

        public int wn;

        public long tow;

        public int rtkHealth;

        public int rtkRate;

        public int nsats;

        public int baselineCoordsType;

        public int baselineAMm;

        public int baselineBMm;

        public int baselineCMm;

        public long accuracy;

        public int iarNumHypotheses;

        public Payload reset() {
            this.timeLastBaselineMs = 0L;
            this.rtkReceiverId = 0;
            this.wn = 0;
            this.tow = 0L;
            this.rtkHealth = 0;
            this.rtkRate = 0;
            this.nsats = 0;
            this.baselineCoordsType = 0;
            this.baselineAMm = 0;
            this.baselineBMm = 0;
            this.baselineCMm = 0;
            this.accuracy = 0L;
            this.iarNumHypotheses = 0;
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
