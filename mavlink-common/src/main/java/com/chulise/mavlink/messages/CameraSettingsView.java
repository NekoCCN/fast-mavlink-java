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
 * MAVLink Message: CAMERA_SETTINGS (ID: 260)
 * Settings of a camera. Can be requested with a MAV_CMD_REQUEST_MESSAGE command.
 */
public final class CameraSettingsView extends MavlinkView {
    public static final int ID = 260;

    public static final int CRC = 146;

    public static final int LENGTH_V1 = 5;

    public static final int LENGTH_V2 = 14;

    private static final int OFF_TIME_BOOT_MS = 0;

    private static final int OFF_MODE_ID = 4;

    private static final int OFF_ZOOMLEVEL = 5;

    private static final int OFF_FOCUSLEVEL = 9;

    private static final int OFF_CAMERA_DEVICE_ID = 13;

    /**
     * Timestamp (time since system boot).
     */
    public long timeBootMs() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_TIME_BOOT_MS));
    }

    public static void writeTimeBootMs(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) value);
    }

    /**
     * Camera mode
     */
    public int modeId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_MODE_ID));
    }

    public static void writeModeId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_MODE_ID, (byte) value);
    }

    /**
     * Current zoom level as a percentage of the full range (0.0 to 100.0, NaN if not known)
     */
    public float zoomlevel() {
        return buffer.getFloat(offset + OFF_ZOOMLEVEL);
    }

    public static void writeZoomlevel(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_ZOOMLEVEL, value);
    }

    /**
     * Current focus level as a percentage of the full range (0.0 to 100.0, NaN if not known)
     */
    public float focuslevel() {
        return buffer.getFloat(offset + OFF_FOCUSLEVEL);
    }

    public static void writeFocuslevel(ByteBuffer buffer, int offset, float value) {
        buffer.putFloat(offset + OFF_FOCUSLEVEL, value);
    }

    /**
     * Camera id of a non-MAVLink camera attached to an autopilot (1-6).  0 if the component is a MAVLink camera (with its own component id).
     */
    public int cameraDeviceId() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CAMERA_DEVICE_ID));
    }

    public static void writeCameraDeviceId(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeBootMs, int modeId,
            float zoomlevel, float focuslevel, int cameraDeviceId) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(offset + OFF_TIME_BOOT_MS, (int) timeBootMs);
        buffer.put(offset + OFF_MODE_ID, (byte) modeId);
        buffer.putFloat(offset + OFF_ZOOMLEVEL, zoomlevel);
        buffer.putFloat(offset + OFF_FOCUSLEVEL, focuslevel);
        buffer.put(offset + OFF_CAMERA_DEVICE_ID, (byte) cameraDeviceId);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeBootMs, payload.modeId, payload.zoomlevel, payload.focuslevel, payload.cameraDeviceId);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeBootMs, int modeId, float zoomlevel, float focuslevel,
            int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeBootMs, modeId, zoomlevel, focuslevel, cameraDeviceId);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeBootMs,
            int modeId, float zoomlevel, float focuslevel, int cameraDeviceId) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeBootMs, modeId, zoomlevel, focuslevel, cameraDeviceId);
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
        public long timeBootMs;

        public int modeId;

        public float zoomlevel;

        public float focuslevel;

        public int cameraDeviceId;

        public Payload reset() {
            this.timeBootMs = 0L;
            this.modeId = 0;
            this.zoomlevel = 0f;
            this.focuslevel = 0f;
            this.cameraDeviceId = 0;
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
