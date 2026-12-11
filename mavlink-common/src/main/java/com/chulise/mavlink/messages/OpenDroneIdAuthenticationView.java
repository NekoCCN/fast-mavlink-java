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
 * MAVLink Message: OPEN_DRONE_ID_AUTHENTICATION (ID: 12902)
 * Data for filling the OpenDroneID Authentication message. The Authentication Message defines a field that can provide a means of authenticity for the identity of the UAS (Unmanned Aircraft System). The Authentication message can have two different formats. For data page 0, the fields PageCount, Length and TimeStamp are present and AuthData is only 17 bytes. For data page 1 through 15, PageCount, Length and TimeStamp are not present and the size of AuthData is 23 bytes.
 */
public final class OpenDroneIdAuthenticationView extends MavlinkView {
    public static final int ID = 12902;

    public static final int CRC = 140;

    public static final int LENGTH_V1 = 53;

    public static final int LENGTH_V2 = 53;

    private static final int OFF_TARGET_SYSTEM = 4;

    private static final int OFF_TARGET_COMPONENT = 5;

    private static final int OFF_ID_OR_MAC = 6;

    private static final int OFF_AUTHENTICATION_TYPE = 26;

    private static final int OFF_DATA_PAGE = 27;

    private static final int OFF_LAST_PAGE_INDEX = 28;

    private static final int OFF_LENGTH = 29;

    private static final int OFF_TIMESTAMP = 0;

    private static final int OFF_AUTHENTICATION_DATA = 30;

    /**
     * System ID (0 for broadcast).
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component ID (0 for broadcast).
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * Only used for drone ID data received from other UAs. See detailed description at https://mavlink.io/en/services/opendroneid.html.
     */
    public int idOrMac(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ID_OR_MAC + (index * 1)));
    }

    public static void writeIdOrMac(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 20);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_ID_OR_MAC);
        dst.put(values, 0, limit);
    }

    public static void writeIdOrMac(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_ID_OR_MAC + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Indicates the type of authentication.
     */
    public int authenticationType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_AUTHENTICATION_TYPE));
    }

    public static void writeAuthenticationType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_AUTHENTICATION_TYPE, (byte) value);
    }

    /**
     * Allowed range is 0 - 15.
     */
    public int dataPage() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DATA_PAGE));
    }

    public static void writeDataPage(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_DATA_PAGE, (byte) value);
    }

    /**
     * This field is only present for page 0. Allowed range is 0 - 15. See the description of struct ODID_Auth_data at https://github.com/opendroneid/opendroneid-core-c/blob/master/libopendroneid/opendroneid.h.
     */
    public int lastPageIndex() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_LAST_PAGE_INDEX));
    }

    public static void writeLastPageIndex(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_LAST_PAGE_INDEX, (byte) value);
    }

    /**
     * This field is only present for page 0. Total bytes of authentication_data from all data pages. See the description of struct ODID_Auth_data at https://github.com/opendroneid/opendroneid-core-c/blob/master/libopendroneid/opendroneid.h.
     */
    public int length() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_LENGTH));
    }

    public static void writeLength(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_LENGTH, (byte) value);
    }

    /**
     * This field is only present for page 0. 32 bit Unix Timestamp in seconds since 00:00:00 01/01/2019.
     */
    public long timestamp() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIMESTAMP));
    }

    public static void writeTimestamp(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIMESTAMP, (int) value);
    }

    /**
     * Opaque authentication data. For page 0, the size is only 17 bytes. For other pages, the size is 23 bytes. Shall be filled with nulls in the unused portion of the field.
     */
    public int authenticationData(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_AUTHENTICATION_DATA + (index * 1)));
    }

    public static void writeAuthenticationData(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 23);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_AUTHENTICATION_DATA);
        dst.put(values, 0, limit);
    }

    public static void writeAuthenticationData(ByteBuffer buffer, int offset, int index,
            byte value) {
        int addr = offset + OFF_AUTHENTICATION_DATA + (index * 1);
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
            byte[] idOrMac, int authenticationType, int dataPage, int lastPageIndex, int length,
            long timestamp, byte[] authenticationData) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        int limit_idOrMac = Math.min(idOrMac.length, 20);
        ByteBuffer dst_idOrMac = buffer.duplicate();
        dst_idOrMac.position(offset + OFF_ID_OR_MAC);
        dst_idOrMac.put(idOrMac, 0, limit_idOrMac);
        buffer.put(offset + OFF_AUTHENTICATION_TYPE, (byte) authenticationType);
        buffer.put(offset + OFF_DATA_PAGE, (byte) dataPage);
        buffer.put(offset + OFF_LAST_PAGE_INDEX, (byte) lastPageIndex);
        buffer.put(offset + OFF_LENGTH, (byte) length);
        buffer.putInt(offset + OFF_TIMESTAMP, (int) timestamp);
        int limit_authenticationData = Math.min(authenticationData.length, 23);
        ByteBuffer dst_authenticationData = buffer.duplicate();
        dst_authenticationData.position(offset + OFF_AUTHENTICATION_DATA);
        dst_authenticationData.put(authenticationData, 0, limit_authenticationData);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.idOrMac, payload.authenticationType, payload.dataPage, payload.lastPageIndex, payload.length, payload.timestamp, payload.authenticationData);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, byte[] idOrMac,
            int authenticationType, int dataPage, int lastPageIndex, int length, long timestamp,
            byte[] authenticationData) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, idOrMac, authenticationType, dataPage, lastPageIndex, length, timestamp, authenticationData);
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
            int targetComponent, byte[] idOrMac, int authenticationType, int dataPage,
            int lastPageIndex, int length, long timestamp, byte[] authenticationData) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, idOrMac, authenticationType, dataPage, lastPageIndex, length, timestamp, authenticationData);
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

        public byte[] idOrMac;

        public int authenticationType;

        public int dataPage;

        public int lastPageIndex;

        public int length;

        public long timestamp;

        public byte[] authenticationData;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.idOrMac = null;
            this.authenticationType = 0;
            this.dataPage = 0;
            this.lastPageIndex = 0;
            this.length = 0;
            this.timestamp = 0L;
            this.authenticationData = null;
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
