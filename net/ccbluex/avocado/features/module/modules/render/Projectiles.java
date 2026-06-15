/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.minecraft.block.material.Material;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Cylinder;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001b\u001a\u00020\u001c\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010 \u001a\u00020\u001c\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b!\u0010\u001e\u00a8\u0006#"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/Projectiles;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "maxTrailSize", "", "getMaxTrailSize", "()I", "maxTrailSize$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "colorMode", "", "getColorMode", "()Ljava/lang/String;", "colorMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "trailPositions", "", "Lnet/minecraft/entity/Entity;", "Lkotlin/collections/ArrayDeque;", "Lnet/ccbluex/avocado/features/module/modules/render/Projectiles$ProjectilePos;", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onUpdate", "getOnUpdate", "ProjectilePos", "Avocado"})
@SourceDebugExtension(value={"SMAP\nProjectiles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Projectiles.kt\nnet/ccbluex/avocado/features/module/modules/render/Projectiles\n+ 2 RenderExtensions.kt\nnet/ccbluex/avocado/utils/render/RenderExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,392:1\n8#2,9:393\n1734#3,3:402\n381#4,7:405\n22#5,7:412\n22#5,7:419\n*S KotlinDebug\n*F\n+ 1 Projectiles.kt\nnet/ccbluex/avocado/features/module/modules/render/Projectiles\n*L\n316#1:393,9\n387#1:402,3\n362#1:405,7\n51#1:412,7\n348#1:419,7\n*E\n"})
public final class Projectiles
extends Module {
    @NotNull
    public static final Projectiles INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntValue maxTrailSize$delegate;
    @NotNull
    private static final ListValue colorMode$delegate;
    @NotNull
    private static final ColorValue color$delegate;
    @NotNull
    private static final Map<Entity, ArrayDeque<ProjectilePos>> trailPositions;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onUpdate;

    private Projectiles() {
        super("Projectiles", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final int getMaxTrailSize() {
        return ((Number)maxTrailSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    private final String getColorMode() {
        return (String)colorMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final Color getColor() {
        return color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    private static final boolean color_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getColorMode(), "Custom");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onRender3D$lambda$2(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WorldClient worldClient = Projectiles.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient theWorld = worldClient;
        RenderManager renderManager = INSTANCE.getMc().getRenderManager();
        for (Entity entry : theWorld.loadedEntityList) {
            Object posBefore;
            Color color;
            ItemStack heldStack;
            if (!(entry instanceof EntityLivingBase) || ((EntityLivingBase)entry).getHeldItem() == null || !EntityUtils.INSTANCE.isSelected(entry, false)) continue;
            Item item = heldStack.getItem();
            boolean isBow = false;
            float motionFactor = 1.5f;
            float motionSlowdown = 0.99f;
            float gravity = 0.0f;
            float size = 0.0f;
            Object object = item;
            if (object instanceof ItemBow) {
                isBow = true;
                gravity = 0.05f;
                size = 0.3f;
                if (entry instanceof EntityPlayer) {
                    if (!((EntityPlayer)entry).isUsingItem()) continue;
                    float power = (float)((EntityPlayer)entry).getItemInUseDuration() / 20.0f;
                    if ((power = (power * power + power * 2.0f) / 3.0f) < 0.1f) continue;
                    if (power > 1.0f) {
                        power = 1.0f;
                    }
                    motionFactor = power * 3.0f;
                } else {
                    motionFactor = 3.0f;
                }
            } else if (object instanceof ItemFishingRod) {
                gravity = 0.04f;
                size = 0.25f;
                motionSlowdown = 0.92f;
            } else if (object instanceof ItemPotion) {
                if (!ItemUtilsKt.isSplashPotion(heldStack)) continue;
                gravity = 0.05f;
                size = 0.25f;
                motionFactor = 0.5f;
            } else {
                if (!(object instanceof ItemSnowball) && !(object instanceof ItemEnderPearl) && !(object instanceof ItemEgg)) continue;
                gravity = 0.03f;
                size = 0.25f;
            }
            object = PlayerExtensionKt.getRotation(entry);
            float yaw = ((Rotation)object).component1();
            float pitch = ((Rotation)object).component2();
            double yawRadians = MathExtensionsKt.toRadiansD(yaw);
            double pitchRadians = MathExtensionsKt.toRadiansD(pitch);
            Vec3 pos = PlayerExtensionKt.interpolatedPosition$default(entry, PlayerExtensionKt.getLastTickPos(entry), null, 2, null);
            double posX = pos.xCoord - Math.cos(yawRadians) * (double)0.16f;
            double posY = pos.yCoord + (double)((EntityLivingBase)entry).getEyeHeight() - (double)0.1f;
            double posZ = pos.zCoord - Math.sin(yawRadians) * (double)0.16f;
            double motionX = -Math.sin(yawRadians) * Math.cos(pitchRadians) * (isBow ? 1.0 : 0.4);
            double motionY = (double)(-((float)Math.sin(MathExtensionsKt.toRadians(pitch + (float)(item instanceof ItemPotion ? -20 : 0))))) * (isBow ? 1.0 : 0.4);
            double motionZ = Math.cos(yawRadians) * Math.cos(pitchRadians) * (isBow ? 1.0 : 0.4);
            double distance = Math.sqrt(motionX * motionX + motionY * motionY + motionZ * motionZ);
            motionX /= distance;
            motionY /= distance;
            motionZ /= distance;
            motionX *= (double)motionFactor;
            motionY *= (double)motionFactor;
            motionZ *= (double)motionFactor;
            MovingObjectPosition landingPosition = null;
            boolean hasLanded = false;
            boolean hitEntity = false;
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            GL11.glPushMatrix();
            GL11.glDepthMask(false);
            int[] nArray = new int[]{3042, 2848};
            RenderUtils.INSTANCE.enableGlCap(nArray);
            nArray = new int[]{2929, 3008, 3553};
            RenderUtils.INSTANCE.disableGlCap(nArray);
            GL11.glBlendFunc(770, 771);
            GL11.glHint(3154, 4354);
            String string = INSTANCE.getColorMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            if (Intrinsics.areEqual(string, "bowpower")) {
                Color color2 = Color.RED;
                Intrinsics.checkNotNullExpressionValue(color2, "RED");
                Color color3 = Color.GREEN;
                Intrinsics.checkNotNullExpressionValue(color3, "GREEN");
                color = ColorUtils.INSTANCE.interpolateHSB(color2, color3, motionFactor / (float)30 * (float)10);
            } else {
                color = INSTANCE.getColor();
            }
            RenderUtils.INSTANCE.glColor(color);
            GL11.glLineWidth(2.0f);
            worldRenderer.begin(3, DefaultVertexFormats.POSITION);
            while (!hasLanded && posY > 0.0) {
                posBefore = new Vec3(posX, posY, posZ);
                Vec3 posAfter = new Vec3(posX + motionX, posY + motionY, posZ + motionZ);
                landingPosition = theWorld.rayTraceBlocks((Vec3)posBefore, posAfter, false, true, false);
                posBefore = new Vec3(posX, posY, posZ);
                posAfter = new Vec3(posX + motionX, posY + motionY, posZ + motionZ);
                if (landingPosition != null) {
                    hasLanded = true;
                    Vec3 vec3 = landingPosition.hitVec;
                    Intrinsics.checkNotNullExpressionValue(vec3, "hitVec");
                    posAfter = MathExtensionsKt.copy$default(vec3, 0.0, 0.0, 0.0, 7, null);
                }
                AxisAlignedBB arrowBox = new AxisAlignedBB(posX - (double)size, posY - (double)size, posZ - (double)size, posX + (double)size, posY + (double)size, posZ + (double)size).addCoord(motionX, motionY, motionZ).expand(1.0, 1.0, 1.0);
                int chunkMinX = (int)((arrowBox.minX - (double)2) / (double)16);
                int chunkMaxX = (int)((arrowBox.maxX + 2.0) / 16.0);
                int chunkMinZ = (int)((arrowBox.minZ - 2.0) / 16.0);
                int chunkMaxZ = (int)((arrowBox.maxZ + 2.0) / 16.0);
                List collidedEntities = new ArrayList();
                int x = chunkMinX;
                if (x <= chunkMaxX) {
                    while (true) {
                        int z;
                        if ((z = chunkMinZ) <= chunkMaxZ) {
                            while (true) {
                                theWorld.getChunkFromChunkCoords(x, z).getEntitiesWithinAABBForEntity(entry, arrowBox, collidedEntities, null);
                                if (z == chunkMaxZ) break;
                                ++z;
                            }
                        }
                        if (x == chunkMaxX) break;
                        ++x;
                    }
                }
                for (Entity possibleEntity : collidedEntities) {
                    MovingObjectPosition possibleEntityLanding;
                    AxisAlignedBB possibleEntityBoundingBox;
                    if (!possibleEntity.canBeCollidedWith() || Intrinsics.areEqual(possibleEntity, entry) || (possibleEntityBoundingBox = possibleEntity.getEntityBoundingBox().expand(size, size, size)).calculateIntercept((Vec3)posBefore, posAfter) == null) continue;
                    hitEntity = true;
                    hasLanded = true;
                    landingPosition = possibleEntityLanding;
                }
                if (BlockExtensionKt.getMaterial(new BlockPos(posX += motionX, posY += motionY, posZ += motionZ)) == Material.water) {
                    motionX *= 0.6;
                    motionY *= 0.6;
                    motionZ *= 0.6;
                } else {
                    motionX *= (double)motionSlowdown;
                    motionY *= (double)motionSlowdown;
                    motionZ *= (double)motionSlowdown;
                }
                motionY -= (double)gravity;
                worldRenderer.pos(posX - renderManager.renderPosX, posY - renderManager.renderPosY, posZ - renderManager.renderPosZ).endVertex();
            }
            tessellator.draw();
            GL11.glDepthMask(true);
            RenderUtils.INSTANCE.resetCaps();
            GlStateManager.resetColor();
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glDepthMask(false);
            posBefore = new int[2];
            posBefore[0] = 3042;
            posBefore[1] = 2848;
            RenderUtils.INSTANCE.enableGlCap((int[])posBefore);
            posBefore = new int[3];
            posBefore[0] = 2929;
            posBefore[1] = 3008;
            posBefore[2] = 3553;
            RenderUtils.INSTANCE.disableGlCap((int[])posBefore);
            GL11.glBlendFunc(770, 771);
            GL11.glHint(3154, 4354);
            GL11.glTranslated(posX - renderManager.renderPosX, posY - renderManager.renderPosY, posZ - renderManager.renderPosZ);
            if (landingPosition != null) {
                EnumFacing enumFacing = landingPosition.sideHit;
                Intrinsics.checkNotNull(enumFacing);
                switch (WhenMappings.$EnumSwitchMapping$0[enumFacing.ordinal()]) {
                    case 1: {
                        GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                        Unit unit = Unit.INSTANCE;
                        break;
                    }
                    case 2: {
                        GL11.glRotatef(-90.0f, 0.0f, 1.0f, 0.0f);
                        Unit unit = Unit.INSTANCE;
                        break;
                    }
                    case 3: {
                        GL11.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
                        Unit unit = Unit.INSTANCE;
                        break;
                    }
                    case 4: {
                        GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                        Unit unit = Unit.INSTANCE;
                        break;
                    }
                    case 5: {
                        GL11.glRotatef(-90.0f, 0.0f, 0.0f, 1.0f);
                        Unit unit = Unit.INSTANCE;
                        break;
                    }
                    case 6: {
                        GL11.glRotatef(90.0f, 0.0f, 0.0f, 1.0f);
                        Unit unit = Unit.INSTANCE;
                        break;
                    }
                    default: {
                        GL11.glRotatef(90.0f, 0.0f, 0.0f, 1.0f);
                        Unit unit = Unit.INSTANCE;
                    }
                }
                if (hitEntity) {
                    RenderUtils.INSTANCE.glColor(new Color(255, 0, 0, 150));
                }
            }
            GL11.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
            Cylinder cylinder = new Cylinder();
            cylinder.setDrawStyle(100011);
            cylinder.draw(0.2f, 0.0f, 0.0f, 60, 1);
            GL11.glDepthMask(true);
            RenderUtils.INSTANCE.resetCaps();
            GlStateManager.resetColor();
            GL11.glPopMatrix();
        }
        GL11.glPushAttrib(1048575);
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDisable(2896);
        GL11.glLineWidth(2.0f);
        for (Map.Entry entry : trailPositions.entrySet()) {
            Entity entity = (Entity)entry.getKey();
            ArrayDeque positions = (ArrayDeque)entry.getValue();
            if (positions.isEmpty()) continue;
            boolean $i$f$drawWithTessellatorWorldRenderer = false;
            Tessellator instance$iv = Tessellator.getInstance();
            try {
                WorldRenderer $this$onRender3D_u24lambda_u242_u24lambda_u241;
                Intrinsics.checkNotNullExpressionValue(instance$iv.getWorldRenderer(), "getWorldRenderer(...)");
                boolean bl = false;
                $this$onRender3D_u24lambda_u242_u24lambda_u241.begin(3, DefaultVertexFormats.POSITION);
                for (Object object : positions) {
                    Vec3 pos = ((ProjectilePos)object).component2();
                    float alpha = ((ProjectilePos)object).component3();
                    Intrinsics.checkNotNull(renderManager);
                    Vec3 interpolatePos = MathExtensionsKt.minus(pos, MathExtensionsKt.getRenderPos(renderManager));
                    Entity entity2 = entity;
                    Color color = entity2 instanceof EntityArrow ? new Color(255, 0, 0) : (entity2 instanceof EntityPotion ? new Color(200, 150, 0) : (entity2 instanceof EntityEnderPearl ? new Color(200, 0, 200) : (entity2 instanceof EntityFireball ? new Color(255, 255, 0) : (entity2 instanceof EntityEgg || entity2 instanceof EntitySnowball ? new Color(200, 255, 200) : new Color(255, 255, 255)))));
                    GL11.glColor4f((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, alpha);
                    $this$onRender3D_u24lambda_u242_u24lambda_u241.pos(interpolatePos.xCoord, interpolatePos.yCoord, interpolatePos.zCoord).endVertex();
                }
            }
            finally {
                instance$iv.draw();
                GlStateManager.resetColor();
            }
        }
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
        GL11.glEnable(2896);
        GlStateManager.resetColor();
        GL11.glPopMatrix();
        GL11.glPopAttrib();
        return Unit.INSTANCE;
    }

    private static final boolean onUpdate$lambda$8$lambda$3(long $currentTime, ProjectilePos projectilePos) {
        Intrinsics.checkNotNullParameter(projectilePos, "<destruct>");
        long timestamp = projectilePos.component1();
        float alpha = projectilePos.component3();
        return $currentTime - timestamp > 10000L || alpha <= 0.0f;
    }

    private static final boolean onUpdate$lambda$8$lambda$4(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean onUpdate$lambda$8$lambda$6(HashSet $worldEntities, Entity it) {
        boolean bl;
        Intrinsics.checkNotNullParameter(it, "it");
        if ($worldEntities.contains(it)) return false;
        ArrayDeque<ProjectilePos> arrayDeque = trailPositions.get(it);
        if (arrayDeque == null) return false;
        Iterable $this$all$iv = arrayDeque;
        boolean $i$f$all = false;
        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
            return true;
        }
        Iterator iterator2 = $this$all$iv.iterator();
        do {
            if (!iterator2.hasNext()) return true;
            Object element$iv = iterator2.next();
            ProjectilePos projectilePos = (ProjectilePos)element$iv;
            boolean bl2 = false;
            float alpha = projectilePos.component3();
            if (!(alpha <= 0.0f)) return false;
            bl = true;
        } while (bl);
        return false;
    }

    private static final boolean onUpdate$lambda$8$lambda$7(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onUpdate$lambda$8(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WorldClient worldClient = Projectiles.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        long currentTime = System.currentTimeMillis();
        for (Entity entity : world.loadedEntityList) {
            ArrayDeque<ProjectilePos> arrayDeque;
            if (entity == null) {
                trailPositions.clear();
                continue;
            }
            Entity entity2 = entity;
            if (!(entity2 instanceof EntitySnowball) && !(entity2 instanceof EntityEnderPearl) && !(entity2 instanceof EntityEgg) && !(entity2 instanceof EntityArrow) && !(entity2 instanceof EntityPotion) && !(entity2 instanceof EntityExpBottle) && !(entity2 instanceof EntityFireball)) continue;
            Map<Entity, ArrayDeque<ProjectilePos>> $this$getOrPut$iv = trailPositions;
            boolean $i$f$getOrPut = false;
            ArrayDeque<ProjectilePos> value$iv = $this$getOrPut$iv.get(entity);
            if (value$iv == null) {
                boolean bl = false;
                boolean $i$f$onUpdate$lambda$8$stub_for_inlining = false;
                ArrayDeque answer$iv = new ArrayDeque();
                $this$getOrPut$iv.put(entity, answer$iv);
                arrayDeque = answer$iv;
            } else {
                arrayDeque = value$iv;
            }
            ArrayDeque<ProjectilePos> positions = arrayDeque;
            positions.removeIf(arg_0 -> Projectiles.onUpdate$lambda$8$lambda$4(arg_0 -> Projectiles.onUpdate$lambda$8$lambda$3(currentTime, arg_0), arg_0));
            if (positions.size() > INSTANCE.getMaxTrailSize()) {
                positions.remove(0);
            }
            positions.add(new ProjectilePos(currentTime, new Vec3(entity.posX, entity.posY, entity.posZ), 1.0f));
        }
        for (ArrayDeque arrayDeque : trailPositions.values()) {
            int n = ((Collection)arrayDeque).size();
            for (int i2 = 0; i2 < n; ++i2) {
                ProjectilePos projectilePos = (ProjectilePos)arrayDeque.get(i2);
                long timestamp = projectilePos.component1();
                Vec3 pos = projectilePos.component2();
                float alpha = projectilePos.component3();
                arrayDeque.set(i2, new ProjectilePos(timestamp, pos, alpha - 0.04f));
            }
        }
        List list = world.loadedEntityList;
        Intrinsics.checkNotNullExpressionValue(list, "loadedEntityList");
        HashSet worldEntities = CollectionsKt.toHashSet(list);
        trailPositions.keySet().removeIf(arg_0 -> Projectiles.onUpdate$lambda$8$lambda$7(arg_0 -> Projectiles.onUpdate$lambda$8$lambda$6(worldEntities, arg_0), arg_0));
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Projectiles.class, "maxTrailSize", "getMaxTrailSize()I", 0)), Reflection.property1(new PropertyReference1Impl(Projectiles.class, "colorMode", "getColorMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Projectiles.class, "color", "getColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Projectiles();
        maxTrailSize$delegate = Configurable.int$default(INSTANCE, "MaxTrailSize", 20, new IntRange(1, 100), null, null, 24, null);
        object = new String[]{"Custom", "BowPower"};
        colorMode$delegate = Configurable.choices$default(INSTANCE, "ColorMode", (String[])object, "Custom", null, 8, null);
        color$delegate = Configurable.color$default((Configurable)INSTANCE, "Color", new Color(0, 160, 255), false, Projectiles::color_delegate$lambda$0, 4, null);
        trailPositions = new LinkedHashMap();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Projectiles::onRender3D$lambda$2;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Projectiles::onUpdate$lambda$8;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/Projectiles$ProjectilePos;", "", "timestamp", "", "pos", "Lnet/minecraft/util/Vec3;", "alpha", "", "<init>", "(JLnet/minecraft/util/Vec3;F)V", "getTimestamp", "()J", "getPos", "()Lnet/minecraft/util/Vec3;", "getAlpha", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Avocado"})
    private static final class ProjectilePos {
        private final long timestamp;
        @NotNull
        private final Vec3 pos;
        private final float alpha;

        public ProjectilePos(long timestamp, @NotNull Vec3 pos, float alpha) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            this.timestamp = timestamp;
            this.pos = pos;
            this.alpha = alpha;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        @NotNull
        public final Vec3 getPos() {
            return this.pos;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final long component1() {
            return this.timestamp;
        }

        @NotNull
        public final Vec3 component2() {
            return this.pos;
        }

        public final float component3() {
            return this.alpha;
        }

        @NotNull
        public final ProjectilePos copy(long timestamp, @NotNull Vec3 pos, float alpha) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            return new ProjectilePos(timestamp, pos, alpha);
        }

        public static /* synthetic */ ProjectilePos copy$default(ProjectilePos projectilePos, long l, Vec3 vec3, float f, int n, Object object) {
            if ((n & 1) != 0) {
                l = projectilePos.timestamp;
            }
            if ((n & 2) != 0) {
                vec3 = projectilePos.pos;
            }
            if ((n & 4) != 0) {
                f = projectilePos.alpha;
            }
            return projectilePos.copy(l, vec3, f);
        }

        @NotNull
        public String toString() {
            return "ProjectilePos(timestamp=" + this.timestamp + ", pos=" + this.pos + ", alpha=" + this.alpha + ")";
        }

        public int hashCode() {
            int result2 = Long.hashCode(this.timestamp);
            result2 = result2 * 31 + this.pos.hashCode();
            result2 = result2 * 31 + Float.hashCode(this.alpha);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProjectilePos)) {
                return false;
            }
            ProjectilePos projectilePos = (ProjectilePos)other;
            if (this.timestamp != projectilePos.timestamp) {
                return false;
            }
            if (!Intrinsics.areEqual(this.pos, projectilePos.pos)) {
                return false;
            }
            return Float.compare(this.alpha, projectilePos.alpha) == 0;
        }
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EnumFacing.values().length];
            try {
                nArray[EnumFacing.DOWN.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.UP.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.NORTH.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.SOUTH.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.WEST.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.EAST.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

