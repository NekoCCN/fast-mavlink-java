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
 * MAVLink Message: MAG_CAL_REPORT (ID: 192)
 * Reports results of completed compass calibration. Sent until MAG_CAL_ACK received.
 */
public final class MagCalReportView extends MavlinkView {
    public static final int ID = 192;

    public static final int CRC = 36;

    public static final int LENGTH_V1 = 44;

    public static final int LENGTH_V2 = 54;

    private static final int OFF_COMPASS_ID = 40;

    private static final int OFF_CAL_MASK = 41;

    private static final int OFF_CAL_STATUS = 42;

    private static final int OFF_AUTOSAVED = 43;

    private static final int OFF_FITNESS = 0;

    private static final int OFF_OFS_X = 4;

    private static final int OFF_OFS_Y = 8;

    private static final int OFF_OFS_Z = 12;

    private static final int OFF_DIAG_X = 16;

    private static final int OFF_DIAG_Y = 20;

    private static final int OFF_DIAG_Z = 24;

    private static final int OFF_OFFDIAG_X = 28;

    private static final int OFF_OFFDIAG_Y = 32;

    private static final int OFF_OFFDIAG_Z = 36;

    private static final int OFF_ORIENTATION_CONFIDENCE = 44;

    private static final int OFF_OLD_ORIENTATION = 48;

    private static final int OFF_NEW_ORIENTATION = 49;

    private static final int OFF_SCALE_FACTOR = 50;

    /**
     * Compass being calibrated.
     */
    public int compassId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_COMPASS_ID));
    }

    public static void writeCompassId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_COMPASS_ID, (byte) value);
    }

    /**
     * Bitmask of compasses being calibrated.
     */
    public int calMask() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CAL_MASK));
    }

    public static void writeCalMask(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CAL_MASK, (byte) value);
    }

    /**
     * Calibration Status.
     */
    public int calStatus() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CAL_STATUS));
    }

    public static void writeCalStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CAL_STATUS, (byte) value);
    }

    /**
     * 0=requires a MAV_CMD_DO_ACCEPT_MAG_CAL, 1=saved to parameters.
     */
    public int autosaved() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_AUTOSAVED));
    }

    public static void writeAutosaved(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_AUTOSAVED, (byte) value);
    }

    /**
     * RMS milligauss residuals.
     */
    public float fitness() {
        return buffer.getFloat(offset + OFF_FITNESS);
    }

    public static void writeFitness(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FITNESS, value);
    }

    /**
     * X offset.
     */
    public float ofsX() {
        return buffer.getFloat(offset + OFF_OFS_X);
    }

    public static void writeOfsX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_OFS_X, value);
    }

    /**
     * Y offset.
     */
    public float ofsY() {
        return buffer.getFloat(offset + OFF_OFS_Y);
    }

    public static void writeOfsY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_OFS_Y, value);
    }

    /**
     * Z offset.
     */
    public float ofsZ() {
        return buffer.getFloat(offset + OFF_OFS_Z);
    }

    public static void writeOfsZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_OFS_Z, value);
    }

    /**
     * X diagonal (matrix 11).
     */
    public float diagX() {
        return buffer.getFloat(offset + OFF_DIAG_X);
    }

    public static void writeDiagX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DIAG_X, value);
    }

    /**
     * Y diagonal (matrix 22).
     */
    public float diagY() {
        return buffer.getFloat(offset + OFF_DIAG_Y);
    }

    public static void writeDiagY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DIAG_Y, value);
    }

    /**
     * Z diagonal (matrix 33).
     */
    public float diagZ() {
        return buffer.getFloat(offset + OFF_DIAG_Z);
    }

    public static void writeDiagZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_DIAG_Z, value);
    }

    /**
     * X off-diagonal (matrix 12 and 21).
     */
    public float offdiagX() {
        return buffer.getFloat(offset + OFF_OFFDIAG_X);
    }

    public static void writeOffdiagX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_OFFDIAG_X, value);
    }

    /**
     * Y off-diagonal (matrix 13 and 31).
     */
    public float offdiagY() {
        return buffer.getFloat(offset + OFF_OFFDIAG_Y);
    }

    public static void writeOffdiagY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_OFFDIAG_Y, value);
    }

    /**
     * Z off-diagonal (matrix 32 and 23).
     */
    public float offdiagZ() {
        return buffer.getFloat(offset + OFF_OFFDIAG_Z);
    }

    public static void writeOffdiagZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_OFFDIAG_Z, value);
    }

    /**
     * Confidence in orientation (higher is better).
     */
    public float orientationConfidence() {
        return buffer.getFloat(offset + OFF_ORIENTATION_CONFIDENCE);
    }

    public static void writeOrientationConfidence(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ORIENTATION_CONFIDENCE, value);
    }

    /**
     * orientation before calibration.
     */
    public int oldOrientation() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_OLD_ORIENTATION));
    }

    public static void writeOldOrientation(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_OLD_ORIENTATION, (byte) value);
    }

    /**
     * orientation after calibration.
     */
    public int newOrientation() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NEW_ORIENTATION));
    }

    public static void writeNewOrientation(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_NEW_ORIENTATION, (byte) value);
    }

    /**
     * field radius correction factor
     */
    public float scaleFactor() {
        return buffer.getFloat(offset + OFF_SCALE_FACTOR);
    }

    public static void writeScaleFactor(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_SCALE_FACTOR, value);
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
    public static int pack(ByteBuffer buffer, int offset, int compassId, int calMask, int calStatus,
            int autosaved, float fitness, float ofsX, float ofsY, float ofsZ, float diagX,
            float diagY, float diagZ, float offdiagX, float offdiagY, float offdiagZ,
            float orientationConfidence, int oldOrientation, int newOrientation,
            float scaleFactor) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_COMPASS_ID, (byte) compassId);
        buffer.put(offset + OFF_CAL_MASK, (byte) calMask);
        buffer.put(offset + OFF_CAL_STATUS, (byte) calStatus);
        buffer.put(offset + OFF_AUTOSAVED, (byte) autosaved);
        buffer.putFloat(offset + OFF_FITNESS, fitness);
        buffer.putFloat(offset + OFF_OFS_X, ofsX);
        buffer.putFloat(offset + OFF_OFS_Y, ofsY);
        buffer.putFloat(offset + OFF_OFS_Z, ofsZ);
        buffer.putFloat(offset + OFF_DIAG_X, diagX);
        buffer.putFloat(offset + OFF_DIAG_Y, diagY);
        buffer.putFloat(offset + OFF_DIAG_Z, diagZ);
        buffer.putFloat(offset + OFF_OFFDIAG_X, offdiagX);
        buffer.putFloat(offset + OFF_OFFDIAG_Y, offdiagY);
        buffer.putFloat(offset + OFF_OFFDIAG_Z, offdiagZ);
        buffer.putFloat(offset + OFF_ORIENTATION_CONFIDENCE, orientationConfidence);
        buffer.put(offset + OFF_OLD_ORIENTATION, (byte) oldOrientation);
        buffer.put(offset + OFF_NEW_ORIENTATION, (byte) newOrientation);
        buffer.putFloat(offset + OFF_SCALE_FACTOR, scaleFactor);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.compassId, payload.calMask, payload.calStatus, payload.autosaved, payload.fitness, payload.ofsX, payload.ofsY, payload.ofsZ, payload.diagX, payload.diagY, payload.diagZ, payload.offdiagX, payload.offdiagY, payload.offdiagZ, payload.orientationConfidence, payload.oldOrientation, payload.newOrientation, payload.scaleFactor);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int compassId, int calMask, int calStatus, int autosaved, float fitness,
            float ofsX, float ofsY, float ofsZ, float diagX, float diagY, float diagZ,
            float offdiagX, float offdiagY, float offdiagZ, float orientationConfidence,
            int oldOrientation, int newOrientation, float scaleFactor) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, compassId, calMask, calStatus, autosaved, fitness, ofsX, ofsY, ofsZ, diagX, diagY, diagZ, offdiagX, offdiagY, offdiagZ, orientationConfidence, oldOrientation, newOrientation, scaleFactor);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int compassId,
            int calMask, int calStatus, int autosaved, float fitness, float ofsX, float ofsY,
            float ofsZ, float diagX, float diagY, float diagZ, float offdiagX, float offdiagY,
            float offdiagZ, float orientationConfidence, int oldOrientation, int newOrientation,
            float scaleFactor) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, compassId, calMask, calStatus, autosaved, fitness, ofsX, ofsY, ofsZ, diagX, diagY, diagZ, offdiagX, offdiagY, offdiagZ, orientationConfidence, oldOrientation, newOrientation, scaleFactor);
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
        public int compassId;

        public int calMask;

        public int calStatus;

        public int autosaved;

        public float fitness;

        public float ofsX;

        public float ofsY;

        public float ofsZ;

        public float diagX;

        public float diagY;

        public float diagZ;

        public float offdiagX;

        public float offdiagY;

        public float offdiagZ;

        public float orientationConfidence;

        public int oldOrientation;

        public int newOrientation;

        public float scaleFactor;

        public Payload reset() {
            this.compassId = 0;
            this.calMask = 0;
            this.calStatus = 0;
            this.autosaved = 0;
            this.fitness = 0f;
            this.ofsX = 0f;
            this.ofsY = 0f;
            this.ofsZ = 0f;
            this.diagX = 0f;
            this.diagY = 0f;
            this.diagZ = 0f;
            this.offdiagX = 0f;
            this.offdiagY = 0f;
            this.offdiagZ = 0f;
            this.orientationConfidence = 0f;
            this.oldOrientation = 0;
            this.newOrientation = 0;
            this.scaleFactor = 0f;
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
