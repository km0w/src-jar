/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.special;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.special.ClientFixes;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0016R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0013\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/avocado/features/special/BungeeCordSpoof;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "<set-?>", "", "enabled", "getEnabled", "()Z", "setEnabled", "(Z)V", "enabled$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "getRandomIpPart", "", "handleEvents", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBungeeCordSpoof.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BungeeCordSpoof.kt\nnet/ccbluex/avocado/features/special/BungeeCordSpoof\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,31:1\n22#2,7:32\n*S KotlinDebug\n*F\n+ 1 BungeeCordSpoof.kt\nnet/ccbluex/avocado/features/special/BungeeCordSpoof\n*L\n19#1:32,7\n*E\n"})
public final class BungeeCordSpoof
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final BungeeCordSpoof INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue enabled$delegate;
    @NotNull
    private static final Unit onPacket;

    private BungeeCordSpoof() {
    }

    public final boolean getEnabled() {
        return (Boolean)enabled$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final void setEnabled(boolean bl) {
        enabled$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[0], bl);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private final String getRandomIpPart() {
        return String.valueOf(RandomUtils.nextInt$default(RandomUtils.INSTANCE, 0, 256, 1, null));
    }

    @Override
    public boolean handleEvents() {
        return this.getEnabled();
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Override
    @NotNull
    public Listenable[] getSubListeners() {
        return Listenable.DefaultImpls.getSubListeners(this);
    }

    @Override
    @Nullable
    public Listenable getParent() {
        return Listenable.DefaultImpls.getParent(this);
    }

    private static final Unit onPacket$lambda$0(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C00Handshake && ((C00Handshake)packet).getRequestedState() == EnumConnectionState.LOGIN) {
            C00Handshake c00Handshake = (C00Handshake)packet;
            String string = ((C00Handshake)packet).ip;
            String string2 = "{0}.{1}.{2}.{3}";
            Object[] objectArray = new Object[]{INSTANCE.getRandomIpPart(), INSTANCE.getRandomIpPart(), INSTANCE.getRandomIpPart(), INSTANCE.getRandomIpPart()};
            String string3 = String.format(string2, Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue(string3, "format(...)");
            String string4 = BungeeCordSpoof.INSTANCE.getMc().session.getPlayerID();
            Intrinsics.checkNotNullExpressionValue(string4, "getPlayerID(...)");
            c00Handshake.ip = string + "\u0000" + string3 + "\u0000" + StringsKt.replace$default(string4, "-", "", false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(BungeeCordSpoof.class, "enabled", "getEnabled()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new BungeeCordSpoof();
        enabled$delegate = ClientFixes.INSTANCE.getBungeeSpoofValue();
        object = INSTANCE;
        Function1<PacketEvent, Unit> action$iv = BungeeCordSpoof::onPacket$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

