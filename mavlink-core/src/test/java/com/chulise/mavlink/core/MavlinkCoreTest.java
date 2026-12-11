package com.chulise.mavlink.core;

import com.chulise.mavlink.messages.CommonDialect;
import com.chulise.mavlink.messages.HeartbeatView;
import org.junit.jupiter.api.Test;

import java.nio.ByteBuffer;

import static org.junit.jupiter.api.Assertions.*;

class MavlinkCoreTest
{
    @Test
    void packV2AndParseStrictRoundTrip()
    {
        ByteBuffer buffer = ByteBuffer.allocate(512);

        HeartbeatView.Payload payload = new HeartbeatView.Payload();
        payload.customMode = 0x11223344L;
        payload.type = 1;
        payload.autopilot = 2;
        payload.baseMode = 3;
        payload.systemStatus = 4;
        payload.mavlinkVersion = 3;

        MavlinkPacketWriter.Encoder encoder = MavlinkPacketWriter.builder()
                .sysId(1)
                .compId(1)
                .compatFlags(0)
                .incompatFlags(0)
                .trimExtensionZeros(true)
                .build();

        int total = HeartbeatView.packV2(buffer, 0, encoder, 7, 1234L, payload);

        MavlinkParser.Options options = MavlinkParser.Options.builder()
                .strict(true)
                .allowUnknown(false)
                .build();

        MavlinkParser parser = new MavlinkParser(options);
        MavlinkParser.ParseResult result = parser.next(buffer, 0, new CommonDialect());

        assertNotNull(result);
        assertEquals(total, result.length());

        MavlinkPacketView packet = result.view();
        HeartbeatView view = new HeartbeatView();
        view.wrap(packet);

        assertEquals(0x11223344L, view.customMode());
        assertEquals(1, view.type());
        assertEquals(2, view.autopilot());
        assertEquals(3, view.baseMode());
        assertEquals(4, view.systemStatus());
        assertEquals(3, view.mavlinkVersion());
    }

    @Test
    void signedV2RequiresValidSignature()
    {
        ByteBuffer buffer = ByteBuffer.allocate(512);
        byte[] key = new byte[32];
        for (int i = 0; i < key.length; i++)
        {
            key[i] = (byte) (i + 1);
        }

        HeartbeatView.Payload payload = new HeartbeatView.Payload();
        payload.customMode = 42L;
        payload.type = 2;
        payload.autopilot = 3;
        payload.baseMode = 4;
        payload.systemStatus = 5;
        payload.mavlinkVersion = 3;

        MavlinkPacketWriter.Encoder encoder = MavlinkPacketWriter.builder()
                .sysId(1)
                .compId(1)
                .compatFlags(0)
                .incompatFlags(0)
                .trimExtensionZeros(false)
                .signature(key, 9)
                .build();

        int total = HeartbeatView.packV2(buffer, 0, encoder, 9, 9999L, payload);

        MavlinkParser.Options options = MavlinkParser.Options.builder()
                .strict(true)
                .allowUnknown(true)
                .requireSignature(true)
                .requireSigned(true)
                .secretKey(key)
                .build();

        MavlinkParser parser = new MavlinkParser(options);
        MavlinkParser.ParseResult result = parser.next(buffer, 0, new CommonDialect());

        assertNotNull(result);
        assertEquals(total, result.length());
        assertTrue(result.view().hasSignature());
    }

    @Test
    void strictWithSpecProviderAllowsUnknownMessages()
    {
        ByteBuffer buffer = ByteBuffer.allocate(512);

        HeartbeatView.Payload payload = new HeartbeatView.Payload();
        payload.customMode = 7L;
        payload.type = 1;
        payload.autopilot = 1;
        payload.baseMode = 1;
        payload.systemStatus = 1;
        payload.mavlinkVersion = 3;

        MavlinkPacketWriter.Encoder encoder = MavlinkPacketWriter.builder()
                .sysId(1)
                .compId(1)
                .compatFlags(0)
                .incompatFlags(0)
                .trimExtensionZeros(true)
                .build();

        HeartbeatView.packV2(buffer, 0, encoder, 1, 0L, payload);

        MessageSpecProvider provider = id ->
        {
            if (id == HeartbeatView.ID)
            {
                return new MessageSpec(HeartbeatView.CRC, HeartbeatView.LENGTH_V1, HeartbeatView.LENGTH_V2);
            }
            return null;
        };

        MavlinkParser.Options options = MavlinkParser.Options.builder()
                .strict(true)
                .allowUnknown(false)
                .messageSpecProvider(provider)
                .build();

        MavlinkParser parser = new MavlinkParser(options);
        MavlinkParser.ParseResult result = parser.next(buffer, 0, null);

        assertNotNull(result);
    }
}
