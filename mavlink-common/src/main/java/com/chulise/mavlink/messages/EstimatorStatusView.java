package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: ESTIMATOR_STATUS (ID: 230)
 * Estimator status message including flags, innovation test ratios and estimated accuracies. The flags message is an integer bitmask containing information on which EKF outputs are valid. See the ESTIMATOR_STATUS_FLAGS enum definition for further information. The innovation test ratios show the magnitude of the sensor innovation divided by the innovation check threshold. Under normal operation the innovation test ratios should be below 0.5 with occasional values up to 1.0. Values greater than 1.0 should be rare under normal operation and indicate that a measurement has been rejected by the filter. The user should be notified if an innovation test ratio greater than 1.0 is recorded. Notifications for values in the range between 0.5 and 1.0 should be optional and controllable by the user.
 */
public final class EstimatorStatusView extends MavlinkView {
    public static final int ID = 230;

    public static final int CRC = 163;

    public static final int LENGTH_V1 = 42;

    public static final int LENGTH_V2 = 42;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_FLAGS = 40;

    private static final int OFF_VEL_RATIO = 8;

    private static final int OFF_POS_HORIZ_RATIO = 12;

    private static final int OFF_POS_VERT_RATIO = 16;

    private static final int OFF_MAG_RATIO = 20;

    private static final int OFF_HAGL_RATIO = 24;

    private static final int OFF_TAS_RATIO = 28;

    private static final int OFF_POS_HORIZ_ACCURACY = 32;

    private static final int OFF_POS_VERT_ACCURACY = 36;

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
     * Bitmap indicating which EKF outputs are valid.
     */
    public int flags() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_FLAGS));
    }

    public static void writeFlags(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_FLAGS, (short) value);
    }

    /**
     * Velocity innovation test ratio
     */
    public float velRatio() {
        return buffer.getFloat(offset + OFF_VEL_RATIO);
    }

    public static void writeVelRatio(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VEL_RATIO, value);
    }

    /**
     * Horizontal position innovation test ratio
     */
    public float posHorizRatio() {
        return buffer.getFloat(offset + OFF_POS_HORIZ_RATIO);
    }

    public static void writePosHorizRatio(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_POS_HORIZ_RATIO, value);
    }

    /**
     * Vertical position innovation test ratio
     */
    public float posVertRatio() {
        return buffer.getFloat(offset + OFF_POS_VERT_RATIO);
    }

    public static void writePosVertRatio(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_POS_VERT_RATIO, value);
    }

    /**
     * Magnetometer innovation test ratio
     */
    public float magRatio() {
        return buffer.getFloat(offset + OFF_MAG_RATIO);
    }

    public static void writeMagRatio(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_MAG_RATIO, value);
    }

    /**
     * Height above terrain innovation test ratio
     */
    public float haglRatio() {
        return buffer.getFloat(offset + OFF_HAGL_RATIO);
    }

    public static void writeHaglRatio(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_HAGL_RATIO, value);
    }

    /**
     * True airspeed innovation test ratio
     */
    public float tasRatio() {
        return buffer.getFloat(offset + OFF_TAS_RATIO);
    }

    public static void writeTasRatio(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_TAS_RATIO, value);
    }

    /**
     * Horizontal position 1-STD accuracy relative to the EKF local origin
     */
    public float posHorizAccuracy() {
        return buffer.getFloat(offset + OFF_POS_HORIZ_ACCURACY);
    }

    public static void writePosHorizAccuracy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_POS_HORIZ_ACCURACY, value);
    }

    /**
     * Vertical position 1-STD accuracy relative to the EKF local origin
     */
    public float posVertAccuracy() {
        return buffer.getFloat(offset + OFF_POS_VERT_ACCURACY);
    }

    public static void writePosVertAccuracy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_POS_VERT_ACCURACY, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int flags, float velRatio,
            float posHorizRatio, float posVertRatio, float magRatio, float haglRatio,
            float tasRatio, float posHorizAccuracy, float posVertAccuracy) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putShort(offset + OFF_FLAGS, (short) flags);
        buffer.putFloat(offset + OFF_VEL_RATIO, velRatio);
        buffer.putFloat(offset + OFF_POS_HORIZ_RATIO, posHorizRatio);
        buffer.putFloat(offset + OFF_POS_VERT_RATIO, posVertRatio);
        buffer.putFloat(offset + OFF_MAG_RATIO, magRatio);
        buffer.putFloat(offset + OFF_HAGL_RATIO, haglRatio);
        buffer.putFloat(offset + OFF_TAS_RATIO, tasRatio);
        buffer.putFloat(offset + OFF_POS_HORIZ_ACCURACY, posHorizAccuracy);
        buffer.putFloat(offset + OFF_POS_VERT_ACCURACY, posVertAccuracy);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.flags, payload.velRatio, payload.posHorizRatio, payload.posVertRatio, payload.magRatio, payload.haglRatio, payload.tasRatio, payload.posHorizAccuracy, payload.posVertAccuracy);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int flags, float velRatio, float posHorizRatio,
            float posVertRatio, float magRatio, float haglRatio, float tasRatio,
            float posHorizAccuracy, float posVertAccuracy) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, flags, velRatio, posHorizRatio, posVertRatio, magRatio, haglRatio, tasRatio, posHorizAccuracy, posVertAccuracy);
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
            int flags, float velRatio, float posHorizRatio, float posVertRatio, float magRatio,
            float haglRatio, float tasRatio, float posHorizAccuracy, float posVertAccuracy) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, flags, velRatio, posHorizRatio, posVertRatio, magRatio, haglRatio, tasRatio, posHorizAccuracy, posVertAccuracy);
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

        public int flags;

        public float velRatio;

        public float posHorizRatio;

        public float posVertRatio;

        public float magRatio;

        public float haglRatio;

        public float tasRatio;

        public float posHorizAccuracy;

        public float posVertAccuracy;

        public Payload reset() {
            this.timeUsec = 0L;
            this.flags = 0;
            this.velRatio = 0f;
            this.posHorizRatio = 0f;
            this.posVertRatio = 0f;
            this.magRatio = 0f;
            this.haglRatio = 0f;
            this.tasRatio = 0f;
            this.posHorizAccuracy = 0f;
            this.posVertAccuracy = 0f;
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
