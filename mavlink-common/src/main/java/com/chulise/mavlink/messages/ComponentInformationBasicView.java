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
 * MAVLink Message: COMPONENT_INFORMATION_BASIC (ID: 396)
 * Basic component information data. Should be requested using MAV_CMD_REQUEST_MESSAGE on startup, or when required.
 */
public final class ComponentInformationBasicView extends MavlinkView {
    public static final int ID = 396;

    public static final int CRC = 50;

    public static final int LENGTH_V1 = 160;

    public static final int LENGTH_V2 = 160;

    private static final int OFF_TIME_BOOT_MS = 8;

    private static final int OFF_CAPABILITIES = 0;

    private static final int OFF_TIME_MANUFACTURE_S = 12;

    private static final int OFF_VENDOR_NAME = 16;

    private static final int OFF_MODEL_NAME = 48;

    private static final int OFF_SOFTWARE_VERSION = 80;

    private static final int OFF_HARDWARE_VERSION = 104;

    private static final int OFF_SERIAL_NUMBER = 128;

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
     * Component capability flags
     */
    public long capabilities() {
        return buffer.getLong(offset + OFF_CAPABILITIES);
    }

    public static void writeCapabilities(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_CAPABILITIES, value);
    }

    /**
     * Date of manufacture as a UNIX Epoch time (since 1.1.1970) in seconds.
     */
    public long timeManufactureS() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIME_MANUFACTURE_S));
    }

    public static void writeTimeManufactureS(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIME_MANUFACTURE_S, (int) value);
    }

    /**
     * Name of the component vendor. Needs to be zero terminated. The field is optional and can be empty/all zeros.
     */
    public int vendorName(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_VENDOR_NAME + (index * 1)));
    }

    public static void writeVendorName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_VENDOR_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeVendorName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_VENDOR_NAME + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Name of the component model. Needs to be zero terminated. The field is optional and can be empty/all zeros.
     */
    public int modelName(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MODEL_NAME + (index * 1)));
    }

    public static void writeModelName(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_MODEL_NAME);
        dst.put(values, 0, limit);
    }

    public static void writeModelName(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_MODEL_NAME + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Software version. The recommended format is SEMVER: 'major.minor.patch'  (any format may be used). The field must be zero terminated if it has a value. The field is optional and can be empty/all zeros.
     */
    public int softwareVersion(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SOFTWARE_VERSION + (index * 1)));
    }

    public static void writeSoftwareVersion(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 24);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SOFTWARE_VERSION);
        dst.put(values, 0, limit);
    }

    public static void writeSoftwareVersion(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_SOFTWARE_VERSION + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Hardware version. The recommended format is SEMVER: 'major.minor.patch'  (any format may be used). The field must be zero terminated if it has a value. The field is optional and can be empty/all zeros.
     */
    public int hardwareVersion(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_HARDWARE_VERSION + (index * 1)));
    }

    public static void writeHardwareVersion(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 24);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_HARDWARE_VERSION);
        dst.put(values, 0, limit);
    }

    public static void writeHardwareVersion(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_HARDWARE_VERSION + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Hardware serial number. The field must be zero terminated if it has a value. The field is optional and can be empty/all zeros.
     */
    public int serialNumber(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SERIAL_NUMBER + (index * 1)));
    }

    public static void writeSerialNumber(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SERIAL_NUMBER);
        dst.put(values, 0, limit);
    }

    public static void writeSerialNumber(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_SERIAL_NUMBER + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, long capabilities,
            long timeManufactureS, byte[] vendorName, byte[] modelName, byte[] softwareVersion,
            byte[] hardwareVersion, byte[] serialNumber) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putLong(offset + OFF_CAPABILITIES, capabilities);
        buffer.putInt(offset + OFF_TIME_MANUFACTURE_S, (int) timeManufactureS);
        int limit_vendorName = Math.min(vendorName.length, 32);
        ByteBuffer dst_vendorName = buffer.duplicate();
        dst_vendorName.position(offset + OFF_VENDOR_NAME);
        dst_vendorName.put(vendorName, 0, limit_vendorName);
        int limit_modelName = Math.min(modelName.length, 32);
        ByteBuffer dst_modelName = buffer.duplicate();
        dst_modelName.position(offset + OFF_MODEL_NAME);
        dst_modelName.put(modelName, 0, limit_modelName);
        int limit_softwareVersion = Math.min(softwareVersion.length, 24);
        ByteBuffer dst_softwareVersion = buffer.duplicate();
        dst_softwareVersion.position(offset + OFF_SOFTWARE_VERSION);
        dst_softwareVersion.put(softwareVersion, 0, limit_softwareVersion);
        int limit_hardwareVersion = Math.min(hardwareVersion.length, 24);
        ByteBuffer dst_hardwareVersion = buffer.duplicate();
        dst_hardwareVersion.position(offset + OFF_HARDWARE_VERSION);
        dst_hardwareVersion.put(hardwareVersion, 0, limit_hardwareVersion);
        int limit_serialNumber = Math.min(serialNumber.length, 32);
        ByteBuffer dst_serialNumber = buffer.duplicate();
        dst_serialNumber.position(offset + OFF_SERIAL_NUMBER);
        dst_serialNumber.put(serialNumber, 0, limit_serialNumber);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.capabilities, payload.timeManufactureS, payload.vendorName, payload.modelName, payload.softwareVersion, payload.hardwareVersion, payload.serialNumber);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, long capabilities, long timeManufactureS,
            byte[] vendorName, byte[] modelName, byte[] softwareVersion, byte[] hardwareVersion,
            byte[] serialNumber) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, capabilities, timeManufactureS, vendorName, modelName, softwareVersion, hardwareVersion, serialNumber);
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
            long capabilities, long timeManufactureS, byte[] vendorName, byte[] modelName,
            byte[] softwareVersion, byte[] hardwareVersion, byte[] serialNumber) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, capabilities, timeManufactureS, vendorName, modelName, softwareVersion, hardwareVersion, serialNumber);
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

        public long capabilities;

        public long timeManufactureS;

        public byte[] vendorName;

        public byte[] modelName;

        public byte[] softwareVersion;

        public byte[] hardwareVersion;

        public byte[] serialNumber;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.capabilities = 0L;
            this.timeManufactureS = 0L;
            this.vendorName = null;
            this.modelName = null;
            this.softwareVersion = null;
            this.hardwareVersion = null;
            this.serialNumber = null;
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
