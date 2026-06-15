/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viaversion.protocols.v1_17to1_17_1.rewriter;

import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ClientboundPackets1_17;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ServerboundPackets1_17;
import com.viaversion.viaversion.protocols.v1_17to1_17_1.Protocol1_17To1_17_1;
import com.viaversion.viaversion.rewriter.ItemRewriter;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.Limit;
import java.util.Iterator;
import org.checkerframework.checker.nullness.qual.Nullable;

public final class ItemPacketRewriter1_17_1
extends ItemRewriter<ClientboundPackets1_17, ServerboundPackets1_17, Protocol1_17To1_17_1> {
    public ItemPacketRewriter1_17_1(Protocol1_17To1_17_1 protocol) {
        super(protocol, Types.ITEM1_13_2, Types.ITEM1_13_2_SHORT_ARRAY);
    }

    @Override
    public void registerPackets() {
        this.registerMerchantOffers(ClientboundPackets1_17.MERCHANT_OFFERS);
        this.registerSetEquipment(ClientboundPackets1_17.SET_EQUIPMENT);
        this.registerAdvancements(ClientboundPackets1_17.UPDATE_ADVANCEMENTS);
        new RecipeRewriter<ClientboundPackets1_17>(this.protocol).register(ClientboundPackets1_17.UPDATE_RECIPES);
        this.registerSetCreativeModeSlot(ServerboundPackets1_17.SET_CREATIVE_MODE_SLOT);
        ((Protocol1_17To1_17_1)this.protocol).registerClientbound(ClientboundPackets1_17.CONTAINER_SET_SLOT, wrapper -> {
            wrapper.passthrough(Types.BYTE);
            wrapper.write(Types.VAR_INT, 0);
            wrapper.passthrough(Types.SHORT);
            this.passthroughClientboundItem(wrapper);
        });
        ((Protocol1_17To1_17_1)this.protocol).registerClientbound(ClientboundPackets1_17.CONTAINER_SET_CONTENT, wrapper -> {
            wrapper.passthrough(Types.UNSIGNED_BYTE);
            wrapper.write(Types.VAR_INT, 0);
            Item[] items = wrapper.passthroughAndMap(Types.ITEM1_13_2_SHORT_ARRAY, Types.ITEM1_13_2_ARRAY);
            for (int i2 = 0; i2 < items.length; ++i2) {
                items[i2] = this.handleItemToClient(wrapper.user(), items[i2]);
            }
            wrapper.write(Types.ITEM1_13_2, null);
        });
        ((Protocol1_17To1_17_1)this.protocol).registerServerbound(ServerboundPackets1_17.CONTAINER_CLICK, wrapper -> {
            wrapper.passthrough(Types.BYTE);
            wrapper.read(Types.VAR_INT);
            wrapper.passthrough(Types.SHORT);
            wrapper.passthrough(Types.BYTE);
            wrapper.passthrough(Types.VAR_INT);
            int length = Limit.max(wrapper.passthrough(Types.VAR_INT), 128);
            for (int i2 = 0; i2 < length; ++i2) {
                wrapper.passthrough(Types.SHORT);
                wrapper.write(Types.ITEM1_13_2, this.handleItemToServer(wrapper.user(), wrapper.read(Types.ITEM1_13_2)));
            }
            wrapper.write(Types.ITEM1_13_2, this.handleItemToServer(wrapper.user(), wrapper.read(Types.ITEM1_13_2)));
        });
    }

    @Override
    public Item handleItemToClient(UserConnection connection, Item item) {
        if (item == null) {
            return null;
        }
        CompoundTag tag = item.tag();
        if (tag == null) {
            return item;
        }
        int hideFlags = tag.getInt("HideFlags");
        if ((hideFlags & 1) == 0) {
            this.replaceInvalidEnchantments(tag, "Enchantments");
        }
        if ((hideFlags & 0x20) == 0) {
            this.replaceInvalidEnchantments(tag, "StoredEnchantments");
        }
        return item;
    }

    @Override
    public @Nullable Item handleItemToServer(UserConnection connection, @Nullable Item item) {
        if (item == null) {
            return null;
        }
        CompoundTag tag = item.tag();
        if (tag == null) {
            return item;
        }
        this.restoreInvalidEnchantments(tag, "Enchantments");
        this.restoreInvalidEnchantments(tag, "StoredEnchantments");
        return item;
    }

    private void replaceInvalidEnchantments(CompoundTag tag, String tagName) {
        ListTag<CompoundTag> enchantments = tag.getListTag(tagName, CompoundTag.class);
        if (enchantments == null) {
            return;
        }
        boolean hasInvalidLevel = false;
        Iterator iterator2 = enchantments.getValue().iterator();
        while (iterator2.hasNext()) {
            CompoundTag enchantment = (CompoundTag)iterator2.next();
            short lvl = enchantment.getShort("lvl");
            if (lvl >= 0 && lvl <= 255) continue;
            hasInvalidLevel = true;
            break;
        }
        if (!hasInvalidLevel) {
            return;
        }
        tag.put(this.nbtTagName(tagName), new ByteTag(true));
        int originalHideFlags = tag.getInt("HideFlags");
        tag.put(this.nbtTagName("HideFlags"), new ByteTag((byte)originalHideFlags));
        int hideBit = tagName.equals("Enchantments") ? 1 : 32;
        tag.put("HideFlags", new ByteTag((byte)(originalHideFlags | hideBit)));
        CompoundTag display = tag.getCompoundTag("display");
        if (display != null) {
            tag.put(this.nbtTagName("display"), display.copy());
        } else {
            display = new CompoundTag();
            tag.put("display", display);
        }
        ListTag<StringTag> lore = display.getListTag("Lore", StringTag.class);
        if (lore == null) {
            lore = new ListTag<StringTag>(StringTag.class);
            display.put("Lore", lore);
        }
        for (int i2 = enchantments.size() - 1; i2 >= 0; --i2) {
            CompoundTag enchantment = enchantments.get(i2);
            String id = enchantment.getString("id");
            if (id == null) continue;
            short lvl = enchantment.getShort("lvl");
            Key key = Key.of(id);
            lore.getValue().add(0, new StringTag(ItemPacketRewriter1_17_1.jvmdowngrader$concat$replaceInvalidEnchantments$1(key.namespace(), key.path(), lvl)));
        }
    }

    private void restoreInvalidEnchantments(CompoundTag tag, String tagName) {
        Tag display;
        Tag marker = tag.remove(this.nbtTagName(tagName));
        if (marker == null) {
            return;
        }
        Tag hideFlags = tag.remove(this.nbtTagName("HideFlags"));
        if (hideFlags != null) {
            if (((ByteTag)hideFlags).asByte() == 0) {
                tag.remove("HideFlags");
            } else {
                tag.put("HideFlags", hideFlags);
            }
        }
        if ((display = tag.remove(this.nbtTagName("display"))) != null) {
            tag.put("display", display);
        } else {
            tag.remove("display");
        }
    }

    private static /* synthetic */ String jvmdowngrader$concat$replaceInvalidEnchantments$1(String string, String string2, short s) {
        return "{\"italic\":false,\"color\":\"gray\",\"translate\":\"enchantment." + string + "." + string2 + "\",\"extra\":[\" \",{\"translate\":\"enchantment.level." + s + "\"}]}";
    }
}

