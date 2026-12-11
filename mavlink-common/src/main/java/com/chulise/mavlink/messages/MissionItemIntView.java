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
 * MAVLink Message: MISSION_ITEM_INT (ID: 73)
 * Message encoding a mission item. This message is emitted to announce
 *                 the presence of a mission item and to set a mission item on the system. The mission item can be either in x, y, z meters (type: LOCAL) or x:lat, y:lon, z:altitude. Local frame is Z-down, right handed (NED), global frame is Z-up, right handed (ENU). NaN or INT32_MAX may be used in float/integer params (respectively) to indicate optional/default values (e.g. to use the component's current latitude, yaw rather than a specific value). See also https://mavlink.io/en/services/mission.html.
 */
public final class MissionItemIntView extends MavlinkView {
    public static final int ID = 73;

    public static final int CRC = 38;

    public static final int LENGTH_V1 = 37;

    public static final int LENGTH_V2 = 38;

    private static final int OFF_TARGET_SYSTEM = 32;

    private static final int OFF_TARGET_COMPONENT = 33;

    private static final int OFF_SEQ = 28;

    private static final int OFF_FRAME = 34;

    private static final int OFF_COMMAND = 30;

    private static final int OFF_CURRENT = 35;

    private static final int OFF_AUTOCONTINUE = 36;

    private static final int OFF_PARAM1 = 0;

    private static final int OFF_PARAM2 = 4;

    private static final int OFF_PARAM3 = 8;

    private static final int OFF_PARAM4 = 12;

    private static final int OFF_X = 16;

    private static final int OFF_Y = 20;

    private static final int OFF_Z = 24;

    private static final int OFF_MISSION_TYPE = 37;

    /**
     * System ID
     */
    public int targetSystem() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_SYSTEM));
    }

    public static void writeTargetSystem(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) value);
    }

    /**
     * Component ID
     */
    public int targetComponent() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TARGET_COMPONENT));
    }

    public static void writeTargetComponent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) value);
    }

    /**
     * Waypoint ID (sequence number). Starts at zero. Increases monotonically for each waypoint, no gaps in the sequence (0,1,2,3,4).
     */
    public int seq() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_SEQ));
    }

    public static void writeSeq(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_SEQ, (short) value);
    }

    /**
     * The coordinate system of the waypoint.
     */
    public int frame() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_FRAME));
    }

    public static void writeFrame(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_FRAME, (byte) value);
    }

    /**
     * The scheduled action for the waypoint.
     */
    public int command() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_COMMAND));
    }

    public static void writeCommand(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_COMMAND, (short) value);
    }

    /**
     * false:0, true:1
     */
    public int current() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CURRENT));
    }

    public static void writeCurrent(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CURRENT, (byte) value);
    }

    /**
     * Autocontinue to next waypoint. 0: false, 1: true. Set false to pause mission after the item completes.
     */
    public int autocontinue() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_AUTOCONTINUE));
    }

    public static void writeAutocontinue(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_AUTOCONTINUE, (byte) value);
    }

    /**
     * PARAM1, see MAV_CMD enum
     */
    public float param1() {
        return buffer.getFloat(offset + OFF_PARAM1);
    }

    public static void writeParam1(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM1, value);
    }

    /**
     * PARAM2, see MAV_CMD enum
     */
    public float param2() {
        return buffer.getFloat(offset + OFF_PARAM2);
    }

    public static void writeParam2(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM2, value);
    }

    /**
     * PARAM3, see MAV_CMD enum
     */
    public float param3() {
        return buffer.getFloat(offset + OFF_PARAM3);
    }

    public static void writeParam3(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM3, value);
    }

    /**
     * PARAM4, see MAV_CMD enum
     */
    public float param4() {
        return buffer.getFloat(offset + OFF_PARAM4);
    }

    public static void writeParam4(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_PARAM4, value);
    }

    /**
     * PARAM5 / local: x position in meters * 1e4, global: latitude in degrees * 10^7
     */
    public int x() {
        return buffer.getInt(offset + OFF_X);
    }

    public static void writeX(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_X, (int) value);
    }

    /**
     * PARAM6 / y position: local: x position in meters * 1e4, global: longitude in degrees *10^7
     */
    public int y() {
        return buffer.getInt(offset + OFF_Y);
    }

    public static void writeY(ByteBuffer buffer, int offset, int value) {
        buffer.putInt(offset + OFF_Y, (int) value);
    }

    /**
     * PARAM7 / z position: global: altitude in meters (relative or absolute, depending on frame.
     */
    public float z() {
        return buffer.getFloat(offset + OFF_Z);
    }

    public static void writeZ(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_Z, value);
    }

    /**
     * Mission type.
     */
    public int missionType() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MISSION_TYPE));
    }

    public static void writeMissionType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MISSION_TYPE, (byte) value);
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
            int seq, int frame, int command, int current, int autocontinue, float param1,
            float param2, float param3, float param4, int x, int y, float z, int missionType) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TARGET_SYSTEM, (byte) targetSystem);
        buffer.put(offset + OFF_TARGET_COMPONENT, (byte) targetComponent);
        buffer.putShort(offset + OFF_SEQ, (short) seq);
        buffer.put(offset + OFF_FRAME, (byte) frame);
        buffer.putShort(offset + OFF_COMMAND, (short) command);
        buffer.put(offset + OFF_CURRENT, (byte) current);
        buffer.put(offset + OFF_AUTOCONTINUE, (byte) autocontinue);
        buffer.putFloat(offset + OFF_PARAM1, param1);
        buffer.putFloat(offset + OFF_PARAM2, param2);
        buffer.putFloat(offset + OFF_PARAM3, param3);
        buffer.putFloat(offset + OFF_PARAM4, param4);
        buffer.putInt(offset + OFF_X, (int) x);
        buffer.putInt(offset + OFF_Y, (int) y);
        buffer.putFloat(offset + OFF_Z, z);
        buffer.put(offset + OFF_MISSION_TYPE, (byte) missionType);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.targetSystem, payload.targetComponent, payload.seq, payload.frame, payload.command, payload.current, payload.autocontinue, payload.param1, payload.param2, payload.param3, payload.param4, payload.x, payload.y, payload.z, payload.missionType);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int targetSystem, int targetComponent, int seq, int frame, int command,
            int current, int autocontinue, float param1, float param2, float param3, float param4,
            int x, int y, float z, int missionType) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, targetSystem, targetComponent, seq, frame, command, current, autocontinue, param1, param2, param3, param4, x, y, z, missionType);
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
            int targetComponent, int seq, int frame, int command, int current, int autocontinue,
            float param1, float param2, float param3, float param4, int x, int y, float z,
            int missionType) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, targetSystem, targetComponent, seq, frame, command, current, autocontinue, param1, param2, param3, param4, x, y, z, missionType);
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

        public int seq;

        public int frame;

        public int command;

        public int current;

        public int autocontinue;

        public float param1;

        public float param2;

        public float param3;

        public float param4;

        public int x;

        public int y;

        public float z;

        public int missionType;

        public Payload reset() {
            this.targetSystem = 0;
            this.targetComponent = 0;
            this.seq = 0;
            this.frame = 0;
            this.command = 0;
            this.current = 0;
            this.autocontinue = 0;
            this.param1 = 0f;
            this.param2 = 0f;
            this.param3 = 0f;
            this.param4 = 0f;
            this.x = 0;
            this.y = 0;
            this.z = 0f;
            this.missionType = 0;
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
