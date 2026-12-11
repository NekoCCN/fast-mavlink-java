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
 * MAVLink Message: COMPONENT_INFORMATION (ID: 395)
 * Component information message, which may be requested using MAV_CMD_REQUEST_MESSAGE.
 */
public final class ComponentInformationView extends MavlinkView {
    public static final int ID = 395;

    public static final int CRC = 0;

    public static final int LENGTH_V1 = 212;

    public static final int LENGTH_V2 = 212;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_GENERAL_METADATA_FILE_CRC = 4;

    private static final int OFF_GENERAL_METADATA_URI = 12;

    private static final int OFF_PERIPHERALS_METADATA_FILE_CRC = 8;

    private static final int OFF_PERIPHERALS_METADATA_URI = 112;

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
     * CRC32 of the general metadata file (general_metadata_uri).
     */
    public long generalMetadataFileCrc() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_GENERAL_METADATA_FILE_CRC));
    }

    public static void writeGeneralMetadataFileCrc(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_GENERAL_METADATA_FILE_CRC, (int) value);
    }

    /**
     * MAVLink FTP URI for the general metadata file (COMP_METADATA_TYPE_GENERAL), which may be compressed with xz. The file contains general component metadata, and may contain URI links for additional metadata (see COMP_METADATA_TYPE). The information is static from boot, and may be generated at compile time. The string needs to be zero terminated.
     */
    public int generalMetadataUri(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GENERAL_METADATA_URI + (index * 1)));
    }

    public static void writeGeneralMetadataUri(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 100);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_GENERAL_METADATA_URI);
        dst.put(values, 0, limit);
    }

    public static void writeGeneralMetadataUri(ByteBuffer buffer, int offset, int index,
            byte value) {
        int addr = offset + OFF_GENERAL_METADATA_URI + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * CRC32 of peripherals metadata file (peripherals_metadata_uri).
     */
    public long peripheralsMetadataFileCrc() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_PERIPHERALS_METADATA_FILE_CRC));
    }

    public static void writePeripheralsMetadataFileCrc(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_PERIPHERALS_METADATA_FILE_CRC, (int) value);
    }

    /**
     * (Optional) MAVLink FTP URI for the peripherals metadata file (COMP_METADATA_TYPE_PERIPHERALS), which may be compressed with xz. This contains data about "attached components" such as UAVCAN nodes. The peripherals are in a separate file because the information must be generated dynamically at runtime. The string needs to be zero terminated.
     */
    public int peripheralsMetadataUri(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PERIPHERALS_METADATA_URI + (index * 1)));
    }

    public static void writePeripheralsMetadataUri(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 100);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_PERIPHERALS_METADATA_URI);
        dst.put(values, 0, limit);
    }

    public static void writePeripheralsMetadataUri(ByteBuffer buffer, int offset, int index,
            byte value) {
        int addr = offset + OFF_PERIPHERALS_METADATA_URI + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs,
            long generalMetadataFileCrc, byte[] generalMetadataUri, long peripheralsMetadataFileCrc,
            byte[] peripheralsMetadataUri) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.putInt(offset + OFF_GENERAL_METADATA_FILE_CRC, (int) generalMetadataFileCrc);
        int limit_generalMetadataUri = Math.min(generalMetadataUri.length, 100);
        ByteBuffer dst_generalMetadataUri = buffer.duplicate();
        dst_generalMetadataUri.position(offset + OFF_GENERAL_METADATA_URI);
        dst_generalMetadataUri.put(generalMetadataUri, 0, limit_generalMetadataUri);
        buffer.putInt(offset + OFF_PERIPHERALS_METADATA_FILE_CRC, (int) peripheralsMetadataFileCrc);
        int limit_peripheralsMetadataUri = Math.min(peripheralsMetadataUri.length, 100);
        ByteBuffer dst_peripheralsMetadataUri = buffer.duplicate();
        dst_peripheralsMetadataUri.position(offset + OFF_PERIPHERALS_METADATA_URI);
        dst_peripheralsMetadataUri.put(peripheralsMetadataUri, 0, limit_peripheralsMetadataUri);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.generalMetadataFileCrc, payload.generalMetadataUri, payload.peripheralsMetadataFileCrc, payload.peripheralsMetadataUri);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, long generalMetadataFileCrc, byte[] generalMetadataUri,
            long peripheralsMetadataFileCrc, byte[] peripheralsMetadataUri) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, generalMetadataFileCrc, generalMetadataUri, peripheralsMetadataFileCrc, peripheralsMetadataUri);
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
            long generalMetadataFileCrc, byte[] generalMetadataUri, long peripheralsMetadataFileCrc,
            byte[] peripheralsMetadataUri) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, generalMetadataFileCrc, generalMetadataUri, peripheralsMetadataFileCrc, peripheralsMetadataUri);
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

        public long generalMetadataFileCrc;

        public byte[] generalMetadataUri;

        public long peripheralsMetadataFileCrc;

        public byte[] peripheralsMetadataUri;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.generalMetadataFileCrc = 0L;
            this.generalMetadataUri = null;
            this.peripheralsMetadataFileCrc = 0L;
            this.peripheralsMetadataUri = null;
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
