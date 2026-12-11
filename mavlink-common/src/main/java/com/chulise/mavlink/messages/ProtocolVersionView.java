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
 * MAVLink Message: PROTOCOL_VERSION (ID: 300)
 * Version and capability of protocol version. This message can be requested with MAV_CMD_REQUEST_MESSAGE and is used as part of the handshaking to establish which MAVLink version should be used on the network. Every node should respond to a request for PROTOCOL_VERSION to enable the handshaking. Library implementers should consider adding this into the default decoding state machine to allow the protocol core to respond directly.
 */
public final class ProtocolVersionView extends MavlinkView {
    public static final int ID = 300;

    public static final int CRC = 217;

    public static final int LENGTH_V1 = 22;

    public static final int LENGTH_V2 = 22;

    private static final int OFF_VERSION = 0;

    private static final int OFF_MIN_VERSION = 2;

    private static final int OFF_MAX_VERSION = 4;

    private static final int OFF_SPEC_VERSION_HASH = 6;

    private static final int OFF_LIBRARY_VERSION_HASH = 14;

    /**
     * Currently active MAVLink version number * 100: v1.0 is 100, v2.0 is 200, etc.
     */
    public int version() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_VERSION));
    }

    public static void writeVersion(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_VERSION, (short) value);
    }

    /**
     * Minimum MAVLink version supported
     */
    public int minVersion() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_MIN_VERSION));
    }

    public static void writeMinVersion(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_MIN_VERSION, (short) value);
    }

    /**
     * Maximum MAVLink version supported (set to the same value as version by default)
     */
    public int maxVersion() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_MAX_VERSION));
    }

    public static void writeMaxVersion(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_MAX_VERSION, (short) value);
    }

    /**
     * The first 8 bytes (not characters printed in hex!) of the git hash.
     */
    public int specVersionHash(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SPEC_VERSION_HASH + (index * 1)));
    }

    public static void writeSpecVersionHash(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 8);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SPEC_VERSION_HASH);
        dst.put(values, 0, limit);
    }

    public static void writeSpecVersionHash(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_SPEC_VERSION_HASH + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * The first 8 bytes (not characters printed in hex!) of the git hash.
     */
    public int libraryVersionHash(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_LIBRARY_VERSION_HASH + (index * 1)));
    }

    public static void writeLibraryVersionHash(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 8);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_LIBRARY_VERSION_HASH);
        dst.put(values, 0, limit);
    }

    public static void writeLibraryVersionHash(ByteBuffer buffer, int offset, int index,
            byte value) {
        int addr = offset + OFF_LIBRARY_VERSION_HASH + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, int version, int minVersion,
            int maxVersion, byte[] specVersionHash, byte[] libraryVersionHash) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putShort(offset + OFF_VERSION, (short) version);
        buffer.putShort(offset + OFF_MIN_VERSION, (short) minVersion);
        buffer.putShort(offset + OFF_MAX_VERSION, (short) maxVersion);
        int limit_specVersionHash = Math.min(specVersionHash.length, 8);
        ByteBuffer dst_specVersionHash = buffer.duplicate();
        dst_specVersionHash.position(offset + OFF_SPEC_VERSION_HASH);
        dst_specVersionHash.put(specVersionHash, 0, limit_specVersionHash);
        int limit_libraryVersionHash = Math.min(libraryVersionHash.length, 8);
        ByteBuffer dst_libraryVersionHash = buffer.duplicate();
        dst_libraryVersionHash.position(offset + OFF_LIBRARY_VERSION_HASH);
        dst_libraryVersionHash.put(libraryVersionHash, 0, limit_libraryVersionHash);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.version, payload.minVersion, payload.maxVersion, payload.specVersionHash, payload.libraryVersionHash);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int version, int minVersion, int maxVersion, byte[] specVersionHash,
            byte[] libraryVersionHash) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, version, minVersion, maxVersion, specVersionHash, libraryVersionHash);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int version,
            int minVersion, int maxVersion, byte[] specVersionHash, byte[] libraryVersionHash) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, version, minVersion, maxVersion, specVersionHash, libraryVersionHash);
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
        public int version;

        public int minVersion;

        public int maxVersion;

        public byte[] specVersionHash;

        public byte[] libraryVersionHash;

        public Payload reset() {
            this.version = 0;
            this.minVersion = 0;
            this.maxVersion = 0;
            this.specVersionHash = null;
            this.libraryVersionHash = null;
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
