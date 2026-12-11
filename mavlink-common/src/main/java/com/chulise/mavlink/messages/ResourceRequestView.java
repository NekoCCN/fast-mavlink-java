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
 * MAVLink Message: RESOURCE_REQUEST (ID: 142)
 * The autopilot is requesting a resource (file, binary, other type of data)
 */
public final class ResourceRequestView extends MavlinkView {
    public static final int ID = 142;

    public static final int CRC = 72;

    public static final int LENGTH_V1 = 243;

    public static final int LENGTH_V2 = 243;

    private static final int OFF_REQUEST_ID = 0;

    private static final int OFF_URI_TYPE = 1;

    private static final int OFF_URI = 2;

    private static final int OFF_TRANSFER_TYPE = 122;

    private static final int OFF_STORAGE = 123;

    /**
     * Request ID. This ID should be reused when sending back URI contents
     */
    public int requestId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_REQUEST_ID));
    }

    public static void writeRequestId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_REQUEST_ID, (byte) value);
    }

    /**
     * The type of requested URI. 0 = a file via URL. 1 = a UAVCAN binary
     */
    public int uriType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_URI_TYPE));
    }

    public static void writeUriType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_URI_TYPE, (byte) value);
    }

    /**
     * The requested unique resource identifier (URI). It is not necessarily a straight domain name (depends on the URI type enum)
     */
    public int uri(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_URI + (index * 1)));
    }

    public static void writeUri(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 120);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_URI);
        dst.put(values, 0, limit);
    }

    public static void writeUri(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_URI + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * The way the autopilot wants to receive the URI. 0 = MAVLink FTP. 1 = binary stream.
     */
    public int transferType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TRANSFER_TYPE));
    }

    public static void writeTransferType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TRANSFER_TYPE, (byte) value);
    }

    /**
     * The storage path the autopilot wants the URI to be stored in. Will only be valid if the transfer_type has a storage associated (e.g. MAVLink FTP).
     */
    public int storage(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_STORAGE + (index * 1)));
    }

    public static void writeStorage(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 120);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_STORAGE);
        dst.put(values, 0, limit);
    }

    public static void writeStorage(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_STORAGE + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, int requestId, int uriType, byte[] uri,
            int transferType, byte[] storage) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_REQUEST_ID, (byte) requestId);
        buffer.put(offset + OFF_URI_TYPE, (byte) uriType);
        int limit_uri = Math.min(uri.length, 120);
        ByteBuffer dst_uri = buffer.duplicate();
        dst_uri.position(offset + OFF_URI);
        dst_uri.put(uri, 0, limit_uri);
        buffer.put(offset + OFF_TRANSFER_TYPE, (byte) transferType);
        int limit_storage = Math.min(storage.length, 120);
        ByteBuffer dst_storage = buffer.duplicate();
        dst_storage.position(offset + OFF_STORAGE);
        dst_storage.put(storage, 0, limit_storage);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.requestId, payload.uriType, payload.uri, payload.transferType, payload.storage);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int requestId, int uriType, byte[] uri, int transferType,
            byte[] storage) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, requestId, uriType, uri, transferType, storage);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int requestId,
            int uriType, byte[] uri, int transferType, byte[] storage) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, requestId, uriType, uri, transferType, storage);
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
        public int requestId;

        public int uriType;

        public byte[] uri;

        public int transferType;

        public byte[] storage;

        public Payload reset() {
            this.requestId = 0;
            this.uriType = 0;
            this.uri = null;
            this.transferType = 0;
            this.storage = null;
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
