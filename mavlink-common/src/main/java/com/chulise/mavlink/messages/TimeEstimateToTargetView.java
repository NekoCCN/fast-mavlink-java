package com.chulise.mavlink.messages;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.core.MavlinkPacketWriter;
import com.chulise.mavlink.core.MavlinkView;
import java.lang.Override;
import java.lang.ThreadLocal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * MAVLink Message: TIME_ESTIMATE_TO_TARGET (ID: 380)
 * Time/duration estimates for various events and actions given the current vehicle state and position.
 */
public final class TimeEstimateToTargetView extends MavlinkView {
    public static final int ID = 380;

    public static final int CRC = 232;

    public static final int LENGTH_V1 = 20;

    public static final int LENGTH_V2 = 20;

    private static final int OFF_SAFE_RETURN = 0;

    private static final int OFF_LAND = 4;

    private static final int OFF_MISSION_NEXT_ITEM = 8;

    private static final int OFF_MISSION_END = 12;

    private static final int OFF_COMMANDED_ACTION = 16;

    /**
     * Estimated time to complete the vehicle's configured "safe return" action from its current position (e.g. RTL, Smart RTL, etc.). -1 indicates that the vehicle is landed, or that no time estimate available.
     */
    public int safeReturn() {
        return buffer.getInt(offset + OFF_SAFE_RETURN);
    }

    public static void writeSafeReturn(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_SAFE_RETURN, (int) value);
    }

    /**
     * Estimated time for vehicle to complete the LAND action from its current position. -1 indicates that the vehicle is landed, or that no time estimate available.
     */
    public int land() {
        return buffer.getInt(offset + OFF_LAND);
    }

    public static void writeLand(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_LAND, (int) value);
    }

    /**
     * Estimated time for reaching/completing the currently active mission item. -1 means no time estimate available.
     */
    public int missionNextItem() {
        return buffer.getInt(offset + OFF_MISSION_NEXT_ITEM);
    }

    public static void writeMissionNextItem(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_MISSION_NEXT_ITEM, (int) value);
    }

    /**
     * Estimated time for completing the current mission. -1 means no mission active and/or no estimate available.
     */
    public int missionEnd() {
        return buffer.getInt(offset + OFF_MISSION_END);
    }

    public static void writeMissionEnd(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_MISSION_END, (int) value);
    }

    /**
     * Estimated time for completing the current commanded action (i.e. Go To, Takeoff, Land, etc.). -1 means no action active and/or no estimate available.
     */
    public int commandedAction() {
        return buffer.getInt(offset + OFF_COMMANDED_ACTION);
    }

    public static void writeCommandedAction(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_COMMANDED_ACTION, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, int safeReturn, int land,
            int missionNextItem, int missionEnd, int commandedAction) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_SAFE_RETURN, (int) safeReturn);
        buffer.putInt(offset + OFF_LAND, (int) land);
        buffer.putInt(offset + OFF_MISSION_NEXT_ITEM, (int) missionNextItem);
        buffer.putInt(offset + OFF_MISSION_END, (int) missionEnd);
        buffer.putInt(offset + OFF_COMMANDED_ACTION, (int) commandedAction);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.safeReturn, payload.land, payload.missionNextItem, payload.missionEnd, payload.commandedAction);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int safeReturn, int land, int missionNextItem, int missionEnd,
            int commandedAction) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, safeReturn, land, missionNextItem, missionEnd, commandedAction);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int safeReturn,
            int land, int missionNextItem, int missionEnd, int commandedAction) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, safeReturn, land, missionNextItem, missionEnd, commandedAction);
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
        public int safeReturn;

        public int land;

        public int missionNextItem;

        public int missionEnd;

        public int commandedAction;

        public Payload reset() {
            this.safeReturn = 0;
            this.land = 0;
            this.missionNextItem = 0;
            this.missionEnd = 0;
            this.commandedAction = 0;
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
