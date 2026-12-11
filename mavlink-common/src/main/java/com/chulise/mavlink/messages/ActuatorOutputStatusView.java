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
 * MAVLink Message: ACTUATOR_OUTPUT_STATUS (ID: 375)
 * The raw values of the actuator outputs (e.g. on Pixhawk, from MAIN, AUX ports). This message supersedes SERVO_OUTPUT_RAW.
 */
public final class ActuatorOutputStatusView extends MavlinkView {
    public static final int ID = 375;

    public static final int CRC = 251;

    public static final int LENGTH_V1 = 140;

    public static final int LENGTH_V2 = 140;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_ACTIVE = 8;

    private static final int OFF_ACTUATOR = 12;

    /**
     * Timestamp (since system boot).
     */
    public long timeUsec() {
        return buffer.getLong(offset + OFF_TIME_USEC);
    }

    public static void writeTimeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_USEC, value);
    }

    /**
     * Active outputs
     */
    public long active() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ACTIVE));
    }

    public static void writeActive(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_ACTIVE, (int) value);
    }

    /**
     * Servo / motor output array values. Zero values indicate unused channels.
     */
    public float actuator(int index) {
        return buffer.getFloat(offset + OFF_ACTUATOR + (index * 4));
    }

    public static void writeActuator(ByteBuffer buffer, int offset, float[] values) {
        int limit = Math.min(values.length, 32);
        for (int i = 0; i < limit; i++) {
            buffer.putFloat(offset + OFF_ACTUATOR + (i * 4), values[i]);
        }
    }

    public static void writeActuator(ByteBuffer buffer, int offset, int index, float value) {
        int addr = offset + OFF_ACTUATOR + (index * 4);
        buffer.putFloat(addr, value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, long active,
            float[] actuator) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putInt(offset + OFF_ACTIVE, (int) active);
        int limit_actuator = Math.min(actuator.length, 32);
        for (int i = 0; i < limit_actuator; i++) {
            buffer.putFloat(offset + OFF_ACTUATOR + (i * 4), actuator[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.active, payload.actuator);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, long active, float[] actuator) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, active, actuator);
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
            long active, float[] actuator) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, active, actuator);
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

        public long active;

        public float[] actuator;

        public Payload reset() {
            this.timeUsec = 0L;
            this.active = 0L;
            this.actuator = null;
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
