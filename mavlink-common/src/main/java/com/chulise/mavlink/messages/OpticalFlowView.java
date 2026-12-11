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
 * MAVLink Message: OPTICAL_FLOW (ID: 100)
 * Optical flow from a flow sensor (e.g. optical mouse sensor)
 */
public final class OpticalFlowView extends MavlinkView {
    public static final int ID = 100;

    public static final int CRC = 175;

    public static final int LENGTH_V1 = 26;

    public static final int LENGTH_V2 = 34;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_SENSOR_ID = 24;

    private static final int OFF_FLOW_X = 20;

    private static final int OFF_FLOW_Y = 22;

    private static final int OFF_FLOW_COMP_M_X = 8;

    private static final int OFF_FLOW_COMP_M_Y = 12;

    private static final int OFF_QUALITY = 25;

    private static final int OFF_GROUND_DISTANCE = 16;

    private static final int OFF_FLOW_RATE_X = 26;

    private static final int OFF_FLOW_RATE_Y = 30;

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
     * Sensor ID
     */
    public int sensorId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SENSOR_ID));
    }

    public static void writeSensorId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SENSOR_ID, (byte) value);
    }

    /**
     * Flow in x-sensor direction
     */
    public short flowX() {
        return buffer.getShort(offset + OFF_FLOW_X);
    }

    public static void writeFlowX(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_FLOW_X, (short) value);
    }

    /**
     * Flow in y-sensor direction
     */
    public short flowY() {
        return buffer.getShort(offset + OFF_FLOW_Y);
    }

    public static void writeFlowY(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_FLOW_Y, (short) value);
    }

    /**
     * Flow in x-sensor direction, angular-speed compensated
     */
    public float flowCompMX() {
        return buffer.getFloat(offset + OFF_FLOW_COMP_M_X);
    }

    public static void writeFlowCompMX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FLOW_COMP_M_X, value);
    }

    /**
     * Flow in y-sensor direction, angular-speed compensated
     */
    public float flowCompMY() {
        return buffer.getFloat(offset + OFF_FLOW_COMP_M_Y);
    }

    public static void writeFlowCompMY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FLOW_COMP_M_Y, value);
    }

    /**
     * Optical flow quality / confidence. 0: bad, 255: maximum quality
     */
    public int quality() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_QUALITY));
    }

    public static void writeQuality(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_QUALITY, (byte) value);
    }

    /**
     * Ground distance. Positive value: distance known. Negative value: Unknown distance
     */
    public float groundDistance() {
        return buffer.getFloat(offset + OFF_GROUND_DISTANCE);
    }

    public static void writeGroundDistance(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_GROUND_DISTANCE, value);
    }

    /**
     * Flow rate about X axis
     */
    public float flowRateX() {
        return buffer.getFloat(offset + OFF_FLOW_RATE_X);
    }

    public static void writeFlowRateX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FLOW_RATE_X, value);
    }

    /**
     * Flow rate about Y axis
     */
    public float flowRateY() {
        return buffer.getFloat(offset + OFF_FLOW_RATE_Y);
    }

    public static void writeFlowRateY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FLOW_RATE_Y, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int sensorId, short flowX,
            short flowY, float flowCompMX, float flowCompMY, int quality, float groundDistance,
            float flowRateX, float flowRateY) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_SENSOR_ID, (byte) sensorId);
        buffer.putShort(offset + OFF_FLOW_X, (short) flowX);
        buffer.putShort(offset + OFF_FLOW_Y, (short) flowY);
        buffer.putFloat(offset + OFF_FLOW_COMP_M_X, flowCompMX);
        buffer.putFloat(offset + OFF_FLOW_COMP_M_Y, flowCompMY);
        buffer.put(offset + OFF_QUALITY, (byte) quality);
        buffer.putFloat(offset + OFF_GROUND_DISTANCE, groundDistance);
        buffer.putFloat(offset + OFF_FLOW_RATE_X, flowRateX);
        buffer.putFloat(offset + OFF_FLOW_RATE_Y, flowRateY);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.sensorId, payload.flowX, payload.flowY, payload.flowCompMX, payload.flowCompMY, payload.quality, payload.groundDistance, payload.flowRateX, payload.flowRateY);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int sensorId, short flowX, short flowY, float flowCompMX,
            float flowCompMY, int quality, float groundDistance, float flowRateX, float flowRateY) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, sensorId, flowX, flowY, flowCompMX, flowCompMY, quality, groundDistance, flowRateX, flowRateY);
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
            int sensorId, short flowX, short flowY, float flowCompMX, float flowCompMY, int quality,
            float groundDistance, float flowRateX, float flowRateY) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, sensorId, flowX, flowY, flowCompMX, flowCompMY, quality, groundDistance, flowRateX, flowRateY);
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

        public int sensorId;

        public short flowX;

        public short flowY;

        public float flowCompMX;

        public float flowCompMY;

        public int quality;

        public float groundDistance;

        public float flowRateX;

        public float flowRateY;

        public Payload reset() {
            this.timeUsec = 0L;
            this.sensorId = 0;
            this.flowX = (short) 0;
            this.flowY = (short) 0;
            this.flowCompMX = 0f;
            this.flowCompMY = 0f;
            this.quality = 0;
            this.groundDistance = 0f;
            this.flowRateX = 0f;
            this.flowRateY = 0f;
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
