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
 * MAVLink Message: SET_POSITION_TARGET_LOCAL_NED (ID: 84)
 * Sets a desired vehicle position in a local north-east-down coordinate frame. Used by an external controller to command the vehicle (manual controller or other system).
 */
public final class SetPositionTargetLocalNedView extends MavlinkView {
    public static final int ID = 84;

    public static final int CRC = 143;

    public static final int LENGTH_V1 = 53;

    public static final int LENGTH_V2 = 53;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_TARGET_SYSTEM = 50;

    private static final int OFF_TARGET_COMPONENT = 51;

    private static final int OFF_COORDINATE_FRAME = 52;

    private static final int OFF_TYPE_MASK = 48;

    private static final int OFF_X = 4;

    private static final int OFF_Y = 8;

    private static final int OFF_Z = 12;

    private static final int OFF_VX = 16;

    private static final int OFF_VY = 20;

    private static final int OFF_VZ = 24;

    private static final int OFF_AFX = 28;

    private static final int OFF_AFY = 32;

    private static final int OFF_AFZ = 36;

    private static final int OFF_YAW = 40;

    private static final int OFF_YAW_RATE = 44;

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
     * Valid options are: MAV_FRAME_LOCAL_NED = 1, MAV_FRAME_LOCAL_OFFSET_NED = 7, MAV_FRAME_BODY_NED = 8, MAV_FRAME_BODY_OFFSET_NED = 9
     */
    public int coordinateFrame() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_COORDINATE_FRAME));
    }

    public static void writeCoordinateFrame(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_COORDINATE_FRAME, (byte) value);
    }

    /**
     * Bitmap to indicate which dimensions should be ignored by the vehicle.
     */
    public int typeMask() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_TYPE_MASK));
    }

    public static void writeTypeMask(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_TYPE_MASK, (short) value);
    }

    /**
     * X Position in NED frame
     */
    public float x() {
        return buffer.getFloat(offset + OFF_X);
    }

    public static void writeX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_X, value);
    }

    /**
     * Y Position in NED frame
     */
    public float y() {
        return buffer.getFloat(offset + OFF_Y);
    }

    public static void writeY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Y, value);
    }

    /**
     * Z Position in NED frame (note, altitude is negative in NED)
     */
    public float z() {
        return buffer.getFloat(offset + OFF_Z);
    }

    public static void writeZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Z, value);
    }

    /**
     * X velocity in NED frame
     */
    public float vx() {
        return buffer.getFloat(offset + OFF_VX);
    }

    public static void writeVx(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VX, value);
    }

    /**
     * Y velocity in NED frame
     */
    public float vy() {
        return buffer.getFloat(offset + OFF_VY);
    }

    public static void writeVy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VY, value);
    }

    /**
     * Z velocity in NED frame
     */
    public float vz() {
        return buffer.getFloat(offset + OFF_VZ);
    }

    public static void writeVz(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VZ, value);
    }

    /**
     * X acceleration or force (if bit 10 of type_mask is set) in NED frame in meter / s^2 or N
     */
    public float afx() {
        return buffer.getFloat(offset + OFF_AFX);
    }

    public static void writeAfx(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AFX, value);
    }

    /**
     * Y acceleration or force (if bit 10 of type_mask is set) in NED frame in meter / s^2 or N
     */
    public float afy() {
        return buffer.getFloat(offset + OFF_AFY);
    }

    public static void writeAfy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AFY, value);
    }

    /**
     * Z acceleration or force (if bit 10 of type_mask is set) in NED frame in meter / s^2 or N
     */
    public float afz() {
        return buffer.getFloat(offset + OFF_AFZ);
    }

    public static void writeAfz(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AFZ, value);
    }

    /**
     * yaw setpoint
     */
    public float yaw() {
        return buffer.getFloat(offset + OFF_YAW);
    }

    public static void writeYaw(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW, value);
    }

    /**
     * yaw rate setpoint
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int targetSystem,
            int targetComponent, int coordinateFrame, int typeMask, float x, float y, float z,
            float vx, float vy, float vz, float afx, float afy, float afz, float yaw,
            float yawRate) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.put(offset + OFF_COORDINATE_FRAME, (byte) coordinateFrame);
        buffer.putShort(offset + OFF_TYPE_MASK, (short) typeMask);
        buffer.putFloat(offset + OFF_X, x);
        buffer.putFloat(offset + OFF_Y, y);
        buffer.putFloat(offset + OFF_Z, z);
        buffer.putFloat(offset + OFF_VX, vx);
        buffer.putFloat(offset + OFF_VY, vy);
        buffer.putFloat(offset + OFF_VZ, vz);
        buffer.putFloat(offset + OFF_AFX, afx);
        buffer.putFloat(offset + OFF_AFY, afy);
        buffer.putFloat(offset + OFF_AFZ, afz);
        buffer.putFloat(offset + OFF_YAW, yaw);
        buffer.putFloat(offset + OFF_YAW_RATE, yawRate);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.targetSystem, payload.targetComponent, payload.coordinateFrame, payload.typeMask, payload.x, payload.y, payload.z, payload.vx, payload.vy, payload.vz, payload.afx, payload.afy, payload.afz, payload.yaw, payload.yawRate);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int targetSystem, int targetComponent,
            int coordinateFrame, int typeMask, float x, float y, float z, float vx, float vy,
            float vz, float afx, float afy, float afz, float yaw, float yawRate) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, targetSystem, targetComponent, coordinateFrame, typeMask, x, y, z, vx, vy, vz, afx, afy, afz, yaw, yawRate);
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
            int targetSystem, int targetComponent, int coordinateFrame, int typeMask, float x,
            float y, float z, float vx, float vy, float vz, float afx, float afy, float afz,
            float yaw, float yawRate) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, targetSystem, targetComponent, coordinateFrame, typeMask, x, y, z, vx, vy, vz, afx, afy, afz, yaw, yawRate);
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

        public int coordinateFrame;

        public int typeMask;

        public float x;

        public float y;

        public float z;

        public float vx;

        public float vy;

        public float vz;

        public float afx;

        public float afy;

        public float afz;

        public float yaw;

        public float yawRate;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.coordinateFrame = 0;
            this.typeMask = 0;
            this.x = 0f;
            this.y = 0f;
            this.z = 0f;
            this.vx = 0f;
            this.vy = 0f;
            this.vz = 0f;
            this.afx = 0f;
            this.afy = 0f;
            this.afz = 0f;
            this.yaw = 0f;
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
