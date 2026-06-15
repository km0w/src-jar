/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Collection;
import java.util.Locale;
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
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.misc.AntiBot;
import net.ccbluex.avocado.features.module.modules.misc.Teams;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010?\u001a\u00020;2\u0006\u0010@\u001a\u00020A2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b\u001f\u0010 R\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b(\u0010$R\u001b\u0010*\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b+\u0010$R\u001b\u0010-\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010\u0015\u001a\u0004\b.\u0010\u0013R\u001b\u00100\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b1\u0010$R!\u00103\u001a\b\u0012\u0004\u0012\u000205048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b8\u00109\u001a\u0004\b6\u00107R\u0013\u0010:\u001a\u00020;\u00a2\u0006\n\n\u0002\u0010>\u001a\u0004\b<\u0010=\u00a8\u0006B"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/Tracers;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "colorMode", "", "getColorMode", "()Ljava/lang/String;", "colorMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "thickness", "", "getThickness", "()F", "thickness$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "maxRenderDistance", "", "getMaxRenderDistance", "()I", "maxRenderDistance$delegate", "Lnet/ccbluex/avocado/config/Value;", "value", "", "maxRenderDistanceSq", "setMaxRenderDistanceSq", "(D)V", "bot", "", "getBot", "()Z", "bot$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "teams", "getTeams", "teams$delegate", "onLook", "getOnLook", "onLook$delegate", "maxAngleDifference", "getMaxAngleDifference", "maxAngleDifference$delegate", "thruBlocks", "getThruBlocks", "thruBlocks$delegate", "entities", "", "Lnet/minecraft/entity/EntityLivingBase;", "getEntities", "()Ljava/util/Collection;", "entities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "onRender3D", "", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "drawTraces", "entity", "Lnet/minecraft/entity/Entity;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTracers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tracers.kt\nnet/ccbluex/avocado/features/module/modules/render/Tracers\n+ 2 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,125:1\n65#2,2:126\n22#3,7:128\n*S KotlinDebug\n*F\n+ 1 Tracers.kt\nnet/ccbluex/avocado/features/module/modules/render/Tracers\n*L\n52#1:126,2\n61#1:128,7\n*E\n"})
public final class Tracers
extends Module {
    @NotNull
    public static final Tracers INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue colorMode$delegate;
    @NotNull
    private static final ColorValue color$delegate;
    @NotNull
    private static final FloatValue thickness$delegate;
    @NotNull
    private static final Value maxRenderDistance$delegate;
    private static double maxRenderDistanceSq;
    @NotNull
    private static final BoolValue bot$delegate;
    @NotNull
    private static final BoolValue teams$delegate;
    @NotNull
    private static final BoolValue onLook$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    @NotNull
    private static final BoolValue thruBlocks$delegate;
    @NotNull
    private static final EntityLookup entities$delegate;
    @NotNull
    private static final Unit onRender3D;

    private Tracers() {
        super("Tracers", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getColorMode() {
        return (String)colorMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final Color getColor() {
        return color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final float getThickness() {
        return ((Number)thickness$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final int getMaxRenderDistance() {
        return ((Number)maxRenderDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final void setMaxRenderDistanceSq(double value) {
        maxRenderDistanceSq = value <= 0.0 ? Math.pow(this.getMaxRenderDistance(), 2.0) : value;
    }

    private final boolean getBot() {
        return (Boolean)bot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getTeams() {
        return (Boolean)teams$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getOnLook() {
        return (Boolean)onLook$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).floatValue();
    }

    private final boolean getThruBlocks() {
        return (Boolean)thruBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final Collection<EntityLivingBase> getEntities() {
        return entities$delegate.getValue(this, $$delegatedProperties[9]);
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private final void drawTraces(Entity entity, Color color) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        Vec3 vec3 = PlayerExtensionKt.interpolatedPosition$default(entity, PlayerExtensionKt.getLastTickPos(entity), null, 2, null);
        RenderManager renderManager = this.getMc().getRenderManager();
        Intrinsics.checkNotNullExpressionValue(renderManager, "getRenderManager(...)");
        Vec3 vec32 = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double x = MathExtensionsKt.component1(vec32);
        double y = MathExtensionsKt.component2(vec32);
        double z = MathExtensionsKt.component3(vec32);
        float yaw = MathExtensionsKt.lerpWith(RangesKt.rangeTo(player.prevRotationYaw, player.rotationYaw), (Number)Float.valueOf(this.getMc().timer.renderPartialTicks));
        float pitch = MathExtensionsKt.lerpWith(RangesKt.rangeTo(player.prevRotationPitch, player.rotationPitch), (Number)Float.valueOf(this.getMc().timer.renderPartialTicks));
        Vec3 eyeVector = new Vec3(0.0, 0.0, 1.0).rotatePitch(-MathExtensionsKt.toRadians(pitch)).rotateYaw(-MathExtensionsKt.toRadians(yaw));
        RenderUtils.INSTANCE.glColor(color);
        GL11.glVertex3d(eyeVector.xCoord, (double)player.getEyeHeight() + eyeVector.yCoord, eyeVector.zCoord);
        GL11.glVertex3d(x, y, z);
        GL11.glVertex3d(x, y, z);
        GL11.glVertex3d(x, y + (double)entity.height, z);
    }

    private static final boolean color_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getColorMode(), "Custom");
    }

    private static final Unit maxRenderDistance_delegate$lambda$1(int it) {
        INSTANCE.setMaxRenderDistanceSq(it * it);
        return Unit.INSTANCE;
    }

    private static final boolean maxAngleDifference_delegate$lambda$2() {
        return INSTANCE.getOnLook();
    }

    private static final boolean entities_delegate$lambda$3(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return EntityUtils.INSTANCE.isSelected(it, false);
    }

    private static final boolean entities_delegate$lambda$4(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$5(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Tracers.INSTANCE.getMc().thePlayer.getDistanceSqToEntity(it) <= maxRenderDistanceSq;
    }

    private static final boolean entities_delegate$lambda$6(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$7(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getBot() || !AntiBot.INSTANCE.isBot(it);
    }

    private static final boolean entities_delegate$lambda$8(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$9(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !INSTANCE.getOnLook() || EntityUtils.INSTANCE.isLookingOnEntities(it, INSTANCE.getMaxAngleDifference());
    }

    private static final boolean entities_delegate$lambda$10(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$11(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.getThruBlocks() || RotationUtils.INSTANCE.isEntityHeightVisible(it);
    }

    private static final boolean entities_delegate$lambda$12(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onRender3D$lambda$13(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Tracers.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        boolean originalViewBobbing = Tracers.INSTANCE.getMc().gameSettings.viewBobbing;
        Tracers.INSTANCE.getMc().gameSettings.viewBobbing = false;
        Tracers.INSTANCE.getMc().entityRenderer.setupCameraTransform(Tracers.INSTANCE.getMc().timer.renderPartialTicks, 0);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glEnable(2848);
        GL11.glLineWidth(INSTANCE.getThickness());
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask(false);
        GL11.glBegin(1);
        for (EntityLivingBase entity : INSTANCE.getEntities()) {
            String colorMode;
            int dist = (int)RangesKt.coerceAtMost(Tracers.INSTANCE.getMc().thePlayer.getDistanceSqToEntity(entity), 255.0);
            Intrinsics.checkNotNullExpressionValue(INSTANCE.getColorMode().toLowerCase(Locale.ROOT), "toLowerCase(...)");
            Color color = entity instanceof EntityPlayer && PlayerExtensionKt.isClientFriend((EntityPlayer)entity) ? new Color(0, 0, 255, 150) : (INSTANCE.getTeams() && Teams.INSTANCE.handleEvents() && Teams.INSTANCE.isInYourTeam(entity) ? new Color(0, 162, 232) : (Intrinsics.areEqual(colorMode, "custom") ? INSTANCE.getColor() : (Intrinsics.areEqual(colorMode, "distancecolor") ? new Color(255 - dist, dist, 0, 150) : new Color(255, 255, 255, 150))));
            INSTANCE.drawTraces(entity, color);
        }
        GL11.glEnd();
        Tracers.INSTANCE.getMc().gameSettings.viewBobbing = originalViewBobbing;
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        GL11.glEnable(2929);
        GL11.glDepthMask(true);
        GL11.glDisable(3042);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void priority$iv;
        void $this$handler_u24default$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Tracers.class, "colorMode", "getColorMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Tracers.class, "color", "getColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Tracers.class, "thickness", "getThickness()F", 0)), Reflection.property1(new PropertyReference1Impl(Tracers.class, "maxRenderDistance", "getMaxRenderDistance()I", 0)), Reflection.property1(new PropertyReference1Impl(Tracers.class, "bot", "getBot()Z", 0)), Reflection.property1(new PropertyReference1Impl(Tracers.class, "teams", "getTeams()Z", 0)), Reflection.property1(new PropertyReference1Impl(Tracers.class, "onLook", "getOnLook()Z", 0)), Reflection.property1(new PropertyReference1Impl(Tracers.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(Tracers.class, "thruBlocks", "getThruBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(Tracers.class, "entities", "getEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new Tracers();
        objectArray = new String[]{"Custom", "DistanceColor"};
        colorMode$delegate = Configurable.choices$default(INSTANCE, "ColorMode", (String[])objectArray, "Custom", null, 8, null);
        color$delegate = Configurable.color$default((Configurable)INSTANCE, "Color", new Color(0, 160, 255, 150), false, Tracers::color_delegate$lambda$0, 4, null);
        thickness$delegate = Configurable.float$default(INSTANCE, "Thickness", 2.0f, RangesKt.rangeTo(1.0f, 5.0f), null, null, 24, null);
        maxRenderDistance$delegate = Configurable.int$default(INSTANCE, "MaxRenderDistance", 100, new IntRange(1, 200), null, null, 24, null).onChanged(Tracers::maxRenderDistance_delegate$lambda$1);
        bot$delegate = Configurable.boolean$default(INSTANCE, "Bots", true, null, 4, null);
        teams$delegate = Configurable.boolean$default(INSTANCE, "Teams", false, null, 4, null);
        onLook$delegate = Configurable.boolean$default(INSTANCE, "OnLook", false, null, 4, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 90.0f, RangesKt.rangeTo(5.0f, 90.0f), null, Tracers::maxAngleDifference_delegate$lambda$2, 8, null);
        thruBlocks$delegate = Configurable.boolean$default(INSTANCE, "ThruBlocks", true, null, 4, null);
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        int $i$f$EntityLookup = 0;
        entities$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityLivingBase.class, updateCycle$iv, null, 8, null).filter(arg_0 -> Tracers.entities_delegate$lambda$4(Tracers::entities_delegate$lambda$3, arg_0)).filter(arg_0 -> Tracers.entities_delegate$lambda$6(Tracers::entities_delegate$lambda$5, arg_0)).filter(arg_0 -> Tracers.entities_delegate$lambda$8(Tracers::entities_delegate$lambda$7, arg_0)).filter(arg_0 -> Tracers.entities_delegate$lambda$10(Tracers::entities_delegate$lambda$9, arg_0)).filter(arg_0 -> Tracers.entities_delegate$lambda$12(Tracers::entities_delegate$lambda$11, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        $i$f$EntityLookup = -5;
        Function1<Render3DEvent, Unit> action$iv = Tracers::onRender3D$lambda$13;
        boolean always$iv = false;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>((Listenable)$this$handler_u24default$iv, always$iv, (byte)priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

