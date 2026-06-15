/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import java.util.UUID;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.features.module.modules.movement.NoSlow;
import net.ccbluex.avocado.features.module.modules.render.SilentHotbarModule;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public class LayerHeldItem
implements LayerRenderer<EntityLivingBase> {
    private final RendererLivingEntity<?> livingEntityRenderer;

    public LayerHeldItem(RendererLivingEntity<?> livingEntityRendererIn) {
        this.livingEntityRenderer = livingEntityRendererIn;
    }

    @Override
    public void doRenderLayer(EntityLivingBase entity, float p_177141_2_, float p_177141_3_, float partialTicks, float p_177141_5_, float p_177141_6_, float p_177141_7_, float scale) {
        ItemStack itemstack;
        SilentHotbarModule module = SilentHotbarModule.INSTANCE;
        int slot = SilentHotbar.INSTANCE.renderSlot(module.handleEvents() && module.getKeepItemInHandInThirdPerson());
        ItemStack itemStack = itemstack = entity instanceof EntityPlayerSP ? ((EntityPlayerSP)entity).inventory.getStackInSlot(slot) : entity.getHeldItem();
        if (itemstack != null) {
            Item item;
            UUID uuid;
            EntityPlayer entityplayer;
            GlStateManager.pushMatrix();
            if (this.livingEntityRenderer.getMainModel().isChild) {
                float f = 0.5f;
                GlStateManager.translate(0.0f, 0.625f, 0.0f);
                GlStateManager.rotate(-20.0f, -1.0f, 0.0f, 0.0f);
                GlStateManager.scale(f, f, f);
            }
            if ((entityplayer = MinecraftInstance.mc.theWorld.getPlayerEntityByUUID(uuid = entity.getUniqueID())) != null && (entityplayer.isBlocking() || entityplayer instanceof EntityPlayerSP && (itemstack.getItem() instanceof ItemSword && KillAura.INSTANCE.getRenderBlocking() || NoSlow.INSTANCE.isUNCPBlocking()))) {
                if (entity.isSneaking()) {
                    ((ModelBiped)this.livingEntityRenderer.getMainModel()).postRenderArm(0.0325f);
                    GlStateManager.translate(-0.58f, 0.3f, -0.2f);
                    GlStateManager.rotate(-24390.0f, 137290.0f, -2009900.0f, -2054900.0f);
                } else {
                    ((ModelBiped)this.livingEntityRenderer.getMainModel()).postRenderArm(0.0325f);
                    GlStateManager.translate(-0.48f, 0.2f, -0.2f);
                    GlStateManager.rotate(-24390.0f, 137290.0f, -2009900.0f, -2054900.0f);
                }
            } else {
                ((ModelBiped)this.livingEntityRenderer.getMainModel()).postRenderArm(0.0625f);
            }
            GlStateManager.translate(-0.0625f, 0.4375f, 0.0625f);
            if (entity instanceof EntityPlayer && ((EntityPlayer)entity).fishEntity != null) {
                itemstack = new ItemStack(Items.fishing_rod, 0);
            }
            if ((item = itemstack.getItem()) instanceof ItemBlock && Block.getBlockFromItem(item).getRenderType() == 2) {
                GlStateManager.translate(0.0f, 0.1875f, -0.3125f);
                GlStateManager.rotate(20.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.rotate(45.0f, 0.0f, 1.0f, 0.0f);
                float f1 = 0.375f;
                GlStateManager.scale(-f1, -f1, f1);
            }
            if (entity.isSneaking()) {
                GlStateManager.translate(0.0f, 0.203125f, 0.0f);
            }
            MinecraftInstance.mc.getItemRenderer().renderItem(entity, itemstack, ItemCameraTransforms.TransformType.THIRD_PERSON);
            GlStateManager.popMatrix();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}

