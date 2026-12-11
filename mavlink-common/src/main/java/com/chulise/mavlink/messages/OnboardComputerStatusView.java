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
 * MAVLink Message: ONBOARD_COMPUTER_STATUS (ID: 390)
 * Hardware status sent by an onboard computer.
 */
public final class OnboardComputerStatusView extends MavlinkView {
    public static final int ID = 390;

    public static final int CRC = 156;

    public static final int LENGTH_V1 = 238;

    public static final int LENGTH_V2 = 240;

    private static final int OFF_TIME_USEC = 0;

    private static final int OFF_UPTIME = 8;

    private static final int OFF_TYPE = 196;

    private static final int OFF_CPU_CORES = 197;

    private static final int OFF_CPU_COMBINED = 205;

    private static final int OFF_GPU_CORES = 215;

    private static final int OFF_GPU_COMBINED = 219;

    private static final int OFF_TEMPERATURE_BOARD = 229;

    private static final int OFF_TEMPERATURE_CORE = 230;

    private static final int OFF_FAN_SPEED = 188;

    private static final int OFF_RAM_USAGE = 12;

    private static final int OFF_RAM_TOTAL = 16;

    private static final int OFF_STORAGE_TYPE = 20;

    private static final int OFF_STORAGE_USAGE = 36;

    private static final int OFF_STORAGE_TOTAL = 52;

    private static final int OFF_LINK_TYPE = 68;

    private static final int OFF_LINK_TX_RATE = 92;

    private static final int OFF_LINK_RX_RATE = 116;

    private static final int OFF_LINK_TX_MAX = 140;

    private static final int OFF_LINK_RX_MAX = 164;

    private static final int OFF_STATUS_FLAGS = 238;

    /**
     * Timestamp (UNIX Epoch time or time since system boot). The receiving end can infer timestamp format (since 1.1.1970 or since system boot) by checking for the magnitude of the number.
     */
    public long timeUsec() {
        return buffer.getLong(offset + OFF_TIME_USEC);
    }

    public static void writeTimeUsec(ByteBuffer buffer, int offset, long value) {
        buffer.putLong(offset + OFF_TIME_USEC, value);
    }

    /**
     * Time since system boot.
     */
    public long uptime() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_UPTIME));
    }

    public static void writeUptime(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_UPTIME, (int) value);
    }

    /**
     * Type of the onboard computer: 0: Mission computer primary, 1: Mission computer backup 1, 2: Mission computer backup 2, 3: Compute node, 4-5: Compute spares, 6-9: Payload computers.
     */
    public int type() {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_TYPE));
    }

    public static void writeType(ByteBuffer buffer, int offset, int value) {
        buffer.put(offset + OFF_TYPE, (byte) value);
    }

    /**
     * CPU usage on the component in percent (100 - idle). A value of UINT8_MAX implies the field is unused.
     */
    public int cpuCores(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CPU_CORES + (index * 1)));
    }

    public static void writeCpuCores(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 8);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_CPU_CORES);
        dst.put(values, 0, limit);
    }

    public static void writeCpuCores(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_CPU_CORES + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Combined CPU usage as the last 10 slices of 100 MS (a histogram). This allows to identify spikes in load that max out the system, but only for a short amount of time. A value of UINT8_MAX implies the field is unused.
     */
    public int cpuCombined(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_CPU_COMBINED + (index * 1)));
    }

    public static void writeCpuCombined(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 10);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_CPU_COMBINED);
        dst.put(values, 0, limit);
    }

    public static void writeCpuCombined(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_CPU_COMBINED + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * GPU usage on the component in percent (100 - idle). A value of UINT8_MAX implies the field is unused.
     */
    public int gpuCores(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GPU_CORES + (index * 1)));
    }

    public static void writeGpuCores(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 4);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_GPU_CORES);
        dst.put(values, 0, limit);
    }

    public static void writeGpuCores(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_GPU_CORES + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Combined GPU usage as the last 10 slices of 100 MS (a histogram). This allows to identify spikes in load that max out the system, but only for a short amount of time. A value of UINT8_MAX implies the field is unused.
     */
    public int gpuCombined(int index) {
        return Byte.toUnsignedInt(buffer.get(offset + OFF_GPU_COMBINED + (index * 1)));
    }

    public static void writeGpuCombined(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 10);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_GPU_COMBINED);
        dst.put(values, 0, limit);
    }

    public static void writeGpuCombined(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_GPU_COMBINED + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Temperature of the board. A value of INT8_MAX implies the field is unused.
     */
    public int temperatureBoard() {
        return buffer.get(offset + OFF_TEMPERATURE_BOARD);
    }

    public static void writeTemperatureBoard(ByteBuffer buffer, int offset, byte value) {
        buffer.put(offset + OFF_TEMPERATURE_BOARD, (byte) value);
    }

    /**
     * Temperature of the CPU core. A value of INT8_MAX implies the field is unused.
     */
    public int temperatureCore(int index) {
        return buffer.get(offset + OFF_TEMPERATURE_CORE + (index * 1));
    }

    public static void writeTemperatureCore(ByteBuffer buffer, int offset, byte[] values) {
        int limit = Math.min(values.length, 8);
        ByteBuffer dst = buffer.duplicate();
        dst.position(offset + OFF_TEMPERATURE_CORE);
        dst.put(values, 0, limit);
    }

    public static void writeTemperatureCore(ByteBuffer buffer, int offset, int index, byte value) {
        int addr = offset + OFF_TEMPERATURE_CORE + (index * 1);
        buffer.put(addr, (byte) value);
    }

    /**
     * Fan speeds. A value of INT16_MAX implies the field is unused.
     */
    public short fanSpeed(int index) {
        return buffer.getShort(offset + OFF_FAN_SPEED + (index * 2));
    }

    public static void writeFanSpeed(ByteBuffer buffer, int offset, short[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putShort(offset + OFF_FAN_SPEED + (i * 2), (short) values[i]);
        }
    }

    public static void writeFanSpeed(ByteBuffer buffer, int offset, int index, short value) {
        int addr = offset + OFF_FAN_SPEED + (index * 2);
        buffer.putShort(addr, (short) value);
    }

    /**
     * Amount of used RAM on the component system. A value of UINT32_MAX implies the field is unused.
     */
    public long ramUsage() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_RAM_USAGE));
    }

    public static void writeRamUsage(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_RAM_USAGE, (int) value);
    }

    /**
     * Total amount of RAM on the component system. A value of UINT32_MAX implies the field is unused.
     */
    public long ramTotal() {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_RAM_TOTAL));
    }

    public static void writeRamTotal(ByteBuffer buffer, int offset, long value) {
        buffer.putInt(offset + OFF_RAM_TOTAL, (int) value);
    }

    /**
     * Storage type: 0: HDD, 1: SSD, 2: EMMC, 3: SD card (non-removable), 4: SD card (removable). A value of UINT32_MAX implies the field is unused.
     */
    public long storageType(int index) {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_STORAGE_TYPE + (index * 4)));
    }

    public static void writeStorageType(ByteBuffer buffer, int offset, long[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putInt(offset + OFF_STORAGE_TYPE + (i * 4), (int) values[i]);
        }
    }

    public static void writeStorageType(ByteBuffer buffer, int offset, int index, long value) {
        int addr = offset + OFF_STORAGE_TYPE + (index * 4);
        buffer.putInt(addr, (int) value);
    }

    /**
     * Amount of used storage space on the component system. A value of UINT32_MAX implies the field is unused.
     */
    public long storageUsage(int index) {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_STORAGE_USAGE + (index * 4)));
    }

    public static void writeStorageUsage(ByteBuffer buffer, int offset, long[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putInt(offset + OFF_STORAGE_USAGE + (i * 4), (int) values[i]);
        }
    }

    public static void writeStorageUsage(ByteBuffer buffer, int offset, int index, long value) {
        int addr = offset + OFF_STORAGE_USAGE + (index * 4);
        buffer.putInt(addr, (int) value);
    }

    /**
     * Total amount of storage space on the component system. A value of UINT32_MAX implies the field is unused.
     */
    public long storageTotal(int index) {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_STORAGE_TOTAL + (index * 4)));
    }

    public static void writeStorageTotal(ByteBuffer buffer, int offset, long[] values) {
        int limit = Math.min(values.length, 4);
        for (int i = 0; i < limit; i++) {
            buffer.putInt(offset + OFF_STORAGE_TOTAL + (i * 4), (int) values[i]);
        }
    }

    public static void writeStorageTotal(ByteBuffer buffer, int offset, int index, long value) {
        int addr = offset + OFF_STORAGE_TOTAL + (index * 4);
        buffer.putInt(addr, (int) value);
    }

    /**
     * Link type: 0-9: UART, 10-19: Wired network, 20-29: Wifi, 30-39: Point-to-point proprietary, 40-49: Mesh proprietary
     */
    public long linkType(int index) {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_LINK_TYPE + (index * 4)));
    }

    public static void writeLinkType(ByteBuffer buffer, int offset, long[] values) {
        int limit = Math.min(values.length, 6);
        for (int i = 0; i < limit; i++) {
            buffer.putInt(offset + OFF_LINK_TYPE + (i * 4), (int) values[i]);
        }
    }

    public static void writeLinkType(ByteBuffer buffer, int offset, int index, long value) {
        int addr = offset + OFF_LINK_TYPE + (index * 4);
        buffer.putInt(addr, (int) value);
    }

    /**
     * Network traffic from the component system. A value of UINT32_MAX implies the field is unused.
     */
    public long linkTxRate(int index) {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_LINK_TX_RATE + (index * 4)));
    }

    public static void writeLinkTxRate(ByteBuffer buffer, int offset, long[] values) {
        int limit = Math.min(values.length, 6);
        for (int i = 0; i < limit; i++) {
            buffer.putInt(offset + OFF_LINK_TX_RATE + (i * 4), (int) values[i]);
        }
    }

    public static void writeLinkTxRate(ByteBuffer buffer, int offset, int index, long value) {
        int addr = offset + OFF_LINK_TX_RATE + (index * 4);
        buffer.putInt(addr, (int) value);
    }

    /**
     * Network traffic to the component system. A value of UINT32_MAX implies the field is unused.
     */
    public long linkRxRate(int index) {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_LINK_RX_RATE + (index * 4)));
    }

    public static void writeLinkRxRate(ByteBuffer buffer, int offset, long[] values) {
        int limit = Math.min(values.length, 6);
        for (int i = 0; i < limit; i++) {
            buffer.putInt(offset + OFF_LINK_RX_RATE + (i * 4), (int) values[i]);
        }
    }

    public static void writeLinkRxRate(ByteBuffer buffer, int offset, int index, long value) {
        int addr = offset + OFF_LINK_RX_RATE + (index * 4);
        buffer.putInt(addr, (int) value);
    }

    /**
     * Network capacity from the component system. A value of UINT32_MAX implies the field is unused.
     */
    public long linkTxMax(int index) {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_LINK_TX_MAX + (index * 4)));
    }

    public static void writeLinkTxMax(ByteBuffer buffer, int offset, long[] values) {
        int limit = Math.min(values.length, 6);
        for (int i = 0; i < limit; i++) {
            buffer.putInt(offset + OFF_LINK_TX_MAX + (i * 4), (int) values[i]);
        }
    }

    public static void writeLinkTxMax(ByteBuffer buffer, int offset, int index, long value) {
        int addr = offset + OFF_LINK_TX_MAX + (index * 4);
        buffer.putInt(addr, (int) value);
    }

    /**
     * Network capacity to the component system. A value of UINT32_MAX implies the field is unused.
     */
    public long linkRxMax(int index) {
        return Integer.toUnsignedLong(buffer.getInt(offset + OFF_LINK_RX_MAX + (index * 4)));
    }

    public static void writeLinkRxMax(ByteBuffer buffer, int offset, long[] values) {
        int limit = Math.min(values.length, 6);
        for (int i = 0; i < limit; i++) {
            buffer.putInt(offset + OFF_LINK_RX_MAX + (i * 4), (int) values[i]);
        }
    }

    public static void writeLinkRxMax(ByteBuffer buffer, int offset, int index, long value) {
        int addr = offset + OFF_LINK_RX_MAX + (index * 4);
        buffer.putInt(addr, (int) value);
    }

    /**
     * Bitmap of status flags.
     */
    public int statusFlags() {
        return Short.toUnsignedInt(buffer.getShort(offset + OFF_STATUS_FLAGS));
    }

    public static void writeStatusFlags(ByteBuffer buffer, int offset, int value) {
        buffer.putShort(offset + OFF_STATUS_FLAGS, (short) value);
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
    public static int pack(ByteBuffer buffer, int offset, long timeUsec, long uptime, int type,
            byte[] cpuCores, byte[] cpuCombined, byte[] gpuCores, byte[] gpuCombined,
            byte temperatureBoard, byte[] temperatureCore, short[] fanSpeed, long ramUsage,
            long ramTotal, long[] storageType, long[] storageUsage, long[] storageTotal,
            long[] linkType, long[] linkTxRate, long[] linkRxRate, long[] linkTxMax,
            long[] linkRxMax, int statusFlags) {
        if (buffer.order() != ByteOrder.LITTLE_ENDIAN) buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(offset + OFF_TIME_USEC, timeUsec);
        buffer.putInt(offset + OFF_UPTIME, (int) uptime);
        buffer.put(offset + OFF_TYPE, (byte) type);
        int limit_cpuCores = Math.min(cpuCores.length, 8);
        ByteBuffer dst_cpuCores = buffer.duplicate();
        dst_cpuCores.position(offset + OFF_CPU_CORES);
        dst_cpuCores.put(cpuCores, 0, limit_cpuCores);
        int limit_cpuCombined = Math.min(cpuCombined.length, 10);
        ByteBuffer dst_cpuCombined = buffer.duplicate();
        dst_cpuCombined.position(offset + OFF_CPU_COMBINED);
        dst_cpuCombined.put(cpuCombined, 0, limit_cpuCombined);
        int limit_gpuCores = Math.min(gpuCores.length, 4);
        ByteBuffer dst_gpuCores = buffer.duplicate();
        dst_gpuCores.position(offset + OFF_GPU_CORES);
        dst_gpuCores.put(gpuCores, 0, limit_gpuCores);
        int limit_gpuCombined = Math.min(gpuCombined.length, 10);
        ByteBuffer dst_gpuCombined = buffer.duplicate();
        dst_gpuCombined.position(offset + OFF_GPU_COMBINED);
        dst_gpuCombined.put(gpuCombined, 0, limit_gpuCombined);
        buffer.put(offset + OFF_TEMPERATURE_BOARD, (byte) temperatureBoard);
        int limit_temperatureCore = Math.min(temperatureCore.length, 8);
        ByteBuffer dst_temperatureCore = buffer.duplicate();
        dst_temperatureCore.position(offset + OFF_TEMPERATURE_CORE);
        dst_temperatureCore.put(temperatureCore, 0, limit_temperatureCore);
        int limit_fanSpeed = Math.min(fanSpeed.length, 4);
        for (int i = 0; i < limit_fanSpeed; i++) {
            buffer.putShort(offset + OFF_FAN_SPEED + (i * 2), (short) fanSpeed[i]);
        }
        buffer.putInt(offset + OFF_RAM_USAGE, (int) ramUsage);
        buffer.putInt(offset + OFF_RAM_TOTAL, (int) ramTotal);
        int limit_storageType = Math.min(storageType.length, 4);
        for (int i = 0; i < limit_storageType; i++) {
            buffer.putInt(offset + OFF_STORAGE_TYPE + (i * 4), (int) storageType[i]);
        }
        int limit_storageUsage = Math.min(storageUsage.length, 4);
        for (int i = 0; i < limit_storageUsage; i++) {
            buffer.putInt(offset + OFF_STORAGE_USAGE + (i * 4), (int) storageUsage[i]);
        }
        int limit_storageTotal = Math.min(storageTotal.length, 4);
        for (int i = 0; i < limit_storageTotal; i++) {
            buffer.putInt(offset + OFF_STORAGE_TOTAL + (i * 4), (int) storageTotal[i]);
        }
        int limit_linkType = Math.min(linkType.length, 6);
        for (int i = 0; i < limit_linkType; i++) {
            buffer.putInt(offset + OFF_LINK_TYPE + (i * 4), (int) linkType[i]);
        }
        int limit_linkTxRate = Math.min(linkTxRate.length, 6);
        for (int i = 0; i < limit_linkTxRate; i++) {
            buffer.putInt(offset + OFF_LINK_TX_RATE + (i * 4), (int) linkTxRate[i]);
        }
        int limit_linkRxRate = Math.min(linkRxRate.length, 6);
        for (int i = 0; i < limit_linkRxRate; i++) {
            buffer.putInt(offset + OFF_LINK_RX_RATE + (i * 4), (int) linkRxRate[i]);
        }
        int limit_linkTxMax = Math.min(linkTxMax.length, 6);
        for (int i = 0; i < limit_linkTxMax; i++) {
            buffer.putInt(offset + OFF_LINK_TX_MAX + (i * 4), (int) linkTxMax[i]);
        }
        int limit_linkRxMax = Math.min(linkRxMax.length, 6);
        for (int i = 0; i < limit_linkRxMax; i++) {
            buffer.putInt(offset + OFF_LINK_RX_MAX + (i * 4), (int) linkRxMax[i]);
        }
        buffer.putShort(offset + OFF_STATUS_FLAGS, (short) statusFlags);
        return LENGTH_V2;
    }

    /**
     * Writes payload to buffer using a payload object. Returns LENGTH_V2.
     */
    public static int pack(ByteBuffer buffer, int offset, Payload payload) {
        return pack(buffer, offset, payload.timeUsec, payload.uptime, payload.type, payload.cpuCores, payload.cpuCombined, payload.gpuCores, payload.gpuCombined, payload.temperatureBoard, payload.temperatureCore, payload.fanSpeed, payload.ramUsage, payload.ramTotal, payload.storageType, payload.storageUsage, payload.storageTotal, payload.linkType, payload.linkTxRate, payload.linkRxRate, payload.linkTxMax, payload.linkRxMax, payload.statusFlags);
    }

    /**
     * Writes a MAVLink V1 packet. Returns total packet length.
     */
    public static int packV1(ByteBuffer buffer, int offset, int pktSequence, int pktSysId,
            int pktCompId, long timeUsec, long uptime, int type, byte[] cpuCores,
            byte[] cpuCombined, byte[] gpuCores, byte[] gpuCombined, byte temperatureBoard,
            byte[] temperatureCore, short[] fanSpeed, long ramUsage, long ramTotal,
            long[] storageType, long[] storageUsage, long[] storageTotal, long[] linkType,
            long[] linkTxRate, long[] linkRxRate, long[] linkTxMax, long[] linkRxMax,
            int statusFlags) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V1;
        pack(buffer, payloadOffset, timeUsec, uptime, type, cpuCores, cpuCombined, gpuCores, gpuCombined, temperatureBoard, temperatureCore, fanSpeed, ramUsage, ramTotal, storageType, storageUsage, storageTotal, linkType, linkTxRate, linkRxRate, linkTxMax, linkRxMax, statusFlags);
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
            byte[] pktSecretKey, int pktLinkId, long pktSignatureTimestamp, long timeUsec,
            long uptime, int type, byte[] cpuCores, byte[] cpuCombined, byte[] gpuCores,
            byte[] gpuCombined, byte temperatureBoard, byte[] temperatureCore, short[] fanSpeed,
            long ramUsage, long ramTotal, long[] storageType, long[] storageUsage,
            long[] storageTotal, long[] linkType, long[] linkTxRate, long[] linkRxRate,
            long[] linkTxMax, long[] linkRxMax, int statusFlags) {
        int payloadOffset = offset + MavlinkPacketView.HEADER_LEN_V2;
        pack(buffer, payloadOffset, timeUsec, uptime, type, cpuCores, cpuCombined, gpuCores, gpuCombined, temperatureBoard, temperatureCore, fanSpeed, ramUsage, ramTotal, storageType, storageUsage, storageTotal, linkType, linkTxRate, linkRxRate, linkTxMax, linkRxMax, statusFlags);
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
        public long timeUsec;

        public long uptime;

        public int type;

        public byte[] cpuCores;

        public byte[] cpuCombined;

        public byte[] gpuCores;

        public byte[] gpuCombined;

        public byte temperatureBoard;

        public byte[] temperatureCore;

        public short[] fanSpeed;

        public long ramUsage;

        public long ramTotal;

        public long[] storageType;

        public long[] storageUsage;

        public long[] storageTotal;

        public long[] linkType;

        public long[] linkTxRate;

        public long[] linkRxRate;

        public long[] linkTxMax;

        public long[] linkRxMax;

        public int statusFlags;

        public Payload reset() {
            this.timeUsec = 0L;
            this.uptime = 0L;
            this.type = 0;
            this.cpuCores = null;
            this.cpuCombined = null;
            this.gpuCores = null;
            this.gpuCombined = null;
            this.temperatureBoard = (byte) 0;
            this.temperatureCore = null;
            this.fanSpeed = null;
            this.ramUsage = 0L;
            this.ramTotal = 0L;
            this.storageType = null;
            this.storageUsage = null;
            this.storageTotal = null;
            this.linkType = null;
            this.linkTxRate = null;
            this.linkRxRate = null;
            this.linkTxMax = null;
            this.linkRxMax = null;
            this.statusFlags = 0;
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
