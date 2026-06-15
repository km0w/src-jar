/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.fun.Derp;
import net.ccbluex.avocado.features.module.modules.render.FreeCam;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011J\u0006\u0010-\u001a\u00020\u0005J\u0018\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u00020!2\u0006\u00100\u001a\u00020!H\u0002J\u0006\u00101\u001a\u00020\u0005J\b\u00102\u001a\u0004\u0018\u00010!R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u001cR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020\u00058BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b#\u0010\u0007R\u0013\u0010$\u001a\u00020%\u00a2\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'\u00a8\u00063"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/Rotations;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "realistic", "", "getRealistic", "()Z", "realistic$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "body", "getBody", "body$delegate", "smoothRotations", "getSmoothRotations", "smoothRotations$delegate", "smoothingFactor", "", "getSmoothingFactor", "()F", "smoothingFactor$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "debugRotations", "getDebugRotations", "debugRotations$delegate", "prevHeadPitch", "getPrevHeadPitch", "setPrevHeadPitch", "(F)V", "headPitch", "getHeadPitch", "setHeadPitch", "lastRotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "specialCases", "getSpecialCases", "onMotion", "", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "lerp", "tickDelta", "old", "new", "shouldRotate", "smoothRotation", "from", "to", "shouldUseRealisticMode", "getRotation", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rotations.kt\nnet/ccbluex/avocado/features/module/modules/render/Rotations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,95:1\n1755#2,3:96\n22#3,7:99\n*S KotlinDebug\n*F\n+ 1 Rotations.kt\nnet/ccbluex/avocado/features/module/modules/render/Rotations\n*L\n34#1:96,3\n36#1:99,7\n*E\n"})
public final class Rotations
extends Module {
    @NotNull
    public static final Rotations INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue realistic$delegate;
    @NotNull
    private static final BoolValue body$delegate;
    @NotNull
    private static final BoolValue smoothRotations$delegate;
    @NotNull
    private static final FloatValue smoothingFactor$delegate;
    @NotNull
    private static final BoolValue debugRotations$delegate;
    private static float prevHeadPitch;
    private static float headPitch;
    @Nullable
    private static Rotation lastRotation;
    @NotNull
    private static final Unit onMotion;

    private Rotations() {
        super("Rotations", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final boolean getRealistic() {
        return (Boolean)realistic$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getBody() {
        return (Boolean)body$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getSmoothRotations() {
        return (Boolean)smoothRotations$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final float getSmoothingFactor() {
        return ((Number)smoothingFactor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    public final boolean getDebugRotations() {
        return (Boolean)debugRotations$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    public final float getPrevHeadPitch() {
        return prevHeadPitch;
    }

    public final void setPrevHeadPitch(float f) {
        prevHeadPitch = f;
    }

    public final float getHeadPitch() {
        return headPitch;
    }

    public final void setHeadPitch(float f) {
        headPitch = f;
    }

    private final boolean getSpecialCases() {
        boolean bl;
        block3: {
            Boolean[] booleanArray = new Boolean[]{Derp.INSTANCE.handleEvents(), FreeCam.INSTANCE.shouldDisableRotations()};
            Iterable $this$any$iv = CollectionsKt.arrayListOf(booleanArray);
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    boolean it = (Boolean)element$iv;
                    boolean bl2 = false;
                    if (!it) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    public final float lerp(float tickDelta, float old, float f) {
        return old + (f - old) * tickDelta;
    }

    public final boolean shouldRotate() {
        return this.getState() && (this.getSpecialCases() || RotationUtils.INSTANCE.getCurrentRotation() != null);
    }

    private final Rotation smoothRotation(Rotation from, Rotation to) {
        float diffYaw = to.getYaw() - from.getYaw();
        float diffPitch = to.getPitch() - from.getPitch();
        float smoothedYaw = from.getYaw() + diffYaw * this.getSmoothingFactor();
        float smoothedPitch = from.getPitch() + diffPitch * this.getSmoothingFactor();
        return new Rotation(smoothedYaw, smoothedPitch);
    }

    public final boolean shouldUseRealisticMode() {
        return this.getRealistic() && this.shouldRotate();
    }

    @Nullable
    public final Rotation getRotation() {
        Rotation rotation;
        Rotation currRotation;
        Rotation rotation2 = currRotation = this.getSpecialCases() ? RotationUtils.INSTANCE.getServerRotation() : RotationUtils.INSTANCE.getCurrentRotation();
        if (this.getSmoothRotations() && currRotation != null) {
            Rotation rotation3 = lastRotation;
            if (rotation3 == null) {
                return currRotation;
            }
            rotation = this.smoothRotation(rotation3, currRotation);
        } else {
            rotation = currRotation;
        }
        return rotation;
    }

    private static final boolean body_delegate$lambda$0() {
        return !INSTANCE.getRealistic();
    }

    private static final boolean smoothingFactor_delegate$lambda$1() {
        return INSTANCE.getSmoothRotations();
    }

    private static final Unit onMotion$lambda$3(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.getEventState() != EventState.POST) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP entityPlayerSP = Rotations.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        Rotation rotation = INSTANCE.getRotation();
        if (rotation == null) {
            rotation = RotationUtils.INSTANCE.getServerRotation();
        }
        Rotation targetRotation = rotation;
        prevHeadPitch = headPitch;
        headPitch = targetRotation.getPitch();
        thePlayer.rotationYawHead = targetRotation.getYaw();
        if (INSTANCE.shouldRotate() && INSTANCE.getBody() && !INSTANCE.getRealistic()) {
            thePlayer.renderYawOffset = thePlayer.rotationYawHead;
        }
        lastRotation = targetRotation;
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Rotations.class, "realistic", "getRealistic()Z", 0)), Reflection.property1(new PropertyReference1Impl(Rotations.class, "body", "getBody()Z", 0)), Reflection.property1(new PropertyReference1Impl(Rotations.class, "smoothRotations", "getSmoothRotations()Z", 0)), Reflection.property1(new PropertyReference1Impl(Rotations.class, "smoothingFactor", "getSmoothingFactor()F", 0)), Reflection.property1(new PropertyReference1Impl(Rotations.class, "debugRotations", "getDebugRotations()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Rotations();
        realistic$delegate = Configurable.boolean$default(INSTANCE, "Realistic", true, null, 4, null);
        body$delegate = INSTANCE.boolean("Body", true, Rotations::body_delegate$lambda$0);
        smoothRotations$delegate = Configurable.boolean$default(INSTANCE, "SmoothRotations", false, null, 4, null);
        smoothingFactor$delegate = Configurable.float$default(INSTANCE, "SmoothFactor", 0.15f, RangesKt.rangeTo(0.1f, 0.9f), null, Rotations::smoothingFactor_delegate$lambda$1, 8, null);
        debugRotations$delegate = Configurable.boolean$default(INSTANCE, "DebugRotations", false, null, 4, null);
        object = INSTANCE;
        Function1<MotionEvent, Unit> action$iv = Rotations::onMotion$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
    }
}

