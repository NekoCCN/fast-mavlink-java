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
 * MAVLink Message: WIFI_CONFIG_AP (ID: 299)
 * Configure WiFi AP SSID, password, and mode. This message is re-emitted as an acknowledgement by the AP. The message may also be explicitly requested using MAV_CMD_REQUEST_MESSAGE
 */
public final class WifiConfigApView extends MavlinkView {
    public static final int ID = 299;

    public static final int CRC = 19;

    public static final int LENGTH_V1 = 96;

    public static final int LENGTH_V2 = 98;

    private static final int OFF_SSID = 0;

    private static final int OFF_PASSWORD = 32;

    private static final int OFF_MODE = 96;

    private static final int OFF_RESPONSE = 97;

    /**
     * Name of Wi-Fi network (SSID). Blank to leave it unchanged when setting. Current SSID when sent back as a response.
     */
    public int ssid(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SSID + (index * 1)));
    }

    public static void writeSsid(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SSID);
        dst.put(values, 0, limit);
    }

    public static void writeSsid(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_SSID + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Password. Blank for an open AP. MD5 hash when message is sent back as a response.
     */
    public int password(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PASSWORD + (index * 1)));
    }

    public static void writePassword(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 64);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_PASSWORD);
        dst.put(values, 0, limit);
    }

    public static void writePassword(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_PASSWORD + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * WiFi Mode.
     */
    public int mode() {
        return buffer.get(offset + OFF_MODE);
    }

    public static void writeMode(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_MODE, (byte) value);
    }

    /**
     * Message acceptance response (sent back to GS).
     */
    public int response() {
        return buffer.get(offset + OFF_RESPONSE);
    }

    public static void writeResponse(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_RESPONSE, (byte) value);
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
    public static int pack(ByteBuffer buffer, int offset, byte[] ssid, byte[] password, byte mode,
            byte response) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        int limit_ssid = Math.min(ssid.length, 32);
        ByteBuffer dst_ssid = buffer.duplicate();
        dst_ssid.position(offset + OFF_SSID);
        dst_ssid.put(ssid, 0, limit_ssid);
        int limit_password = Math.min(password.length, 64);
        ByteBuffer dst_password = buffer.duplicate();
        dst_password.position(offset + OFF_PASSWORD);
        dst_password.put(password, 0, limit_password);
        buffer.put(offset + OFF_MODE, (byte) mode);
        buffer.put(offset + OFF_RESPONSE, (byte) response);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.ssid, payload.password, payload.mode, payload.response);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, byte[] ssid, byte[] password, byte mode, byte response) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, ssid, password, mode, response);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, byte[] ssid,
            byte[] password, byte mode, byte response) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, ssid, password, mode, response);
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
        public byte[] ssid;

        public byte[] password;

        public byte mode;

        public byte response;

        public Payload reset() {
            this.ssid = null;
            this.password = null;
            this.mode = (byte) 0;
            this.response = (byte) 0;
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
