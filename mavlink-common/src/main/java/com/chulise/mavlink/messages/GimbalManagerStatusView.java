package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Byte;
import java.lang.Integer;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: GIMBAL_MANAGER_STATUS (ID: 281)
 * Current status about a high level gimbal manager. This message should be broadcast at a low regular rate (e.g. 5Hz).
 */
public final class GimbalManagerStatusView extends MavlinkView {
    public static final int ID = 281;

    public static final int CRC = 48;

    public static final int LENGTH_V1 = 13;

    public static final int LENGTH_V2 = 13;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_FLAGS = 4;

    private static final int OFF_GIMBAL_DEVICE_ID = 8;

    private static final int OFF_PRIMARY_CONTROL_SYSID = 9;

    private static final int OFF_PRIMARY_CONTROL_COMPID = 10;

    private static final int OFF_SECONDARY_CONTROL_SYSID = 11;

    private static final int OFF_SECONDARY_CONTROL_COMPID = 12;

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
     * High level gimbal manager flags currently applied.
     */
    public long flags() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FLAGS));
    }

    public static void writeFlags(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FLAGS, (int) value);
    }

    /**
     * Gimbal device ID that this gimbal manager is responsible for. Component ID of gimbal device (or 1-6 for non-MAVLink gimbal).
     */
    public int gimbalDeviceId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GIMBAL_DEVICE_ID));
    }

    public static void writeGimbalDeviceId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) value);
    }

    /**
     * System ID of MAVLink component with primary control, 0 for none.
     */
    public int primaryControlSysid() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PRIMARY_CONTROL_SYSID));
    }

    public static void writePrimaryControlSysid(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PRIMARY_CONTROL_SYSID, (byte) value);
    }

    /**
     * Component ID of MAVLink component with primary control, 0 for none.
     */
    public int primaryControlCompid() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PRIMARY_CONTROL_COMPID));
    }

    public static void writePrimaryControlCompid(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_PRIMARY_CONTROL_COMPID, (byte) value);
    }

    /**
     * System ID of MAVLink component with secondary control, 0 for none.
     */
    public int secondaryControlSysid() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SECONDARY_CONTROL_SYSID));
    }

    public static void writeSecondaryControlSysid(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SECONDARY_CONTROL_SYSID, (byte) value);
    }

    /**
     * Component ID of MAVLink component with secondary control, 0 for none.
     */
    public int secondaryControlCompid() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SECONDARY_CONTROL_COMPID));
    }

    public static void writeSecondaryControlCompid(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SECONDARY_CONTROL_COMPID, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, long flags,
            int gimbalDeviceId, int primaryControlSysid, int primaryControlCompid,
            int secondaryControlSysid, int secondaryControlCompid) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putInt(offset + OFF_FLAGS, (int) flags);
        buffer.put(offset + OFF_GIMBAL_DEVICE_ID, (byte) gimbalDeviceId);
        buffer.put(offset + OFF_PRIMARY_CONTROL_SYSID, (byte) primaryControlSysid);
        buffer.put(offset + OFF_PRIMARY_CONTROL_COMPID, (byte) primaryControlCompid);
        buffer.put(offset + OFF_SECONDARY_CONTROL_SYSID, (byte) secondaryControlSysid);
        buffer.put(offset + OFF_SECONDARY_CONTROL_COMPID, (byte) secondaryControlCompid);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.flags, payload.gimbalDeviceId, payload.primaryControlSysid, payload.primaryControlCompid, payload.secondaryControlSysid, payload.secondaryControlCompid);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, long flags, int gimbalDeviceId, int primaryControlSysid,
            int primaryControlCompid, int secondaryControlSysid, int secondaryControlCompid) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, flags, gimbalDeviceId, primaryControlSysid, primaryControlCompid, secondaryControlSysid, secondaryControlCompid);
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
            long flags, int gimbalDeviceId, int primaryControlSysid, int primaryControlCompid,
            int secondaryControlSysid, int secondaryControlCompid) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, flags, gimbalDeviceId, primaryControlSysid, primaryControlCompid, secondaryControlSysid, secondaryControlCompid);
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

        public long flags;

        public int gimbalDeviceId;

        public int primaryControlSysid;

        public int primaryControlCompid;

        public int secondaryControlSysid;

        public int secondaryControlCompid;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.flags = 0L;
            this.gimbalDeviceId = 0;
            this.primaryControlSysid = 0;
            this.primaryControlCompid = 0;
            this.secondaryControlSysid = 0;
            this.secondaryControlCompid = 0;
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
