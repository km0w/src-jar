/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.awt.Color;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.Backtrack;
import net.ccbluex.avocado.injection.implementations.IMixinEntity;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u001e\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 \u00a8\u0006\""}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/ForwardTrack;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "espMode", "", "getEspMode", "()Ljava/lang/String;", "espMode$delegate", "Lnet/ccbluex/avocado/config/Value;", "wireframeWidth", "", "getWireframeWidth", "()F", "wireframeWidth$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "espColor", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "includeEntityTruePos", "", "entity", "Lnet/minecraft/entity/Entity;", "action", "Lkotlin/Function0;", "usePosition", "Lnet/minecraft/util/Vec3;", "onRender3D", "getOnRender3D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nForwardTrack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForwardTrack.kt\nnet/ccbluex/avocado/features/module/modules/combat/ForwardTrack\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,141:1\n22#2,7:142\n*S KotlinDebug\n*F\n+ 1 ForwardTrack.kt\nnet/ccbluex/avocado/features/module/modules/combat/ForwardTrack\n*L\n66#1:142,7\n*E\n"})
public final class ForwardTrack
extends Module {
    @NotNull
    public static final ForwardTrack INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final Value espMode$delegate;
    @NotNull
    private static final FloatValue wireframeWidth$delegate;
    @NotNull
    private static final ColorSettingsInteger espColor;
    @NotNull
    private static final Unit onRender3D;

    private ForwardTrack() {
        super("ForwardTrack", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getEspMode() {
        return (String)espMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final float getWireframeWidth() {
        return ((Number)wireframeWidth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    @NotNull
    public final Color getColor() {
        return espColor.color();
    }

    public final void includeEntityTruePos(@NotNull Entity entity, @NotNull Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!this.handleEvents() || !EntityUtils.INSTANCE.isSelected(entity, true)) {
            return;
        }
        Backtrack.INSTANCE.runWithSimulatedPosition(entity, this.usePosition(entity), new Function0(action){
            final /* synthetic */ Function0<Unit> $action;
            {
                this.$action = $action;
            }

            public final Void invoke() {
                this.$action.invoke();
                return null;
            }
        });
    }

    private final Vec3 usePosition(Entity entity) {
        Vec3 vec3;
        Entity $this$usePosition_u24lambda_u242 = entity;
        boolean bl = false;
        if (!INSTANCE.getMc().isSingleplayer()) {
            Intrinsics.checkNotNull(entity, "null cannot be cast to non-null type net.ccbluex.avocado.injection.implementations.IMixinEntity");
            IMixinEntity iEntity = entity;
            if (iEntity.getTruePos()) {
                vec3 = PlayerExtensionKt.getInterpolatedPosition(iEntity);
            } else {
                Vec3 vec32 = $this$usePosition_u24lambda_u242.getPositionVector();
                vec3 = vec32;
                Intrinsics.checkNotNullExpressionValue(vec32, "getPositionVector(...)");
            }
        } else if ($this$usePosition_u24lambda_u242 instanceof EntityLivingBase) {
            vec3 = new Vec3(((EntityLivingBase)$this$usePosition_u24lambda_u242).newPosX, ((EntityLivingBase)$this$usePosition_u24lambda_u242).newPosY, ((EntityLivingBase)$this$usePosition_u24lambda_u242).newPosZ);
        } else {
            Vec3 vec33 = $this$usePosition_u24lambda_u242.getPositionVector();
            vec3 = vec33;
            Intrinsics.checkNotNullExpressionValue(vec33, "getPositionVector(...)");
        }
        return vec3;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private static final boolean wireframeWidth_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getEspMode(), "WireFrame");
    }

    private static final boolean espColor$lambda$1() {
        return !Intrinsics.areEqual(INSTANCE.getEspMode(), "Model");
    }

    private static final Unit onRender3D$lambda$3(Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        RenderManager renderManager = INSTANCE.getMc().getRenderManager();
        WorldClient worldClient = ForwardTrack.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        for (Entity target : world.loadedEntityList) {
            String string;
            if (!EntityUtils.INSTANCE.isSelected(target, true)) {
                return Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(target);
            Vec3 vec = INSTANCE.usePosition(target);
            Intrinsics.checkNotNull(renderManager);
            Vec3 vec3 = MathExtensionsKt.minus(vec, MathExtensionsKt.getRenderPos(renderManager));
            double x = MathExtensionsKt.component1(vec3);
            double y = MathExtensionsKt.component2(vec3);
            double z = MathExtensionsKt.component3(vec3);
            Intrinsics.checkNotNullExpressionValue(INSTANCE.getEspMode().toLowerCase(Locale.ROOT), "toLowerCase(...)");
            int n = -1;
            switch (string.hashCode()) {
                case -941784056: {
                    if (string.equals("wireframe")) {
                        n = 1;
                    }
                    break;
                }
                case 97739: {
                    if (string.equals("box")) {
                        n = 2;
                    }
                    break;
                }
                case 104069929: {
                    if (string.equals("model")) {
                        n = 3;
                    }
                    break;
                }
            }
            switch (n) {
                case 2: {
                    AxisAlignedBB axisAlignedBB = target.getEntityBoundingBox();
                    Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
                    AxisAlignedBB axisAlignedBB2 = MathExtensionsKt.offset(axisAlignedBB, MathExtensionsKt.minus(new Vec3(x, y, z), PlayerExtensionKt.getCurrPos(target)));
                    Intrinsics.checkNotNull(axisAlignedBB2);
                    RenderUtils.INSTANCE.drawBacktrackBox(axisAlignedBB2, INSTANCE.getColor());
                    break;
                }
                case 3: {
                    GL11.glPushMatrix();
                    GL11.glPushAttrib(1048575);
                    GlStateManager.color(0.6f, 0.6f, 0.6f, 1.0f);
                    renderManager.doRenderEntity(target, x, y, z, MathExtensionsKt.lerpWith(RangesKt.rangeTo(target.prevRotationYaw, target.rotationYaw), (Number)Float.valueOf(event2.getPartialTicks())), event2.getPartialTicks(), true);
                    GL11.glPopAttrib();
                    GL11.glPopMatrix();
                    break;
                }
                case 1: {
                    GL11.glPushMatrix();
                    GL11.glPushAttrib(1048575);
                    GL11.glPolygonMode(1032, 6913);
                    GL11.glDisable(3553);
                    GL11.glDisable(2896);
                    GL11.glDisable(2929);
                    GL11.glEnable(2848);
                    GL11.glEnable(3042);
                    GL11.glBlendFunc(770, 771);
                    GL11.glLineWidth(INSTANCE.getWireframeWidth());
                    RenderUtils.INSTANCE.glColor(INSTANCE.getColor());
                    renderManager.doRenderEntity(target, x, y, z, MathExtensionsKt.lerpWith(RangesKt.rangeTo(target.prevRotationYaw, target.rotationYaw), (Number)Float.valueOf(event2.getPartialTicks())), event2.getPartialTicks(), true);
                    RenderUtils.INSTANCE.glColor(INSTANCE.getColor());
                    renderManager.doRenderEntity(target, x, y, z, MathExtensionsKt.lerpWith(RangesKt.rangeTo(target.prevRotationYaw, target.rotationYaw), (Number)Float.valueOf(event2.getPartialTicks())), event2.getPartialTicks(), true);
                    GL11.glPopAttrib();
                    GL11.glPopMatrix();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ForwardTrack.class, "espMode", "getEspMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ForwardTrack.class, "wireframeWidth", "getWireframeWidth()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new ForwardTrack();
        object = new String[]{"Box", "Model", "Wireframe"};
        espMode$delegate = Configurable.choices$default(INSTANCE, "ESP-Mode", (String[])object, "Model", null, 8, null).subjective();
        wireframeWidth$delegate = Configurable.float$default(INSTANCE, "WireFrame-Width", 1.0f, RangesKt.rangeTo(0.5f, 5.0f), null, ForwardTrack::wireframeWidth_delegate$lambda$0, 8, null);
        espColor = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "ESPColor", null, false, ForwardTrack::espColor$lambda$1, 12, null), 0, 255, 0, 0, 8, null);
        object = INSTANCE;
        Function1<Render3DEvent, Unit> action$iv = ForwardTrack::onRender3D$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

