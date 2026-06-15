/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viaversion.util;

import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypeMap;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;

public final class ProtocolUtil {
    @SafeVarargs
    public static <P extends PacketType> Map<State, PacketTypeMap<P>> packetTypeMap(@Nullable Class<P> parent, Class<? extends P> ... packetTypeClasses) {
        if (parent == null) {
            return Collections.emptyMap();
        }
        EnumMap<State, PacketTypeMap<P>> map2 = new EnumMap<State, PacketTypeMap<P>>(State.class);
        for (Class<P> clazz : packetTypeClasses) {
            PacketType[] types = (PacketType[])clazz.getEnumConstants();
            Preconditions.checkArgument(types != null, "%s not an enum", clazz);
            Preconditions.checkArgument(types.length > 0, "Enum %s has no types", clazz);
            State state = types[0].state();
            map2.put(state, PacketTypeMap.of(clazz));
        }
        return map2;
    }

    public static String toNiceHex(int id) {
        String hex = Integer.toHexString(id).toUpperCase(Locale.ROOT);
        return ProtocolUtil.jvmdowngrader$concat$toNiceHex$1(hex.length() == 1 ? "0x0" : "0x", hex);
    }

    public static String toNiceName(Class<? extends Protocol> protocol) {
        return protocol.getSimpleName().replace("Protocol", "").replace("To", "->").replace("_", ".");
    }

    private static /* synthetic */ String jvmdowngrader$concat$toNiceHex$1(String string, String string2) {
        return string + string2;
    }
}

