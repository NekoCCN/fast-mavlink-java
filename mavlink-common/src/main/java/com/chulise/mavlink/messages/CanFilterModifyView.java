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
 * MAVLink Message: CAN_FILTER_MODIFY (ID: 388)
 * Modify the filter of what CAN messages to forward over the mavlink. This can be used to make CAN forwarding work well on low bandwidth links. The filtering is applied on bits 8 to 24 of the CAN id (2nd and 3rd bytes) which corresponds to the DroneCAN message ID for DroneCAN. Filters with more than 16 IDs can be constructed by sending multiple CAN_FILTER_MODIFY messages.
 */
public final class CanFilterModifyView extends MavlinkView {
    public static final int ID = 388;

    public static final int CRC = 8;

    public static final int LENGTH_V1 = 37;

    public static final int LENGTH_V2 = 37;

    private static final int OFF_TARGET_SYSTEM = 32;

    private static final int OFF_TARGET_COMPONENT = 33;

    private static final int OFF_BUS = 34;

    private static final int OFF_OPERATION = 35;

    private static final int OFF_NUM_IDS = 36;

    private static final int OFF_IDS = 0;

    /**
     * System ID.
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component ID.
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * bus number
     */
    public int bus() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BUS));
    }

    public static void writeBus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BUS, (byte) value);
    }

    /**
     * what operation to perform on the filter list. See CAN_FILTER_OP enum.
     */
    public int operation() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_OPERATION));
    }

    public static void writeOperation(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_OPERATION, (byte) value);
    }

    /**
     * number of IDs in filter list
     */
    public int numIds() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NUM_IDS));
    }

    public static void writeNumIds(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_NUM_IDS, (byte) value);
    }

    /**
     * filter IDs, length num_ids
     */
    public int ids(int index) {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_IDS + (index * 2)));
    }

    public static void writeIds(ByteBuffer buffer, int offset, int[] values) {
        int limit = Math.min(values.length, 16);
        for (int i = 0; i < limit; i++) {
            buffer.putShort(offset + OFF_IDS + (i * 2), (short) values[i]);
        }
    }

    public static void writeIds(ByteBuffer buffer, int offset, int index, int value) {
        int addr = offset + OFF_IDS + (index * 2);
        buffer.putShort(addr, (short) value);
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
            int bus, int operation, int numIds, int[] ids) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.put(offset + OFF_BUS, (byte) bus);
        buffer.put(offset + OFF_OPERATION, (byte) operation);
        buffer.put(offset + OFF_NUM_IDS, (byte) numIds);
        int limit_ids = Math.min(ids.length, 16);
        for (int i = 0; i < limit_ids; i++) {
            buffer.putShort(offset + OFF_IDS + (i * 2), (short) ids[i]);
        }
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.bus, payload.operation, payload.numIds, payload.ids);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, int bus, int operation,
            int numIds, int[] ids) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, bus, operation, numIds, ids);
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
            int targetComponent, int bus, int operation, int numIds, int[] ids) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, bus, operation, numIds, ids);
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

        public int bus;

        public int operation;

        public int numIds;

        public int[] ids;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.bus = 0;
            this.operation = 0;
            this.numIds = 0;
            this.ids = null;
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
