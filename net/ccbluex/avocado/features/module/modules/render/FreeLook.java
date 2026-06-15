/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.RotationSetEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.Display;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u0018\u001a\u00020\u0011J\u0014\u0010\u0019\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u001bR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0013\u001a\u00020\u0011\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001c"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/FreeLook;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "autoF5", "", "getAutoF5", "()Z", "autoF5$delegate", "Lnet/ccbluex/avocado/config/Value;", "currRotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "prevRotation", "savedCurrRotation", "savedPrevRotation", "modifySavedRotations", "onEnable", "", "onDisable", "onRotationSet", "getOnRotationSet", "()Lkotlin/Unit;", "Lkotlin/Unit;", "useModifiedRotation", "restoreOriginalRotation", "runWithoutSavingRotations", "f", "Lkotlin/Function0;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFreeLook.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FreeLook.kt\nnet/ccbluex/avocado/features/module/modules/render/FreeLook\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,102:1\n22#2,7:103\n*S KotlinDebug\n*F\n+ 1 FreeLook.kt\nnet/ccbluex/avocado/features/module/modules/render/FreeLook\n*L\n46#1:103,7\n*E\n"})
public final class FreeLook
extends Module {
    @NotNull
    public static final FreeLook INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final Value autoF5$delegate;
    @NotNull
    private static Rotation currRotation;
    @NotNull
    private static Rotation prevRotation;
    @NotNull
    private static Rotation savedCurrRotation;
    @NotNull
    private static Rotation savedPrevRotation;
    private static boolean modifySavedRotations;
    @NotNull
    private static final Unit onRotationSet;

    private FreeLook() {
        super("FreeLook", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getAutoF5() {
        return (Boolean)autoF5$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @Override
    public void onEnable() {
        block1: {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) break block1;
            EntityPlayerSP $this$onEnable_u24lambda_u240 = entityPlayerSP;
            boolean bl = false;
            if (INSTANCE.getAutoF5() && FreeLook.INSTANCE.getMc().gameSettings.thirdPersonView != 1) {
                FreeLook.INSTANCE.getMc().gameSettings.thirdPersonView = 1;
            }
            currRotation = PlayerExtensionKt.getRotation($this$onEnable_u24lambda_u240);
            PlayerExtensionKt.setPrevRotation($this$onEnable_u24lambda_u240, PlayerExtensionKt.getPrevRotation($this$onEnable_u24lambda_u240));
        }
    }

    @Override
    public void onDisable() {
        if (this.getAutoF5()) {
            this.getMc().gameSettings.thirdPersonView = 0;
        }
    }

    @NotNull
    public final Unit getOnRotationSet() {
        return onRotationSet;
    }

    public final void useModifiedRotation() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (this.getMc().gameSettings.thirdPersonView == 0) {
            return;
        }
        if (modifySavedRotations) {
            savedCurrRotation = PlayerExtensionKt.getRotation(player);
            savedPrevRotation = PlayerExtensionKt.getPrevRotation(player);
        }
        if (!this.handleEvents()) {
            return;
        }
        if (!this.getMc().inGameHasFocus || !Display.isActive()) {
            prevRotation = currRotation;
        }
        PlayerExtensionKt.setRotation(player, currRotation);
        PlayerExtensionKt.setPrevRotation(player, prevRotation);
    }

    public final void restoreOriginalRotation() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!this.handleEvents() || this.getMc().gameSettings.thirdPersonView == 0) {
            return;
        }
        PlayerExtensionKt.setRotation(player, savedCurrRotation);
        PlayerExtensionKt.setPrevRotation(player, savedPrevRotation);
    }

    public final void runWithoutSavingRotations(@NotNull Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        modifySavedRotations = false;
        try {
            f.invoke();
        }
        catch (Exception exception) {
            // empty catch block
        }
        modifySavedRotations = true;
    }

    private static final Unit onRotationSet$lambda$1(RotationSetEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (FreeLook.INSTANCE.getMc().gameSettings.thirdPersonView != 0) {
            event2.cancelEvent();
        } else {
            currRotation = PlayerExtensionKt.getRotation(FreeLook.INSTANCE.getMc().thePlayer);
            prevRotation = currRotation;
        }
        prevRotation = currRotation;
        currRotation = currRotation.plus(new Rotation(event2.getYawDiff(), -event2.getPitchDiff()));
        Rotation.withLimitedPitch$default(currRotation, 0.0f, 1, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FreeLook.class, "autoF5", "getAutoF5()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new FreeLook();
        autoF5$delegate = Configurable.boolean$default(INSTANCE, "AutoF5", true, null, 4, null).subjective();
        prevRotation = currRotation = Rotation.Companion.getZERO();
        savedCurrRotation = Rotation.Companion.getZERO();
        savedPrevRotation = Rotation.Companion.getZERO();
        modifySavedRotations = true;
        object = INSTANCE;
        Function1<RotationSetEvent, Unit> action$iv = FreeLook::onRotationSet$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationSetEvent.class, new EventHook<RotationSetEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationSet = Unit.INSTANCE;
    }
}

