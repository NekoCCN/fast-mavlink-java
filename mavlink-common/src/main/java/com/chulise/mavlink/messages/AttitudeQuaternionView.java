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
 * MAVLink Message: ATTITUDE_QUATERNION (ID: 31)
 * The attitude in the aeronautical frame (right-handed, Z-down, X-front, Y-right), expressed as quaternion. Quaternion order is w, x, y, z and a zero rotation would be expressed as (1 0 0 0).
 */
public final class AttitudeQuaternionView extends MavlinkView {
    public static final int ID = 31;

    public static final int CRC = 246;

    public static final int LENGTH_V1 = 32;

    public static final int LENGTH_V2 = 48;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_Q1 = 4;

    private static final int OFF_Q2 = 8;

    private static final int OFF_Q3 = 12;

    private static final int OFF_Q4 = 16;

    private static final int OFF_ROLLSPEED = 20;

    private static final int OFF_PITCHSPEED = 24;

    private static final int OFF_YAWSPEED = 28;

    private static final int OFF_REPR_OFFSET_Q = 32;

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
     * Quaternion component 1, w (1 in null-rotation)
     */
    public float q1() {
        return buffer.getFloat(offset + OFF_Q1);
    }

    public static void writeQ1(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Q1, value);
    }

    /**
     * Quaternion component 2, x (0 in null-rotation)
     */
    public float q2() {
        return buffer.getFloat(offset + OFF_Q2);
    }

    public static void writeQ2(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Q2, value);
    }

    /**
     * Quaternion component 3, y (0 in null-rotation)
     */
    public float q3() {
        return buffer.getFloat(offset + OFF_Q3);
    }

    public static void writeQ3(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Q3, value);
    }

    /**
     * Quaternion component 4, z (0 in null-rotation)
     */
    public float q4() {
        return buffer.getFloat(offset + OFF_Q4);
    }

    public static void writeQ4(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Q4, value);
    }

    /**
     * Roll angular speed
     */
    public float rollspeed() {
        return buffer.getFloat(offset + OFF_ROLLSPEED);
    }

    public static void writeRollspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLLSPEED, value);
    }

    /**
     * Pitch angular speed
     */
    public float pitchspeed() {
        return buffer.getFloat(offset + OFF_PITCHSPEED);
    }

    public static void writePitchspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCHSPEED, value);
    }

    /**
     * Yaw angular speed
     */
    public float yawspeed() {
        return buffer.getFloat(offset + OFF_YAWSPEED);
    }

    public static void writeYawspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAWSPEED, value);
    }

    /**
     * Rotation offset by which the attitude quaternion and angular speed vector should be rotated for user display (quaternion with [w, x, y, z] order, zero-rotation is [1, 0, 0, 0], send [0, 0, 0, 0] if field not supported). This field is intended for systems in which the reference attitude may change during flight. For example, tailsitters VTOLs rotate their reference attitude by 90 degrees between hover mode and fixed wing mode, thus repr_offset_q is equal to [1, 0, 0, 0] in hover mode and equal to [0.7071, 0, 0.7071, 0] in fixed wing mode.
     */
    public float reprOffsetQ(int index) {
        return buffer.getFloat(offset + OFF_REPR_OFFSET_Q + (index * 4));
    }

    public static void writeReprOffsetQ(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_REPR_OFFSET_Q + (i * 4), values[i]);
        }
    }

    public static void writeReprOffsetQ(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_REPR_OFFSET_Q + (index * 4);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, float q1, float q2,
            float q3, float q4, float rollspeed, float pitchspeed, float yawspeed,
            float[] reprOffsetQ) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putFloat(offset + OFF_Q1, q1);
        buffer.putFloat(offset + OFF_Q2, q2);
        buffer.putFloat(offset + OFF_Q3, q3);
        buffer.putFloat(offset + OFF_Q4, q4);
        buffer.putFloat(offset + OFF_ROLLSPEED, rollspeed);
        buffer.putFloat(offset + OFF_PITCHSPEED, pitchspeed);
        buffer.putFloat(offset + OFF_YAWSPEED, yawspeed);
        int limit_reprOffsetQ = Math.min(reprOffsetQ.length, 4);
        for (int i = 0; i < limit_reprOffsetQ; i++) {
            buffer.putFloat(offset + OFF_REPR_OFFSET_Q + (i * 4), reprOffsetQ[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.q1, payload.q2, payload.q3, payload.q4, payload.rollspeed, payload.pitchspeed, payload.yawspeed, payload.reprOffsetQ);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, float q1, float q2, float q3, float q4, float rollspeed,
            float pitchspeed, float yawspeed, float[] reprOffsetQ) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, q1, q2, q3, q4, rollspeed, pitchspeed, yawspeed, reprOffsetQ);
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
            float q1, float q2, float q3, float q4, float rollspeed, float pitchspeed,
            float yawspeed, float[] reprOffsetQ) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, q1, q2, q3, q4, rollspeed, pitchspeed, yawspeed, reprOffsetQ);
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

        public float q1;

        public float q2;

        public float q3;

        public float q4;

        public float rollspeed;

        public float pitchspeed;

        public float yawspeed;

        public float[] reprOffsetQ;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.q1 = 0f;
            this.q2 = 0f;
            this.q3 = 0f;
            this.q4 = 0f;
            this.rollspeed = 0f;
            this.pitchspeed = 0f;
            this.yawspeed = 0f;
            this.reprOffsetQ = null;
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
