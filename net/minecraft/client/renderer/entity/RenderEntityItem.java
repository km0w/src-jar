/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import java.util.Random;
import net.ccbluex.avocado.features.module.modules.render.Chams;
import net.ccbluex.avocado.features.module.modules.render.ItemPhysics;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderEntityItem
extends Render<EntityItem> {
    private final RenderItem itemRenderer;
    private Random field_177079_e = new Random();

    public RenderEntityItem(RenderManager renderManagerIn, RenderItem p_i46167_2_) {
        super(renderManagerIn);
        this.itemRenderer = p_i46167_2_;
        this.shadowSize = 0.15f;
        this.shadowOpaque = 0.75f;
    }

    private int func_177077_a(EntityItem itemIn, double x, double y, double z, float p_177077_8_, IBakedModel ibakedmodel) {
        ItemPhysics itemPhysics = ItemPhysics.INSTANCE;
        ItemStack itemStack = itemIn.getEntityItem();
        Item item = itemStack.getItem();
        if (item == null || itemStack == null) {
            return 0;
        }
        GL11.glEnable(2884);
        GL11.glCullFace(1029);
        boolean isGui3d = ibakedmodel.isGui3d();
        int count2 = this.getItemCount(itemStack);
        float yOffset = 0.25f;
        float age = (float)itemIn.getAge() + p_177077_8_;
        float hoverStart = itemIn.hoverStart;
        boolean isPhysicsState = itemPhysics.handleEvents();
        boolean isRealistic = itemPhysics.getRealistic();
        float weight = isPhysicsState ? itemPhysics.getWeight() : 0.0f;
        float sinValue = MathHelper.sin(age / 10.0f + hoverStart) * 0.1f + 0.1f;
        if (isPhysicsState) {
            sinValue = 0.0f;
        }
        float scaleY = ibakedmodel.getItemCameraTransforms().getTransform((ItemCameraTransforms.TransformType)ItemCameraTransforms.TransformType.GROUND).scale.y;
        if (isPhysicsState) {
            GlStateManager.translate((float)x, (float)y, (float)z);
        } else {
            GlStateManager.translate((float)x, (float)y + sinValue + yOffset * scaleY, (float)z);
        }
        if (isGui3d) {
            GlStateManager.translate(0.0, 0.0, -0.08);
        } else {
            GlStateManager.translate(0.0, 0.0, -0.04);
        }
        if (isGui3d || this.renderManager.options != null) {
            float rotationYaw = (age / 20.0f + hoverStart) * 57.295776f;
            rotationYaw *= itemPhysics.getRotationSpeed() * (1.0f + Math.min(age / 360.0f, 1.0f));
            if (isPhysicsState) {
                if (itemIn.onGround) {
                    GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                    if (!isRealistic) {
                        GL11.glRotatef(itemIn.rotationYaw, 0.0f, 0.0f, 1.0f);
                    } else {
                        GL11.glRotatef(itemIn.rotationYaw, 0.0f, 1.0f, 0.6f);
                    }
                } else {
                    for (int a2 = 0; a2 < 7; ++a2) {
                        GL11.glRotatef(rotationYaw, weight, weight, 1.35f);
                    }
                }
            } else {
                GlStateManager.rotate(rotationYaw, 0.0f, 1.0f, 0.0f);
            }
        }
        if (!isGui3d) {
            float offsetX = -0.0f * (float)(count2 - 1) * 0.5f;
            float offsetY = -0.0f * (float)(count2 - 1) * 0.5f;
            float offsetZ = -0.09375f * (float)(count2 - 1) * 0.5f;
            GlStateManager.translate(offsetX, offsetY, offsetZ);
        }
        GL11.glDisable(2884);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        return count2;
    }

    private int getItemCount(ItemStack stack) {
        int size = stack.stackSize;
        if (size > 48) {
            return 5;
        }
        if (size > 32) {
            return 4;
        }
        if (size > 16) {
            return 3;
        }
        if (size > 1) {
            return 2;
        }
        return 1;
    }

    private int func_177078_a(ItemStack stack) {
        int i2 = 1;
        if (stack.stackSize > 48) {
            i2 = 5;
        } else if (stack.stackSize > 32) {
            i2 = 4;
        } else if (stack.stackSize > 16) {
            i2 = 3;
        } else if (stack.stackSize > 1) {
            i2 = 2;
        }
        return i2;
    }

    @Override
    public void doRender(EntityItem entity, double x, double y, double z, float entityYaw, float partialTicks) {
        Chams chams = Chams.INSTANCE;
        if (chams.handleEvents() && chams.getItems()) {
            GL11.glEnable(32823);
            GL11.glPolygonOffset(1.0f, -1000000.0f);
        }
        ItemStack itemstack = entity.getEntityItem();
        this.field_177079_e.setSeed(187L);
        boolean flag = false;
        if (this.bindEntityTexture(entity)) {
            this.renderManager.renderEngine.getTexture(this.getEntityTexture(entity)).setBlurMipmap(false, false);
            flag = true;
        }
        GlStateManager.enableRescaleNormal();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.pushMatrix();
        IBakedModel ibakedmodel = this.itemRenderer.getItemModelMesher().getItemModel(itemstack);
        int i2 = this.func_177077_a(entity, x, y, z, partialTicks, ibakedmodel);
        for (int j = 0; j < i2; ++j) {
            if (ibakedmodel.isGui3d()) {
                GlStateManager.pushMatrix();
                if (j > 0) {
                    float f = (this.field_177079_e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    float f1 = (this.field_177079_e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    float f2 = (this.field_177079_e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    GlStateManager.translate(f, f1, f2);
                }
                GlStateManager.scale(0.5f, 0.5f, 0.5f);
                ibakedmodel.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GROUND);
                this.itemRenderer.renderItem(itemstack, ibakedmodel);
                GlStateManager.popMatrix();
                continue;
            }
            GlStateManager.pushMatrix();
            ibakedmodel.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GROUND);
            this.itemRenderer.renderItem(itemstack, ibakedmodel);
            GlStateManager.popMatrix();
            float f3 = ibakedmodel.getItemCameraTransforms().ground.scale.x;
            float f4 = ibakedmodel.getItemCameraTransforms().ground.scale.y;
            float f5 = ibakedmodel.getItemCameraTransforms().ground.scale.z;
            GlStateManager.translate(0.0f * f3, 0.0f * f4, 0.046875f * f5);
        }
        GlStateManager.popMatrix();
        GlStateManager.disableRescaleNormal();
        GlStateManager.disableBlend();
        this.bindEntityTexture(entity);
        if (flag) {
            this.renderManager.renderEngine.getTexture(this.getEntityTexture(entity)).restoreLastBlurMipmap();
        }
        if (chams.handleEvents() && chams.getItems()) {
            GL11.glPolygonOffset(1.0f, 1000000.0f);
            GL11.glDisable(32823);
        }
        super.doRender(entity, x, y, z, entityYaw, partialTicks);
    }

    @Override
    public ResourceLocation getEntityTexture(EntityItem entity) {
        return TextureMap.locationBlocksTexture;
    }
}

