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
 * MAVLink Message: HIL_OPTICAL_FLOW (ID: 114)
 * Simulated optical flow from a flow sensor (e.g. PX4FLOW or optical mouse sensor)
 */
public final class HilOpticalFlowView extends MavlinkView {
    public static final int ID = 114;

    public static final int CRC = 237;

    public static final int LENGTH_V1 = 44;

    public static final int LENGTH_V2 = 44;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_SENSOR_ID = 42;

    private static final int OFF_INTEGRATION_TIME_US = 8;

    private static final int OFF_INTEGRATED_X = 12;

    private static final int OFF_INTEGRATED_Y = 16;

    private static final int OFF_INTEGRATED_XGYRO = 20;

    private static final int OFF_INTEGRATED_YGYRO = 24;

    private static final int OFF_INTEGRATED_ZGYRO = 28;

    private static final int OFF_TEMPERATURE = 40;

    private static final int OFF_QUALITY = 43;

    private static final int OFF_TIME_DELTA_DISTANCE_US = 32;

    private static final int OFF_DISTANCE = 36;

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
     * Integration time. Divide integrated_x and integrated_y by the integration time to obtain average flow. The integration time also indicates the.
     */
    public long integrationTimeUs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_INTEGRATION_TIME_US));
    }

    public static void writeIntegrationTimeUs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_INTEGRATION_TIME_US, (int) value);
    }

    /**
     * Flow in radians around X axis (Sensor RH rotation about the X axis induces a positive flow. Sensor linear motion along the positive Y axis induces a negative flow.)
     */
    public float integratedX() {
        return buffer.getFloat(offset + OFF_INTEGRATED_X);
    }

    public static void writeIntegratedX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_INTEGRATED_X, value);
    }

    /**
     * Flow in radians around Y axis (Sensor RH rotation about the Y axis induces a positive flow. Sensor linear motion along the positive X axis induces a positive flow.)
     */
    public float integratedY() {
        return buffer.getFloat(offset + OFF_INTEGRATED_Y);
    }

    public static void writeIntegratedY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_INTEGRATED_Y, value);
    }

    /**
     * RH rotation around X axis
     */
    public float integratedXgyro() {
        return buffer.getFloat(offset + OFF_INTEGRATED_XGYRO);
    }

    public static void writeIntegratedXgyro(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_INTEGRATED_XGYRO, value);
    }

    /**
     * RH rotation around Y axis
     */
    public float integratedYgyro() {
        return buffer.getFloat(offset + OFF_INTEGRATED_YGYRO);
    }

    public static void writeIntegratedYgyro(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_INTEGRATED_YGYRO, value);
    }

    /**
     * RH rotation around Z axis
     */
    public float integratedZgyro() {
        return buffer.getFloat(offset + OFF_INTEGRATED_ZGYRO);
    }

    public static void writeIntegratedZgyro(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_INTEGRATED_ZGYRO, value);
    }

    /**
     * Temperature
     */
    public short temperature() {
        return buffer.getShort(offset + OFF_TEMPERATURE);
    }

    public static void writeTemperature(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_TEMPERATURE, (short) value);
    }

    /**
     * Optical flow quality / confidence. 0: no valid flow, 255: maximum quality
     */
    public int quality() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_QUALITY));
    }

    public static void writeQuality(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_QUALITY, (byte) value);
    }

    /**
     * Time since the distance was sampled.
     */
    public long timeDeltaDistanceUs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIME_DELTA_DISTANCE_US));
    }

    public static void writeTimeDeltaDistanceUs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIME_DELTA_DISTANCE_US, (int) value);
    }

    /**
     * Distance to the center of the flow field. Positive value (including zero): distance known. Negative value: Unknown distance.
     */
    public float distance() {
        return buffer.getFloat(offset + OFF_DISTANCE);
    }

    public static void writeDistance(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DISTANCE, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int sensorId,
            long integrationTimeUs, float integratedX, float integratedY, float integratedXgyro,
            float integratedYgyro, float integratedZgyro, short temperature, int quality,
            long timeDeltaDistanceUs, float distance) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.put(offset + OFF_SENSOR_ID, (byte) sensorId);
        buffer.putInt(offset + OFF_INTEGRATION_TIME_US, (int) integrationTimeUs);
        buffer.putFloat(offset + OFF_INTEGRATED_X, integratedX);
        buffer.putFloat(offset + OFF_INTEGRATED_Y, integratedY);
        buffer.putFloat(offset + OFF_INTEGRATED_XGYRO, integratedXgyro);
        buffer.putFloat(offset + OFF_INTEGRATED_YGYRO, integratedYgyro);
        buffer.putFloat(offset + OFF_INTEGRATED_ZGYRO, integratedZgyro);
        buffer.putShort(offset + OFF_TEMPERATURE, (short) temperature);
        buffer.put(offset + OFF_QUALITY, (byte) quality);
        buffer.putInt(offset + OFF_TIME_DELTA_DISTANCE_US, (int) timeDeltaDistanceUs);
        buffer.putFloat(offset + OFF_DISTANCE, distance);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.sensorId, payload.integrationTimeUs, payload.integratedX, payload.integratedY, payload.integratedXgyro, payload.integratedYgyro, payload.integratedZgyro, payload.temperature, payload.quality, payload.timeDeltaDistanceUs, payload.distance);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int sensorId, long integrationTimeUs, float integratedX,
            float integratedY, float integratedXgyro, float integratedYgyro, float integratedZgyro,
            short temperature, int quality, long timeDeltaDistanceUs, float distance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, sensorId, integrationTimeUs, integratedX, integratedY, integratedXgyro, integratedYgyro, integratedZgyro, temperature, quality, timeDeltaDistanceUs, distance);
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
            int sensorId, long integrationTimeUs, float integratedX, float integratedY,
            float integratedXgyro, float integratedYgyro, float integratedZgyro, short temperature,
            int quality, long timeDeltaDistanceUs, float distance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, sensorId, integrationTimeUs, integratedX, integratedY, integratedXgyro, integratedYgyro, integratedZgyro, temperature, quality, timeDeltaDistanceUs, distance);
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

        public long integrationTimeUs;

        public float integratedX;

        public float integratedY;

        public float integratedXgyro;

        public float integratedYgyro;

        public float integratedZgyro;

        public short temperature;

        public int quality;

        public long timeDeltaDistanceUs;

        public float distance;

        public Payload reset() {
            this.timeUsec = 0L;
            this.sensorId = 0;
            this.integrationTimeUs = 0L;
            this.integratedX = 0f;
            this.integratedY = 0f;
            this.integratedXgyro = 0f;
            this.integratedYgyro = 0f;
            this.integratedZgyro = 0f;
            this.temperature = (short) 0;
            this.quality = 0;
            this.timeDeltaDistanceUs = 0L;
            this.distance = 0f;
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
