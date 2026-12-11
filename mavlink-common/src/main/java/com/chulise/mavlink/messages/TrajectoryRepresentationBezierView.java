package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: TRAJECTORY_REPRESENTATION_BEZIER (ID: 333)
 * Describe a trajectory using an array of up-to 5 bezier control points in the local frame (MAV_FRAME_LOCAL_NED).
 */
public final class TrajectoryRepresentationBezierView extends MavlinkView {
    public static final int ID = 333;

    public static final int CRC = 231;

    public static final int LENGTH_V1 = 109;

    public static final int LENGTH_V2 = 109;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_VALID_POINTS = 108;

    private static final int OFF_POS_X = 8;

    private static final int OFF_POS_Y = 28;

    private static final int OFF_POS_Z = 48;

    private static final int OFF_DELTA = 68;

    private static final int OFF_POS_YAW = 88;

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
     * Number of valid control points (up-to 5 points are possible)
     */
    public int validPoints() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_VALID_POINTS));
    }

    public static void writeValidPoints(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_VALID_POINTS, (byte) value);
    }

    /**
     * X-coordinate of bezier control points. Set to NaN if not being used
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
     * Y-coordinate of bezier control points. Set to NaN if not being used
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
     * Z-coordinate of bezier control points. Set to NaN if not being used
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
     * Bezier time horizon. Set to NaN if velocity/acceleration should not be incorporated
     */
    public float delta(int index) {
        return buffer.getFloat(offset + OFF_DELTA + (index * 4));
    }

    public static void writeDelta(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 5);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_DELTA + (i * 4), values[i]);
        }
    }

    public static void writeDelta(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_DELTA + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Yaw. Set to NaN for unchanged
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
            float[] posX, float[] posY, float[] posZ, float[] delta, float[] posYaw) {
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
        int limit_delta = Math.min(delta.length, 5);
        for (int i = 0; i < limit_delta; i++) {
            buffer.putFloat(offset + OFF_DELTA + (i * 4), delta[i]);
        }
        int limit_posYaw = Math.min(posYaw.length, 5);
        for (int i = 0; i < limit_posYaw; i++) {
            buffer.putFloat(offset + OFF_POS_YAW + (i * 4), posYaw[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.validPoints, payload.posX, payload.posY, payload.posZ, payload.delta, payload.posYaw);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int validPoints, float[] posX, float[] posY, float[] posZ,
            float[] delta, float[] posYaw) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, validPoints, posX, posY, posZ, delta, posYaw);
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
            int validPoints, float[] posX, float[] posY, float[] posZ, float[] delta,
            float[] posYaw) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, validPoints, posX, posY, posZ, delta, posYaw);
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

        public float[] delta;

        public float[] posYaw;

        public Payload reset() {
            this.timeUsec = 0L;
            this.validPoints = 0;
            this.posX = null;
            this.posY = null;
            this.posZ = null;
            this.delta = null;
            this.posYaw = null;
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
