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
 * MAVLink Message: FIGURE_EIGHT_EXECUTION_STATUS (ID: 361)
 * Vehicle status report that is sent out while figure eight execution is in progress (see MAV_CMD_DO_FIGURE_EIGHT).
 *         This may typically send at low rates: of the order of 2Hz.
 */
public final class FigureEightExecutionStatusView extends MavlinkView {
    public static final int ID = 361;

    public static final int CRC = 93;

    public static final int LENGTH_V1 = 33;

    public static final int LENGTH_V2 = 33;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_MAJOR_RADIUS = 8;

    private static final int OFF_MINOR_RADIUS = 12;

    private static final int OFF_ORIENTATION = 16;

    private static final int OFF_FRAME = 32;

    private static final int OFF_X = 20;

    private static final int OFF_Y = 24;

    private static final int OFF_Z = 28;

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
     * Major axis radius of the figure eight. Positive: orbit the north circle clockwise. Negative: orbit the north circle counter-clockwise.
     */
    public float majorRadius() {
        return buffer.getFloat(offset + OFF_MAJOR_RADIUS);
    }

    public static void writeMajorRadius(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MAJOR_RADIUS, value);
    }

    /**
     * Minor axis radius of the figure eight. Defines the radius of two circles that make up the figure.
     */
    public float minorRadius() {
        return buffer.getFloat(offset + OFF_MINOR_RADIUS);
    }

    public static void writeMinorRadius(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MINOR_RADIUS, value);
    }

    /**
     * Orientation of the figure eight major axis with respect to true north in [-pi,pi).
     */
    public float orientation() {
        return buffer.getFloat(offset + OFF_ORIENTATION);
    }

    public static void writeOrientation(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ORIENTATION, value);
    }

    /**
     * The coordinate system of the fields: x, y, z.
     */
    public int frame() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FRAME));
    }

    public static void writeFrame(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FRAME, (byte) value);
    }

    /**
     * X coordinate of center point. Coordinate system depends on frame field.
     */
    public int x() {
        return buffer.getInt(offset + OFF_X);
    }

    public static void writeX(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_X, (int) value);
    }

    /**
     * Y coordinate of center point. Coordinate system depends on frame field.
     */
    public int y() {
        return buffer.getInt(offset + OFF_Y);
    }

    public static void writeY(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_Y, (int) value);
    }

    /**
     * Altitude of center point. Coordinate system depends on frame field.
     */
    public float z() {
        return buffer.getFloat(offset + OFF_Z);
    }

    public static void writeZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Z, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, float majorRadius,
            float minorRadius, float orientation, int frame, int x, int y, float z) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putFloat(offset + OFF_MAJOR_RADIUS, majorRadius);
        buffer.putFloat(offset + OFF_MINOR_RADIUS, minorRadius);
        buffer.putFloat(offset + OFF_ORIENTATION, orientation);
        buffer.put(offset + OFF_FRAME, (byte) frame);
        buffer.putInt(offset + OFF_X, (int) x);
        buffer.putInt(offset + OFF_Y, (int) y);
        buffer.putFloat(offset + OFF_Z, z);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.majorRadius, payload.minorRadius, payload.orientation, payload.frame, payload.x, payload.y, payload.z);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, float majorRadius, float minorRadius, float orientation,
            int frame, int x, int y, float z) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, majorRadius, minorRadius, orientation, frame, x, y, z);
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
            float majorRadius, float minorRadius, float orientation, int frame, int x, int y,
            float z) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, majorRadius, minorRadius, orientation, frame, x, y, z);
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

        public float majorRadius;

        public float minorRadius;

        public float orientation;

        public int frame;

        public int x;

        public int y;

        public float z;

        public Payload reset() {
            this.timeUsec = 0L;
            this.majorRadius = 0f;
            this.minorRadius = 0f;
            this.orientation = 0f;
            this.frame = 0;
            this.x = 0;
            this.y = 0;
            this.z = 0f;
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
