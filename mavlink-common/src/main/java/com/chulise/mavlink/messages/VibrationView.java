package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Integer;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: VIBRATION (ID: 241)
 * Vibration levels and accelerometer clipping
 */
public final class VibrationView extends MavlinkView {
    public static final int ID = 241;

    public static final int CRC = 90;

    public static final int LENGTH_V1 = 32;

    public static final int LENGTH_V2 = 32;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_VIBRATION_X = 8;

    private static final int OFF_VIBRATION_Y = 12;

    private static final int OFF_VIBRATION_Z = 16;

    private static final int OFF_CLIPPING_0 = 20;

    private static final int OFF_CLIPPING_1 = 24;

    private static final int OFF_CLIPPING_2 = 28;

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
     * Vibration levels on X-axis
     */
    public float vibrationX() {
        return buffer.getFloat(offset + OFF_VIBRATION_X);
    }

    public static void writeVibrationX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VIBRATION_X, value);
    }

    /**
     * Vibration levels on Y-axis
     */
    public float vibrationY() {
        return buffer.getFloat(offset + OFF_VIBRATION_Y);
    }

    public static void writeVibrationY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VIBRATION_Y, value);
    }

    /**
     * Vibration levels on Z-axis
     */
    public float vibrationZ() {
        return buffer.getFloat(offset + OFF_VIBRATION_Z);
    }

    public static void writeVibrationZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VIBRATION_Z, value);
    }

    /**
     * first accelerometer clipping count
     */
    public long clipping0() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_CLIPPING_0));
    }

    public static void writeClipping0(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_CLIPPING_0, (int) value);
    }

    /**
     * second accelerometer clipping count
     */
    public long clipping1() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_CLIPPING_1));
    }

    public static void writeClipping1(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_CLIPPING_1, (int) value);
    }

    /**
     * third accelerometer clipping count
     */
    public long clipping2() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_CLIPPING_2));
    }

    public static void writeClipping2(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_CLIPPING_2, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, float vibrationX,
            float vibrationY, float vibrationZ, long clipping0, long clipping1, long clipping2) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putFloat(offset + OFF_VIBRATION_X, vibrationX);
        buffer.putFloat(offset + OFF_VIBRATION_Y, vibrationY);
        buffer.putFloat(offset + OFF_VIBRATION_Z, vibrationZ);
        buffer.putInt(offset + OFF_CLIPPING_0, (int) clipping0);
        buffer.putInt(offset + OFF_CLIPPING_1, (int) clipping1);
        buffer.putInt(offset + OFF_CLIPPING_2, (int) clipping2);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.vibrationX, payload.vibrationY, payload.vibrationZ, payload.clipping0, payload.clipping1, payload.clipping2);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, float vibrationX, float vibrationY, float vibrationZ,
            long clipping0, long clipping1, long clipping2) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, vibrationX, vibrationY, vibrationZ, clipping0, clipping1, clipping2);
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
            float vibrationX, float vibrationY, float vibrationZ, long clipping0, long clipping1,
            long clipping2) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, vibrationX, vibrationY, vibrationZ, clipping0, clipping1, clipping2);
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

        public float vibrationX;

        public float vibrationY;

        public float vibrationZ;

        public long clipping0;

        public long clipping1;

        public long clipping2;

        public Payload reset() {
            this.timeUsec = 0L;
            this.vibrationX = 0f;
            this.vibrationY = 0f;
            this.vibrationZ = 0f;
            this.clipping0 = 0L;
            this.clipping1 = 0L;
            this.clipping2 = 0L;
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
