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
 * MAVLink Message: GPS_STATUS (ID: 25)
 * The positioning status, as reported by GPS. This message is intended to display status information about each satellite visible to the receiver. See message GLOBAL_POSITION_INT for the global position estimate. This message can contain information for up to 20 satellites.
 */
public final class GpsStatusView extends MavlinkView {
    public static final int ID = 25;

    public static final int CRC = 23;

    public static final int LENGTH_V1 = 101;

    public static final int LENGTH_V2 = 101;

    private static final int OFF_SATELLITES_VISIBLE = 0;

    private static final int OFF_SATELLITE_PRN = 1;

    private static final int OFF_SATELLITE_USED = 21;

    private static final int OFF_SATELLITE_ELEVATION = 41;

    private static final int OFF_SATELLITE_AZIMUTH = 61;

    private static final int OFF_SATELLITE_SNR = 81;

    /**
     * Number of satellites visible
     */
    public int satellitesVisible() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SATELLITES_VISIBLE));
    }

    public static void writeSatellitesVisible(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_SATELLITES_VISIBLE, (byte) value);
    }

    /**
     * Global satellite ID
     */
    public int satellitePrn(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SATELLITE_PRN + (index * 1)));
    }

    public static void writeSatellitePrn(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 20);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SATELLITE_PRN);
        dst.put(values, 0, limit);
    }

    public static void writeSatellitePrn(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_SATELLITE_PRN + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * 0: Satellite not used, 1: used for localization
     */
    public int satelliteUsed(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SATELLITE_USED + (index * 1)));
    }

    public static void writeSatelliteUsed(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 20);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SATELLITE_USED);
        dst.put(values, 0, limit);
    }

    public static void writeSatelliteUsed(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_SATELLITE_USED + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Elevation (0: right on top of receiver, 90: on the horizon) of satellite
     */
    public int satelliteElevation(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SATELLITE_ELEVATION + (index * 1)));
    }

    public static void writeSatelliteElevation(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 20);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SATELLITE_ELEVATION);
        dst.put(values, 0, limit);
    }

    public static void writeSatelliteElevation(ByteBuffer buffer, int offset, int index,
            byte value) {
        int addr = offset + OFF_SATELLITE_ELEVATION + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Direction of satellite, 0: 0 deg, 255: 360 deg.
     */
    public int satelliteAzimuth(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SATELLITE_AZIMUTH + (index * 1)));
    }

    public static void writeSatelliteAzimuth(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 20);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SATELLITE_AZIMUTH);
        dst.put(values, 0, limit);
    }

    public static void writeSatelliteAzimuth(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_SATELLITE_AZIMUTH + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Signal to noise ratio of satellite
     */
    public int satelliteSnr(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_SATELLITE_SNR + (index * 1)));
    }

    public static void writeSatelliteSnr(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 20);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_SATELLITE_SNR);
        dst.put(values, 0, limit);
    }

    public static void writeSatelliteSnr(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_SATELLITE_SNR + (index * 1);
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
    public static int pack(ByteBuffer buffer, int offset, int satellitesVisible,
            byte[] satellitePrn, byte[] satelliteUsed, byte[] satelliteElevation,
            byte[] satelliteAzimuth, byte[] satelliteSnr) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(offset + OFF_SATELLITES_VISIBLE, (byte) satellitesVisible);
        int limit_satellitePrn = Math.min(satellitePrn.length, 20);
        ByteBuffer dst_satellitePrn = buffer.duplicate();
        dst_satellitePrn.position(offset + OFF_SATELLITE_PRN);
        dst_satellitePrn.put(satellitePrn, 0, limit_satellitePrn);
        int limit_satelliteUsed = Math.min(satelliteUsed.length, 20);
        ByteBuffer dst_satelliteUsed = buffer.duplicate();
        dst_satelliteUsed.position(offset + OFF_SATELLITE_USED);
        dst_satelliteUsed.put(satelliteUsed, 0, limit_satelliteUsed);
        int limit_satelliteElevation = Math.min(satelliteElevation.length, 20);
        ByteBuffer dst_satelliteElevation = buffer.duplicate();
        dst_satelliteElevation.position(offset + OFF_SATELLITE_ELEVATION);
        dst_satelliteElevation.put(satelliteElevation, 0, limit_satelliteElevation);
        int limit_satelliteAzimuth = Math.min(satelliteAzimuth.length, 20);
        ByteBuffer dst_satelliteAzimuth = buffer.duplicate();
        dst_satelliteAzimuth.position(offset + OFF_SATELLITE_AZIMUTH);
        dst_satelliteAzimuth.put(satelliteAzimuth, 0, limit_satelliteAzimuth);
        int limit_satelliteSnr = Math.min(satelliteSnr.length, 20);
        ByteBuffer dst_satelliteSnr = buffer.duplicate();
        dst_satelliteSnr.position(offset + OFF_SATELLITE_SNR);
        dst_satelliteSnr.put(satelliteSnr, 0, limit_satelliteSnr);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.satellitesVisible, payload.satellitePrn, payload.satelliteUsed, payload.satelliteElevation, payload.satelliteAzimuth, payload.satelliteSnr);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, int satellitesVisible, byte[] satellitePrn, byte[] satelliteUsed,
            byte[] satelliteElevation, byte[] satelliteAzimuth, byte[] satelliteSnr) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, satellitesVisible, satellitePrn, satelliteUsed, satelliteElevation, satelliteAzimuth, satelliteSnr);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, int satellitesVisible,
            byte[] satellitePrn, byte[] satelliteUsed, byte[] satelliteElevation,
            byte[] satelliteAzimuth, byte[] satelliteSnr) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, satellitesVisible, satellitePrn, satelliteUsed, satelliteElevation, satelliteAzimuth, satelliteSnr);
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
        public int satellitesVisible;

        public byte[] satellitePrn;

        public byte[] satelliteUsed;

        public byte[] satelliteElevation;

        public byte[] satelliteAzimuth;

        public byte[] satelliteSnr;

        public Payload reset() {
            this.satellitesVisible = 0;
            this.satellitePrn = null;
            this.satelliteUsed = null;
            this.satelliteElevation = null;
            this.satelliteAzimuth = null;
            this.satelliteSnr = null;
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
