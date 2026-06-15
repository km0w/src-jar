/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.version.Ref
 *  xyz.wagyourtail.jvmdg.version.Stub
 */
package com.viaversion.viabackwards.protocol.v1_21_5to1_21_4.rewriter;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viabackwards.api.BackwardsProtocol;
import com.viaversion.viabackwards.api.rewriters.BackwardsRegistryRewriter;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import xyz.wagyourtail.jvmdg.version.Ref;
import xyz.wagyourtail.jvmdg.version.Stub;

public final class RegistryDataRewriter1_21_5
extends BackwardsRegistryRewriter {
    public RegistryDataRewriter1_21_5(BackwardsProtocol<?, ?, ?, ?> protocol) {
        super(protocol);
        List<String> newRegistries = RegistryDataRewriter1_21_5.jvmdg$inlined$of("pig_variant", "cow_variant", "frog_variant", "cat_variant", "chicken_variant", "test_environment", "test_instance", "wolf_sound_variant");
        for (String registry : newRegistries) {
            this.remove(registry);
        }
    }

    @Override
    public RegistryEntry[] handle(UserConnection connection, String key, RegistryEntry[] entries2) {
        boolean trimPatternRegistry = key.equals("trim_pattern");
        if (trimPatternRegistry || key.equals("trim_material")) {
            this.updateTrim(entries2, trimPatternRegistry ? "template_item" : "ingredient");
            return super.handle(connection, key, entries2);
        }
        if (key.equals("enchantment")) {
            this.updateEnchantment(entries2);
            return super.handle(connection, key, entries2);
        }
        if (!key.equals("wolf_variant")) {
            return super.handle(connection, key, entries2);
        }
        for (RegistryEntry entry : entries2) {
            if (entry.tag() == null) continue;
            CompoundTag variant = (CompoundTag)entry.tag();
            CompoundTag assets = (CompoundTag)variant.remove("assets");
            variant.put("wild_texture", assets.get("wild"));
            variant.put("tame_texture", assets.get("tame"));
            variant.put("angry_texture", assets.get("angry"));
            variant.put("biomes", new ListTag<StringTag>(StringTag.class));
        }
        return entries2;
    }

    private void updateTrim(RegistryEntry[] entries2, String itemKey) {
        for (RegistryEntry entry : entries2) {
            if (entry.tag() == null) continue;
            CompoundTag tag = (CompoundTag)entry.tag();
            tag.putString(itemKey, "stone");
        }
    }

    private void updateEnchantment(RegistryEntry[] entries2) {
        for (RegistryEntry entry : entries2) {
            CompoundTag enchantment;
            ListTag<StringTag> slots;
            if (entry.tag() == null || (slots = (enchantment = (CompoundTag)entry.tag()).getListTag("slots", StringTag.class)) == null) continue;
            slots.getValue().removeIf(tag -> tag.getValue().equals("saddle"));
        }
    }

    @Stub(ref=@Ref(value="Ljava/util/List;"))
    private static /* synthetic */ <E> List<E> jvmdg$inlined$of(E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8) {
        return Collections.unmodifiableList(Arrays.asList(e1, e2, e3, e4, e5, e6, e7, e8));
    }
}

