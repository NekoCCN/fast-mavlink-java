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
 * MAVLink Message: CELLULAR_CONFIG (ID: 336)
 * Configure cellular modems.
 *         This message is re-emitted as an acknowledgement by the modem.
 *         The message may also be explicitly requested using MAV_CMD_REQUEST_MESSAGE.
 */
public final class CellularConfigView extends MavlinkView {
    public static final int ID = 336;

    public static final int CRC = 245;

    public static final int LENGTH_V1 = 84;

    public static final int LENGTH_V2 = 84;

    private static final int OFF_ENABLE_LTE = 0;

    private static final int OFF_ENABLE_PIN = 1;

    private static final int OFF_PIN = 2;

    private static final int OFF_NEW_PIN = 18;

    private static final int OFF_APN = 34;

    private static final int OFF_PUK = 66;

    private static final int OFF_ROAMING = 82;

    private static final int OFF_RESPONSE = 83;

    /**
     * Enable/disable LTE. 0: setting unchanged, 1: disabled, 2: enabled. Current setting when sent back as a response.
     */
    public int enableLte() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ENABLE_LTE));
    }

    public static void writeEnableLte(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ENABLE_LTE, (byte) value);
    }

    /**
     * Enable/disable PIN on the SIM card. 0: setting unchanged, 1: disabled, 2: enabled. Current setting when sent back as a response.
     */
    public int enablePin() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ENABLE_PIN));
    }

    public static void writeEnablePin(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ENABLE_PIN, (byte) value);
    }

    /**
     * PIN sent to the SIM card. Blank when PIN is disabled. Empty when message is sent back as a response.
     */
    public int pin(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PIN + (index * 1)));
    }

    public static void writePin(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 16);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_PIN);
        dst.put(values, 0, limit);
    }

    public static void writePin(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_PIN + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * New PIN when changing the PIN. Blank to leave it unchanged. Empty when message is sent back as a response.
     */
    public int newPin(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_NEW_PIN + (index * 1)));
    }

    public static void writeNewPin(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 16);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_NEW_PIN);
        dst.put(values, 0, limit);
    }

    public static void writeNewPin(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_NEW_PIN + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Name of the cellular APN. Blank to leave it unchanged. Current APN when sent back as a response.
     */
    public int apn(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_APN + (index * 1)));
    }

    public static void writeApn(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 32);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_APN);
        dst.put(values, 0, limit);
    }

    public static void writeApn(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_APN + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Required PUK code in case the user failed to authenticate 3 times with the PIN. Empty when message is sent back as a response.
     */
    public int puk(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_PUK + (index * 1)));
    }

    public static void writePuk(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 16);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_PUK);
        dst.put(values, 0, limit);
    }

    public static void writePuk(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_PUK + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Enable/disable roaming. 0: setting unchanged, 1: disabled, 2: enabled. Current setting when sent back as a response.
     */
    public int roaming() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_ROAMING));
    }

    public static void writeRoaming(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_ROAMING, (byte) value);
    }

    /**
     * Message acceptance response (sent back to GS).
     */
    public int response() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_RESPONSE));
    }

    public static void writeResponse(ByteBuffer buffer, int offset, int value) {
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
    public static int pack(ByteBuffer buffer, int offset, int enableLte, int enablePin, byte[] pin,
            byte[] newPin, byte[] apn, byte[] puk, int roaming, int response) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_ENABLE_LTE, (byte) enableLte);
        buffer.put(offset + OFF_ENABLE_PIN, (byte) enablePin);
        int limit_pin = Math.min(pin.length, 16);
        ByteBuffer dst_pin = buffer.duplicate();
        dst_pin.position(offset + OFF_PIN);
        dst_pin.put(pin, 0, limit_pin);
        int limit_newPin = Math.min(newPin.length, 16);
        ByteBuffer dst_newPin = buffer.duplicate();
        dst_newPin.position(offset + OFF_NEW_PIN);
        dst_newPin.put(newPin, 0, limit_newPin);
        int limit_apn = Math.min(apn.length, 32);
        ByteBuffer dst_apn = buffer.duplicate();
        dst_apn.position(offset + OFF_APN);
        dst_apn.put(apn, 0, limit_apn);
        int limit_puk = Math.min(puk.length, 16);
        ByteBuffer dst_puk = buffer.duplicate();
        dst_puk.position(offset + OFF_PUK);
        dst_puk.put(puk, 0, limit_puk);
        buffer.put(offset + OFF_ROAMING, (byte) roaming);
        buffer.put(offset + OFF_RESPONSE, (byte) response);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.enableLte, payload.enablePin, payload.pin, payload.newPin, payload.apn, payload.puk, payload.roaming, payload.response);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int enableLte, int enablePin, byte[] pin, byte[] newPin, byte[] apn,
            byte[] puk, int roaming, int response) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, enableLte, enablePin, pin, newPin, apn, puk, roaming, response);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int enableLte,
            int enablePin, byte[] pin, byte[] newPin, byte[] apn, byte[] puk, int roaming,
            int response) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, enableLte, enablePin, pin, newPin, apn, puk, roaming, response);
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
        public int enableLte;

        public int enablePin;

        public byte[] pin;

        public byte[] newPin;

        public byte[] apn;

        public byte[] puk;

        public int roaming;

        public int response;

        public Payload reset() {
            this.enableLte = 0;
            this.enablePin = 0;
            this.pin = null;
            this.newPin = null;
            this.apn = null;
            this.puk = null;
            this.roaming = 0;
            this.response = 0;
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
