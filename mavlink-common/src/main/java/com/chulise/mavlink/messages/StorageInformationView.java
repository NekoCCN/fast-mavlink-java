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
 * MAVLink Message: STORAGE_INFORMATION (ID: 261)
 * Information about a storage medium. This message is sent in response to a request with MAV_CMD_REQUEST_MESSAGE and whenever the status of the storage changes (STORAGE_STATUS). Use MAV_CMD_REQUEST_MESSAGE.param2 to indicate the index/id of requested storage: 0 for all, 1 for first, 2 for second, etc.
 */
public final class StorageInformationView extends MavlinkView {
    public static final int ID = 261;

    public static final int CRC = 179;

    public static final int LENGTH_V1 = 27;

    public static final int LENGTH_V2 = 61;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_STORAGE_ID = 24;

    private static final int OFF_STORAGE_COUNT = 25;

    private static final int OFF_STATUS = 26;

    private static final int OFF_TOTAL_CAPACITY = 4;

    private static final int OFF_USED_CAPACITY = 8;

    private static final int OFF_AVAILABLE_CAPACITY = 12;

    private static final int OFF_READ_SPEED = 16;

    private static final int OFF_WRITE_SPEED = 20;

    private static final int OFF_TYPE = 27;

    private static final int OFF_NAME = 28;

    private static final int OFF_STORAGE_USAGE = 60;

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
     * Storage ID (1 for first, 2 for second, etc.)
     */
    public int storageId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_STORAGE_ID));
    }

    public static void writeStorageId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_STORAGE_ID, (byte) value);
    }

    /**
     * Number of storage devices
     */
    public int storageCount() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_STORAGE_COUNT));
    }

    public static void writeStorageCount(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_STORAGE_COUNT, (byte) value);
    }

    /**
     * Status of storage
     */
    public int status() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_STATUS));
    }

    public static void writeStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_STATUS, (byte) value);
    }

    /**
     * Total capacity. If storage is not ready (STORAGE_STATUS_READY) value will be ignored.
     */
    public float totalCapacity() {
        return buffer.getFloat(offset + OFF_TOTAL_CAPACITY);
    }

    public static void writeTotalCapacity(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_TOTAL_CAPACITY, value);
    }

    /**
     * Used capacity. If storage is not ready (STORAGE_STATUS_READY) value will be ignored.
     */
    public float usedCapacity() {
        return buffer.getFloat(offset + OFF_USED_CAPACITY);
    }

    public static void writeUsedCapacity(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_USED_CAPACITY, value);
    }

    /**
     * Available storage capacity. If storage is not ready (STORAGE_STATUS_READY) value will be ignored.
     */
    public float availableCapacity() {
        return buffer.getFloat(offset + OFF_AVAILABLE_CAPACITY);
    }

    public static void writeAvailableCapacity(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_AVAILABLE_CAPACITY, value);
    }

    /**
     * Read speed.
     */
    public float readSpeed() {
        return buffer.getFloat(offset + OFF_READ_SPEED);
    }

    public static void writeReadSpeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_READ_SPEED, value);
    }

    /**
     * Write speed.
     */
    public float writeSpeed() {
        return buffer.getFloat(offset + OFF_WRITE_SPEED);
    }

    public static void writeWriteSpeed(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_WRITE_SPEED, value);
    }

    /**
     * Type of storage
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * Textual storage name to be used in UI (microSD 1, Internal Memory, etc.) This is a NULL terminated string. If it is exactly 32 characters long, add a terminating NULL. If this string is empty, the generic type is shown to the user.
     */
    public int name(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NAME + (index * 1)));
    }

    public static void writeName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_NAME + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Flags indicating whether this instance is preferred storage for photos, videos, etc.
     *         Note: Implementations should initially set the flags on the system-default storage id used for saving media (if possible/supported).
     *         This setting can then be overridden using MAV_CMD_SET_STORAGE_USAGE.
     *         If the media usage flags are not set, a GCS may assume storage ID 1 is the default storage for all media types.
     */
    public int storageUsage() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_STORAGE_USAGE));
    }

    public static void writeStorageUsage(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_STORAGE_USAGE, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int storageId,
            int storageCount, int status, float totalCapacity, float usedCapacity,
            float availableCapacity, float readSpeed, float writeSpeed, int type, byte[] name,
            int storageUsage) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.put(offset + OFF_STORAGE_ID, (byte) storageId);
        buffer.put(offset + OFF_STORAGE_COUNT, (byte) storageCount);
        buffer.put(offset + OFF_STATUS, (byte) status);
        buffer.putFloat(offset + OFF_TOTAL_CAPACITY, totalCapacity);
        buffer.putFloat(offset + OFF_USED_CAPACITY, usedCapacity);
        buffer.putFloat(offset + OFF_AVAILABLE_CAPACITY, availableCapacity);
        buffer.putFloat(offset + OFF_READ_SPEED, readSpeed);
        buffer.putFloat(offset + OFF_WRITE_SPEED, writeSpeed);
        buffer.put(offset + OFF_TYPE, (byte) type);
        int limit_name = Math.min(name.length, 32);
        ByteBuffer dst_name = buffer.duplicate();
        dst_name.position(offset + OFF_NAME);
        dst_name.put(name, 0, limit_name);
        buffer.put(offset + OFF_STORAGE_USAGE, (byte) storageUsage);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.storageId, payload.storageCount, payload.status, payload.totalCapacity, payload.usedCapacity, payload.availableCapacity, payload.readSpeed, payload.writeSpeed, payload.type, payload.name, payload.storageUsage);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int storageId, int storageCount, int status,
            float totalCapacity, float usedCapacity, float availableCapacity, float readSpeed,
            float writeSpeed, int type, byte[] name, int storageUsage) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, storageId, storageCount, status, totalCapacity, usedCapacity, availableCapacity, readSpeed, writeSpeed, type, name, storageUsage);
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
            int storageId, int storageCount, int status, float totalCapacity, float usedCapacity,
            float availableCapacity, float readSpeed, float writeSpeed, int type, byte[] name,
            int storageUsage) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, storageId, storageCount, status, totalCapacity, usedCapacity, availableCapacity, readSpeed, writeSpeed, type, name, storageUsage);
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

        public int storageId;

        public int storageCount;

        public int status;

        public float totalCapacity;

        public float usedCapacity;

        public float availableCapacity;

        public float readSpeed;

        public float writeSpeed;

        public int type;

        public byte[] name;

        public int storageUsage;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.storageId = 0;
            this.storageCount = 0;
            this.status = 0;
            this.totalCapacity = 0f;
            this.usedCapacity = 0f;
            this.availableCapacity = 0f;
            this.readSpeed = 0f;
            this.writeSpeed = 0f;
            this.type = 0;
            this.name = null;
            this.storageUsage = 0;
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
