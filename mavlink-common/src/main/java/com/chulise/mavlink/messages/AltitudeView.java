package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: ALTITUDE (ID: 141)
 * The current system altitude.
 */
public final class AltitudeView extends MavlinkView {
    public static final int ID = 141;

    public static final int CRC = 47;

    public static final int LENGTH_V1 = 32;

    public static final int LENGTH_V2 = 32;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_ALTITUDE_MONOTONIC = 8;

    private static final int OFF_ALTITUDE_AMSL = 12;

    private static final int OFF_ALTITUDE_LOCAL = 16;

    private static final int OFF_ALTITUDE_RELATIVE = 20;

    private static final int OFF_ALTITUDE_TERRAIN = 24;

    private static final int OFF_BOTTOM_CLEARANCE = 28;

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
     * This altitude measure is initialized on system boot and monotonic (it is never reset, but represents the local altitude change). The only guarantee on this field is that it will never be reset and is consistent within a flight. The recommended value for this field is the uncorrected barometric altitude at boot time. This altitude will also drift and vary between flights.
     */
    public float altitudeMonotonic() {
        return buffer.getFloat(offset + OFF_ALTITUDE_MONOTONIC);
    }

    public static void writeAltitudeMonotonic(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALTITUDE_MONOTONIC, value);
    }

    /**
     * This altitude measure is strictly above mean sea level and might be non-monotonic (it might reset on events like GPS lock or when a new QNH value is set). It should be the altitude to which global altitude waypoints are compared to. Note that it is *not* the GPS altitude, however, most GPS modules already output MSL by default and not the WGS84 altitude.
     */
    public float altitudeAmsl() {
        return buffer.getFloat(offset + OFF_ALTITUDE_AMSL);
    }

    public static void writeAltitudeAmsl(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALTITUDE_AMSL, value);
    }

    /**
     * This is the local altitude in the local coordinate frame. It is not the altitude above home, but in reference to the coordinate origin (0, 0, 0). It is up-positive.
     */
    public float altitudeLocal() {
        return buffer.getFloat(offset + OFF_ALTITUDE_LOCAL);
    }

    public static void writeAltitudeLocal(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALTITUDE_LOCAL, value);
    }

    /**
     * This is the altitude above the home position. It resets on each change of the current home position.
     */
    public float altitudeRelative() {
        return buffer.getFloat(offset + OFF_ALTITUDE_RELATIVE);
    }

    public static void writeAltitudeRelative(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALTITUDE_RELATIVE, value);
    }

    /**
     * This is the altitude above terrain. It might be fed by a terrain database or an altimeter. Values smaller than -1000 should be interpreted as unknown.
     */
    public float altitudeTerrain() {
        return buffer.getFloat(offset + OFF_ALTITUDE_TERRAIN);
    }

    public static void writeAltitudeTerrain(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ALTITUDE_TERRAIN, value);
    }

    /**
     * This is not the altitude, but the clear space below the system according to the fused clearance estimate. It generally should max out at the maximum range of e.g. the laser altimeter. It is generally a moving target. A negative value indicates no measurement available.
     */
    public float bottomClearance() {
        return buffer.getFloat(offset + OFF_BOTTOM_CLEARANCE);
    }

    public static void writeBottomClearance(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_BOTTOM_CLEARANCE, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, float altitudeMonotonic,
            float altitudeAmsl, float altitudeLocal, float altitudeRelative, float altitudeTerrain,
            float bottomClearance) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putFloat(offset + OFF_ALTITUDE_MONOTONIC, altitudeMonotonic);
        buffer.putFloat(offset + OFF_ALTITUDE_AMSL, altitudeAmsl);
        buffer.putFloat(offset + OFF_ALTITUDE_LOCAL, altitudeLocal);
        buffer.putFloat(offset + OFF_ALTITUDE_RELATIVE, altitudeRelative);
        buffer.putFloat(offset + OFF_ALTITUDE_TERRAIN, altitudeTerrain);
        buffer.putFloat(offset + OFF_BOTTOM_CLEARANCE, bottomClearance);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.altitudeMonotonic, payload.altitudeAmsl, payload.altitudeLocal, payload.altitudeRelative, payload.altitudeTerrain, payload.bottomClearance);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, float altitudeMonotonic, float altitudeAmsl,
            float altitudeLocal, float altitudeRelative, float altitudeTerrain,
            float bottomClearance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, altitudeMonotonic, altitudeAmsl, altitudeLocal, altitudeRelative, altitudeTerrain, bottomClearance);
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
            float altitudeMonotonic, float altitudeAmsl, float altitudeLocal,
            float altitudeRelative, float altitudeTerrain, float bottomClearance) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, altitudeMonotonic, altitudeAmsl, altitudeLocal, altitudeRelative, altitudeTerrain, bottomClearance);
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

        public float altitudeMonotonic;

        public float altitudeAmsl;

        public float altitudeLocal;

        public float altitudeRelative;

        public float altitudeTerrain;

        public float bottomClearance;

        public Payload reset() {
            this.timeUsec = 0L;
            this.altitudeMonotonic = 0f;
            this.altitudeAmsl = 0f;
            this.altitudeLocal = 0f;
            this.altitudeRelative = 0f;
            this.altitudeTerrain = 0f;
            this.bottomClearance = 0f;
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
