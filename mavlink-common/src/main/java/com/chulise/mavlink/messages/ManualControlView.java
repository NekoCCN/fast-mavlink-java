package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Override;
import java.lang.Short;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: MANUAL_CONTROL (ID: 69)
 * Manual (joystick) control message.
 *         This message represents movement axes and button using standard joystick axes nomenclature. Unused axes can be disabled and buttons states are transmitted as individual on/off bits of a bitmask. For more information see https://mavlink.io/en/manual_control.html
 */
public final class ManualControlView extends MavlinkView {
    public static final int ID = 69;

    public static final int CRC = 243;

    public static final int LENGTH_V1 = 11;

    public static final int LENGTH_V2 = 30;

    private static final int OFF_TARGET = 10;

    private static final int OFF_X = 0;

    private static final int OFF_Y = 2;

    private static final int OFF_Z = 4;

    private static final int OFF_R = 6;

    private static final int OFF_BUTTONS = 8;

    private static final int OFF_BUTTONS2 = 11;

    private static final int OFF_ENABLED_EXTENSIONS = 13;

    private static final int OFF_S = 14;

    private static final int OFF_T = 16;

    private static final int OFF_AUX1 = 18;

    private static final int OFF_AUX2 = 20;

    private static final int OFF_AUX3 = 22;

    private static final int OFF_AUX4 = 24;

    private static final int OFF_AUX5 = 26;

    private static final int OFF_AUX6 = 28;

    /**
     * The system to be controlled.
     */
    public int target() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET));
    }

    public static void writeTarget(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET, (byte) value);
    }

    /**
     * X-axis, normalized to the range [-1000,1000]. A value of INT16_MAX indicates that this axis is invalid. Generally corresponds to forward(1000)-backward(-1000) movement on a joystick and the pitch of a vehicle.
     */
    public short x() {
        return buffer.getShort(offset + OFF_X);
    }

    public static void writeX(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_X, (short) value);
    }

    /**
     * Y-axis, normalized to the range [-1000,1000]. A value of INT16_MAX indicates that this axis is invalid. Generally corresponds to left(-1000)-right(1000) movement on a joystick and the roll of a vehicle.
     */
    public short y() {
        return buffer.getShort(offset + OFF_Y);
    }

    public static void writeY(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_Y, (short) value);
    }

    /**
     * Z-axis, normalized to the range [-1000,1000]. A value of INT16_MAX indicates that this axis is invalid. Generally corresponds to a separate slider movement with maximum being 1000 and minimum being -1000 on a joystick and the thrust of a vehicle. Positive values are positive thrust, negative values are negative thrust.
     */
    public short z() {
        return buffer.getShort(offset + OFF_Z);
    }

    public static void writeZ(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_Z, (short) value);
    }

    /**
     * R-axis, normalized to the range [-1000,1000]. A value of INT16_MAX indicates that this axis is invalid. Generally corresponds to a twisting of the joystick, with clockwise being 1000 and counter-clockwise being -1000, and the yaw of a vehicle.
     */
    public short r() {
        return buffer.getShort(offset + OFF_R);
    }

    public static void writeR(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_R, (short) value);
    }

    /**
     * A bitfield corresponding to the joystick buttons' 0-15 current state, 1 for pressed, 0 for released. The lowest bit corresponds to Button 1.
     */
    public int buttons() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_BUTTONS));
    }

    public static void writeButtons(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_BUTTONS, (short) value);
    }

    /**
     * A bitfield corresponding to the joystick buttons' 16-31 current state, 1 for pressed, 0 for released. The lowest bit corresponds to Button 16.
     */
    public int buttons2() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_BUTTONS2));
    }

    public static void writeButtons2(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_BUTTONS2, (short) value);
    }

    /**
     * Set bits to 1 to indicate which of the following extension fields contain valid data: bit 0: pitch, bit 1: roll, bit 2: aux1, bit 3: aux2, bit 4: aux3, bit 5: aux4, bit 6: aux5, bit 7: aux6
     */
    public int enabledExtensions() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ENABLED_EXTENSIONS));
    }

    public static void writeEnabledExtensions(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ENABLED_EXTENSIONS, (byte) value);
    }

    /**
     * Pitch-only-axis, normalized to the range [-1000,1000]. Generally corresponds to pitch on vehicles with additional degrees of freedom. Valid if bit 0 of enabled_extensions field is set. Set to 0 if invalid.
     */
    public short s() {
        return buffer.getShort(offset + OFF_S);
    }

    public static void writeS(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_S, (short) value);
    }

    /**
     * Roll-only-axis, normalized to the range [-1000,1000]. Generally corresponds to roll on vehicles with additional degrees of freedom. Valid if bit 1 of enabled_extensions field is set. Set to 0 if invalid.
     */
    public short t() {
        return buffer.getShort(offset + OFF_T);
    }

    public static void writeT(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_T, (short) value);
    }

    /**
     * Aux continuous input field 1. Normalized in the range [-1000,1000]. Purpose defined by recipient. Valid data if bit 2 of enabled_extensions field is set. 0 if bit 2 is unset.
     */
    public short aux1() {
        return buffer.getShort(offset + OFF_AUX1);
    }

    public static void writeAux1(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_AUX1, (short) value);
    }

    /**
     * Aux continuous input field 2. Normalized in the range [-1000,1000]. Purpose defined by recipient. Valid data if bit 3 of enabled_extensions field is set. 0 if bit 3 is unset.
     */
    public short aux2() {
        return buffer.getShort(offset + OFF_AUX2);
    }

    public static void writeAux2(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_AUX2, (short) value);
    }

    /**
     * Aux continuous input field 3. Normalized in the range [-1000,1000]. Purpose defined by recipient. Valid data if bit 4 of enabled_extensions field is set. 0 if bit 4 is unset.
     */
    public short aux3() {
        return buffer.getShort(offset + OFF_AUX3);
    }

    public static void writeAux3(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_AUX3, (short) value);
    }

    /**
     * Aux continuous input field 4. Normalized in the range [-1000,1000]. Purpose defined by recipient. Valid data if bit 5 of enabled_extensions field is set. 0 if bit 5 is unset.
     */
    public short aux4() {
        return buffer.getShort(offset + OFF_AUX4);
    }

    public static void writeAux4(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_AUX4, (short) value);
    }

    /**
     * Aux continuous input field 5. Normalized in the range [-1000,1000]. Purpose defined by recipient. Valid data if bit 6 of enabled_extensions field is set. 0 if bit 6 is unset.
     */
    public short aux5() {
        return buffer.getShort(offset + OFF_AUX5);
    }

    public static void writeAux5(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_AUX5, (short) value);
    }

    /**
     * Aux continuous input field 6. Normalized in the range [-1000,1000]. Purpose defined by recipient. Valid data if bit 7 of enabled_extensions field is set. 0 if bit 7 is unset.
     */
    public short aux6() {
        return buffer.getShort(offset + OFF_AUX6);
    }

    public static void writeAux6(ByteBuffer buffer, int offset, short value) {
        buffer.putShort(offset + OFF_AUX6, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, int target, short x, short y, short z,
            short r, int buttons, int buttons2, int enabledExtensions, short s, short t, short aux1,
            short aux2, short aux3, short aux4, short aux5, short aux6) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET, (byte) target);
        buffer.putShort(offset + OFF_X, (short) x);
        buffer.putShort(offset + OFF_Y, (short) y);
        buffer.putShort(offset + OFF_Z, (short) z);
        buffer.putShort(offset + OFF_R, (short) r);
        buffer.putShort(offset + OFF_BUTTONS, (short) buttons);
        buffer.putShort(offset + OFF_BUTTONS2, (short) buttons2);
        buffer.put(offset + OFF_ENABLED_EXTENSIONS, (byte) enabledExtensions);
        buffer.putShort(offset + OFF_S, (short) s);
        buffer.putShort(offset + OFF_T, (short) t);
        buffer.putShort(offset + OFF_AUX1, (short) aux1);
        buffer.putShort(offset + OFF_AUX2, (short) aux2);
        buffer.putShort(offset + OFF_AUX3, (short) aux3);
        buffer.putShort(offset + OFF_AUX4, (short) aux4);
        buffer.putShort(offset + OFF_AUX5, (short) aux5);
        buffer.putShort(offset + OFF_AUX6, (short) aux6);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.target, payload.x, payload.y, payload.z, payload.r, payload.buttons, payload.buttons2, payload.enabledExtensions, payload.s, payload.t, payload.aux1, payload.aux2, payload.aux3, payload.aux4, payload.aux5, payload.aux6);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int target, short x, short y, short z, short r, int buttons,
            int buttons2, int enabledExtensions, short s, short t, short aux1, short aux2,
            short aux3, short aux4, short aux5, short aux6) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, target, x, y, z, r, buttons, buttons2, enabledExtensions, s, t, aux1, aux2, aux3, aux4, aux5, aux6);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int target, short x,
            short y, short z, short r, int buttons, int buttons2, int enabledExtensions, short s,
            short t, short aux1, short aux2, short aux3, short aux4, short aux5, short aux6) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, target, x, y, z, r, buttons, buttons2, enabledExtensions, s, t, aux1, aux2, aux3, aux4, aux5, aux6);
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
        public int target;

        public short x;

        public short y;

        public short z;

        public short r;

        public int buttons;

        public int buttons2;

        public int enabledExtensions;

        public short s;

        public short t;

        public short aux1;

        public short aux2;

        public short aux3;

        public short aux4;

        public short aux5;

        public short aux6;

        public Payload reset() {
            this.target = 0;
            this.x = (short) 0;
            this.y = (short) 0;
            this.z = (short) 0;
            this.r = (short) 0;
            this.buttons = 0;
            this.buttons2 = 0;
            this.enabledExtensions = 0;
            this.s = (short) 0;
            this.t = (short) 0;
            this.aux1 = (short) 0;
            this.aux2 = (short) 0;
            this.aux3 = (short) 0;
            this.aux4 = (short) 0;
            this.aux5 = (short) 0;
            this.aux6 = (short) 0;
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
