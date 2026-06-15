/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viabackwards.protocol.v1_20_5to1_20_3.rewriter;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viabackwards.protocol.v1_20_5to1_20_3.Protocol1_20_5To1_20_3;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.BannerPatterns1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundPacket1_20_5;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.util.Key;
import org.checkerframework.checker.nullness.qual.Nullable;

public final class BlockPacketRewriter1_20_5
extends BlockRewriter<ClientboundPacket1_20_5> {
    public BlockPacketRewriter1_20_5(Protocol1_20_5To1_20_3 protocol) {
        super(protocol, Types.BLOCK_POSITION1_14, Types.COMPOUND_TAG);
    }

    @Override
    public void handleBlockEntity(UserConnection connection, BlockEntity blockEntity) {
        this.updateBlockEntityTag(blockEntity.tag());
    }

    public void updateBlockEntityTag(@Nullable CompoundTag tag) {
        if (tag == null) {
            return;
        }
        Tag profileTag = tag.remove("profile");
        if (profileTag instanceof StringTag) {
            tag.put("SkullOwner", profileTag);
        } else if (profileTag instanceof CompoundTag) {
            this.updateProfileTag(tag, (CompoundTag)profileTag);
        }
        ListTag<CompoundTag> patternsTag = tag.getListTag("patterns", CompoundTag.class);
        if (patternsTag != null) {
            for (CompoundTag patternTag : patternsTag) {
                String pattern = patternTag.getString("pattern", "");
                String color = patternTag.getString("color");
                String compactIdentifier = BannerPatterns1_20_5.fullIdToCompact(Key.stripMinecraftNamespace(pattern));
                if (compactIdentifier == null || color == null) continue;
                patternTag.remove("pattern");
                patternTag.remove("color");
                patternTag.putString("Pattern", compactIdentifier);
                patternTag.putInt("Color", BlockPacketRewriter1_20_5.colorId(color));
            }
            tag.remove("patterns");
            tag.put("Patterns", patternsTag);
        }
    }

    private void updateProfileTag(CompoundTag tag, CompoundTag profileTag) {
        ListTag<CompoundTag> propertiesListTag;
        IntArrayTag idTag;
        CompoundTag skullOwnerTag = new CompoundTag();
        tag.put("SkullOwner", skullOwnerTag);
        String name = profileTag.getString("name");
        if (name != null) {
            skullOwnerTag.putString("Name", name);
        }
        if ((idTag = profileTag.getIntArrayTag("id")) != null) {
            skullOwnerTag.put("Id", idTag);
        }
        if ((propertiesListTag = profileTag.getListTag("properties", CompoundTag.class)) == null) {
            return;
        }
        CompoundTag propertiesTag = new CompoundTag();
        for (CompoundTag propertyTag : propertiesListTag) {
            String property = propertyTag.getString("name", "");
            String value = propertyTag.getString("value", "");
            String signature = propertyTag.getString("signature");
            ListTag<CompoundTag> list = new ListTag<CompoundTag>(CompoundTag.class);
            CompoundTag updatedPropertyTag = new CompoundTag();
            updatedPropertyTag.putString("Value", value);
            if (signature != null) {
                updatedPropertyTag.putString("Signature", signature);
            }
            list.add(updatedPropertyTag);
            propertiesTag.put(property, list);
        }
        skullOwnerTag.put("Properties", propertiesTag);
    }

    private static int colorId(String color) {
        int n;
        switch (color) {
            case "orange": {
                n = 1;
                break;
            }
            case "magenta": {
                n = 2;
                break;
            }
            case "light_blue": {
                n = 3;
                break;
            }
            case "yellow": {
                n = 4;
                break;
            }
            case "lime": {
                n = 5;
                break;
            }
            case "pink": {
                n = 6;
                break;
            }
            case "gray": {
                n = 7;
                break;
            }
            case "light_gray": {
                n = 8;
                break;
            }
            case "cyan": {
                n = 9;
                break;
            }
            case "purple": {
                n = 10;
                break;
            }
            case "blue": {
                n = 11;
                break;
            }
            case "brown": {
                n = 12;
                break;
            }
            case "green": {
                n = 13;
                break;
            }
            case "red": {
                n = 14;
                break;
            }
            case "black": {
                n = 15;
                break;
            }
            default: {
                n = 0;
            }
        }
        return n;
    }
}

