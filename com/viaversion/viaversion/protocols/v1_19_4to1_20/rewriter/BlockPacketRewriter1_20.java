/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.protocols.v1_19_4to1_20.rewriter;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.packet.ClientboundPackets1_19_4;
import com.viaversion.viaversion.protocols.v1_19_4to1_20.Protocol1_19_4To1_20;
import com.viaversion.viaversion.rewriter.BlockRewriter;
import com.viaversion.viaversion.util.ComponentUtil;

public final class BlockPacketRewriter1_20
extends BlockRewriter<ClientboundPackets1_19_4> {
    public BlockPacketRewriter1_20(Protocol1_19_4To1_20 protocol) {
        super(protocol, Types.BLOCK_POSITION1_14, Types.NAMED_COMPOUND_TAG);
    }

    @Override
    public void handleBlockEntity(UserConnection connection, BlockEntity blockEntity) {
        Tag glowing;
        Tag color;
        CompoundTag tag = blockEntity.tag();
        if (blockEntity.tag() == null || blockEntity.typeId() != 7 && blockEntity.typeId() != 8) {
            return;
        }
        CompoundTag frontText = new CompoundTag();
        tag.put("front_text", frontText);
        ListTag<StringTag> messages = new ListTag<StringTag>(StringTag.class);
        for (int i2 = 1; i2 < 5; ++i2) {
            Tag text = tag.remove(BlockPacketRewriter1_20.jvmdowngrader$concat$handleBlockEntity$1(i2));
            messages.add(text instanceof StringTag ? (StringTag)text : new StringTag(ComponentUtil.emptyJsonComponentString()));
        }
        frontText.put("messages", messages);
        ListTag<StringTag> filteredMessages = new ListTag<StringTag>(StringTag.class);
        for (int i3 = 1; i3 < 5; ++i3) {
            Tag text = tag.remove(BlockPacketRewriter1_20.jvmdowngrader$concat$handleBlockEntity$2(i3));
            filteredMessages.add(text instanceof StringTag ? (StringTag)text : messages.get(i3 - 1));
        }
        if (!filteredMessages.equals(messages)) {
            frontText.put("filtered_messages", filteredMessages);
        }
        if ((color = tag.remove("Color")) != null) {
            frontText.put("color", color);
        }
        if ((glowing = tag.remove("GlowingText")) != null) {
            frontText.put("has_glowing_text", glowing);
        }
    }

    private static /* synthetic */ String jvmdowngrader$concat$handleBlockEntity$1(int n) {
        return "Text" + n;
    }

    private static /* synthetic */ String jvmdowngrader$concat$handleBlockEntity$2(int n) {
        return "FilteredText" + n;
    }
}

