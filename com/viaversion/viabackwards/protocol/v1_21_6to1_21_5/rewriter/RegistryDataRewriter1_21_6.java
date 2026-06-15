/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viabackwards.protocol.v1_21_6to1_21_5.rewriter;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viabackwards.api.BackwardsProtocol;
import com.viaversion.viabackwards.api.rewriters.BackwardsRegistryRewriter;
import com.viaversion.viabackwards.protocol.v1_21_6to1_21_5.storage.RegistryAndTags;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.KeyMappings;

public final class RegistryDataRewriter1_21_6
extends BackwardsRegistryRewriter {
    public RegistryDataRewriter1_21_6(BackwardsProtocol<?, ?, ?, ?> protocol) {
        super(protocol);
        this.remove("dialog");
    }

    @Override
    public RegistryEntry[] handle(UserConnection connection, String key, RegistryEntry[] entries2) {
        if (Key.stripMinecraftNamespace(key).equals("dialog")) {
            String[] keys2 = new String[entries2.length];
            for (int i2 = 0; i2 < entries2.length; ++i2) {
                keys2[i2] = Key.stripMinecraftNamespace(entries2[i2].key());
            }
            Object2ObjectArrayMap<String, CompoundTag> dialogs = new Object2ObjectArrayMap<String, CompoundTag>();
            for (RegistryEntry entry : entries2) {
                Tag tag = entry.tag();
                if (!(tag instanceof CompoundTag)) continue;
                CompoundTag tag2 = (CompoundTag)tag;
                dialogs.put(Key.stripMinecraftNamespace(entry.key()), tag2);
            }
            RegistryAndTags registryAndTags = connection.get(RegistryAndTags.class);
            registryAndTags.storeRegistry(new KeyMappings(keys2), dialogs);
        }
        return super.handle(connection, key, entries2);
    }
}

