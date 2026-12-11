package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: WIND_COV (ID: 231)
 * Wind estimate from vehicle. Note that despite the name, this message does not actually contain any covariances but instead variability and accuracy fields in terms of standard deviation (1-STD).
 */
public final class WindCovView extends MavlinkView {
    public static final int ID = 231;

    public static final int CRC = 105;

    public static final int LENGTH_V1 = 40;

    public static final int LENGTH_V2 = 40;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_WIND_X = 8;

    private static final int OFF_WIND_Y = 12;

    private static final int OFF_WIND_Z = 16;

    private static final int OFF_VAR_HORIZ = 20;

    private static final int OFF_VAR_VERT = 24;

    private static final int OFF_WIND_ALT = 28;

    private static final int OFF_HORIZ_ACCURACY = 32;

    private static final int OFF_VERT_ACCURACY = 36;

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
     * Wind in North (NED) direction (NAN if unknown)
     */
    public float windX() {
        return buffer.getFloat(offset + OFF_WIND_X);
    }

    public static void writeWindX(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_WIND_X, value);
    }

    /**
     * Wind in East (NED) direction (NAN if unknown)
     */
    public float windY() {
        return buffer.getFloat(offset + OFF_WIND_Y);
    }

    public static void writeWindY(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_WIND_Y, value);
    }

    /**
     * Wind in down (NED) direction (NAN if unknown)
     */
    public float windZ() {
        return buffer.getFloat(offset + OFF_WIND_Z);
    }

    public static void writeWindZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_WIND_Z, value);
    }

    /**
     * Variability of wind in XY, 1-STD estimated from a 1 Hz lowpassed wind estimate (NAN if unknown)
     */
    public float varHoriz() {
        return buffer.getFloat(offset + OFF_VAR_HORIZ);
    }

    public static void writeVarHoriz(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VAR_HORIZ, value);
    }

    /**
     * Variability of wind in Z, 1-STD estimated from a 1 Hz lowpassed wind estimate (NAN if unknown)
     */
    public float varVert() {
        return buffer.getFloat(offset + OFF_VAR_VERT);
    }

    public static void writeVarVert(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VAR_VERT, value);
    }

    /**
     * Altitude (MSL) that this measurement was taken at (NAN if unknown)
     */
    public float windAlt() {
        return buffer.getFloat(offset + OFF_WIND_ALT);
    }

    public static void writeWindAlt(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_WIND_ALT, value);
    }

    /**
     * Horizontal speed 1-STD accuracy (0 if unknown)
     */
    public float horizAccuracy() {
        return buffer.getFloat(offset + OFF_HORIZ_ACCURACY);
    }

    public static void writeHorizAccuracy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_HORIZ_ACCURACY, value);
    }

    /**
     * Vertical speed 1-STD accuracy (0 if unknown)
     */
    public float vertAccuracy() {
        return buffer.getFloat(offset + OFF_VERT_ACCURACY);
    }

    public static void writeVertAccuracy(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_VERT_ACCURACY, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, float windX, float windY,
            float windZ, float varHoriz, float varVert, float windAlt, float horizAccuracy,
            float vertAccuracy) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putFloat(offset + OFF_WIND_X, windX);
        buffer.putFloat(offset + OFF_WIND_Y, windY);
        buffer.putFloat(offset + OFF_WIND_Z, windZ);
        buffer.putFloat(offset + OFF_VAR_HORIZ, varHoriz);
        buffer.putFloat(offset + OFF_VAR_VERT, varVert);
        buffer.putFloat(offset + OFF_WIND_ALT, windAlt);
        buffer.putFloat(offset + OFF_HORIZ_ACCURACY, horizAccuracy);
        buffer.putFloat(offset + OFF_VERT_ACCURACY, vertAccuracy);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.windX, payload.windY, payload.windZ, payload.varHoriz, payload.varVert, payload.windAlt, payload.horizAccuracy, payload.vertAccuracy);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, float windX, float windY, float windZ, float varHoriz,
            float varVert, float windAlt, float horizAccuracy, float vertAccuracy) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, windX, windY, windZ, varHoriz, varVert, windAlt, horizAccuracy, vertAccuracy);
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
            float windX, float windY, float windZ, float varHoriz, float varVert, float windAlt,
            float horizAccuracy, float vertAccuracy) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, windX, windY, windZ, varHoriz, varVert, windAlt, horizAccuracy, vertAccuracy);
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

        public float windX;

        public float windY;

        public float windZ;

        public float varHoriz;

        public float varVert;

        public float windAlt;

        public float horizAccuracy;

        public float vertAccuracy;

        public Payload reset() {
            this.timeUsec = 0L;
            this.windX = 0f;
            this.windY = 0f;
            this.windZ = 0f;
            this.varHoriz = 0f;
            this.varVert = 0f;
            this.windAlt = 0f;
            this.horizAccuracy = 0f;
            this.vertAccuracy = 0f;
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
