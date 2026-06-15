/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.misc.AntiBot;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.WorldToScreen;
import net.ccbluex.avocado.utils.render.shader.shaders.GlowShader;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010S\u001a\u00020T2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010VJ\u000e\u0010W\u001a\u00020)2\u0006\u0010U\u001a\u00020ER\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001d\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b \u0010\rR\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010$\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0019R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001b\u0010.\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u000f\u001a\u0004\b/\u0010\rR\u001b\u00101\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b2\u0010+R\u001e\u00106\u001a\u0002052\u0006\u00104\u001a\u000205@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b7\u00108R\u001b\u00109\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b;\u0010-\u001a\u0004\b:\u0010+R\u001b\u0010<\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b>\u0010-\u001a\u0004\b=\u0010+R\u001a\u0010?\u001a\u00020)X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b@\u0010+\"\u0004\bA\u0010BR!\u0010C\u001a\b\u0012\u0004\u0012\u00020E0D8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bF\u0010GR\u0013\u0010J\u001a\u00020K\u00a2\u0006\n\n\u0002\u0010N\u001a\u0004\bL\u0010MR\u0013\u0010O\u001a\u00020K\u00a2\u0006\n\n\u0002\u0010N\u001a\u0004\bP\u0010MR\u0014\u0010Q\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bR\u0010\u0007\u00a8\u0006X"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/ESP;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "outlineWidth", "", "getOutlineWidth", "()F", "outlineWidth$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "wireframeWidth", "getWireframeWidth", "wireframeWidth$delegate", "glowRenderScale", "getGlowRenderScale", "glowRenderScale$delegate", "glowRadius", "", "getGlowRadius", "()I", "glowRadius$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "glowFade", "getGlowFade", "glowFade$delegate", "glowTargetAlpha", "getGlowTargetAlpha", "glowTargetAlpha$delegate", "espColor", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "maxRenderDistance", "getMaxRenderDistance", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "onLook", "", "getOnLook", "()Z", "onLook$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "maxAngleDifference", "getMaxAngleDifference", "maxAngleDifference$delegate", "thruBlocks", "getThruBlocks", "thruBlocks$delegate", "value", "", "maxRenderDistanceSq", "setMaxRenderDistanceSq", "(D)V", "colorTeam", "getColorTeam", "colorTeam$delegate", "bot", "getBot", "bot$delegate", "renderNameTags", "getRenderNameTags", "setRenderNameTags", "(Z)V", "entities", "", "Lnet/minecraft/entity/EntityLivingBase;", "getEntities", "()Ljava/util/Collection;", "entities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender2D", "getOnRender2D", "tag", "getTag", "getColor", "Ljava/awt/Color;", "entity", "Lnet/minecraft/entity/Entity;", "shouldRender", "Avocado"})
@SourceDebugExtension(value={"SMAP\nESP.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ESP.kt\nnet/ccbluex/avocado/features/module/modules/render/ESP\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 6 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,223:1\n1485#2:224\n1510#2,3:225\n1513#2,3:235\n381#3,7:228\n216#4,2:238\n65#5,2:240\n22#6,7:242\n22#6,7:249\n*S KotlinDebug\n*F\n+ 1 ESP.kt\nnet/ccbluex/avocado/features/module/modules/render/ESP\n*L\n176#1:224\n176#1:225,3\n176#1:235,3\n176#1:228,7\n176#1:238,2\n74#1:240,2\n76#1:242,7\n169#1:249,7\n*E\n"})
public final class ESP
extends Module {
    @NotNull
    public static final ESP INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue outlineWidth$delegate;
    @NotNull
    private static final FloatValue wireframeWidth$delegate;
    @NotNull
    private static final FloatValue glowRenderScale$delegate;
    @NotNull
    private static final IntValue glowRadius$delegate;
    @NotNull
    private static final IntValue glowFade$delegate;
    @NotNull
    private static final FloatValue glowTargetAlpha$delegate;
    @NotNull
    private static final ColorSettingsInteger espColor;
    @NotNull
    private static final Value maxRenderDistance$delegate;
    @NotNull
    private static final BoolValue onLook$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    @NotNull
    private static final BoolValue thruBlocks$delegate;
    private static double maxRenderDistanceSq;
    @NotNull
    private static final BoolValue colorTeam$delegate;
    @NotNull
    private static final BoolValue bot$delegate;
    private static boolean renderNameTags;
    @NotNull
    private static final EntityLookup entities$delegate;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onRender2D;

    private ESP() {
        super("ESP", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final float getOutlineWidth() {
        return ((Number)outlineWidth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    public final float getWireframeWidth() {
        return ((Number)wireframeWidth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final float getGlowRenderScale() {
        return ((Number)glowRenderScale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final int getGlowRadius() {
        return ((Number)glowRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    private final int getGlowFade() {
        return ((Number)glowFade$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    private final float getGlowTargetAlpha() {
        return ((Number)glowTargetAlpha$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final boolean getOnLook() {
        return (Boolean)onLook$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).floatValue();
    }

    private final boolean getThruBlocks() {
        return (Boolean)thruBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final void setMaxRenderDistanceSq(double value) {
        maxRenderDistanceSq = value <= 0.0 ? Math.pow(this.getMaxRenderDistance(), 2.0) : value;
    }

    private final boolean getColorTeam() {
        return (Boolean)colorTeam$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final boolean getBot() {
        return (Boolean)bot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    public final boolean getRenderNameTags() {
        return renderNameTags;
    }

    public final void setRenderNameTags(boolean bl) {
        renderNameTags = bl;
    }

    private final Collection<EntityLivingBase> getEntities() {
        return entities$delegate.getValue(this, $$delegatedProperties[13]);
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    @NotNull
    public final Color getColor(@Nullable Entity entity) {
        if (entity != null && entity instanceof EntityLivingBase) {
            Color color;
            if (((EntityLivingBase)entity).hurtTime > 0) {
                Color color2 = Color.RED;
                Intrinsics.checkNotNullExpressionValue(color2, "RED");
                return color2;
            }
            if (entity instanceof EntityPlayer && PlayerExtensionKt.isClientFriend((EntityPlayer)entity)) {
                Color color3 = Color.BLUE;
                Intrinsics.checkNotNullExpressionValue(color3, "BLUE");
                return color3;
            }
            if (this.getColorTeam() && (color = EntityUtils.INSTANCE.colorFromDisplayName(entity)) != null) {
                Color it = color;
                boolean bl = false;
                return it;
            }
        }
        return espColor.color();
    }

    public static /* synthetic */ Color getColor$default(ESP eSP, Entity entity, int n, Object object) {
        if ((n & 1) != 0) {
            entity = null;
        }
        return eSP.getColor(entity);
    }

    public final boolean shouldRender(@NotNull EntityLivingBase entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        return !(!(player.getDistanceSqToEntity(entity) <= maxRenderDistanceSq) || !this.getThruBlocks() && !RotationUtils.INSTANCE.isEntityHeightVisible(entity) || this.getOnLook() && !EntityUtils.INSTANCE.isLookingOnEntities(entity, this.getMaxAngleDifference()) || !EntityUtils.INSTANCE.isSelected(entity, false) || !this.getBot() && AntiBot.INSTANCE.isBot(entity));
    }

    private static final boolean outlineWidth_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Outline");
    }

    private static final boolean wireframeWidth_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WireFrame");
    }

    private static final boolean glowRenderScale_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final boolean glowRadius_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final boolean glowFade_delegate$lambda$4() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final boolean glowTargetAlpha_delegate$lambda$5() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Glow");
    }

    private static final Unit maxRenderDistance_delegate$lambda$6(int value) {
        INSTANCE.setMaxRenderDistanceSq(Math.pow(value, 2));
        return Unit.INSTANCE;
    }

    private static final boolean maxAngleDifference_delegate$lambda$7() {
        return INSTANCE.getOnLook();
    }

    private static final boolean entities_delegate$lambda$8(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.shouldRender(it);
    }

    private static final boolean entities_delegate$lambda$9(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onRender3D$lambda$10(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (INSTANCE.getEntities().isEmpty()) {
            return Unit.INSTANCE;
        }
        Matrix4f mvMatrix = WorldToScreen.INSTANCE.getMatrix(2982);
        Matrix4f projectionMatrix = WorldToScreen.INSTANCE.getMatrix(2983);
        boolean real2d = Intrinsics.areEqual(INSTANCE.getMode(), "Real2D");
        if (real2d) {
            GL11.glPushAttrib(8192);
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glDisable(2929);
            GL11.glMatrixMode(5889);
            GL11.glPushMatrix();
            GL11.glLoadIdentity();
            GL11.glOrtho(0.0, ESP.INSTANCE.getMc().displayWidth, ESP.INSTANCE.getMc().displayHeight, 0.0, -1.0, 1.0);
            GL11.glMatrixMode(5888);
            GL11.glPushMatrix();
            GL11.glLoadIdentity();
            GL11.glDisable(2929);
            GL11.glBlendFunc(770, 771);
            GlStateManager.enableTexture2D();
            GL11.glDepthMask(true);
            GL11.glLineWidth(1.0f);
        }
        for (EntityLivingBase entity : INSTANCE.getEntities()) {
            Color color = INSTANCE.getColor(entity);
            Vec3 vec3 = PlayerExtensionKt.interpolatedPosition$default(entity, PlayerExtensionKt.getLastTickPos(entity), null, 2, null);
            RenderManager renderManager = INSTANCE.getMc().getRenderManager();
            Intrinsics.checkNotNullExpressionValue(renderManager, "getRenderManager(...)");
            Vec3 pos = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
            switch (INSTANCE.getMode()) {
                case "OtherBox": 
                case "Box": {
                    RenderUtils.INSTANCE.drawEntityBox(entity, color, !Intrinsics.areEqual(INSTANCE.getMode(), "OtherBox"));
                    break;
                }
                case "2D": {
                    RenderUtils.INSTANCE.draw2D(entity, pos.xCoord, pos.yCoord, pos.zCoord, color.getRGB(), Color.BLACK.getRGB());
                    break;
                }
                case "Real2D": {
                    AxisAlignedBB bb = MathExtensionsKt.offset(PlayerExtensionKt.getHitBox(entity), MathExtensionsKt.plus(MathExtensionsKt.unaryMinus(PlayerExtensionKt.getCurrPos(entity)), pos));
                    double[][] dArrayArray = new double[8][];
                    double[] dArray = new double[]{bb.minX, bb.minY, bb.minZ};
                    dArrayArray[0] = dArray;
                    dArray = new double[]{bb.minX, bb.maxY, bb.minZ};
                    dArrayArray[1] = dArray;
                    dArray = new double[]{bb.maxX, bb.maxY, bb.minZ};
                    dArrayArray[2] = dArray;
                    dArray = new double[]{bb.maxX, bb.minY, bb.minZ};
                    dArrayArray[3] = dArray;
                    dArray = new double[]{bb.minX, bb.minY, bb.maxZ};
                    dArrayArray[4] = dArray;
                    dArray = new double[]{bb.minX, bb.maxY, bb.maxZ};
                    dArrayArray[5] = dArray;
                    dArray = new double[]{bb.maxX, bb.maxY, bb.maxZ};
                    dArrayArray[6] = dArray;
                    dArray = new double[]{bb.maxX, bb.minY, bb.maxZ};
                    dArrayArray[7] = dArray;
                    double[][] boxVertices = dArrayArray;
                    float minX = Float.MAX_VALUE;
                    float minY = Float.MAX_VALUE;
                    float maxX = -1.0f;
                    float maxY = -1.0f;
                    int n = ((Object[])boxVertices).length;
                    for (int j = 0; j < n; ++j) {
                        Vector2f screenPos;
                        double[] boxVertex = boxVertices[j];
                        if (WorldToScreen.INSTANCE.worldToScreen(new Vector3f((float)boxVertex[0], (float)boxVertex[1], (float)boxVertex[2]), mvMatrix, projectionMatrix, ESP.INSTANCE.getMc().displayWidth, ESP.INSTANCE.getMc().displayHeight) == null) continue;
                        minX = Math.min(screenPos.x, minX);
                        minY = Math.min(screenPos.y, minY);
                        maxX = Math.max(screenPos.x, maxX);
                        maxY = Math.max(screenPos.y, maxY);
                    }
                    if (!(minX > 0.0f || minY > 0.0f || maxX <= (float)ESP.INSTANCE.getMc().displayWidth) && !(maxY <= (float)ESP.INSTANCE.getMc().displayWidth)) break;
                    GL11.glColor4f((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, 1.0f);
                    GL11.glBegin(2);
                    GL11.glVertex2f(minX, minY);
                    GL11.glVertex2f(minX, maxY);
                    GL11.glVertex2f(maxX, maxY);
                    GL11.glVertex2f(maxX, minY);
                    GL11.glEnd();
                }
            }
        }
        if (real2d) {
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glEnable(2929);
            GL11.glMatrixMode(5889);
            GL11.glPopMatrix();
            GL11.glMatrixMode(5888);
            GL11.glPopMatrix();
            GL11.glPopAttrib();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onRender2D$lambda$12(Render2DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (ESP.INSTANCE.getMc().theWorld == null || !Intrinsics.areEqual(INSTANCE.getMode(), "Glow") || INSTANCE.getEntities().isEmpty()) {
            return Unit.INSTANCE;
        }
        renderNameTags = false;
        try {
            void $this$groupByTo$iv$iv;
            void $this$groupBy$iv;
            Iterable iterable = INSTANCE.getEntities();
            ESP eSP = INSTANCE;
            boolean $i$f$groupBy = false;
            void var4_7 = $this$groupBy$iv;
            Map destination$iv$iv = new LinkedHashMap();
            boolean $i$f$groupByTo = false;
            for (Object element$iv$iv : $this$groupByTo$iv$iv) {
                Object object;
                Entity p0 = (Entity)element$iv$iv;
                boolean bl = false;
                boolean $i$f$onRender2D$lambda$12$stub_for_inlining = false;
                Color key$iv$iv = eSP.getColor(p0);
                Map $this$getOrPut$iv$iv$iv = destination$iv$iv;
                boolean $i$f$getOrPut = false;
                Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                if (value$iv$iv$iv == null) {
                    boolean bl2 = false;
                    List answer$iv$iv$iv = new ArrayList();
                    $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                    object = answer$iv$iv$iv;
                } else {
                    object = value$iv$iv$iv;
                }
                List list$iv$iv = (List)object;
                list$iv$iv.add(element$iv$iv);
            }
            Map $this$forEach$iv = destination$iv$iv;
            boolean $i$f$forEach = false;
            Iterator iterator2 = $this$forEach$iv.entrySet().iterator();
            while (iterator2.hasNext()) {
                Map.Entry element$iv;
                Map.Entry entry = element$iv = iterator2.next();
                boolean bl = false;
                Color color = (Color)entry.getKey();
                List entities = (List)entry.getValue();
                GlowShader.INSTANCE.startDraw(event2.getPartialTicks(), INSTANCE.getGlowRenderScale());
                for (EntityLivingBase entity : entities) {
                    INSTANCE.getMc().getRenderManager().renderEntitySimple(entity, event2.getPartialTicks());
                }
                GlowShader.INSTANCE.stopDraw(color, INSTANCE.getGlowRadius(), INSTANCE.getGlowFade(), INSTANCE.getGlowTargetAlpha());
            }
        }
        catch (Exception ex) {
            ClientUtils.INSTANCE.getLOGGER().error("An error occurred while rendering all entities for shader esp", (Throwable)ex);
        }
        renderNameTags = true;
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ESP.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "outlineWidth", "getOutlineWidth()F", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "wireframeWidth", "getWireframeWidth()F", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "glowRenderScale", "getGlowRenderScale()F", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "glowRadius", "getGlowRadius()I", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "glowFade", "getGlowFade()I", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "glowTargetAlpha", "getGlowTargetAlpha()F", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "onLook", "getOnLook()Z", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "thruBlocks", "getThruBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "colorTeam", "getColorTeam()Z", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "bot", "getBot()Z", 0)), Reflection.property1(new PropertyReference1Impl(ESP.class, "entities", "getEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new ESP();
        objectArray = new String[]{"Box", "OtherBox", "WireFrame", "2D", "Real2D", "Gaussian", "Outline", "Glow"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])objectArray, "Box", null, 8, null);
        outlineWidth$delegate = Configurable.float$default(INSTANCE, "Outline-Width", 3.0f, RangesKt.rangeTo(0.5f, 5.0f), null, ESP::outlineWidth_delegate$lambda$0, 8, null);
        wireframeWidth$delegate = Configurable.float$default(INSTANCE, "WireFrame-Width", 2.0f, RangesKt.rangeTo(0.5f, 5.0f), null, ESP::wireframeWidth_delegate$lambda$1, 8, null);
        glowRenderScale$delegate = Configurable.float$default(INSTANCE, "Glow-Renderscale", 1.0f, RangesKt.rangeTo(0.5f, 2.0f), null, ESP::glowRenderScale_delegate$lambda$2, 8, null);
        glowRadius$delegate = Configurable.int$default(INSTANCE, "Glow-Radius", 4, new IntRange(1, 5), null, ESP::glowRadius_delegate$lambda$3, 8, null);
        glowFade$delegate = Configurable.int$default(INSTANCE, "Glow-Fade", 10, new IntRange(0, 30), null, ESP::glowFade_delegate$lambda$4, 8, null);
        glowTargetAlpha$delegate = Configurable.float$default(INSTANCE, "Glow-Target-Alpha", 0.0f, RangesKt.rangeTo(0.0f, 1.0f), null, ESP::glowTargetAlpha_delegate$lambda$5, 8, null);
        espColor = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "ESPColor", null, false, null, 28, null), 255, 255, 255, 0, 8, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 50, new IntRange(1, 200), null, null, 24, null).onChanged(ESP::maxRenderDistance_delegate$lambda$6);
        onLook$delegate = Configurable.boolean$default(INSTANCE, "OnLook", false, null, 4, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 90.0f, RangesKt.rangeTo(5.0f, 90.0f), null, ESP::maxAngleDifference_delegate$lambda$7, 8, null);
        thruBlocks$delegate = Configurable.boolean$default(INSTANCE, "ThruBlocks", true, null, 4, null);
        colorTeam$delegate = Configurable.boolean$default(INSTANCE, "TeamColor", false, null, 4, null);
        bot$delegate = Configurable.boolean$default(INSTANCE, "Bots", true, null, 4, null);
        renderNameTags = true;
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        entities$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityLivingBase.class, updateCycle$iv, null, 8, null).filter(arg_0 -> ESP.entities_delegate$lambda$9(ESP::entities_delegate$lambda$8, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        Function1<Event, Unit> action$iv = ESP::onRender3D$lambda$10;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = ESP::onRender2D$lambda$12;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render3DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
    }
}

