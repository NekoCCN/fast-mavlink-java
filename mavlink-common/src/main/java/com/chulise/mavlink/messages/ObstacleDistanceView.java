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
 * MAVLink Message: OBSTACLE_DISTANCE (ID: 330)
 * Obstacle distances in front of the sensor, starting from the left in increment degrees to the right
 */
public final class ObstacleDistanceView extends MavlinkView {
    public static final int ID = 330;

    public static final int CRC = 23;

    public static final int LENGTH_V1 = 158;

    public static final int LENGTH_V2 = 167;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_SENSOR_TYPE = 156;

    private static final int OFF_DISTANCES = 8;

    private static final int OFF_INCREMENT = 157;

    private static final int OFF_MIN_DISTANCE = 152;

    private static final int OFF_MAX_DISTANCE = 154;

    private static final int OFF_INCREMENT_F = 158;

    private static final int OFF_ANGLE_OFFSET = 162;

    private static final int OFF_FRAME = 166;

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
     * Class id of the distance sensor type.
     */
    public int sensorType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SENSOR_TYPE));
    }

    public static void writeSensorType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SENSOR_TYPE, (byte) value);
    }

    /**
     * Distance of obstacles around the vehicle with index 0 corresponding to north + angle_offset, unless otherwise specified in the frame. A value of 0 is valid and means that the obstacle is practically touching the sensor. A value of max_distance +1 means no obstacle is present. A value of UINT16_MAX for unknown/not used. In a array element, one unit corresponds to 1cm.
     */
    public int distances(int index) {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_DISTANCES + (index * 2)));
    }

    public static void writeDistances(ByteBuffer buffer, int offset, int[] values) {
        int limit = Math.min(values.length, 72);
        for (int i = 0; i < limit; i++) {
            buffer.putShort(offset + OFF_DISTANCES + (i * 2), (short) values[i]);
        }
    }

    public static void writeDistances(ByteBuffer buffer, int offset, int index, int value) {
        int addr = offset + OFF_DISTANCES + (index * 2);
        buffer.putShort(addr, (short) value);
    }

    /**
     * Angular width in degrees of each array element. Increment direction is clockwise. This field is ignored if increment_f is non-zero.
     */
    public int increment() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_INCREMENT));
    }

    public static void writeIncrement(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_INCREMENT, (byte) value);
    }

    /**
     * Minimum distance the sensor can measure.
     */
    public int minDistance() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_MIN_DISTANCE));
    }

    public static void writeMinDistance(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_MIN_DISTANCE, (short) value);
    }

    /**
     * Maximum distance the sensor can measure.
     */
    public int maxDistance() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_MAX_DISTANCE));
    }

    public static void writeMaxDistance(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_MAX_DISTANCE, (short) value);
    }

    /**
     * Angular width in degrees of each array element as a float. If non-zero then this value is used instead of the uint8_t increment field. Positive is clockwise direction, negative is counter-clockwise.
     */
    public float incrementF() {
        return buffer.getFloat(offset + OFF_INCREMENT_F);
    }

    public static void writeIncrementF(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_INCREMENT_F, value);
    }

    /**
     * Relative angle offset of the 0-index element in the distances array. Value of 0 corresponds to forward. Positive is clockwise direction, negative is counter-clockwise.
     */
    public float angleOffset() {
        return buffer.getFloat(offset + OFF_ANGLE_OFFSET);
    }

    public static void writeAngleOffset(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ANGLE_OFFSET, value);
    }

    /**
     * Coordinate frame of reference for the yaw rotation and offset of the sensor data. Defaults to MAV_FRAME_GLOBAL, which is north aligned. For body-mounted sensors use MAV_FRAME_BODY_FRD, which is vehicle front aligned.
     */
    public int frame() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FRAME));
    }

    public static void writeFrame(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FRAME, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int sensorType,
            int[] distances, int increment, int minDistance, int maxDistance, float incrementF,
            float angleOffset, int frame) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_SENSOR_TYPE, (byte) sensorType);
        int limit_distances = Math.min(distances.length, 72);
        for (int i = 0; i < limit_distances; i++) {
            buffer.putShort(offset + OFF_DISTANCES + (i * 2), (short) distances[i]);
        }
        buffer.put(offset + OFF_INCREMENT, (byte) increment);
        buffer.putShort(offset + OFF_MIN_DISTANCE, (short) minDistance);
        buffer.putShort(offset + OFF_MAX_DISTANCE, (short) maxDistance);
        buffer.putFloat(offset + OFF_INCREMENT_F, incrementF);
        buffer.putFloat(offset + OFF_ANGLE_OFFSET, angleOffset);
        buffer.put(offset + OFF_FRAME, (byte) frame);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.sensorType, payload.distances, payload.increment, payload.minDistance, payload.maxDistance, payload.incrementF, payload.angleOffset, payload.frame);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int sensorType, int[] distances, int increment,
            int minDistance, int maxDistance, float incrementF, float angleOffset, int frame) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, sensorType, distances, increment, minDistance, maxDistance, incrementF, angleOffset, frame);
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
            int sensorType, int[] distances, int increment, int minDistance, int maxDistance,
            float incrementF, float angleOffset, int frame) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, sensorType, distances, increment, minDistance, maxDistance, incrementF, angleOffset, frame);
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

        public int sensorType;

        public int[] distances;

        public int increment;

        public int minDistance;

        public int maxDistance;

        public float incrementF;

        public float angleOffset;

        public int frame;

        public Payload reset() {
            this.timeUsec = 0L;
            this.sensorType = 0;
            this.distances = null;
            this.increment = 0;
            this.minDistance = 0;
            this.maxDistance = 0;
            this.incrementF = 0f;
            this.angleOffset = 0f;
            this.frame = 0;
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
