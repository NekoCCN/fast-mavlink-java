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
 * MAVLink Message: EVENT (ID: 410)
 * Event message. Each new event from a particular component gets a new sequence number. The same message might be sent multiple times if (re-)requested. Most events are broadcast, some can be specific to a target component (as receivers keep track of the sequence for missed events, all events need to be broadcast. Thus we use destination_component instead of target_component).
 */
public final class EventView extends MavlinkView {
    public static final int ID = 410;

    public static final int CRC = 160;

    public static final int LENGTH_V1 = 53;

    public static final int LENGTH_V2 = 53;

    private static final int OFF_DESTINATION_COMPONENT = 10;

    private static final int OFF_DESTINATION_SYSTEM = 11;

    private static final int OFF_ID = 0;

    private static final int OFF_EVENT_TIME_BOOT_MS = 4;

    private static final int OFF_SEQUENCE = 8;

    private static final int OFF_LOG_LEVELS = 12;

    private static final int OFF_ARGUMENTS = 13;

    /**
     * Component ID
     */
    public int destinationComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DESTINATION_COMPONENT));
    }

    public static void writeDestinationComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_DESTINATION_COMPONENT, (byte) value);
    }

    /**
     * System ID
     */
    public int destinationSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_DESTINATION_SYSTEM));
    }

    public static void writeDestinationSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_DESTINATION_SYSTEM, (byte) value);
    }

    /**
     * Event ID (as defined in the component metadata)
     */
    public long id() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_ID));
    }

    public static void writeId(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_ID, (int) value);
    }

    /**
     * Timestamp (time since system boot when the event happened).
     */
    public long eventTimeBootMs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_EVENT_TIME_BOOT_MS));
    }

    public static void writeEventTimeBootMs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_EVENT_TIME_BOOT_MS, (int) value);
    }

    /**
     * Sequence number.
     */
    public int sequence() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SEQUENCE));
    }

    public static void writeSequence(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SEQUENCE, (short) value);
    }

    /**
     * Log levels: 4 bits MSB: internal (for logging purposes), 4 bits LSB: external. Levels: Emergency = 0, Alert = 1, Critical = 2, Error = 3, Warning = 4, Notice = 5, Info = 6, Debug = 7, Protocol = 8, Disabled = 9
     */
    public int logLevels() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_LOG_LEVELS));
    }

    public static void writeLogLevels(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_LOG_LEVELS, (byte) value);
    }

    /**
     * Arguments (depend on event ID).
     */
    public int arguments(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ARGUMENTS + (index * 1)));
    }

    public static void writeArguments(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 40);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_ARGUMENTS);
        dst.put(values, 0, limit);
    }

    public static void writeArguments(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_ARGUMENTS + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, int destinationComponent,
            int destinationSystem, long id, long eventTimeBootMs, int sequence, int logLevels,
            byte[] arguments) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_DESTINATION_COMPONENT, (byte) destinationComponent);
        buffer.put(offset + OFF_DESTINATION_SYSTEM, (byte) destinationSystem);
        buffer.putInt(offset + OFF_ID, (int) id);
        buffer.putInt(offset + OFF_EVENT_TIME_BOOT_MS, (int) eventTimeBootMs);
        buffer.putShort(offset + OFF_SEQUENCE, (short) sequence);
        buffer.put(offset + OFF_LOG_LEVELS, (byte) logLevels);
        int limit_arguments = Math.min(arguments.length, 40);
        ByteBuffer dst_arguments = buffer.duplicate();
        dst_arguments.position(offset + OFF_ARGUMENTS);
        dst_arguments.put(arguments, 0, limit_arguments);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.destinationComponent, payload.destinationSystem, payload.id, payload.eventTimeBootMs, payload.sequence, payload.logLevels, payload.arguments);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int destinationComponent, int destinationSystem, long id,
            long eventTimeBootMs, int sequence, int logLevels, byte[] arguments) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, destinationComponent, destinationSystem, id, eventTimeBootMs, sequence, logLevels, arguments);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp,
            int destinationComponent, int destinationSystem, long id, long eventTimeBootMs,
            int sequence, int logLevels, byte[] arguments) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, destinationComponent, destinationSystem, id, eventTimeBootMs, sequence, logLevels, arguments);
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
        public int destinationComponent;

        public int destinationSystem;

        public long id;

        public long eventTimeBootMs;

        public int sequence;

        public int logLevels;

        public byte[] arguments;

        public Payload reset() {
            this.destinationComponent = 0;
            this.destinationSystem = 0;
            this.id = 0L;
            this.eventTimeBootMs = 0L;
            this.sequence = 0;
            this.logLevels = 0;
            this.arguments = null;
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
