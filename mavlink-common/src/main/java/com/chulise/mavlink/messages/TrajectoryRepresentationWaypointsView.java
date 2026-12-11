package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: TRAJECTORY_REPRESENTATION_WAYPOINTS (ID: 332)
 * Describe a trajectory using an array of up-to 5 waypoints in the local frame (MAV_FRAME_LOCAL_NED).
 */
public final class TrajectoryRepresentationWaypointsView extends MavlinkView {
    public static final int ID = 332;

    public static final int CRC = 236;

    public static final int LENGTH_V1 = 239;

    public static final int LENGTH_V2 = 239;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_VALID_POINTS = 238;

    private static final int OFF_POS_X = 8;

    private static final int OFF_POS_Y = 28;

    private static final int OFF_POS_Z = 48;

    private static final int OFF_VEL_X = 68;

    private static final int OFF_VEL_Y = 88;

    private static final int OFF_VEL_Z = 108;

    private static final int OFF_ACC_X = 128;

    private static final int OFF_ACC_Y = 148;

    private static final int OFF_ACC_Z = 168;

    private static final int OFF_POS_YAW = 188;

    private static final int OFF_VEL_YAW = 208;

    private static final int OFF_COMMAND = 228;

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
     * Number of valid points (up-to 5 waypoints are possible)
     */
    public int validPoints() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_VALID_POINTS));
    }

    public static void writeValidPoints(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_VALID_POINTS, (byte) value);
    }

    /**
     * X-coordinate of waypoint, set to NaN if not being used
     */
    public float posX(int index) {
        return buffer.getFloat(offset + OFF_POS_X + (index * 4));
    }

    public static void writePosX(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_POS_X + (i * 4), values[i]);
        }
    }

    public static void writePosX(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_POS_X + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Y-coordinate of waypoint, set to NaN if not being used
     */
    public float posY(int index) {
        return buffer.getFloat(offset + OFF_POS_Y + (index * 4));
    }

    public static void writePosY(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_POS_Y + (i * 4), values[i]);
        }
    }

    public static void writePosY(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_POS_Y + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Z-coordinate of waypoint, set to NaN if not being used
     */
    public float posZ(int index) {
        return buffer.getFloat(offset + OFF_POS_Z + (index * 4));
    }

    public static void writePosZ(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_POS_Z + (i * 4), values[i]);
        }
    }

    public static void writePosZ(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_POS_Z + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * X-velocity of waypoint, set to NaN if not being used
     */
    public float velX(int index) {
        return buffer.getFloat(offset + OFF_VEL_X + (index * 4));
    }

    public static void writeVelX(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_VEL_X + (i * 4), values[i]);
        }
    }

    public static void writeVelX(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_VEL_X + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Y-velocity of waypoint, set to NaN if not being used
     */
    public float velY(int index) {
        return buffer.getFloat(offset + OFF_VEL_Y + (index * 4));
    }

    public static void writeVelY(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_VEL_Y + (i * 4), values[i]);
        }
    }

    public static void writeVelY(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_VEL_Y + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Z-velocity of waypoint, set to NaN if not being used
     */
    public float velZ(int index) {
        return buffer.getFloat(offset + OFF_VEL_Z + (index * 4));
    }

    public static void writeVelZ(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_VEL_Z + (i * 4), values[i]);
        }
    }

    public static void writeVelZ(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_VEL_Z + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * X-acceleration of waypoint, set to NaN if not being used
     */
    public float accX(int index) {
        return buffer.getFloat(offset + OFF_ACC_X + (index * 4));
    }

    public static void writeAccX(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_ACC_X + (i * 4), values[i]);
        }
    }

    public static void writeAccX(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_ACC_X + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Y-acceleration of waypoint, set to NaN if not being used
     */
    public float accY(int index) {
        return buffer.getFloat(offset + OFF_ACC_Y + (index * 4));
    }

    public static void writeAccY(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_ACC_Y + (i * 4), values[i]);
        }
    }

    public static void writeAccY(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_ACC_Y + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Z-acceleration of waypoint, set to NaN if not being used
     */
    public float accZ(int index) {
        return buffer.getFloat(offset + OFF_ACC_Z + (index * 4));
    }

    public static void writeAccZ(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_ACC_Z + (i * 4), values[i]);
        }
    }

    public static void writeAccZ(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_ACC_Z + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Yaw angle, set to NaN if not being used
     */
    public float posYaw(int index) {
        return buffer.getFloat(offset + OFF_POS_YAW + (index * 4));
    }

    public static void writePosYaw(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_POS_YAW + (i * 4), values[i]);
        }
    }

    public static void writePosYaw(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_POS_YAW + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Yaw rate, set to NaN if not being used
     */
    public float velYaw(int index) {
        return buffer.getFloat(offset + OFF_VEL_YAW + (index * 4));
    }

    public static void writeVelYaw(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_VEL_YAW + (i * 4), values[i]);
        }
    }

    public static void writeVelYaw(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_VEL_YAW + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * MAV_CMD command id of waypoint, set to UINT16_MAX if not being used.
     */
    public int command(int index) {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_COMMAND + (index * 2)));
    }

    public static void writeCommand(ByteBuffer buffer, int offset, int[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putShort(offset + OFF_COMMAND + (i * 2), (short) values[i]);
        }
    }

    public static void writeCommand(ByteBuffer buffer, int offset, int index, int value) {
        int addr = offset + OFF_COMMAND + (index * 2);
        buffer.putShort(addr, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int validPoints,
            float[] posX, float[] posY, float[] posZ, float[] velX, float[] velY, float[] velZ,
            float[] accX, float[] accY, float[] accZ, float[] posYaw, float[] velYaw,
            int[] command) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_VALID_POINTS, (byte) validPoints);
        int limit_posX = Math.min(posX.length, 5);
        for (int i = 0; i < limit_posX; i++) {
            buffer.putFloat(offset + OFF_POS_X + (i * 4), posX[i]);
        }
        int limit_posY = Math.min(posY.length, 5);
        for (int i = 0; i < limit_posY; i++) {
            buffer.putFloat(offset + OFF_POS_Y + (i * 4), posY[i]);
        }
        int limit_posZ = Math.min(posZ.length, 5);
        for (int i = 0; i < limit_posZ; i++) {
            buffer.putFloat(offset + OFF_POS_Z + (i * 4), posZ[i]);
        }
        int limit_velX = Math.min(velX.length, 5);
        for (int i = 0; i < limit_velX; i++) {
            buffer.putFloat(offset + OFF_VEL_X + (i * 4), velX[i]);
        }
        int limit_velY = Math.min(velY.length, 5);
        for (int i = 0; i < limit_velY; i++) {
            buffer.putFloat(offset + OFF_VEL_Y + (i * 4), velY[i]);
        }
        int limit_velZ = Math.min(velZ.length, 5);
        for (int i = 0; i < limit_velZ; i++) {
            buffer.putFloat(offset + OFF_VEL_Z + (i * 4), velZ[i]);
        }
        int limit_accX = Math.min(accX.length, 5);
        for (int i = 0; i < limit_accX; i++) {
            buffer.putFloat(offset + OFF_ACC_X + (i * 4), accX[i]);
        }
        int limit_accY = Math.min(accY.length, 5);
        for (int i = 0; i < limit_accY; i++) {
            buffer.putFloat(offset + OFF_ACC_Y + (i * 4), accY[i]);
        }
        int limit_accZ = Math.min(accZ.length, 5);
        for (int i = 0; i < limit_accZ; i++) {
            buffer.putFloat(offset + OFF_ACC_Z + (i * 4), accZ[i]);
        }
        int limit_posYaw = Math.min(posYaw.length, 5);
        for (int i = 0; i < limit_posYaw; i++) {
            buffer.putFloat(offset + OFF_POS_YAW + (i * 4), posYaw[i]);
        }
        int limit_velYaw = Math.min(velYaw.length, 5);
        for (int i = 0; i < limit_velYaw; i++) {
            buffer.putFloat(offset + OFF_VEL_YAW + (i * 4), velYaw[i]);
        }
        int limit_command = Math.min(command.length, 5);
        for (int i = 0; i < limit_command; i++) {
            buffer.putShort(offset + OFF_COMMAND + (i * 2), (short) command[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.validPoints, payload.posX, payload.posY, payload.posZ, payload.velX, payload.velY, payload.velZ, payload.accX, payload.accY, payload.accZ, payload.posYaw, payload.velYaw, payload.command);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int validPoints, float[] posX, float[] posY, float[] posZ,
            float[] velX, float[] velY, float[] velZ, float[] accX, float[] accY, float[] accZ,
            float[] posYaw, float[] velYaw, int[] command) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, validPoints, posX, posY, posZ, velX, velY, velZ, accX, accY, accZ, posYaw, velYaw, command);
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
            int validPoints, float[] posX, float[] posY, float[] posZ, float[] velX, float[] velY,
            float[] velZ, float[] accX, float[] accY, float[] accZ, float[] posYaw, float[] velYaw,
            int[] command) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, validPoints, posX, posY, posZ, velX, velY, velZ, accX, accY, accZ, posYaw, velYaw, command);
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

        public int validPoints;

        public float[] posX;

        public float[] posY;

        public float[] posZ;

        public float[] velX;

        public float[] velY;

        public float[] velZ;

        public float[] accX;

        public float[] accY;

        public float[] accZ;

        public float[] posYaw;

        public float[] velYaw;

        public int[] command;

        public Payload reset() {
            this.timeUsec = 0L;
            this.validPoints = 0;
            this.posX = null;
            this.posY = null;
            this.posZ = null;
            this.velX = null;
            this.velY = null;
            this.velZ = null;
            this.accX = null;
            this.accY = null;
            this.accZ = null;
            this.posYaw = null;
            this.velYaw = null;
            this.command = null;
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
