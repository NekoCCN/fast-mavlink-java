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
 * MAVLink Message: AUTOPILOT_STATE_FOR_GIMBAL_DEVICE (ID: 286)
 * Low level message containing autopilot state relevant for a gimbal device. This message is to be sent from the autopilot to the gimbal device component. The data of this message are for the gimbal device's estimator corrections, in particular horizon compensation, as well as indicates autopilot control intentions, e.g. feed forward angular control in the z-axis.
 */
public final class AutopilotStateForGimbalDeviceView extends MavlinkView {
    public static final int ID = 286;

    public static final int CRC = 210;

    public static final int LENGTH_V1 = 53;

    public static final int LENGTH_V2 = 57;

    private static final int OFF_TARGET_SYSTEM = 50;

    private static final int OFF_TARGET_COMPONENT = 51;

    private static final int OFF_TIME_BOOT_US = 0;

    private static final int OFF_Q = 8;

    private static final int OFF_Q_ESTIMATED_DELAY_US = 24;

    private static final int OFF_VX = 28;

    private static final int OFF_VY = 32;

    private static final int OFF_VZ = 36;

    private static final int OFF_V_ESTIMATED_DELAY_US = 40;

    private static final int OFF_FEED_FORWARD_ANGULAR_VELOCITY_Z = 44;

    private static final int OFF_ESTIMATOR_STATUS = 48;

    private static final int OFF_LANDED_STATE = 52;

    private static final int OFF_ANGULAR_VELOCITY_Z = 53;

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
     * Timestamp (time since system boot).
     */
    public long timeBootUs() {
        return buffer.getLong(offset + OFF_TIME_BOOT_US);
    }

    public static void writeTimeBootUs(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_BOOT_US, value);
    }

    /**
     * Quaternion components of autopilot attitude: w, x, y, z (1 0 0 0 is the null-rotation, Hamilton convention).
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
     * Estimated delay of the attitude data. 0 if unknown.
     */
    public long qEstimatedDelayUs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_Q_ESTIMATED_DELAY_US));
    }

    public static void writeQEstimatedDelayUs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_Q_ESTIMATED_DELAY_US, (int) value);
    }

    /**
     * X Speed in NED (North, East, Down). NAN if unknown.
     */
    public float vx() {
        return buffer.getFloat(offset + OFF_VX);
    }

    public static void writeVx(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VX, value);
    }

    /**
     * Y Speed in NED (North, East, Down). NAN if unknown.
     */
    public float vy() {
        return buffer.getFloat(offset + OFF_VY);
    }

    public static void writeVy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VY, value);
    }

    /**
     * Z Speed in NED (North, East, Down). NAN if unknown.
     */
    public float vz() {
        return buffer.getFloat(offset + OFF_VZ);
    }

    public static void writeVz(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VZ, value);
    }

    /**
     * Estimated delay of the speed data. 0 if unknown.
     */
    public long vEstimatedDelayUs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_V_ESTIMATED_DELAY_US));
    }

    public static void writeVEstimatedDelayUs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_V_ESTIMATED_DELAY_US, (int) value);
    }

    /**
     * Feed forward Z component of angular velocity (positive: yawing to the right). NaN to be ignored. This is to indicate if the autopilot is actively yawing.
     */
    public float feedForwardAngularVelocityZ() {
        return buffer.getFloat(offset + OFF_FEED_FORWARD_ANGULAR_VELOCITY_Z);
    }

    public static void writeFeedForwardAngularVelocityZ(ByteBuffer buffer, int offset,
            float value) {
        buffer.putFloat(offset + OFF_FEED_FORWARD_ANGULAR_VELOCITY_Z, value);
    }

    /**
     * Bitmap indicating which estimator outputs are valid.
     */
    public int estimatorStatus() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_ESTIMATOR_STATUS));
    }

    public static void writeEstimatorStatus(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_ESTIMATOR_STATUS, (short) value);
    }

    /**
     * The landed state. Is set to MAV_LANDED_STATE_UNDEFINED if landed state is unknown.
     */
    public int landedState() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_LANDED_STATE));
    }

    public static void writeLandedState(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_LANDED_STATE, (byte) value);
    }

    /**
     * Z component of angular velocity in NED (North, East, Down). NaN if unknown.
     */
    public float angularVelocityZ() {
        return buffer.getFloat(offset + OFF_ANGULAR_VELOCITY_Z);
    }

    public static void writeAngularVelocityZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_Z, value);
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
    public static int pack(ByteBuffer buffer, int offset, int targetSystem, int targetComponent,
            long timeBootUs, float[] q, long qEstimatedDelayUs, float vx, float vy, float vz,
            long vEstimatedDelayUs, float feedForwardAngularVelocityZ, int estimatorStatus,
            int landedState, float angularVelocityZ) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.putLong(offset + OFF_TIME_BOOT_US, timeBootUs);
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.putInt(offset + OFF_Q_ESTIMATED_DELAY_US, (int) qEstimatedDelayUs);
        buffer.putFloat(offset + OFF_VX, vx);
        buffer.putFloat(offset + OFF_VY, vy);
        buffer.putFloat(offset + OFF_VZ, vz);
        buffer.putInt(offset + OFF_V_ESTIMATED_DELAY_US, (int) vEstimatedDelayUs);
        buffer.putFloat(offset + OFF_FEED_FORWARD_ANGULAR_VELOCITY_Z, feedForwardAngularVelocityZ);
        buffer.putShort(offset + OFF_ESTIMATOR_STATUS, (short) estimatorStatus);
        buffer.put(offset + OFF_LANDED_STATE, (byte) landedState);
        buffer.putFloat(offset + OFF_ANGULAR_VELOCITY_Z, angularVelocityZ);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.timeBootUs, payload.q, payload.qEstimatedDelayUs, payload.vx, payload.vy, payload.vz, payload.vEstimatedDelayUs, payload.feedForwardAngularVelocityZ, payload.estimatorStatus, payload.landedState, payload.angularVelocityZ);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, long timeBootUs, float[] q,
            long qEstimatedDelayUs, float vx, float vy, float vz, long vEstimatedDelayUs,
            float feedForwardAngularVelocityZ, int estimatorStatus, int landedState,
            float angularVelocityZ) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, timeBootUs, q, qEstimatedDelayUs, vx, vy, vz, vEstimatedDelayUs, feedForwardAngularVelocityZ, estimatorStatus, landedState, angularVelocityZ);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int targetSystem,
            int targetComponent, long timeBootUs, float[] q, long qEstimatedDelayUs, float vx,
            float vy, float vz, long vEstimatedDelayUs, float feedForwardAngularVelocityZ,
            int estimatorStatus, int landedState, float angularVelocityZ) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, timeBootUs, q, qEstimatedDelayUs, vx, vy, vz, vEstimatedDelayUs, feedForwardAngularVelocityZ, estimatorStatus, landedState, angularVelocityZ);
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
        public int targetSystem;

        public int targetComponent;

        public long timeBootUs;

        public float[] q;

        public long qEstimatedDelayUs;

        public float vx;

        public float vy;

        public float vz;

        public long vEstimatedDelayUs;

        public float feedForwardAngularVelocityZ;

        public int estimatorStatus;

        public int landedState;

        public float angularVelocityZ;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.timeBootUs = 0L;
            this.q = null;
            this.qEstimatedDelayUs = 0L;
            this.vx = 0f;
            this.vy = 0f;
            this.vz = 0f;
            this.vEstimatedDelayUs = 0L;
            this.feedForwardAngularVelocityZ = 0f;
            this.estimatorStatus = 0;
            this.landedState = 0;
            this.angularVelocityZ = 0f;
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
