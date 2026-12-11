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
 * MAVLink Message: PLAY_TUNE (ID: 258)
 * Control vehicle tone generation (buzzer).
 */
public final class PlayTuneView extends MavlinkView {
    public static final int ID = 258;

    public static final int CRC = 187;

    public static final int LENGTH_V1 = 32;

    public static final int LENGTH_V2 = 232;

    private static final int OFF_TARGET_SYSTEM = 0;

    private static final int OFF_TARGET_COMPONENT = 1;

    private static final int OFF_TUNE = 2;

    private static final int OFF_TUNE2 = 32;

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
     * tune in board specific format
     */
    public int tune(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TUNE + (index * 1)));
    }

    public static void writeTune(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 30);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_TUNE);
        dst.put(values, 0, limit);
    }

    public static void writeTune(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_TUNE + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * tune extension (appended to tune)
     */
    public int tune2(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TUNE2 + (index * 1)));
    }

    public static void writeTune2(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 200);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_TUNE2);
        dst.put(values, 0, limit);
    }

    public static void writeTune2(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_TUNE2 + (index * 1);
        buffer.put(addr, (byte) value);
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
            byte[] tune, byte[] tune2) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        int limit_tune = Math.min(tune.length, 30);
        ByteBuffer dst_tune = buffer.duplicate();
        dst_tune.position(offset + OFF_TUNE);
        dst_tune.put(tune, 0, limit_tune);
        int limit_tune2 = Math.min(tune2.length, 200);
        ByteBuffer dst_tune2 = buffer.duplicate();
        dst_tune2.position(offset + OFF_TUNE2);
        dst_tune2.put(tune2, 0, limit_tune2);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.tune, payload.tune2);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, byte[] tune, byte[] tune2) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, tune, tune2);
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
            int targetComponent, byte[] tune, byte[] tune2) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, tune, tune2);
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

        public byte[] tune;

        public byte[] tune2;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.tune = null;
            this.tune2 = null;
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
