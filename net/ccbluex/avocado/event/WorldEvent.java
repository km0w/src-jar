/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import kotlin.Metadata;
import net.ccbluex.avocado.event.Event;
import net.minecraft.client.multiplayer.WorldClient;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/event/WorldEvent;", "Lnet/ccbluex/avocado/event/Event;", "worldClient", "Lnet/minecraft/client/multiplayer/WorldClient;", "<init>", "(Lnet/minecraft/client/multiplayer/WorldClient;)V", "getWorldClient", "()Lnet/minecraft/client/multiplayer/WorldClient;", "Avocado"})
public final class WorldEvent
extends Event {
    @Nullable
    private final WorldClient worldClient;

    public WorldEvent(@Nullable WorldClient worldClient) {
        this.worldClient = worldClient;
    }

    @Nullable
    public final WorldClient getWorldClient() {
        return this.worldClient;
    }
}

