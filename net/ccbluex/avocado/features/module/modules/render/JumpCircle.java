/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001,B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010'\u001a\u00020!H\u0016J\u0018\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0006H\u0002R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010 \u001a\u00020!\u00a2\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010%\u001a\u00020!\u00a2\u0006\n\n\u0002\u0010$\u001a\u0004\b&\u0010#\u00a8\u0006-"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/JumpCircle;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "circleRadius", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "getCircleRadius", "()Lkotlin/ranges/ClosedFloatingPointRange;", "circleRadius$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "innerColor", "Lnet/ccbluex/avocado/config/ColorValue;", "outerColor", "hueOffsetAnim", "", "getHueOffsetAnim", "()I", "hueOffsetAnim$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "lifeTime", "getLifeTime", "lifeTime$delegate", "blackHole", "", "getBlackHole", "()Z", "blackHole$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "circles", "Lkotlin/collections/ArrayDeque;", "Lnet/ccbluex/avocado/features/module/modules/render/JumpCircle$JumpData;", "onJump", "", "getOnJump", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender3D", "getOnRender3D", "onDisable", "animateColor", "Ljava/awt/Color;", "baseColor", "progress", "JumpData", "Avocado"})
@SourceDebugExtension(value={"SMAP\nJumpCircle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JumpCircle.kt\nnet/ccbluex/avocado/features/module/modules/render/JumpCircle\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,76:1\n22#2,7:77\n22#2,7:84\n*S KotlinDebug\n*F\n+ 1 JumpCircle.kt\nnet/ccbluex/avocado/features/module/modules/render/JumpCircle\n*L\n37#1:77,7\n43#1:84,7\n*E\n"})
public final class JumpCircle
extends Module {
    @NotNull
    public static final JumpCircle INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatRangeValue circleRadius$delegate;
    @NotNull
    private static final ColorValue innerColor;
    @NotNull
    private static final ColorValue outerColor;
    @NotNull
    private static final IntValue hueOffsetAnim$delegate;
    @NotNull
    private static final IntValue lifeTime$delegate;
    @NotNull
    private static final BoolValue blackHole$delegate;
    @NotNull
    private static final ArrayDeque<JumpData> circles;
    @NotNull
    private static final Unit onJump;
    @NotNull
    private static final Unit onRender3D;

    private JumpCircle() {
        super("JumpCircle", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final ClosedFloatingPointRange<Float> getCircleRadius() {
        return (ClosedFloatingPointRange)circleRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getHueOffsetAnim() {
        return ((Number)hueOffsetAnim$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final int getLifeTime() {
        return ((Number)lifeTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final boolean getBlackHole() {
        return (Boolean)blackHole$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @Override
    public void onDisable() {
        circles.clear();
    }

    private final Color animateColor(Color baseColor, float progress) {
        Color color = ColorUtils.INSTANCE.withAlpha(baseColor, RangesKt.coerceIn((int)((float)baseColor.getAlpha() * (1.0f - progress)), 0, 255));
        if (this.getHueOffsetAnim() == 0) {
            return color;
        }
        return ColorUtils.INSTANCE.shiftHue(color, (int)((float)this.getHueOffsetAnim() * progress));
    }

    private static final Unit onJump$lambda$0(JumpEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getEventState() == EventState.POST) {
            Collection collection = circles;
            EntityPlayerSP entityPlayerSP = JumpCircle.INSTANCE.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            collection.add(new JumpData(PlayerExtensionKt.getCurrPos(entityPlayerSP), ClientUtils.INSTANCE.getRunTimeTicks() + (INSTANCE.getBlackHole() ? INSTANCE.getLifeTime() : 0)));
        }
        return Unit.INSTANCE;
    }

    private static final boolean onRender3D$lambda$3$lambda$1(float $partialTick, JumpData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float progress = ((float)ClientUtils.INSTANCE.getRunTimeTicks() + $partialTick - (float)it.getEndTime()) / (float)INSTANCE.getLifeTime();
        float radius = MathExtensionsKt.lerpWith(INSTANCE.getCircleRadius(), (Number)Float.valueOf(progress));
        RenderUtils.INSTANCE.drawHueCircle(it.getPos(), radius, INSTANCE.animateColor(innerColor.selectedColor(), progress), INSTANCE.animateColor(outerColor.selectedColor(), progress));
        return progress >= 1.0f;
    }

    private static final boolean onRender3D$lambda$3$lambda$2(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onRender3D$lambda$3(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float partialTick = it.getPartialTicks();
        circles.removeIf(arg_0 -> JumpCircle.onRender3D$lambda$3$lambda$2(arg_0 -> JumpCircle.onRender3D$lambda$3$lambda$1(partialTick, arg_0), arg_0));
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(JumpCircle.class, "circleRadius", "getCircleRadius()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(JumpCircle.class, "hueOffsetAnim", "getHueOffsetAnim()I", 0)), Reflection.property1(new PropertyReference1Impl(JumpCircle.class, "lifeTime", "getLifeTime()I", 0)), Reflection.property1(new PropertyReference1Impl(JumpCircle.class, "blackHole", "getBlackHole()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new JumpCircle();
        circleRadius$delegate = Configurable.floatRange$default(INSTANCE, "CircleRadius", RangesKt.rangeTo(0.15f, 0.8f), RangesKt.rangeTo(0.0f, 3.0f), null, null, 24, null);
        innerColor = Configurable.color$default((Configurable)INSTANCE, "InnerColor", new Color(0, 0, 0, 50), false, null, 12, null);
        outerColor = Configurable.color$default((Configurable)INSTANCE, "OuterColor", new Color(0, 111, 255, 255), false, null, 12, null);
        hueOffsetAnim$delegate = Configurable.int$default(INSTANCE, "HueOffsetAnim", 63, new IntRange(-360, 360), null, null, 24, null);
        lifeTime$delegate = Configurable.int$default(INSTANCE, "LifeTime", 20, new IntRange(1, 50), "Ticks", null, 16, null);
        blackHole$delegate = Configurable.boolean$default(INSTANCE, "BlackHole", false, null, 4, null);
        circles = new ArrayDeque();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = JumpCircle::onJump$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<JumpEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = JumpCircle::onRender3D$lambda$3;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<JumpEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/JumpCircle$JumpData;", "", "pos", "Lnet/minecraft/util/Vec3;", "endTime", "", "<init>", "(Lnet/minecraft/util/Vec3;I)V", "getPos", "()Lnet/minecraft/util/Vec3;", "getEndTime", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Avocado"})
    public static final class JumpData {
        @NotNull
        private final Vec3 pos;
        private final int endTime;

        public JumpData(@NotNull Vec3 pos, int endTime) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            this.pos = pos;
            this.endTime = endTime;
        }

        @NotNull
        public final Vec3 getPos() {
            return this.pos;
        }

        public final int getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final Vec3 component1() {
            return this.pos;
        }

        public final int component2() {
            return this.endTime;
        }

        @NotNull
        public final JumpData copy(@NotNull Vec3 pos, int endTime) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            return new JumpData(pos, endTime);
        }

        public static /* synthetic */ JumpData copy$default(JumpData jumpData, Vec3 vec3, int n, int n2, Object object) {
            if ((n2 & 1) != 0) {
                vec3 = jumpData.pos;
            }
            if ((n2 & 2) != 0) {
                n = jumpData.endTime;
            }
            return jumpData.copy(vec3, n);
        }

        @NotNull
        public String toString() {
            return "JumpData(pos=" + this.pos + ", endTime=" + this.endTime + ")";
        }

        public int hashCode() {
            int result2 = this.pos.hashCode();
            result2 = result2 * 31 + Integer.hashCode(this.endTime);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JumpData)) {
                return false;
            }
            JumpData jumpData = (JumpData)other;
            if (!Intrinsics.areEqual(this.pos, jumpData.pos)) {
                return false;
            }
            return this.endTime == jumpData.endTime;
        }
    }
}

