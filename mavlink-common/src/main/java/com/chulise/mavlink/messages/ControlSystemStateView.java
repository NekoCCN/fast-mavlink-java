package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: CONTROL_SYSTEM_STATE (ID: 146)
 * The smoothed, monotonic system state used to feed the control loops of the system.
 */
public final class ControlSystemStateView extends MavlinkView {
    public static final int ID = 146;

    public static final int CRC = 103;

    public static final int LENGTH_V1 = 100;

    public static final int LENGTH_V2 = 100;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_X_ACC = 8;

    private static final int OFF_Y_ACC = 12;

    private static final int OFF_Z_ACC = 16;

    private static final int OFF_X_VEL = 20;

    private static final int OFF_Y_VEL = 24;

    private static final int OFF_Z_VEL = 28;

    private static final int OFF_X_POS = 32;

    private static final int OFF_Y_POS = 36;

    private static final int OFF_Z_POS = 40;

    private static final int OFF_AIRSPEED = 44;

    private static final int OFF_VEL_VARIANCE = 48;

    private static final int OFF_POS_VARIANCE = 60;

    private static final int OFF_Q = 72;

    private static final int OFF_ROLL_RATE = 88;

    private static final int OFF_PITCH_RATE = 92;

    private static final int OFF_YAW_RATE = 96;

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
     * X acceleration in body frame
     */
    public float xAcc() {
        return buffer.getFloat(offset + OFF_X_ACC);
    }

    public static void writeXAcc(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_X_ACC, value);
    }

    /**
     * Y acceleration in body frame
     */
    public float yAcc() {
        return buffer.getFloat(offset + OFF_Y_ACC);
    }

    public static void writeYAcc(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Y_ACC, value);
    }

    /**
     * Z acceleration in body frame
     */
    public float zAcc() {
        return buffer.getFloat(offset + OFF_Z_ACC);
    }

    public static void writeZAcc(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Z_ACC, value);
    }

    /**
     * X velocity in body frame
     */
    public float xVel() {
        return buffer.getFloat(offset + OFF_X_VEL);
    }

    public static void writeXVel(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_X_VEL, value);
    }

    /**
     * Y velocity in body frame
     */
    public float yVel() {
        return buffer.getFloat(offset + OFF_Y_VEL);
    }

    public static void writeYVel(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Y_VEL, value);
    }

    /**
     * Z velocity in body frame
     */
    public float zVel() {
        return buffer.getFloat(offset + OFF_Z_VEL);
    }

    public static void writeZVel(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Z_VEL, value);
    }

    /**
     * X position in local frame
     */
    public float xPos() {
        return buffer.getFloat(offset + OFF_X_POS);
    }

    public static void writeXPos(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_X_POS, value);
    }

    /**
     * Y position in local frame
     */
    public float yPos() {
        return buffer.getFloat(offset + OFF_Y_POS);
    }

    public static void writeYPos(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Y_POS, value);
    }

    /**
     * Z position in local frame
     */
    public float zPos() {
        return buffer.getFloat(offset + OFF_Z_POS);
    }

    public static void writeZPos(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Z_POS, value);
    }

    /**
     * Airspeed, set to -1 if unknown
     */
    public float airspeed() {
        return buffer.getFloat(offset + OFF_AIRSPEED);
    }

    public static void writeAirspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AIRSPEED, value);
    }

    /**
     * Variance of body velocity estimate
     */
    public float velVariance(int index) {
        return buffer.getFloat(offset + OFF_VEL_VARIANCE + (index * 4));
    }

    public static void writeVelVariance(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 3);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_VEL_VARIANCE + (i * 4), values[i]);
        }
    }

    public static void writeVelVariance(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_VEL_VARIANCE + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Variance in local position
     */
    public float posVariance(int index) {
        return buffer.getFloat(offset + OFF_POS_VARIANCE + (index * 4));
    }

    public static void writePosVariance(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 3);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_POS_VARIANCE + (i * 4), values[i]);
        }
    }

    public static void writePosVariance(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_POS_VARIANCE + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * The attitude, represented as Quaternion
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
     * Angular rate in roll axis
     */
    public float rollRate() {
        return buffer.getFloat(offset + OFF_ROLL_RATE);
    }

    public static void writeRollRate(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLL_RATE, value);
    }

    /**
     * Angular rate in pitch axis
     */
    public float pitchRate() {
        return buffer.getFloat(offset + OFF_PITCH_RATE);
    }

    public static void writePitchRate(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH_RATE, value);
    }

    /**
     * Angular rate in yaw axis
     */
    public float yawRate() {
        return buffer.getFloat(offset + OFF_YAW_RATE);
    }

    public static void writeYawRate(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW_RATE, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, float xAcc, float yAcc,
            float zAcc, float xVel, float yVel, float zVel, float xPos, float yPos, float zPos,
            float airspeed, float[] velVariance, float[] posVariance, float[] q, float rollRate,
            float pitchRate, float yawRate) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putFloat(offset + OFF_X_ACC, xAcc);
        buffer.putFloat(offset + OFF_Y_ACC, yAcc);
        buffer.putFloat(offset + OFF_Z_ACC, zAcc);
        buffer.putFloat(offset + OFF_X_VEL, xVel);
        buffer.putFloat(offset + OFF_Y_VEL, yVel);
        buffer.putFloat(offset + OFF_Z_VEL, zVel);
        buffer.putFloat(offset + OFF_X_POS, xPos);
        buffer.putFloat(offset + OFF_Y_POS, yPos);
        buffer.putFloat(offset + OFF_Z_POS, zPos);
        buffer.putFloat(offset + OFF_AIRSPEED, airspeed);
        int limit_velVariance = Math.min(velVariance.length, 3);
        for (int i = 0; i < limit_velVariance; i++) {
            buffer.putFloat(offset + OFF_VEL_VARIANCE + (i * 4), velVariance[i]);
        }
        int limit_posVariance = Math.min(posVariance.length, 3);
        for (int i = 0; i < limit_posVariance; i++) {
            buffer.putFloat(offset + OFF_POS_VARIANCE + (i * 4), posVariance[i]);
        }
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.putFloat(offset + OFF_ROLL_RATE, rollRate);
        buffer.putFloat(offset + OFF_PITCH_RATE, pitchRate);
        buffer.putFloat(offset + OFF_YAW_RATE, yawRate);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.xAcc, payload.yAcc, payload.zAcc, payload.xVel, payload.yVel, payload.zVel, payload.xPos, payload.yPos, payload.zPos, payload.airspeed, payload.velVariance, payload.posVariance, payload.q, payload.rollRate, payload.pitchRate, payload.yawRate);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, float xAcc, float yAcc, float zAcc, float xVel,
            float yVel, float zVel, float xPos, float yPos, float zPos, float airspeed,
            float[] velVariance, float[] posVariance, float[] q, float rollRate, float pitchRate,
            float yawRate) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, xAcc, yAcc, zAcc, xVel, yVel, zVel, xPos, yPos, zPos, airspeed, velVariance, posVariance, q, rollRate, pitchRate, yawRate);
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
            float xAcc, float yAcc, float zAcc, float xVel, float yVel, float zVel, float xPos,
            float yPos, float zPos, float airspeed, float[] velVariance, float[] posVariance,
            float[] q, float rollRate, float pitchRate, float yawRate) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, xAcc, yAcc, zAcc, xVel, yVel, zVel, xPos, yPos, zPos, airspeed, velVariance, posVariance, q, rollRate, pitchRate, yawRate);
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

        public float xAcc;

        public float yAcc;

        public float zAcc;

        public float xVel;

        public float yVel;

        public float zVel;

        public float xPos;

        public float yPos;

        public float zPos;

        public float airspeed;

        public float[] velVariance;

        public float[] posVariance;

        public float[] q;

        public float rollRate;

        public float pitchRate;

        public float yawRate;

        public Payload reset() {
            this.timeUsec = 0L;
            this.xAcc = 0f;
            this.yAcc = 0f;
            this.zAcc = 0f;
            this.xVel = 0f;
            this.yVel = 0f;
            this.zVel = 0f;
            this.xPos = 0f;
            this.yPos = 0f;
            this.zPos = 0f;
            this.airspeed = 0f;
            this.velVariance = null;
            this.posVariance = null;
            this.q = null;
            this.rollRate = 0f;
            this.pitchRate = 0f;
            this.yawRate = 0f;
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
