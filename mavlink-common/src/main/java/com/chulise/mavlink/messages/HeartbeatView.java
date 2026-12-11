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
 * MAVLink Message: HEARTBEAT (ID: 0)
 * The heartbeat message shows that a system or component is present and responding. The type and autopilot fields (along with the message component id), allow the receiving system to treat further messages from this system appropriately (e.g. by laying out the user interface based on the autopilot). This microservice is documented at https://mavlink.io/en/services/heartbeat.html
 */
public final class HeartbeatView extends MavlinkView {
    public static final int ID = 0;

    public static final int CRC = 50;

    public static final int LENGTH_V1 = 9;

    public static final int LENGTH_V2 = 9;

    private static final int OFF_TYPE = 4;

    private static final int OFF_AUTOPILOT = 5;

    private static final int OFF_BASE_MODE = 6;

    private static final int OFF_CUSTOM_MODE = 0;

    private static final int OFF_SYSTEM_STATUS = 7;

    private static final int OFF_MAVLINK_VERSION = 8;

    /**
     * Vehicle or component type. For a flight controller component the vehicle type (quadrotor, helicopter, etc.). For other components the component type (e.g. camera, gimbal, etc.). This should be used in preference to component id for identifying the component type.
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * Autopilot type / class. Use MAV_AUTOPILOT_INVALID for components that are not flight controllers.
     */
    public int autopilot() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_AUTOPILOT));
    }

    public static void writeAutopilot(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_AUTOPILOT, (byte) value);
    }

    /**
     * System mode bitmap.
     */
    public int baseMode() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_BASE_MODE));
    }

    public static void writeBaseMode(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_BASE_MODE, (byte) value);
    }

    /**
     * A bitfield for use for autopilot-specific flags
     */
    public long customMode() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_CUSTOM_MODE));
    }

    public static void writeCustomMode(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_CUSTOM_MODE, (int) value);
    }

    /**
     * System status flag.
     */
    public int systemStatus() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SYSTEM_STATUS));
    }

    public static void writeSystemStatus(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SYSTEM_STATUS, (byte) value);
    }

    /**
     * MAVLink version, not writable by user, gets added by protocol because of magic data type: uint8_t_mavlink_version
     */
    public int mavlinkVersion() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MAVLINK_VERSION));
    }

    public static void writeMavlinkVersion(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MAVLINK_VERSION, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, int type, int autopilot, int baseMode,
            long customMode, int systemStatus, int mavlinkVersion) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_TYPE, (byte) type);
        buffer.put(offset + OFF_AUTOPILOT, (byte) autopilot);
        buffer.put(offset + OFF_BASE_MODE, (byte) baseMode);
        buffer.putInt(offset + OFF_CUSTOM_MODE, (int) customMode);
        buffer.put(offset + OFF_SYSTEM_STATUS, (byte) systemStatus);
        buffer.put(offset + OFF_MAVLINK_VERSION, (byte) mavlinkVersion);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.type, payload.autopilot, payload.baseMode, payload.customMode, payload.systemStatus, payload.mavlinkVersion);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int type, int autopilot, int baseMode, long customMode, int systemStatus,
            int mavlinkVersion) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, type, autopilot, baseMode, customMode, systemStatus, mavlinkVersion);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int type, int autopilot,
            int baseMode, long customMode, int systemStatus, int mavlinkVersion) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, type, autopilot, baseMode, customMode, systemStatus, mavlinkVersion);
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
        public int type;

        public int autopilot;

        public int baseMode;

        public long customMode;

        public int systemStatus;

        public int mavlinkVersion;

        public Payload reset() {
            this.type = 0;
            this.autopilot = 0;
            this.baseMode = 0;
            this.customMode = 0L;
            this.systemStatus = 0;
            this.mavlinkVersion = 0;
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
