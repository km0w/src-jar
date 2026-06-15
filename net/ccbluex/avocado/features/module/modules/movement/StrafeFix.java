/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.StrafeEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.MathHelper;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\u0016\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u0006\u0010\u001c\u001a\u00020\u0014J\u0016\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fR\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\rR\u0013\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010 \u001a\u00020\u0014\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b!\u0010\u0016\u00a8\u0006\""}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/StrafeFix;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "silentFixValue", "", "getSilentFixValue", "()Z", "silentFixValue$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "silentFix", "getSilentFix", "setSilentFix", "(Z)V", "doFix", "getDoFix", "setDoFix", "isOverwrited", "setOverwrited", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onDisable", "applyForceStrafe", "isSilent", "runStrafeFix", "updateOverwrite", "runStrafeFixLoop", "event", "Lnet/ccbluex/avocado/event/StrafeEvent;", "onStrafe", "getOnStrafe", "Avocado"})
@SourceDebugExtension(value={"SMAP\nStrafeFix.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StrafeFix.kt\nnet/ccbluex/avocado/features/module/modules/movement/StrafeFix\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,96:1\n22#2,7:97\n22#2,7:104\n*S KotlinDebug\n*F\n+ 1 StrafeFix.kt\nnet/ccbluex/avocado/features/module/modules/movement/StrafeFix\n*L\n19#1:97,7\n90#1:104,7\n*E\n"})
public final class StrafeFix
extends Module {
    @NotNull
    public static final StrafeFix INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue silentFixValue$delegate;
    private static boolean silentFix;
    private static boolean doFix;
    private static boolean isOverwrited;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onStrafe;

    private StrafeFix() {
        super("StrafeFix", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 892, null);
    }

    public final boolean getSilentFixValue() {
        return (Boolean)silentFixValue$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getSilentFix() {
        return silentFix;
    }

    public final void setSilentFix(boolean bl) {
        silentFix = bl;
    }

    public final boolean getDoFix() {
        return doFix;
    }

    public final void setDoFix(boolean bl) {
        doFix = bl;
    }

    public final boolean isOverwrited() {
        return isOverwrited;
    }

    public final void setOverwrited(boolean bl) {
        isOverwrited = bl;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @Override
    public void onDisable() {
        doFix = false;
    }

    public final void applyForceStrafe(boolean isSilent, boolean runStrafeFix) {
        silentFix = isSilent;
        doFix = runStrafeFix;
        isOverwrited = true;
    }

    public final void updateOverwrite() {
        isOverwrited = false;
        doFix = this.getState();
        silentFix = this.getSilentFixValue();
    }

    public final void runStrafeFixLoop(boolean isSilent, @NotNull StrafeEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2.isCancelled()) {
            return;
        }
        Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
        if (rotation == null) {
            return;
        }
        float yaw = rotation.component1();
        float strafe = event2.getStrafe();
        float forward = event2.getForward();
        float friction = event2.getFriction();
        float factor = strafe * strafe + forward * forward;
        int angleDiff = (int)(((double)MathHelper.wrapAngleTo180_float(this.getMc().thePlayer.rotationYaw - yaw - 22.5f - 135.0f) + 180.0) / 45.0);
        float calcYaw = isSilent ? yaw + 45.0f * (float)angleDiff : yaw;
        float calcMoveDir = Math.max(Math.abs(strafe), Math.abs(forward));
        calcMoveDir *= calcMoveDir;
        float calcMultiplier = MathHelper.sqrt_float(calcMoveDir / Math.min(1.0f, calcMoveDir * 2.0f));
        if (isSilent) {
            switch (angleDiff) {
                case 1: 
                case 3: 
                case 5: 
                case 7: 
                case 9: {
                    if (!(!((double)Math.abs(forward) > 0.005) && !((double)Math.abs(strafe) > 0.005) || (double)Math.abs(forward) > 0.005 && (double)Math.abs(strafe) > 0.005)) {
                        friction /= calcMultiplier;
                        break;
                    }
                    if (!((double)Math.abs(forward) > 0.005) || !((double)Math.abs(strafe) > 0.005)) break;
                    friction *= calcMultiplier;
                }
            }
        }
        if (factor >= 1.0E-4f) {
            if ((factor = MathHelper.sqrt_float(factor)) < 1.0f) {
                factor = 1.0f;
            }
            factor = friction / factor;
            float yawSin = MathHelper.sin((float)((double)calcYaw * Math.PI / (double)180.0f));
            float yawCos = MathHelper.cos((float)((double)calcYaw * Math.PI / (double)180.0f));
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.motionX += (double)((strafe *= factor) * yawCos - (forward *= factor) * yawSin);
            entityPlayerSP = this.getMc().thePlayer;
            entityPlayerSP.motionZ += (double)(forward * yawCos + strafe * yawSin);
        }
        event2.cancelEvent();
    }

    @NotNull
    public final Unit getOnStrafe() {
        return onStrafe;
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!isOverwrited) {
            silentFix = INSTANCE.getSilentFixValue();
            doFix = true;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onStrafe$lambda$1(StrafeEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (doFix) {
            INSTANCE.runStrafeFixLoop(silentFix, event2);
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(StrafeFix.class, "silentFixValue", "getSilentFixValue()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new StrafeFix();
        silentFixValue$delegate = Configurable.boolean$default(INSTANCE, "Silent", true, null, 4, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = StrafeFix::onUpdate$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = StrafeFix::onStrafe$lambda$1;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StrafeEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStrafe = Unit.INSTANCE;
    }
}

