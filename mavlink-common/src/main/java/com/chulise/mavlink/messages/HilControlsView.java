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
 * MAVLink Message: HIL_CONTROLS (ID: 91)
 * Sent from autopilot to simulation. Hardware in the loop control outputs. Alternative to HIL_ACTUATOR_CONTROLS.
 */
public final class HilControlsView extends MavlinkView {
    public static final int ID = 91;

    public static final int CRC = 63;

    public static final int LENGTH_V1 = 42;

    public static final int LENGTH_V2 = 42;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_ROLL_AILERONS = 8;

    private static final int OFF_PITCH_ELEVATOR = 12;

    private static final int OFF_YAW_RUDDER = 16;

    private static final int OFF_THROTTLE = 20;

    private static final int OFF_AUX1 = 24;

    private static final int OFF_AUX2 = 28;

    private static final int OFF_AUX3 = 32;

    private static final int OFF_AUX4 = 36;

    private static final int OFF_MODE = 40;

    private static final int OFF_NAV_MODE = 41;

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
     * Control output -1 .. 1
     */
    public float rollAilerons() {
        return buffer.getFloat(offset + OFF_ROLL_AILERONS);
    }

    public static void writeRollAilerons(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ROLL_AILERONS, value);
    }

    /**
     * Control output -1 .. 1
     */
    public float pitchElevator() {
        return buffer.getFloat(offset + OFF_PITCH_ELEVATOR);
    }

    public static void writePitchElevator(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PITCH_ELEVATOR, value);
    }

    /**
     * Control output -1 .. 1
     */
    public float yawRudder() {
        return buffer.getFloat(offset + OFF_YAW_RUDDER);
    }

    public static void writeYawRudder(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_YAW_RUDDER, value);
    }

    /**
     * Throttle 0 .. 1
     */
    public float throttle() {
        return buffer.getFloat(offset + OFF_THROTTLE);
    }

    public static void writeThrottle(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_THROTTLE, value);
    }

    /**
     * Aux 1, -1 .. 1
     */
    public float aux1() {
        return buffer.getFloat(offset + OFF_AUX1);
    }

    public static void writeAux1(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AUX1, value);
    }

    /**
     * Aux 2, -1 .. 1
     */
    public float aux2() {
        return buffer.getFloat(offset + OFF_AUX2);
    }

    public static void writeAux2(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AUX2, value);
    }

    /**
     * Aux 3, -1 .. 1
     */
    public float aux3() {
        return buffer.getFloat(offset + OFF_AUX3);
    }

    public static void writeAux3(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AUX3, value);
    }

    /**
     * Aux 4, -1 .. 1
     */
    public float aux4() {
        return buffer.getFloat(offset + OFF_AUX4);
    }

    public static void writeAux4(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AUX4, value);
    }

    /**
     * System mode.
     */
    public int mode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MODE));
    }

    public static void writeMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MODE, (byte) value);
    }

    /**
     * Navigation mode (MAV_NAV_MODE)
     */
    public int navMode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NAV_MODE));
    }

    public static void writeNavMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_NAV_MODE, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, float rollAilerons,
            float pitchElevator, float yawRudder, float throttle, float aux1, float aux2,
            float aux3, float aux4, int mode, int navMode) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putFloat(offset + OFF_ROLL_AILERONS, rollAilerons);
        buffer.putFloat(offset + OFF_PITCH_ELEVATOR, pitchElevator);
        buffer.putFloat(offset + OFF_YAW_RUDDER, yawRudder);
        buffer.putFloat(offset + OFF_THROTTLE, throttle);
        buffer.putFloat(offset + OFF_AUX1, aux1);
        buffer.putFloat(offset + OFF_AUX2, aux2);
        buffer.putFloat(offset + OFF_AUX3, aux3);
        buffer.putFloat(offset + OFF_AUX4, aux4);
        buffer.put(offset + OFF_MODE, (byte) mode);
        buffer.put(offset + OFF_NAV_MODE, (byte) navMode);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.rollAilerons, payload.pitchElevator, payload.yawRudder, payload.throttle, payload.aux1, payload.aux2, payload.aux3, payload.aux4, payload.mode, payload.navMode);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, float rollAilerons, float pitchElevator, float yawRudder,
            float throttle, float aux1, float aux2, float aux3, float aux4, int mode, int navMode) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, rollAilerons, pitchElevator, yawRudder, throttle, aux1, aux2, aux3, aux4, mode, navMode);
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
            float rollAilerons, float pitchElevator, float yawRudder, float throttle, float aux1,
            float aux2, float aux3, float aux4, int mode, int navMode) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, rollAilerons, pitchElevator, yawRudder, throttle, aux1, aux2, aux3, aux4, mode, navMode);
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

        public float rollAilerons;

        public float pitchElevator;

        public float yawRudder;

        public float throttle;

        public float aux1;

        public float aux2;

        public float aux3;

        public float aux4;

        public int mode;

        public int navMode;

        public Payload reset() {
            this.timeUsec = 0L;
            this.rollAilerons = 0f;
            this.pitchElevator = 0f;
            this.yawRudder = 0f;
            this.throttle = 0f;
            this.aux1 = 0f;
            this.aux2 = 0f;
            this.aux3 = 0f;
            this.aux4 = 0f;
            this.mode = 0;
            this.navMode = 0;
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
