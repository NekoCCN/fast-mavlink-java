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
 * MAVLink Message: LANDING_TARGET (ID: 149)
 * The location of a landing target. See: https://mavlink.io/en/services/landing_target.html
 */
public final class LandingTargetView extends MavlinkView {
    public static final int ID = 149;

    public static final int CRC = 200;

    public static final int LENGTH_V1 = 30;

    public static final int LENGTH_V2 = 60;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_TARGET_NUM = 28;

    private static final int OFF_FRAME = 29;

    private static final int OFF_ANGLE_X = 8;

    private static final int OFF_ANGLE_Y = 12;

    private static final int OFF_DISTANCE = 16;

    private static final int OFF_SIZE_X = 20;

    private static final int OFF_SIZE_Y = 24;

    private static final int OFF_X = 30;

    private static final int OFF_Y = 34;

    private static final int OFF_Z = 38;

    private static final int OFF_Q = 42;

    private static final int OFF_TYPE = 58;

    private static final int OFF_POSITION_VALID = 59;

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
     * The ID of the target if multiple targets are present
     */
    public int targetNum() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_NUM));
    }

    public static void writeTargetNum(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_NUM, (byte) value);
    }

    /**
     * Coordinate frame used for following fields.
     */
    public int frame() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FRAME));
    }

    public static void writeFrame(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FRAME, (byte) value);
    }

    /**
     * X-axis angular offset of the target from the center of the image
     */
    public float angleX() {
        return buffer.getFloat(offset + OFF_ANGLE_X);
    }

    public static void writeAngleX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ANGLE_X, value);
    }

    /**
     * Y-axis angular offset of the target from the center of the image
     */
    public float angleY() {
        return buffer.getFloat(offset + OFF_ANGLE_Y);
    }

    public static void writeAngleY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ANGLE_Y, value);
    }

    /**
     * Distance to the target from the vehicle
     */
    public float distance() {
        return buffer.getFloat(offset + OFF_DISTANCE);
    }

    public static void writeDistance(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DISTANCE, value);
    }

    /**
     * Size of target along x-axis
     */
    public float sizeX() {
        return buffer.getFloat(offset + OFF_SIZE_X);
    }

    public static void writeSizeX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_SIZE_X, value);
    }

    /**
     * Size of target along y-axis
     */
    public float sizeY() {
        return buffer.getFloat(offset + OFF_SIZE_Y);
    }

    public static void writeSizeY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_SIZE_Y, value);
    }

    /**
     * X Position of the landing target in MAV_FRAME
     */
    public float x() {
        return buffer.getFloat(offset + OFF_X);
    }

    public static void writeX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_X, value);
    }

    /**
     * Y Position of the landing target in MAV_FRAME
     */
    public float y() {
        return buffer.getFloat(offset + OFF_Y);
    }

    public static void writeY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Y, value);
    }

    /**
     * Z Position of the landing target in MAV_FRAME
     */
    public float z() {
        return buffer.getFloat(offset + OFF_Z);
    }

    public static void writeZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Z, value);
    }

    /**
     * Quaternion of landing target orientation (w, x, y, z order, zero-rotation is 1, 0, 0, 0)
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
     * Type of landing target
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * Position fields (x, y, z, q, type) contain valid target position information (MAV_BOOL_FALSE: invalid values). Values not equal to 0 or 1 are invalid.
     */
    public int positionValid() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_POSITION_VALID));
    }

    public static void writePositionValid(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_POSITION_VALID, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int targetNum, int frame,
            float angleX, float angleY, float distance, float sizeX, float sizeY, float x, float y,
            float z, float[] q, int type, int positionValid) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_TARGET_NUM, (byte) targetNum);
        buffer.put(offset + OFF_FRAME, (byte) frame);
        buffer.putFloat(offset + OFF_ANGLE_X, angleX);
        buffer.putFloat(offset + OFF_ANGLE_Y, angleY);
        buffer.putFloat(offset + OFF_DISTANCE, distance);
        buffer.putFloat(offset + OFF_SIZE_X, sizeX);
        buffer.putFloat(offset + OFF_SIZE_Y, sizeY);
        buffer.putFloat(offset + OFF_X, x);
        buffer.putFloat(offset + OFF_Y, y);
        buffer.putFloat(offset + OFF_Z, z);
        int limit_q = Math.min(q.length, 4);
        for (int i = 0; i < limit_q; i++) {
            buffer.putFloat(offset + OFF_Q + (i * 4), q[i]);
        }
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.put(offset + OFF_POSITION_VALID, (byte) positionValid);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.targetNum, payload.frame, payload.angleX, payload.angleY, payload.distance, payload.sizeX, payload.sizeY, payload.x, payload.y, payload.z, payload.q, payload.type, payload.positionValid);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int targetNum, int frame, float angleX, float angleY,
            float distance, float sizeX, float sizeY, float x, float y, float z, float[] q,
            int type, int positionValid) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, targetNum, frame, angleX, angleY, distance, sizeX, sizeY, x, y, z, q, type, positionValid);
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
            int targetNum, int frame, float angleX, float angleY, float distance, float sizeX,
            float sizeY, float x, float y, float z, float[] q, int type, int positionValid) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, targetNum, frame, angleX, angleY, distance, sizeX, sizeY, x, y, z, q, type, positionValid);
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

        public int targetNum;

        public int frame;

        public float angleX;

        public float angleY;

        public float distance;

        public float sizeX;

        public float sizeY;

        public float x;

        public float y;

        public float z;

        public float[] q;

        public int type;

        public int positionValid;

        public Payload reset() {
            this.timeUsec = 0L;
            this.targetNum = 0;
            this.frame = 0;
            this.angleX = 0f;
            this.angleY = 0f;
            this.distance = 0f;
            this.sizeX = 0f;
            this.sizeY = 0f;
            this.x = 0f;
            this.y = 0f;
            this.z = 0f;
            this.q = null;
            this.type = 0;
            this.positionValid = 0;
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
