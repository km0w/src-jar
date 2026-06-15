/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.ClientShutdownEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.render.XRay;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u000f\u001a\u00020\r\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0013\u001a\u00020\r\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/Fullbright;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "prevGamma", "", "onEnable", "", "onDisable", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onShutdown", "getOnShutdown", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFullbright.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Fullbright.kt\nnet/ccbluex/avocado/features/module/modules/render/Fullbright\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,52:1\n22#2,7:53\n22#2,7:60\n*S KotlinDebug\n*F\n+ 1 Fullbright.kt\nnet/ccbluex/avocado/features/module/modules/render/Fullbright\n*L\n34#1:53,7\n49#1:60,7\n*E\n"})
public final class Fullbright
extends Module {
    @NotNull
    public static final Fullbright INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    private static float prevGamma;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onShutdown;

    private Fullbright() {
        super("Fullbright", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @Override
    public void onEnable() {
        prevGamma = this.getMc().gameSettings.gammaSetting;
    }

    @Override
    public void onDisable() {
        block1: {
            if (prevGamma == -1.0f) {
                return;
            }
            this.getMc().gameSettings.gammaSetting = prevGamma;
            prevGamma = -1.0f;
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) break block1;
            entityPlayerSP.removePotionEffectClient(Potion.nightVision.id);
        }
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnShutdown() {
        return onShutdown;
    }

    private static final Unit onUpdate$lambda$0(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (INSTANCE.getState() || XRay.INSTANCE.handleEvents()) {
            String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            String string2 = string;
            if (Intrinsics.areEqual(string2, "gamma")) {
                if (Fullbright.INSTANCE.getMc().gameSettings.gammaSetting <= 100.0f) {
                    GameSettings gameSettings = Fullbright.INSTANCE.getMc().gameSettings;
                    float f = gameSettings.gammaSetting;
                    gameSettings.gammaSetting = f + 1.0f;
                }
            } else if (Intrinsics.areEqual(string2, "nightvision")) {
                EntityPlayerSP entityPlayerSP = Fullbright.INSTANCE.getMc().thePlayer;
                if (entityPlayerSP != null) {
                    entityPlayerSP.addPotionEffect(new PotionEffect(Potion.nightVision.id, 1337, 1));
                }
            }
        } else if (!(prevGamma == -1.0f)) {
            Fullbright.INSTANCE.getMc().gameSettings.gammaSetting = prevGamma;
            prevGamma = -1.0f;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onShutdown$lambda$1(ClientShutdownEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.onDisable();
        return Unit.INSTANCE;
    }

    static {
        boolean always$iv;
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Fullbright.class, "mode", "getMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Fullbright();
        object = new String[]{"Gamma", "NightVision"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Gamma", null, 8, null);
        prevGamma = -1.0f;
        object = INSTANCE;
        boolean bl = true;
        Function1<Event, Unit> action$iv = Fullbright::onUpdate$lambda$0;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = true;
        action$iv = Fullbright::onShutdown$lambda$1;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(ClientShutdownEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onShutdown = Unit.INSTANCE;
    }
}

