/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import kotlin.Metadata;
import kotlin.Unit;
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
import net.ccbluex.avocado.event.CameraPositionEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0018R\u0013\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u001f\u001a\u00020\u001a\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b \u0010\u001d\u00a8\u0006!"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/CameraView;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "customY", "", "getCustomY", "()F", "customY$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "saveLastGroundY", "", "getSaveLastGroundY", "()Z", "saveLastGroundY$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onScaffold", "getOnScaffold", "onScaffold$delegate", "onF5", "getOnF5", "onF5$delegate", "launchY", "", "Ljava/lang/Double;", "onEnable", "", "onMotion", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onCameraUpdate", "getOnCameraUpdate", "Avocado"})
@SourceDebugExtension(value={"SMAP\nCameraView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraView.kt\nnet/ccbluex/avocado/features/module/modules/render/CameraView\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,50:1\n22#2,7:51\n22#2,7:58\n*S KotlinDebug\n*F\n+ 1 CameraView.kt\nnet/ccbluex/avocado/features/module/modules/render/CameraView\n*L\n31#1:51,7\n41#1:58,7\n*E\n"})
public final class CameraView
extends Module {
    @NotNull
    public static final CameraView INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue customY$delegate;
    @NotNull
    private static final BoolValue saveLastGroundY$delegate;
    @NotNull
    private static final BoolValue onScaffold$delegate;
    @NotNull
    private static final BoolValue onF5$delegate;
    @Nullable
    private static Double launchY;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onCameraUpdate;

    private CameraView() {
        super("CameraView", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final float getCustomY() {
        return ((Number)customY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final boolean getSaveLastGroundY() {
        return (Boolean)saveLastGroundY$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getOnScaffold() {
        return (Boolean)onScaffold$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getOnF5() {
        return (Boolean)onF5$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    @Override
    public void onEnable() {
        block0: {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) break block0;
            EntityPlayerSP $this$onEnable_u24lambda_u240 = entityPlayerSP;
            boolean bl = false;
            launchY = $this$onEnable_u24lambda_u240.posY;
        }
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnCameraUpdate() {
        return onCameraUpdate;
    }

    private static final Unit onMotion$lambda$2(MotionEvent event2) {
        block2: {
            Intrinsics.checkNotNullParameter(event2, "event");
            if (event2.getEventState() != EventState.POST) {
                return Unit.INSTANCE;
            }
            EntityPlayerSP entityPlayerSP = CameraView.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) break block2;
            EntityPlayerSP $this$onMotion_u24lambda_u242_u24lambda_u241 = entityPlayerSP;
            boolean bl = false;
            if (!INSTANCE.getSaveLastGroundY() || $this$onMotion_u24lambda_u242_u24lambda_u241.onGround || $this$onMotion_u24lambda_u242_u24lambda_u241.ticksExisted == 1) {
                launchY = $this$onMotion_u24lambda_u242_u24lambda_u241.posY;
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onCameraUpdate$lambda$4(CameraPositionEvent event2) {
        block3: {
            Intrinsics.checkNotNullParameter(event2, "event");
            EntityPlayerSP entityPlayerSP = CameraView.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) break block3;
            EntityPlayerSP $this$onCameraUpdate_u24lambda_u244_u24lambda_u243 = entityPlayerSP;
            boolean bl = false;
            Double d2 = launchY;
            if (d2 == null) {
                return Unit.INSTANCE;
            }
            double currentLaunchY = d2;
            if (INSTANCE.getOnScaffold() && !Scaffold.INSTANCE.handleEvents()) {
                return Unit.INSTANCE;
            }
            if (INSTANCE.getOnF5() && CameraView.INSTANCE.getMc().gameSettings.thirdPersonView == 0) {
                return Unit.INSTANCE;
            }
            event2.withY(currentLaunchY + (double)INSTANCE.getCustomY());
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(CameraView.class, "customY", "getCustomY()F", 0)), Reflection.property1(new PropertyReference1Impl(CameraView.class, "saveLastGroundY", "getSaveLastGroundY()Z", 0)), Reflection.property1(new PropertyReference1Impl(CameraView.class, "onScaffold", "getOnScaffold()Z", 0)), Reflection.property1(new PropertyReference1Impl(CameraView.class, "onF5", "getOnF5()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new CameraView();
        customY$delegate = Configurable.float$default(INSTANCE, "CustomY", 0.0f, RangesKt.rangeTo(-10.0f, 10.0f), null, null, 24, null);
        saveLastGroundY$delegate = Configurable.boolean$default(INSTANCE, "SaveLastGroundY", true, null, 4, null);
        onScaffold$delegate = Configurable.boolean$default(INSTANCE, "OnScaffold", true, null, 4, null);
        onF5$delegate = Configurable.boolean$default(INSTANCE, "OnF5", true, null, 4, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = CameraView::onMotion$lambda$2;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = CameraView::onCameraUpdate$lambda$4;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(CameraPositionEvent.class, new EventHook<MotionEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onCameraUpdate = Unit.INSTANCE;
    }
}

