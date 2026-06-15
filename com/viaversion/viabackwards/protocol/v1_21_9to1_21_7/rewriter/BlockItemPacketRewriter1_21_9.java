/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.rewriter;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viabackwards.api.rewriters.BackwardsStructuredItemRewriter;
import com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.Protocol1_21_9To1_21_7;
import com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.storage.DimensionScaleStorage;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.GameProfile;
import com.viaversion.viaversion.api.minecraft.ResolvableProfile;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataContainer;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_21_5;
import com.viaversion.viaversion.protocols.v1_21_4to1_21_5.rewriter.RecipeDisplayRewriter1_21_5;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ServerboundPacket1_21_6;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ServerboundPackets1_21_6;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundPacket1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundPackets1_21_9;
import com.viaversion.viaversion.rewriter.block.BlockRewriter1_21_5;

public final class BlockItemPacketRewriter1_21_9
extends BackwardsStructuredItemRewriter<ClientboundPacket1_21_9, ServerboundPacket1_21_6, Protocol1_21_9To1_21_7> {
    public BlockItemPacketRewriter1_21_9(Protocol1_21_9To1_21_7 protocol) {
        super(protocol);
    }

    @Override
    public void registerPackets() {
        BlockRewriter1_21_5<ClientboundPackets1_21_9> blockRewriter = new BlockRewriter1_21_5<ClientboundPackets1_21_9>(this.protocol);
        blockRewriter.registerBlockEvent(ClientboundPackets1_21_9.BLOCK_EVENT);
        blockRewriter.registerBlockUpdate(ClientboundPackets1_21_9.BLOCK_UPDATE);
        blockRewriter.registerSectionBlocksUpdate1_20(ClientboundPackets1_21_9.SECTION_BLOCKS_UPDATE);
        blockRewriter.registerLevelEvent1_21(ClientboundPackets1_21_9.LEVEL_EVENT, 2001);
        blockRewriter.registerLevelChunk1_19(ClientboundPackets1_21_9.LEVEL_CHUNK_WITH_LIGHT, ChunkType1_21_5::new);
        blockRewriter.registerBlockEntityData(ClientboundPackets1_21_9.BLOCK_ENTITY_DATA);
        this.registerSetCursorItem(ClientboundPackets1_21_9.SET_CURSOR_ITEM);
        this.registerSetPlayerInventory(ClientboundPackets1_21_9.SET_PLAYER_INVENTORY);
        this.registerCooldown1_21_2(ClientboundPackets1_21_9.COOLDOWN);
        this.registerSetContent1_21_2(ClientboundPackets1_21_9.CONTAINER_SET_CONTENT);
        this.registerSetSlot1_21_2(ClientboundPackets1_21_9.CONTAINER_SET_SLOT);
        this.registerAdvancements1_20_3(ClientboundPackets1_21_9.UPDATE_ADVANCEMENTS);
        this.registerMerchantOffers1_20_5(ClientboundPackets1_21_9.MERCHANT_OFFERS);
        this.registerContainerClick1_21_5(ServerboundPackets1_21_6.CONTAINER_CLICK);
        this.registerSetCreativeModeSlot1_21_5(ServerboundPackets1_21_6.SET_CREATIVE_MODE_SLOT);
        RecipeDisplayRewriter1_21_5<ClientboundPackets1_21_9> recipeRewriter = new RecipeDisplayRewriter1_21_5<ClientboundPackets1_21_9>(this.protocol);
        recipeRewriter.registerUpdateRecipes(ClientboundPackets1_21_9.UPDATE_RECIPES);
        recipeRewriter.registerRecipeBookAdd(ClientboundPackets1_21_9.RECIPE_BOOK_ADD);
        recipeRewriter.registerPlaceGhostRecipe(ClientboundPackets1_21_9.PLACE_GHOST_RECIPE);
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.INITIALIZE_BORDER, this::updateBorderCenter);
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.SET_BORDER_CENTER, this::updateBorderCenter);
    }

    @Override
    protected void handleItemDataComponentsToClient(UserConnection connection, Item item, StructuredDataContainer container) {
        super.handleItemDataComponentsToClient(connection, item, container);
        com.viaversion.viaversion.protocols.v1_21_7to1_21_9.rewriter.BlockItemPacketRewriter1_21_9.downgradeData(item, container);
    }

    @Override
    protected void handleItemDataComponentsToServer(UserConnection connection, Item item, StructuredDataContainer container) {
        super.handleItemDataComponentsToServer(connection, item, container);
        com.viaversion.viaversion.protocols.v1_21_7to1_21_9.rewriter.BlockItemPacketRewriter1_21_9.upgradeData(item, container);
    }

    @Override
    protected void backupInconvertibleData(UserConnection connection, Item item, StructuredDataContainer dataContainer, CompoundTag backupTag) {
        super.backupInconvertibleData(connection, item, dataContainer, backupTag);
        ResolvableProfile profile = dataContainer.get(StructuredDataKey.PROFILE1_21_9);
        if (profile != null) {
            CompoundTag profileTag = new CompoundTag();
            if (profile.bodyTexture() != null) {
                profileTag.putString("body_texture", profile.bodyTexture());
            }
            if (profile.capeTexture() != null) {
                profileTag.putString("cape_texture", profile.capeTexture());
            }
            if (profile.elytraTexture() != null) {
                profileTag.putString("elytra_texture", profile.elytraTexture());
            }
            if (profile.modelType() != null) {
                profileTag.putBoolean("model", profile.modelType() == 0);
            }
            if (!profileTag.isEmpty()) {
                backupTag.put("profile", profileTag);
            }
        }
    }

    @Override
    protected void restoreBackupData(Item item, StructuredDataContainer container, CompoundTag customData) {
        super.restoreBackupData(item, container, customData);
        Tag tag = customData.remove(this.nbtTagName("backup"));
        if (!(tag instanceof CompoundTag)) {
            return;
        }
        CompoundTag backupTag = (CompoundTag)tag;
        CompoundTag profileTag = backupTag.getCompoundTag("profile");
        if (profileTag != null) {
            container.replace(StructuredDataKey.PROFILE1_20_5, StructuredDataKey.PROFILE1_21_9, profile -> new ResolvableProfile((GameProfile)profile, profileTag.getString("body_texture"), profileTag.getString("cape_texture"), profileTag.getString("elytra_texture"), profileTag.contains("model") ? Integer.valueOf(profileTag.getBoolean("model") ? 0 : 1) : null));
        }
    }

    private void updateBorderCenter(PacketWrapper wrapper) {
        double centerX = wrapper.read(Types.DOUBLE);
        double centerZ = wrapper.read(Types.DOUBLE);
        Object tracker = ((Protocol1_21_9To1_21_7)this.protocol).getEntityRewriter().tracker(wrapper.user());
        if (tracker.currentDimensionId() != -1) {
            double scale = wrapper.user().get(DimensionScaleStorage.class).getScale(tracker.currentDimensionId());
            centerX *= scale;
            centerZ *= scale;
        }
        wrapper.write(Types.DOUBLE, centerX);
        wrapper.write(Types.DOUBLE, centerZ);
    }
}

