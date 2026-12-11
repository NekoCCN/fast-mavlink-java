package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Integer;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: FLIGHT_INFORMATION (ID: 264)
 * Flight information.
 *         This includes time since boot for arm, takeoff, and land, and a flight number.
 *         Takeoff and landing values reset to zero on arm.
 *         This can be requested using MAV_CMD_REQUEST_MESSAGE.
 *         Note, some fields are misnamed - timestamps are from boot (not UTC) and the flight_uuid is a sequence number.
 */
public final class FlightInformationView extends MavlinkView {
    public static final int ID = 264;

    public static final int CRC = 49;

    public static final int LENGTH_V1 = 28;

    public static final int LENGTH_V2 = 32;

    private static final int OFF_TIME_BOOT_MS = 24;

    private static final int OFF_ARMING_TIME_UTC = 0;

    private static final int OFF_TAKEOFF_TIME_UTC = 8;

    private static final int OFF_FLIGHT_UUID = 16;

    private static final int OFF_LANDING_TIME = 28;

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
     * Timestamp at arming (since system boot). Set to 0 on boot. Set value on arming. Note, field is misnamed UTC.
     */
    public long armingTimeUtc() {
        return buffer.getLong(offset + OFF_ARMING_TIME_UTC);
    }

    public static void writeArmingTimeUtc(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_ARMING_TIME_UTC, value);
    }

    /**
     * Timestamp at takeoff (since system boot). Set to 0 at boot and on arming. Note, field is misnamed UTC.
     */
    public long takeoffTimeUtc() {
        return buffer.getLong(offset + OFF_TAKEOFF_TIME_UTC);
    }

    public static void writeTakeoffTimeUtc(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TAKEOFF_TIME_UTC, value);
    }

    /**
     * Flight number. Note, field is misnamed UUID.
     */
    public long flightUuid() {
        return buffer.getLong(offset + OFF_FLIGHT_UUID);
    }

    public static void writeFlightUuid(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_FLIGHT_UUID, value);
    }

    /**
     * Timestamp at landing (in ms since system boot). Set to 0 at boot and on arming.
     */
    public long landingTime() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_LANDING_TIME));
    }

    public static void writeLandingTime(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_LANDING_TIME, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, long armingTimeUtc,
            long takeoffTimeUtc, long flightUuid, long landingTime) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putLong(offset + OFF_ARMING_TIME_UTC, armingTimeUtc);
        buffer.putLong(offset + OFF_TAKEOFF_TIME_UTC, takeoffTimeUtc);
        buffer.putLong(offset + OFF_FLIGHT_UUID, flightUuid);
        buffer.putInt(offset + OFF_LANDING_TIME, (int) landingTime);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.armingTimeUtc, payload.takeoffTimeUtc, payload.flightUuid, payload.landingTime);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, long armingTimeUtc, long takeoffTimeUtc,
            long flightUuid, long landingTime) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, armingTimeUtc, takeoffTimeUtc, flightUuid, landingTime);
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
            long armingTimeUtc, long takeoffTimeUtc, long flightUuid, long landingTime) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, armingTimeUtc, takeoffTimeUtc, flightUuid, landingTime);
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

        public long armingTimeUtc;

        public long takeoffTimeUtc;

        public long flightUuid;

        public long landingTime;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.armingTimeUtc = 0L;
            this.takeoffTimeUtc = 0L;
            this.flightUuid = 0L;
            this.landingTime = 0L;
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
