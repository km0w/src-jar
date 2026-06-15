/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viaversion.api.protocol.packet.mapping;

import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.packet.mapping.PacketMapping;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import org.checkerframework.checker.nullness.qual.Nullable;

final class PacketTypeMapping
implements PacketMapping {
    private final PacketType mappedPacketType;
    private PacketHandler handler;

    PacketTypeMapping(@Nullable PacketType mappedPacketType, @Nullable PacketHandler handler2) {
        this.mappedPacketType = mappedPacketType;
        this.handler = handler2;
    }

    @Override
    public void applyType(PacketWrapper wrapper) {
        if (this.mappedPacketType != null) {
            wrapper.setPacketType(this.mappedPacketType);
        }
    }

    @Override
    public void appendHandler(PacketHandler handler2) {
        this.handler = this.handler == null ? handler2 : this.handler.then(handler2);
    }

    @Override
    public @Nullable PacketHandler handler() {
        return this.handler;
    }
}

