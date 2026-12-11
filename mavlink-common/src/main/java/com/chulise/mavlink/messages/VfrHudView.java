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
 * MAVLink Message: VFR_HUD (ID: 74)
 * Metrics typically displayed on a HUD for fixed wing aircraft.
 */
public final class VfrHudView extends MavlinkView {
    public static final int ID = 74;

    public static final int CRC = 20;

    public static final int LENGTH_V1 = 20;

    public static final int LENGTH_V2 = 20;

    private static final int OFF_AIRSPEED = 0;

    private static final int OFF_GROUNDSPEED = 4;

    private static final int OFF_HEADING = 16;

    private static final int OFF_THROTTLE = 18;

    private static final int OFF_ALT = 8;

    private static final int OFF_CLIMB = 12;

    /**
     * Vehicle speed in form appropriate for vehicle type. For standard aircraft this is typically calibrated airspeed (CAS) or indicated airspeed (IAS) - either of which can be used by a pilot to estimate stall speed.
     */
    public float airspeed() {
        return buffer.getFloat(offset + OFF_AIRSPEED);
    }

    public static void writeAirspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AIRSPEED, value);
    }

    /**
     * Current ground speed.
     */
    public float groundspeed() {
        return buffer.getFloat(offset + OFF_GROUNDSPEED);
    }

    public static void writeGroundspeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_GROUNDSPEED, value);
    }

    /**
     * Current heading in compass units (0-360, 0=north).
     */
    public short heading() {
        return buffer.getShort(offset + OFF_HEADING);
    }

    public static void writeHeading(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_HEADING, (short) value);
    }

    /**
     * Current throttle setting (0 to 100).
     */
    public int throttle() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_THROTTLE));
    }

    public static void writeThrottle(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_THROTTLE, (short) value);
    }

    /**
     * Current altitude (MSL).
     */
    public float alt() {
        return buffer.getFloat(offset + OFF_ALT);
    }

    public static void writeAlt(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALT, value);
    }

    /**
     * Current climb rate.
     */
    public float climb() {
        return buffer.getFloat(offset + OFF_CLIMB);
    }

    public static void writeClimb(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_CLIMB, value);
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
    public static int pack(ByteBuffer buffer, int offset, float airspeed, float groundspeed,
            short heading, int throttle, float alt, float climb) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putFloat(offset + OFF_AIRSPEED, airspeed);
        buffer.putFloat(offset + OFF_GROUNDSPEED, groundspeed);
        buffer.putShort(offset + OFF_HEADING, (short) heading);
        buffer.putShort(offset + OFF_THROTTLE, (short) throttle);
        buffer.putFloat(offset + OFF_ALT, alt);
        buffer.putFloat(offset + OFF_CLIMB, climb);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.airspeed, payload.groundspeed, payload.heading, payload.throttle, payload.alt, payload.climb);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, float airspeed, float groundspeed, short heading, int throttle,
            float alt, float climb) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, airspeed, groundspeed, heading, throttle, alt, climb);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, float airspeed,
            float groundspeed, short heading, int throttle, float alt, float climb) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, airspeed, groundspeed, heading, throttle, alt, climb);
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
        public float airspeed;

        public float groundspeed;

        public short heading;

        public int throttle;

        public float alt;

        public float climb;

        public Payload reset() {
            this.airspeed = 0f;
            this.groundspeed = 0f;
            this.heading = (short) 0;
            this.throttle = 0;
            this.alt = 0f;
            this.climb = 0f;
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
