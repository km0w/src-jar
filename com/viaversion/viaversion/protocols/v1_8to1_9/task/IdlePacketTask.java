/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.protocols.v1_8to1_9.task;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.protocols.v1_8to1_9.provider.MovementTransmitterProvider;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.MovementTracker;

public final class IdlePacketTask
implements Runnable {
    @Override
    public void run() {
        for (UserConnection connection : Via.getManager().getConnectionManager().getConnections()) {
            long nextIdleUpdate;
            MovementTracker tracker;
            if (!connection.isActive() || (tracker = connection.get(MovementTracker.class)) == null || (nextIdleUpdate = tracker.getNextIdlePacket()) > System.currentTimeMillis()) continue;
            Via.getManager().getProviders().get(MovementTransmitterProvider.class).sendPlayer(connection);
        }
    }
}

