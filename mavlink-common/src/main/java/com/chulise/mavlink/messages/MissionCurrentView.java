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
 * MAVLink Message: MISSION_CURRENT (ID: 42)
 * Message that announces the sequence number of the current target mission item (that the system will fly towards/execute when the mission is running).
 *         This message should be streamed all the time (nominally at 1Hz).
 *         This message should be emitted following a call to MAV_CMD_DO_SET_MISSION_CURRENT or MISSION_SET_CURRENT.
 */
public final class MissionCurrentView extends MavlinkView {
    public static final int ID = 42;

    public static final int CRC = 28;

    public static final int LENGTH_V1 = 2;

    public static final int LENGTH_V2 = 18;

    private static final int OFF_SEQ = 0;

    private static final int OFF_TOTAL = 2;

    private static final int OFF_MISSION_STATE = 4;

    private static final int OFF_MISSION_MODE = 5;

    private static final int OFF_MISSION_ID = 6;

    private static final int OFF_FENCE_ID = 10;

    private static final int OFF_RALLY_POINTS_ID = 14;

    /**
     * Sequence
     */
    public int seq() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SEQ));
    }

    public static void writeSeq(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SEQ, (short) value);
    }

    /**
     * Total number of mission items on vehicle (on last item, sequence == total). If the autopilot stores its home location as part of the mission this will be excluded from the total. 0: Not supported, UINT16_MAX if no mission is present on the vehicle.
     */
    public int total() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_TOTAL));
    }

    public static void writeTotal(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_TOTAL, (short) value);
    }

    /**
     * Mission state machine state. MISSION_STATE_UNKNOWN if state reporting not supported.
     */
    public int missionState() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MISSION_STATE));
    }

    public static void writeMissionState(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MISSION_STATE, (byte) value);
    }

    /**
     * Vehicle is in a mode that can execute mission items or suspended. 0: Unknown, 1: In mission mode, 2: Suspended (not in mission mode).
     */
    public int missionMode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MISSION_MODE));
    }

    public static void writeMissionMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MISSION_MODE, (byte) value);
    }

    /**
     * Id of current on-vehicle mission plan, or 0 if IDs are not supported or there is no mission loaded. GCS can use this to track changes to the mission plan type. The same value is returned on mission upload (in the MISSION_ACK).
     */
    public long missionId() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_MISSION_ID));
    }

    public static void writeMissionId(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_MISSION_ID, (int) value);
    }

    /**
     * Id of current on-vehicle fence plan, or 0 if IDs are not supported or there is no fence loaded. GCS can use this to track changes to the fence plan type. The same value is returned on fence upload (in the MISSION_ACK).
     */
    public long fenceId() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_FENCE_ID));
    }

    public static void writeFenceId(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_FENCE_ID, (int) value);
    }

    /**
     * Id of current on-vehicle rally point plan, or 0 if IDs are not supported or there are no rally points loaded. GCS can use this to track changes to the rally point plan type. The same value is returned on rally point upload (in the MISSION_ACK).
     */
    public long rallyPointsId() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_RALLY_POINTS_ID));
    }

    public static void writeRallyPointsId(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_RALLY_POINTS_ID, (int) value);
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
    public static int pack(ByteBuffer buffer, int offset, int seq, int total, int missionState,
            int missionMode, long missionId, long fenceId, long rallyPointsId) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putShort(offset + OFF_SEQ, (short) seq);
        buffer.putShort(offset + OFF_TOTAL, (short) total);
        buffer.put(offset + OFF_MISSION_STATE, (byte) missionState);
        buffer.put(offset + OFF_MISSION_MODE, (byte) missionMode);
        buffer.putInt(offset + OFF_MISSION_ID, (int) missionId);
        buffer.putInt(offset + OFF_FENCE_ID, (int) fenceId);
        buffer.putInt(offset + OFF_RALLY_POINTS_ID, (int) rallyPointsId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.seq, payload.total, payload.missionState, payload.missionMode, payload.missionId, payload.fenceId, payload.rallyPointsId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int seq, int total, int missionState, int missionMode, long missionId,
            long fenceId, long rallyPointsId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, seq, total, missionState, missionMode, missionId, fenceId, rallyPointsId);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int seq, int total,
            int missionState, int missionMode, long missionId, long fenceId, long rallyPointsId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, seq, total, missionState, missionMode, missionId, fenceId, rallyPointsId);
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
        public int seq;

        public int total;

        public int missionState;

        public int missionMode;

        public long missionId;

        public long fenceId;

        public long rallyPointsId;

        public Payload reset() {
            this.seq = 0;
            this.total = 0;
            this.missionState = 0;
            this.missionMode = 0;
            this.missionId = 0L;
            this.fenceId = 0L;
            this.rallyPointsId = 0L;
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
