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
 * MAVLink Message: ATTITUDE (ID: 30)
 * The attitude in the aeronautical frame (right-handed, Z-down, Y-right, X-front, ZYX, intrinsic).
 */
public final class AttitudeView extends MavlinkView {
    public static final int ID = 30;

    public static final int CRC = 39;

    public static final int LENGTH_V1 = 28;

    public static final int LENGTH_V2 = 28;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_ROLL = 4;

    private static final int OFF_PITCH = 8;

    private static final int OFF_YAW = 12;

    private static final int OFF_ROLLSPEED = 16;

    private static final int OFF_PITCHSPEED = 20;

    private static final int OFF_YAWSPEED = 24;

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
     * Roll angle (-pi..+pi)
     */
    public float roll() {
        return buffer.getFloat(offset + OFF_ROLL);
    }

    public static void writeRoll(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLL, value);
    }

    /**
     * Pitch angle (-pi..+pi)
     */
    public float pitch() {
        return buffer.getFloat(offset + OFF_PITCH);
    }

    public static void writePitch(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH, value);
    }

    /**
     * Yaw angle (-pi..+pi)
     */
    public float yaw() {
        return buffer.getFloat(offset + OFF_YAW);
    }

    public static void writeYaw(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, float roll, float pitch,
            float yaw, float rollspeed, float pitchspeed, float yawspeed) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putFloat(offset + OFF_ROLL, roll);
        buffer.putFloat(offset + OFF_PITCH, pitch);
        buffer.putFloat(offset + OFF_YAW, yaw);
        buffer.putFloat(offset + OFF_ROLLSPEED, rollspeed);
        buffer.putFloat(offset + OFF_PITCHSPEED, pitchspeed);
        buffer.putFloat(offset + OFF_YAWSPEED, yawspeed);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.roll, payload.pitch, payload.yaw, payload.rollspeed, payload.pitchspeed, payload.yawspeed);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, float roll, float pitch, float yaw, float rollspeed,
            float pitchspeed, float yawspeed) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, roll, pitch, yaw, rollspeed, pitchspeed, yawspeed);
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
            float roll, float pitch, float yaw, float rollspeed, float pitchspeed, float yawspeed) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, roll, pitch, yaw, rollspeed, pitchspeed, yawspeed);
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

        public float roll;

        public float pitch;

        public float yaw;

        public float rollspeed;

        public float pitchspeed;

        public float yawspeed;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.roll = 0f;
            this.pitch = 0f;
            this.yaw = 0f;
            this.rollspeed = 0f;
            this.pitchspeed = 0f;
            this.yawspeed = 0f;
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
