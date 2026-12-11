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
 * MAVLink Message: SERVO_OUTPUT_RAW (ID: 36)
 * Superseded by ACTUATOR_OUTPUT_STATUS. The RAW values of the servo outputs (for RC input from the remote, use the RC_CHANNELS messages). The standard PPM modulation is as follows: 1000 microseconds: 0%, 2000 microseconds: 100%.
 */
public final class ServoOutputRawView extends MavlinkView {
    public static final int ID = 36;

    public static final int CRC = 222;

    public static final int LENGTH_V1 = 21;

    public static final int LENGTH_V2 = 37;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_PORT = 20;

    private static final int OFF_SERVO1_RAW = 4;

    private static final int OFF_SERVO2_RAW = 6;

    private static final int OFF_SERVO3_RAW = 8;

    private static final int OFF_SERVO4_RAW = 10;

    private static final int OFF_SERVO5_RAW = 12;

    private static final int OFF_SERVO6_RAW = 14;

    private static final int OFF_SERVO7_RAW = 16;

    private static final int OFF_SERVO8_RAW = 18;

    private static final int OFF_SERVO9_RAW = 21;

    private static final int OFF_SERVO10_RAW = 23;

    private static final int OFF_SERVO11_RAW = 25;

    private static final int OFF_SERVO12_RAW = 27;

    private static final int OFF_SERVO13_RAW = 29;

    private static final int OFF_SERVO14_RAW = 31;

    private static final int OFF_SERVO15_RAW = 33;

    private static final int OFF_SERVO16_RAW = 35;

    /**
     * Timestamp (UNIX Epoch time or time since system boot). The receiving end can infer timestamp format (since 1.1.1970 or since system boot) by checking for the magnitude of the number.
     */
    public long timeUsec() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIME_USEC));
    }

    public static void writeTimeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIME_USEC, (int) value);
    }

    /**
     * Servo output port (set of 8 outputs = 1 port). Flight stacks running on Pixhawk should use: 0 = MAIN, 1 = AUX.
     */
    public int port() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PORT));
    }

    public static void writePort(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PORT, (byte) value);
    }

    /**
     * Servo output 1 value
     */
    public int servo1Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO1_RAW));
    }

    public static void writeServo1Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO1_RAW, (short) value);
    }

    /**
     * Servo output 2 value
     */
    public int servo2Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO2_RAW));
    }

    public static void writeServo2Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO2_RAW, (short) value);
    }

    /**
     * Servo output 3 value
     */
    public int servo3Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO3_RAW));
    }

    public static void writeServo3Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO3_RAW, (short) value);
    }

    /**
     * Servo output 4 value
     */
    public int servo4Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO4_RAW));
    }

    public static void writeServo4Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO4_RAW, (short) value);
    }

    /**
     * Servo output 5 value
     */
    public int servo5Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO5_RAW));
    }

    public static void writeServo5Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO5_RAW, (short) value);
    }

    /**
     * Servo output 6 value
     */
    public int servo6Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO6_RAW));
    }

    public static void writeServo6Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO6_RAW, (short) value);
    }

    /**
     * Servo output 7 value
     */
    public int servo7Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO7_RAW));
    }

    public static void writeServo7Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO7_RAW, (short) value);
    }

    /**
     * Servo output 8 value
     */
    public int servo8Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO8_RAW));
    }

    public static void writeServo8Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO8_RAW, (short) value);
    }

    /**
     * Servo output 9 value
     */
    public int servo9Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO9_RAW));
    }

    public static void writeServo9Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO9_RAW, (short) value);
    }

    /**
     * Servo output 10 value
     */
    public int servo10Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO10_RAW));
    }

    public static void writeServo10Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO10_RAW, (short) value);
    }

    /**
     * Servo output 11 value
     */
    public int servo11Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO11_RAW));
    }

    public static void writeServo11Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO11_RAW, (short) value);
    }

    /**
     * Servo output 12 value
     */
    public int servo12Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO12_RAW));
    }

    public static void writeServo12Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO12_RAW, (short) value);
    }

    /**
     * Servo output 13 value
     */
    public int servo13Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO13_RAW));
    }

    public static void writeServo13Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO13_RAW, (short) value);
    }

    /**
     * Servo output 14 value
     */
    public int servo14Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO14_RAW));
    }

    public static void writeServo14Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO14_RAW, (short) value);
    }

    /**
     * Servo output 15 value
     */
    public int servo15Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO15_RAW));
    }

    public static void writeServo15Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO15_RAW, (short) value);
    }

    /**
     * Servo output 16 value
     */
    public int servo16Raw() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SERVO16_RAW));
    }

    public static void writeServo16Raw(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SERVO16_RAW, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, int port, int servo1Raw,
            int servo2Raw, int servo3Raw, int servo4Raw, int servo5Raw, int servo6Raw,
            int servo7Raw, int servo8Raw, int servo9Raw, int servo10Raw, int servo11Raw,
            int servo12Raw, int servo13Raw, int servo14Raw, int servo15Raw, int servo16Raw) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_USEC, (int) timeUsec);
        buffer.put(offset + OFF_PORT, (byte) port);
        buffer.putShort(offset + OFF_SERVO1_RAW, (short) servo1Raw);
        buffer.putShort(offset + OFF_SERVO2_RAW, (short) servo2Raw);
        buffer.putShort(offset + OFF_SERVO3_RAW, (short) servo3Raw);
        buffer.putShort(offset + OFF_SERVO4_RAW, (short) servo4Raw);
        buffer.putShort(offset + OFF_SERVO5_RAW, (short) servo5Raw);
        buffer.putShort(offset + OFF_SERVO6_RAW, (short) servo6Raw);
        buffer.putShort(offset + OFF_SERVO7_RAW, (short) servo7Raw);
        buffer.putShort(offset + OFF_SERVO8_RAW, (short) servo8Raw);
        buffer.putShort(offset + OFF_SERVO9_RAW, (short) servo9Raw);
        buffer.putShort(offset + OFF_SERVO10_RAW, (short) servo10Raw);
        buffer.putShort(offset + OFF_SERVO11_RAW, (short) servo11Raw);
        buffer.putShort(offset + OFF_SERVO12_RAW, (short) servo12Raw);
        buffer.putShort(offset + OFF_SERVO13_RAW, (short) servo13Raw);
        buffer.putShort(offset + OFF_SERVO14_RAW, (short) servo14Raw);
        buffer.putShort(offset + OFF_SERVO15_RAW, (short) servo15Raw);
        buffer.putShort(offset + OFF_SERVO16_RAW, (short) servo16Raw);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.port, payload.servo1Raw, payload.servo2Raw, payload.servo3Raw, payload.servo4Raw, payload.servo5Raw, payload.servo6Raw, payload.servo7Raw, payload.servo8Raw, payload.servo9Raw, payload.servo10Raw, payload.servo11Raw, payload.servo12Raw, payload.servo13Raw, payload.servo14Raw, payload.servo15Raw, payload.servo16Raw);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, int port, int servo1Raw, int servo2Raw, int servo3Raw,
            int servo4Raw, int servo5Raw, int servo6Raw, int servo7Raw, int servo8Raw,
            int servo9Raw, int servo10Raw, int servo11Raw, int servo12Raw, int servo13Raw,
            int servo14Raw, int servo15Raw, int servo16Raw) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, port, servo1Raw, servo2Raw, servo3Raw, servo4Raw, servo5Raw, servo6Raw, servo7Raw, servo8Raw, servo9Raw, servo10Raw, servo11Raw, servo12Raw, servo13Raw, servo14Raw, servo15Raw, servo16Raw);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeUsec, int port,
            int servo1Raw, int servo2Raw, int servo3Raw, int servo4Raw, int servo5Raw,
            int servo6Raw, int servo7Raw, int servo8Raw, int servo9Raw, int servo10Raw,
            int servo11Raw, int servo12Raw, int servo13Raw, int servo14Raw, int servo15Raw,
            int servo16Raw) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, port, servo1Raw, servo2Raw, servo3Raw, servo4Raw, servo5Raw, servo6Raw, servo7Raw, servo8Raw, servo9Raw, servo10Raw, servo11Raw, servo12Raw, servo13Raw, servo14Raw, servo15Raw, servo16Raw);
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

        public int port;

        public int servo1Raw;

        public int servo2Raw;

        public int servo3Raw;

        public int servo4Raw;

        public int servo5Raw;

        public int servo6Raw;

        public int servo7Raw;

        public int servo8Raw;

        public int servo9Raw;

        public int servo10Raw;

        public int servo11Raw;

        public int servo12Raw;

        public int servo13Raw;

        public int servo14Raw;

        public int servo15Raw;

        public int servo16Raw;

        public Payload reset() {
            this.timeUsec = 0L;
            this.port = 0;
            this.servo1Raw = 0;
            this.servo2Raw = 0;
            this.servo3Raw = 0;
            this.servo4Raw = 0;
            this.servo5Raw = 0;
            this.servo6Raw = 0;
            this.servo7Raw = 0;
            this.servo8Raw = 0;
            this.servo9Raw = 0;
            this.servo10Raw = 0;
            this.servo11Raw = 0;
            this.servo12Raw = 0;
            this.servo13Raw = 0;
            this.servo14Raw = 0;
            this.servo15Raw = 0;
            this.servo16Raw = 0;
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
