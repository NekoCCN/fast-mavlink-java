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
 * MAVLink Message: NAV_CONTROLLER_OUTPUT (ID: 62)
 * The state of the navigation and position controller.
 */
public final class NavControllerOutputView extends MavlinkView {
    public static final int ID = 62;

    public static final int CRC = 183;

    public static final int LENGTH_V1 = 26;

    public static final int LENGTH_V2 = 26;

    private static final int OFF_NAV_ROLL = 0;

    private static final int OFF_NAV_PITCH = 4;

    private static final int OFF_NAV_BEARING = 20;

    private static final int OFF_TARGET_BEARING = 22;

    private static final int OFF_WP_DIST = 24;

    private static final int OFF_ALT_ERROR = 8;

    private static final int OFF_ASPD_ERROR = 12;

    private static final int OFF_XTRACK_ERROR = 16;

    /**
     * Current desired roll
     */
    public float navRoll() {
        return buffer.getFloat(offset + OFF_NAV_ROLL);
    }

    public static void writeNavRoll(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_NAV_ROLL, value);
    }

    /**
     * Current desired pitch
     */
    public float navPitch() {
        return buffer.getFloat(offset + OFF_NAV_PITCH);
    }

    public static void writeNavPitch(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_NAV_PITCH, value);
    }

    /**
     * Current desired heading
     */
    public short navBearing() {
        return buffer.getShort(offset + OFF_NAV_BEARING);
    }

    public static void writeNavBearing(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_NAV_BEARING, (short) value);
    }

    /**
     * Bearing to current waypoint/target
     */
    public short targetBearing() {
        return buffer.getShort(offset + OFF_TARGET_BEARING);
    }

    public static void writeTargetBearing(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_TARGET_BEARING, (short) value);
    }

    /**
     * Distance to active waypoint
     */
    public int wpDist() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_WP_DIST));
    }

    public static void writeWpDist(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_WP_DIST, (short) value);
    }

    /**
     * Current altitude error
     */
    public float altError() {
        return buffer.getFloat(offset + OFF_ALT_ERROR);
    }

    public static void writeAltError(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALT_ERROR, value);
    }

    /**
     * Current airspeed error
     */
    public float aspdError() {
        return buffer.getFloat(offset + OFF_ASPD_ERROR);
    }

    public static void writeAspdError(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ASPD_ERROR, value);
    }

    /**
     * Current crosstrack error on x-y plane
     */
    public float xtrackError() {
        return buffer.getFloat(offset + OFF_XTRACK_ERROR);
    }

    public static void writeXtrackError(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_XTRACK_ERROR, value);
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
    public static int pack(ByteBuffer buffer, int offset, float navRoll, float navPitch,
            short navBearing, short targetBearing, int wpDist, float altError, float aspdError,
            float xtrackError) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putFloat(offset + OFF_NAV_ROLL, navRoll);
        buffer.putFloat(offset + OFF_NAV_PITCH, navPitch);
        buffer.putShort(offset + OFF_NAV_BEARING, (short) navBearing);
        buffer.putShort(offset + OFF_TARGET_BEARING, (short) targetBearing);
        buffer.putShort(offset + OFF_WP_DIST, (short) wpDist);
        buffer.putFloat(offset + OFF_ALT_ERROR, altError);
        buffer.putFloat(offset + OFF_ASPD_ERROR, aspdError);
        buffer.putFloat(offset + OFF_XTRACK_ERROR, xtrackError);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.navRoll, payload.navPitch, payload.navBearing, payload.targetBearing, payload.wpDist, payload.altError, payload.aspdError, payload.xtrackError);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, float navRoll, float navPitch, short navBearing, short targetBearing,
            int wpDist, float altError, float aspdError, float xtrackError) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, navRoll, navPitch, navBearing, targetBearing, wpDist, altError, aspdError, xtrackError);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, float navRoll,
            float navPitch, short navBearing, short targetBearing, int wpDist, float altError,
            float aspdError, float xtrackError) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, navRoll, navPitch, navBearing, targetBearing, wpDist, altError, aspdError, xtrackError);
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
        public float navRoll;

        public float navPitch;

        public short navBearing;

        public short targetBearing;

        public int wpDist;

        public float altError;

        public float aspdError;

        public float xtrackError;

        public Payload reset() {
            this.navRoll = 0f;
            this.navPitch = 0f;
            this.navBearing = (short) 0;
            this.targetBearing = (short) 0;
            this.wpDist = 0;
            this.altError = 0f;
            this.aspdError = 0f;
            this.xtrackError = 0f;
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
