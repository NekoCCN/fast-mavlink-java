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
 * MAVLink Message: SERIAL_CONTROL (ID: 126)
 * Control a serial port. This can be used for raw access to an onboard serial peripheral such as a GPS or telemetry radio. It is designed to make it possible to update the devices firmware via MAVLink messages or change the devices settings. A message with zero bytes can be used to change just the baudrate.
 */
public final class SerialControlView extends MavlinkView {
    public static final int ID = 126;

    public static final int CRC = 220;

    public static final int LENGTH_V1 = 79;

    public static final int LENGTH_V2 = 81;

    private static final int OFF_DEVICE = 6;

    private static final int OFF_FLAGS = 7;

    private static final int OFF_TIMEOUT = 4;

    private static final int OFF_BAUDRATE = 0;

    private static final int OFF_COUNT = 8;

    private static final int OFF_DATA = 9;

    private static final int OFF_TARGET_SYSTEM = 79;

    private static final int OFF_TARGET_COMPONENT = 80;

    /**
     * Serial control device type.
     */
    public int device() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DEVICE));
    }

    public static void writeDevice(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_DEVICE, (byte) value);
    }

    /**
     * Bitmap of serial control flags.
     */
    public int flags() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FLAGS));
    }

    public static void writeFlags(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FLAGS, (byte) value);
    }

    /**
     * Timeout for reply data
     */
    public int timeout() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_TIMEOUT));
    }

    public static void writeTimeout(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_TIMEOUT, (short) value);
    }

    /**
     * Baudrate of transfer. Zero means no change.
     */
    public long baudrate() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_BAUDRATE));
    }

    public static void writeBaudrate(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_BAUDRATE, (int) value);
    }

    /**
     * how many bytes in this transfer
     */
    public int count() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_COUNT));
    }

    public static void writeCount(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_COUNT, (byte) value);
    }

    /**
     * serial data
     */
    public int data(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DATA + (index * 1)));
    }

    public static void writeData(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 70);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_DATA);
        dst.put(values, 0, limit);
    }

    public static void writeData(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_DATA + (index * 1);
        buffer.put(addr, (byte) value);
    }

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
    public static int pack(ByteBuffer buffer, int offset, int device, int flags, int timeout,
            long baudrate, int count, byte[] data, int targetSystem, int targetComponent) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_DEVICE, (byte) device);
        buffer.put(offset + OFF_FLAGS, (byte) flags);
        buffer.putShort(offset + OFF_TIMEOUT, (short) timeout);
        buffer.putInt(offset + OFF_BAUDRATE, (int) baudrate);
        buffer.put(offset + OFF_COUNT, (byte) count);
        int limit_data = Math.min(data.length, 70);
        ByteBuffer dst_data = buffer.duplicate();
        dst_data.position(offset + OFF_DATA);
        dst_data.put(data, 0, limit_data);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.device, payload.flags, payload.timeout, payload.baudrate, payload.count, payload.data, payload.targetSystem, payload.targetComponent);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int device, int flags, int timeout, long baudrate, int count,
            byte[] data, int targetSystem, int targetComponent) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, device, flags, timeout, baudrate, count, data, targetSystem, targetComponent);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int device, int flags,
            int timeout, long baudrate, int count, byte[] data, int targetSystem,
            int targetComponent) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, device, flags, timeout, baudrate, count, data, targetSystem, targetComponent);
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
        public int device;

        public int flags;

        public int timeout;

        public long baudrate;

        public int count;

        public byte[] data;

        public int targetSystem;

        public int targetComponent;

        public Payload reset() {
            this.device = 0;
            this.flags = 0;
            this.timeout = 0;
            this.baudrate = 0L;
            this.count = 0;
            this.data = null;
            this.targetSystem = 0;
            this.targetComponent = 0;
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
