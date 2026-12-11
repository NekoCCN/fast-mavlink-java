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
 * MAVLink Message: SAFETY_SET_ALLOWED_AREA (ID: 54)
 * Set a safety zone (volume), which is defined by two corners of a cube. This message can be used to tell the MAV which setpoints/waypoints to accept and which to reject. Safety areas are often enforced by national or competition regulations.
 */
public final class SafetySetAllowedAreaView extends MavlinkView {
    public static final int ID = 54;

    public static final int CRC = 15;

    public static final int LENGTH_V1 = 27;

    public static final int LENGTH_V2 = 27;

    private static final int OFF_TARGET_SYSTEM = 24;

    private static final int OFF_TARGET_COMPONENT = 25;

    private static final int OFF_FRAME = 26;

    private static final int OFF_P1X = 0;

    private static final int OFF_P1Y = 4;

    private static final int OFF_P1Z = 8;

    private static final int OFF_P2X = 12;

    private static final int OFF_P2Y = 16;

    private static final int OFF_P2Z = 20;

    /**
     * System ID
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component ID
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * Coordinate frame. Can be either global, GPS, right-handed with Z axis up or local, right handed, Z axis down.
     */
    public int frame() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FRAME));
    }

    public static void writeFrame(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FRAME, (byte) value);
    }

    /**
     * x position 1 / Latitude 1
     */
    public float p1x() {
        return buffer.getFloat(offset + OFF_P1X);
    }

    public static void writeP1x(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_P1X, value);
    }

    /**
     * y position 1 / Longitude 1
     */
    public float p1y() {
        return buffer.getFloat(offset + OFF_P1Y);
    }

    public static void writeP1y(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_P1Y, value);
    }

    /**
     * z position 1 / Altitude 1
     */
    public float p1z() {
        return buffer.getFloat(offset + OFF_P1Z);
    }

    public static void writeP1z(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_P1Z, value);
    }

    /**
     * x position 2 / Latitude 2
     */
    public float p2x() {
        return buffer.getFloat(offset + OFF_P2X);
    }

    public static void writeP2x(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_P2X, value);
    }

    /**
     * y position 2 / Longitude 2
     */
    public float p2y() {
        return buffer.getFloat(offset + OFF_P2Y);
    }

    public static void writeP2y(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_P2Y, value);
    }

    /**
     * z position 2 / Altitude 2
     */
    public float p2z() {
        return buffer.getFloat(offset + OFF_P2Z);
    }

    public static void writeP2z(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_P2Z, value);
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
    public static int pack(ByteBuffer buffer, int offset, int targetSystem, int targetComponent,
            int frame, float p1x, float p1y, float p1z, float p2x, float p2y, float p2z) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.put(offset + OFF_FRAME, (byte) frame);
        buffer.putFloat(offset + OFF_P1X, p1x);
        buffer.putFloat(offset + OFF_P1Y, p1y);
        buffer.putFloat(offset + OFF_P1Z, p1z);
        buffer.putFloat(offset + OFF_P2X, p2x);
        buffer.putFloat(offset + OFF_P2Y, p2y);
        buffer.putFloat(offset + OFF_P2Z, p2z);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.frame, payload.p1x, payload.p1y, payload.p1z, payload.p2x, payload.p2y, payload.p2z);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, int frame, float p1x, float p1y,
            float p1z, float p2x, float p2y, float p2z) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, frame, p1x, p1y, p1z, p2x, p2y, p2z);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int targetSystem,
            int targetComponent, int frame, float p1x, float p1y, float p1z, float p2x, float p2y,
            float p2z) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, frame, p1x, p1y, p1z, p2x, p2y, p2z);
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
        public int targetSystem;

        public int targetComponent;

        public int frame;

        public float p1x;

        public float p1y;

        public float p1z;

        public float p2x;

        public float p2y;

        public float p2z;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.frame = 0;
            this.p1x = 0f;
            this.p1y = 0f;
            this.p1z = 0f;
            this.p2x = 0f;
            this.p2y = 0f;
            this.p2z = 0f;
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
