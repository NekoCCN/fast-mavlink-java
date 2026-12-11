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
 * MAVLink Message: DISTANCE_SENSOR (ID: 132)
 * Distance sensor information for an onboard rangefinder.
 */
public final class DistanceSensorView extends MavlinkView {
    public static final int ID = 132;

    public static final int CRC = 85;

    public static final int LENGTH_V1 = 14;

    public static final int LENGTH_V2 = 39;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_MIN_DISTANCE = 4;

    private static final int OFF_MAX_DISTANCE = 6;

    private static final int OFF_CURRENT_DISTANCE = 8;

    private static final int OFF_TYPE = 10;

    private static final int OFF_ID = 11;

    private static final int OFF_ORIENTATION = 12;

    private static final int OFF_COVARIANCE = 13;

    private static final int OFF_HORIZONTAL_FOV = 14;

    private static final int OFF_VERTICAL_FOV = 18;

    private static final int OFF_QUATERNION = 22;

    private static final int OFF_SIGNAL_QUALITY = 38;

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
     * Minimum distance the sensor can measure
     */
    public int minDistance() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_MIN_DISTANCE));
    }

    public static void writeMinDistance(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_MIN_DISTANCE, (short) value);
    }

    /**
     * Maximum distance the sensor can measure
     */
    public int maxDistance() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_MAX_DISTANCE));
    }

    public static void writeMaxDistance(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_MAX_DISTANCE, (short) value);
    }

    /**
     * Current distance reading
     */
    public int currentDistance() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_CURRENT_DISTANCE));
    }

    public static void writeCurrentDistance(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_CURRENT_DISTANCE, (short) value);
    }

    /**
     * Type of distance sensor.
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * Onboard ID of the sensor
     */
    public int id() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ID, (byte) value);
    }

    /**
     * Direction the sensor faces. downward-facing: ROTATION_PITCH_270, upward-facing: ROTATION_PITCH_90, backward-facing: ROTATION_PITCH_180, forward-facing: ROTATION_NONE, left-facing: ROTATION_YAW_90, right-facing: ROTATION_YAW_270
     */
    public int orientation() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ORIENTATION));
    }

    public static void writeOrientation(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ORIENTATION, (byte) value);
    }

    /**
     * Measurement variance. Max standard deviation is 6cm. UINT8_MAX if unknown.
     */
    public int covariance() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_COVARIANCE));
    }

    public static void writeCovariance(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_COVARIANCE, (byte) value);
    }

    /**
     * Horizontal Field of View (angle) where the distance measurement is valid and the field of view is known. Otherwise this is set to 0.
     */
    public float horizontalFov() {
        return buffer.getFloat(offset + OFF_HORIZONTAL_FOV);
    }

    public static void writeHorizontalFov(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_HORIZONTAL_FOV, value);
    }

    /**
     * Vertical Field of View (angle) where the distance measurement is valid and the field of view is known. Otherwise this is set to 0.
     */
    public float verticalFov() {
        return buffer.getFloat(offset + OFF_VERTICAL_FOV);
    }

    public static void writeVerticalFov(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VERTICAL_FOV, value);
    }

    /**
     * Quaternion of the sensor orientation in vehicle body frame (w, x, y, z order, zero-rotation is 1, 0, 0, 0). Zero-rotation is along the vehicle body x-axis. This field is required if the orientation is set to MAV_SENSOR_ROTATION_CUSTOM. Set it to 0 if invalid."
     */
    public float quaternion(int index) {
        return buffer.getFloat(offset + OFF_QUATERNION + (index * 4));
    }

    public static void writeQuaternion(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_QUATERNION + (i * 4), values[i]);
        }
    }

    public static void writeQuaternion(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_QUATERNION + (index * 4);
        buffer.putFloat(addr, value);
    }

    /**
     * Signal quality of the sensor. Specific to each sensor type, representing the relation of the signal strength with the target reflectivity, distance, size or aspect, but normalised as a percentage. 0 = unknown/unset signal quality, 1 = invalid signal, 100 = perfect signal.
     */
    public int signalQuality() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SIGNAL_QUALITY));
    }

    public static void writeSignalQuality(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SIGNAL_QUALITY, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int minDistance,
            int maxDistance, int currentDistance, int type, int id, int orientation, int covariance,
            float horizontalFov, float verticalFov, float[] quaternion, int signalQuality) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putShort(offset + OFF_MIN_DISTANCE, (short) minDistance);
        buffer.putShort(offset + OFF_MAX_DISTANCE, (short) maxDistance);
        buffer.putShort(offset + OFF_CURRENT_DISTANCE, (short) currentDistance);
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.put(offset + OFF_ID, (byte) id);
        buffer.put(offset + OFF_ORIENTATION, (byte) orientation);
        buffer.put(offset + OFF_COVARIANCE, (byte) covariance);
        buffer.putFloat(offset + OFF_HORIZONTAL_FOV, horizontalFov);
        buffer.putFloat(offset + OFF_VERTICAL_FOV, verticalFov);
        int limit_quaternion = Math.min(quaternion.length, 4);
        for (int i = 0; i < limit_quaternion; i++) {
            buffer.putFloat(offset + OFF_QUATERNION + (i * 4), quaternion[i]);
        }
        buffer.put(offset + OFF_SIGNAL_QUALITY, (byte) signalQuality);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.minDistance, payload.maxDistance, payload.currentDistance, payload.type, payload.id, payload.orientation, payload.covariance, payload.horizontalFov, payload.verticalFov, payload.quaternion, payload.signalQuality);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int minDistance, int maxDistance, int currentDistance,
            int type, int id, int orientation, int covariance, float horizontalFov,
            float verticalFov, float[] quaternion, int signalQuality) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, minDistance, maxDistance, currentDistance, type, id, orientation, covariance, horizontalFov, verticalFov, quaternion, signalQuality);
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
            int minDistance, int maxDistance, int currentDistance, int type, int id,
            int orientation, int covariance, float horizontalFov, float verticalFov,
            float[] quaternion, int signalQuality) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, minDistance, maxDistance, currentDistance, type, id, orientation, covariance, horizontalFov, verticalFov, quaternion, signalQuality);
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

        public int minDistance;

        public int maxDistance;

        public int currentDistance;

        public int type;

        public int id;

        public int orientation;

        public int covariance;

        public float horizontalFov;

        public float verticalFov;

        public float[] quaternion;

        public int signalQuality;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.minDistance = 0;
            this.maxDistance = 0;
            this.currentDistance = 0;
            this.type = 0;
            this.id = 0;
            this.orientation = 0;
            this.covariance = 0;
            this.horizontalFov = 0f;
            this.verticalFov = 0f;
            this.quaternion = null;
            this.signalQuality = 0;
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
