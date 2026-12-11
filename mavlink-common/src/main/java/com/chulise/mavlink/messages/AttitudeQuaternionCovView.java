package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: ATTITUDE_QUATERNION_COV (ID: 61)
 * The attitude in the aeronautical frame (right-handed, Z-down, X-front, Y-right), expressed as quaternion. Quaternion order is w, x, y, z and a zero rotation would be expressed as (1 0 0 0).
 */
public final class AttitudeQuaternionCovView extends MavlinkView {
    public static final int ID = 61;

    public static final int CRC = 167;

    public static final int LENGTH_V1 = 72;

    public static final int LENGTH_V2 = 72;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_Q = 8;

    private static final int OFF_ROLLSPEED = 24;

    private static final int OFF_PITCHSPEED = 28;

    private static final int OFF_YAWSPEED = 32;

    private static final int OFF_COVARIANCE = 36;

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
     * Quaternion components, w, x, y, z (1 0 0 0 is the null-rotation)
     */
    public float q(int index) {
        return buffer.getFloat(offset + OFF_Q + (index * 4));
    }

    public static void writeQ(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), values[i]);
        }
    }

    public static void writeQ(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_Q + (index * 4);
        buffer.putFloat(addr, value);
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
     * Row-major representation of a 3x3 attitude covariance matrix (states: roll, pitch, yaw; first three entries are the first ROW, next three entries are the second row, etc.). If unknown, assign NaN value to first element in the array.
     */
    public float covariance(int index) {
        return buffer.getFloat(offset + OFF_COVARIANCE + (index * 4));
    }

    public static void writeCovariance(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 9);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_COVARIANCE + (i * 4), values[i]);
        }
    }

    public static void writeCovariance(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_COVARIANCE + (index * 4);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, float[] q, float rollspeed,
            float pitchspeed, float yawspeed, float[] covariance) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.putFloat(offset + OFF_ROLLSPEED, rollspeed);
        buffer.putFloat(offset + OFF_PITCHSPEED, pitchspeed);
        buffer.putFloat(offset + OFF_YAWSPEED, yawspeed);
        int limit_covariance = Math.min(covariance.length, 9);
        for (int i = 0; i < limit_covariance; i++) {
            buffer.putFloat(offset + OFF_COVARIANCE + (i * 4), covariance[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.q, payload.rollspeed, payload.pitchspeed, payload.yawspeed, payload.covariance);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, float[] q, float rollspeed, float pitchspeed,
            float yawspeed, float[] covariance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, q, rollspeed, pitchspeed, yawspeed, covariance);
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
            float[] q, float rollspeed, float pitchspeed, float yawspeed, float[] covariance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, q, rollspeed, pitchspeed, yawspeed, covariance);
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

        public float[] q;

        public float rollspeed;

        public float pitchspeed;

        public float yawspeed;

        public float[] covariance;

        public Payload reset() {
            this.timeUsec = 0L;
            this.q = null;
            this.rollspeed = 0f;
            this.pitchspeed = 0f;
            this.yawspeed = 0f;
            this.covariance = null;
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
