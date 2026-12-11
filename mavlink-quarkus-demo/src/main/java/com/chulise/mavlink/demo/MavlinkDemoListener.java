package com.chulise.mavlink.demo;

import com.chulise.mavlink.core.MavlinkPacketView;
import com.chulise.mavlink.messages.LocalPositionNedView;
import com.chulise.mavlink.quarkus.MavlinkListener;
import com.chulise.mavlink.quarkus.MavlinkSubscribe;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
@MavlinkListener("uav1")
public class MavlinkDemoListener
{
    private static final int MSG_ID_HEARTBEAT = 0;

    @Inject
    MavlinkDemoProbe probe;

    @MavlinkSubscribe(raw = true)
    public void onPacket(MavlinkPacketView packet)
    {
        if (packet.getMessageId() != MSG_ID_HEARTBEAT)
        {
            return;
        }
        probe.onHeartbeat(packet.getSysId(), packet.getCompId(), packet.getSequence());
    }

    @MavlinkSubscribe
    public void onLocalPosition(LocalPositionNedView view)
    {
        probe.onLocalPosition(view.x(), view.y(), view.z());
    }
}
