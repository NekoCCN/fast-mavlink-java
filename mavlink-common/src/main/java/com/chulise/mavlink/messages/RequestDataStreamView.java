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
 * MAVLink Message: REQUEST_DATA_STREAM (ID: 66)
 * Request a data stream.
 */
public final class RequestDataStreamView extends MavlinkView {
    public static final int ID = 66;

    public static final int CRC = 148;

    public static final int LENGTH_V1 = 6;

    public static final int LENGTH_V2 = 6;

    private static final int OFF_TARGET_SYSTEM = 2;

    private static final int OFF_TARGET_COMPONENT = 3;

    private static final int OFF_REQ_STREAM_ID = 4;

    private static final int OFF_REQ_MESSAGE_RATE = 0;

    private static final int OFF_START_STOP = 5;

    /**
     * The target requested to send the message stream.
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * The target requested to send the message stream.
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * The ID of the requested data stream.
     */
    public int reqStreamId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_REQ_STREAM_ID));
    }

    public static void writeReqStreamId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_REQ_STREAM_ID, (byte) value);
    }

    /**
     * The requested message rate
     */
    public int reqMessageRate() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_REQ_MESSAGE_RATE));
    }

    public static void writeReqMessageRate(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_REQ_MESSAGE_RATE, (short) value);
    }

    /**
     * 1 to start sending, 0 to stop sending.
     */
    public int startStop() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_START_STOP));
    }

    public static void writeStartStop(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_START_STOP, (byte) value);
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
            int reqStreamId, int reqMessageRate, int startStop) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.put(offset + OFF_REQ_STREAM_ID, (byte) reqStreamId);
        buffer.putShort(offset + OFF_REQ_MESSAGE_RATE, (short) reqMessageRate);
        buffer.put(offset + OFF_START_STOP, (byte) startStop);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.reqStreamId, payload.reqMessageRate, payload.startStop);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, int reqStreamId,
            int reqMessageRate, int startStop) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, reqStreamId, reqMessageRate, startStop);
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
            int targetComponent, int reqStreamId, int reqMessageRate, int startStop) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, reqStreamId, reqMessageRate, startStop);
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

        public int reqStreamId;

        public int reqMessageRate;

        public int startStop;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.reqStreamId = 0;
            this.reqMessageRate = 0;
            this.startStop = 0;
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
