/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viaversion.api.protocol.packet.mapping;

import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.packet.mapping.PacketIdMapping;
import com.viaversion.viaversion.api.protocol.packet.mapping.PacketTypeMapping;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import org.checkerframework.checker.nullness.qual.Nullable;

public interface PacketMapping {
    public void applyType(PacketWrapper var1);

    public @Nullable PacketHandler handler();

    public void appendHandler(PacketHandler var1);

    public static PacketMapping of(int mappedPacketId, @Nullable PacketHandler handler2) {
        return new PacketIdMapping(mappedPacketId, handler2);
    }

    public static PacketMapping of(@Nullable PacketType mappedPacketType, @Nullable PacketHandler handler2) {
        return new PacketTypeMapping(mappedPacketType, handler2);
    }
}

