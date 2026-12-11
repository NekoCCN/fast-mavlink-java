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
 * MAVLink Message: SET_ATTITUDE_TARGET (ID: 82)
 * Sets a desired vehicle attitude. Used by an external controller to command the vehicle (manual controller or other system).
 */
public final class SetAttitudeTargetView extends MavlinkView {
    public static final int ID = 82;

    public static final int CRC = 49;

    public static final int LENGTH_V1 = 39;

    public static final int LENGTH_V2 = 51;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_TARGET_SYSTEM = 36;

    private static final int OFF_TARGET_COMPONENT = 37;

    private static final int OFF_TYPE_MASK = 38;

    private static final int OFF_Q = 4;

    private static final int OFF_BODY_ROLL_RATE = 20;

    private static final int OFF_BODY_PITCH_RATE = 24;

    private static final int OFF_BODY_YAW_RATE = 28;

    private static final int OFF_THRUST = 32;

    private static final int OFF_THRUST_BODY = 39;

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
     * System ID
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component ID
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * Bitmap to indicate which dimensions should be ignored by the vehicle.
     */
    public int typeMask() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE_MASK));
    }

    public static void writeTypeMask(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE_MASK, (byte) value);
    }

    /**
     * Attitude quaternion (w, x, y, z order, zero-rotation is 1, 0, 0, 0) from MAV_FRAME_LOCAL_NED to MAV_FRAME_BODY_FRD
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
     * Body roll rate
     */
    public float bodyRollRate() {
        return buffer.getFloat(offset + OFF_BODY_ROLL_RATE);
    }

    public static void writeBodyRollRate(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_BODY_ROLL_RATE, value);
    }

    /**
     * Body pitch rate
     */
    public float bodyPitchRate() {
        return buffer.getFloat(offset + OFF_BODY_PITCH_RATE);
    }

    public static void writeBodyPitchRate(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_BODY_PITCH_RATE, value);
    }

    /**
     * Body yaw rate
     */
    public float bodyYawRate() {
        return buffer.getFloat(offset + OFF_BODY_YAW_RATE);
    }

    public static void writeBodyYawRate(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_BODY_YAW_RATE, value);
    }

    /**
     * Collective thrust, normalized to 0 .. 1 (-1 .. 1 for vehicles capable of reverse thrust)
     */
    public float thrust() {
        return buffer.getFloat(offset + OFF_THRUST);
    }

    public static void writeThrust(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_THRUST, value);
    }

    /**
     * 3D thrust setpoint in the body NED frame, normalized to -1 .. 1
     */
    public float thrustBody(int index) {
        return buffer.getFloat(offset + OFF_THRUST_BODY + (index * 4));
    }

    public static void writeThrustBody(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 3);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_THRUST_BODY + (i * 4), values[i]);
        }
    }

    public static void writeThrustBody(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_THRUST_BODY + (index * 4);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int targetSystem,
            int targetComponent, int typeMask, float[] q, float bodyRollRate, float bodyPitchRate,
            float bodyYawRate, float thrust, float[] thrustBody) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.put(offset + OFF_TYPE_MASK, (byte) typeMask);
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.putFloat(offset + OFF_BODY_ROLL_RATE, bodyRollRate);
        buffer.putFloat(offset + OFF_BODY_PITCH_RATE, bodyPitchRate);
        buffer.putFloat(offset + OFF_BODY_YAW_RATE, bodyYawRate);
        buffer.putFloat(offset + OFF_THRUST, thrust);
        int limit_thrustBody = Math.min(thrustBody.length, 3);
        for (int i = 0; i < limit_thrustBody; i++) {
            buffer.putFloat(offset + OFF_THRUST_BODY + (i * 4), thrustBody[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.targetSystem, payload.targetComponent, payload.typeMask, payload.q, payload.bodyRollRate, payload.bodyPitchRate, payload.bodyYawRate, payload.thrust, payload.thrustBody);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int targetSystem, int targetComponent, int typeMask,
            float[] q, float bodyRollRate, float bodyPitchRate, float bodyYawRate, float thrust,
            float[] thrustBody) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, targetSystem, targetComponent, typeMask, q, bodyRollRate, bodyPitchRate, bodyYawRate, thrust, thrustBody);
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
            int targetSystem, int targetComponent, int typeMask, float[] q, float bodyRollRate,
            float bodyPitchRate, float bodyYawRate, float thrust, float[] thrustBody) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, targetSystem, targetComponent, typeMask, q, bodyRollRate, bodyPitchRate, bodyYawRate, thrust, thrustBody);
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

        public int targetSystem;

        public int targetComponent;

        public int typeMask;

        public float[] q;

        public float bodyRollRate;

        public float bodyPitchRate;

        public float bodyYawRate;

        public float thrust;

        public float[] thrustBody;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.typeMask = 0;
            this.q = null;
            this.bodyRollRate = 0f;
            this.bodyPitchRate = 0f;
            this.bodyYawRate = 0f;
            this.thrust = 0f;
            this.thrustBody = null;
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
