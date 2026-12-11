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
 * MAVLink Message: MOUNT_ORIENTATION (ID: 265)
 * Orientation of a mount
 */
public final class MountOrientationView extends MavlinkView {
    public static final int ID = 265;

    public static final int CRC = 26;

    public static final int LENGTH_V1 = 16;

    public static final int LENGTH_V2 = 20;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_ROLL = 4;

    private static final int OFF_PITCH = 8;

    private static final int OFF_YAW = 12;

    private static final int OFF_YAW_ABSOLUTE = 16;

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
     * Roll in global frame (set to NaN for invalid).
     */
    public float roll() {
        return buffer.getFloat(offset + OFF_ROLL);
    }

    public static void writeRoll(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLL, value);
    }

    /**
     * Pitch in global frame (set to NaN for invalid).
     */
    public float pitch() {
        return buffer.getFloat(offset + OFF_PITCH);
    }

    public static void writePitch(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH, value);
    }

    /**
     * Yaw relative to vehicle (set to NaN for invalid).
     */
    public float yaw() {
        return buffer.getFloat(offset + OFF_YAW);
    }

    public static void writeYaw(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW, value);
    }

    /**
     * Yaw in absolute frame relative to Earth's North, north is 0 (set to NaN for invalid).
     */
    public float yawAbsolute() {
        return buffer.getFloat(offset + OFF_YAW_ABSOLUTE);
    }

    public static void writeYawAbsolute(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW_ABSOLUTE, value);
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
            float yaw, float yawAbsolute) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putFloat(offset + OFF_ROLL, roll);
        buffer.putFloat(offset + OFF_PITCH, pitch);
        buffer.putFloat(offset + OFF_YAW, yaw);
        buffer.putFloat(offset + OFF_YAW_ABSOLUTE, yawAbsolute);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.roll, payload.pitch, payload.yaw, payload.yawAbsolute);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, float roll, float pitch, float yaw, float yawAbsolute) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, roll, pitch, yaw, yawAbsolute);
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
            float roll, float pitch, float yaw, float yawAbsolute) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, roll, pitch, yaw, yawAbsolute);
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

        public float yawAbsolute;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.roll = 0f;
            this.pitch = 0f;
            this.yaw = 0f;
            this.yawAbsolute = 0f;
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
