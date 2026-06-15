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
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006!"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/AntiBlind;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "confusionEffect", "", "getConfusionEffect", "()Z", "confusionEffect$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "pumpkinEffect", "getPumpkinEffect", "pumpkinEffect$delegate", "fireEffect", "", "getFireEffect", "()F", "fireEffect$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "bossHealth", "getBossHealth", "bossHealth$delegate", "bookPage", "getBookPage", "bookPage$delegate", "achievements", "getAchievements", "achievements$delegate", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAntiBlind.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AntiBlind.kt\nnet/ccbluex/avocado/features/module/modules/render/AntiBlind\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,33:1\n22#2,7:34\n*S KotlinDebug\n*F\n+ 1 AntiBlind.kt\nnet/ccbluex/avocado/features/module/modules/render/AntiBlind\n*L\n27#1:34,7\n*E\n"})
public final class AntiBlind
extends Module {
    @NotNull
    public static final AntiBlind INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue confusionEffect$delegate;
    @NotNull
    private static final BoolValue pumpkinEffect$delegate;
    @NotNull
    private static final FloatValue fireEffect$delegate;
    @NotNull
    private static final BoolValue bossHealth$delegate;
    @NotNull
    private static final BoolValue bookPage$delegate;
    @NotNull
    private static final BoolValue achievements$delegate;
    @NotNull
    private static final Unit onPacket;

    private AntiBlind() {
        super("AntiBlind", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    public final boolean getConfusionEffect() {
        return (Boolean)confusionEffect$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getPumpkinEffect() {
        return (Boolean)pumpkinEffect$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    public final float getFireEffect() {
        return ((Number)fireEffect$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    public final boolean getBossHealth() {
        return (Boolean)bossHealth$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getBookPage() {
        return (Boolean)bookPage$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    public final boolean getAchievements() {
        return (Boolean)achievements$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private static final Unit onPacket$lambda$0(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!INSTANCE.getBookPage()) {
            return Unit.INSTANCE;
        }
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S3FPacketCustomPayload && Intrinsics.areEqual(((S3FPacketCustomPayload)packet).getChannelName(), "MC|BOpen")) {
            event2.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AntiBlind.class, "confusionEffect", "getConfusionEffect()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBlind.class, "pumpkinEffect", "getPumpkinEffect()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBlind.class, "fireEffect", "getFireEffect()F", 0)), Reflection.property1(new PropertyReference1Impl(AntiBlind.class, "bossHealth", "getBossHealth()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBlind.class, "bookPage", "getBookPage()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBlind.class, "achievements", "getAchievements()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AntiBlind();
        INSTANCE.setState(true);
        confusionEffect$delegate = Configurable.boolean$default(INSTANCE, "Confusion", true, null, 4, null);
        pumpkinEffect$delegate = Configurable.boolean$default(INSTANCE, "Pumpkin", true, null, 4, null);
        fireEffect$delegate = Configurable.float$default(INSTANCE, "FireAlpha", 0.0f, RangesKt.rangeTo(0.0f, 1.0f), null, null, 24, null);
        bossHealth$delegate = Configurable.boolean$default(INSTANCE, "BossHealth", true, null, 4, null);
        bookPage$delegate = Configurable.boolean$default(INSTANCE, "BookPage", true, null, 4, null);
        achievements$delegate = Configurable.boolean$default(INSTANCE, "Achievements", true, null, 4, null);
        object = INSTANCE;
        Function1<PacketEvent, Unit> action$iv = AntiBlind::onPacket$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

