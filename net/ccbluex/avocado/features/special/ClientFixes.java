/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.special;

import io.netty.buffer.Unpooled;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.special.AutoReconnect;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005R+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR+\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\fR+\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR+\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\fR+\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\fR\u0019\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 \u00a2\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R+\u0010%\u001a\u00020!2\u0006\u0010\u0006\u001a\u00020!8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010,\u001a\u00020-X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R \u00102\u001a\b\u0012\u0004\u0012\u00020403X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0013\u00109\u001a\u00020:\u00a2\u0006\n\n\u0002\u0010=\u001a\u0004\b;\u0010<\u00a8\u0006>"}, d2={"Lnet/ccbluex/avocado/features/special/ClientFixes;", "Lnet/ccbluex/avocado/config/Configurable;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "<set-?>", "", "fmlFixesEnabled", "getFmlFixesEnabled", "()Z", "setFmlFixesEnabled", "(Z)V", "fmlFixesEnabled$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "blockFML", "getBlockFML", "setBlockFML", "blockFML$delegate", "blockProxyPacket", "getBlockProxyPacket", "setBlockProxyPacket", "blockProxyPacket$delegate", "blockPayloadPackets", "getBlockPayloadPackets", "setBlockPayloadPackets", "blockPayloadPackets$delegate", "blockResourcePackExploit", "getBlockResourcePackExploit", "setBlockResourcePackExploit", "blockResourcePackExploit$delegate", "possibleBrands", "", "", "getPossibleBrands", "()[Ljava/lang/String;", "[Ljava/lang/String;", "clientBrand", "getClientBrand", "()Ljava/lang/String;", "setClientBrand", "(Ljava/lang/String;)V", "clientBrand$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "bungeeSpoofValue", "Lnet/ccbluex/avocado/config/BoolValue;", "getBungeeSpoofValue", "()Lnet/ccbluex/avocado/config/BoolValue;", "setBungeeSpoofValue", "(Lnet/ccbluex/avocado/config/BoolValue;)V", "autoReconnectDelayValue", "Lnet/ccbluex/avocado/config/Value;", "", "getAutoReconnectDelayValue", "()Lnet/ccbluex/avocado/config/Value;", "setAutoReconnectDelayValue", "(Lnet/ccbluex/avocado/config/Value;)V", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nClientFixes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClientFixes.kt\nnet/ccbluex/avocado/features/special/ClientFixes\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,87:1\n22#2,7:88\n*S KotlinDebug\n*F\n+ 1 ClientFixes.kt\nnet/ccbluex/avocado/features/special/ClientFixes\n*L\n47#1:88,7\n*E\n"})
public final class ClientFixes
extends Configurable
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final ClientFixes INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue fmlFixesEnabled$delegate;
    @NotNull
    private static final BoolValue blockFML$delegate;
    @NotNull
    private static final BoolValue blockProxyPacket$delegate;
    @NotNull
    private static final BoolValue blockPayloadPackets$delegate;
    @NotNull
    private static final BoolValue blockResourcePackExploit$delegate;
    @NotNull
    private static final String[] possibleBrands;
    @NotNull
    private static final ListValue clientBrand$delegate;
    @NotNull
    private static BoolValue bungeeSpoofValue;
    @NotNull
    private static Value<Integer> autoReconnectDelayValue;
    @NotNull
    private static final Unit onPacket;

    private ClientFixes() {
        super("Features");
    }

    public final boolean getFmlFixesEnabled() {
        return (Boolean)fmlFixesEnabled$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final void setFmlFixesEnabled(boolean bl) {
        fmlFixesEnabled$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[0], bl);
    }

    public final boolean getBlockFML() {
        return (Boolean)blockFML$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    public final void setBlockFML(boolean bl) {
        blockFML$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[1], bl);
    }

    public final boolean getBlockProxyPacket() {
        return (Boolean)blockProxyPacket$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    public final void setBlockProxyPacket(boolean bl) {
        blockProxyPacket$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[2], bl);
    }

    public final boolean getBlockPayloadPackets() {
        return (Boolean)blockPayloadPackets$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    public final void setBlockPayloadPackets(boolean bl) {
        blockPayloadPackets$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[3], bl);
    }

    public final boolean getBlockResourcePackExploit() {
        return (Boolean)blockResourcePackExploit$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    public final void setBlockResourcePackExploit(boolean bl) {
        blockResourcePackExploit$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[4], bl);
    }

    @NotNull
    public final String[] getPossibleBrands() {
        return possibleBrands;
    }

    @NotNull
    public final String getClientBrand() {
        return (String)clientBrand$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5]);
    }

    public final void setClientBrand(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        clientBrand$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[5], string);
    }

    @NotNull
    public final BoolValue getBungeeSpoofValue() {
        return bungeeSpoofValue;
    }

    public final void setBungeeSpoofValue(@NotNull BoolValue boolValue) {
        Intrinsics.checkNotNullParameter(boolValue, "<set-?>");
        bungeeSpoofValue = boolValue;
    }

    @NotNull
    public final Value<Integer> getAutoReconnectDelayValue() {
        return autoReconnectDelayValue;
    }

    public final void setAutoReconnectDelayValue(@NotNull Value<Integer> value) {
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        autoReconnectDelayValue = value;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Override
    public boolean handleEvents() {
        return Listenable.DefaultImpls.handleEvents(this);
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

    private static final Unit autoReconnectDelayValue$lambda$0(int value) {
        AutoReconnect.INSTANCE.setEnabled$Avocado(value < 60000);
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$3(PacketEvent event2) {
        block25: {
            Object object;
            Intrinsics.checkNotNullParameter(event2, "event");
            Object object2 = INSTANCE;
            try {
                block21: {
                    String string;
                    Packet<?> packet;
                    ClientFixes $this$onPacket_u24lambda_u243_u24lambda_u241;
                    block23: {
                        block22: {
                            $this$onPacket_u24lambda_u243_u24lambda_u241 = object2;
                            boolean bl = false;
                            packet = event2.getPacket();
                            if ($this$onPacket_u24lambda_u243_u24lambda_u241.getMc().isIntegratedServerRunning() || !$this$onPacket_u24lambda_u243_u24lambda_u241.getFmlFixesEnabled()) break block21;
                            if (!$this$onPacket_u24lambda_u243_u24lambda_u241.getBlockProxyPacket() || !Intrinsics.areEqual(packet.getClass().getName(), "net.minecraftforge.fml.common.network.internal.FMLProxyPacket")) break block22;
                            event2.cancelEvent();
                            break block21;
                        }
                        if (!(packet instanceof C17PacketCustomPayload)) break block21;
                        if (!$this$onPacket_u24lambda_u243_u24lambda_u241.getBlockPayloadPackets()) break block23;
                        String string2 = ((C17PacketCustomPayload)packet).getChannelName();
                        Intrinsics.checkNotNullExpressionValue(string2, "getChannelName(...)");
                        if (StringsKt.startsWith$default(string2, "MC|", false, 2, null)) break block23;
                        event2.cancelEvent();
                        break block21;
                    }
                    if (!Intrinsics.areEqual(((C17PacketCustomPayload)packet).getChannelName(), "MC|Brand")) break block21;
                    C17PacketCustomPayload c17PacketCustomPayload = (C17PacketCustomPayload)packet;
                    PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
                    switch ($this$onPacket_u24lambda_u243_u24lambda_u241.getClientBrand()) {
                        case "Vanilla": {
                            string = "vanilla";
                            break;
                        }
                        case "LunarClient": {
                            string = "lunarclient:v2.18.2-2452";
                            break;
                        }
                        case "CheatBreaker": {
                            string = "CB";
                            break;
                        }
                        case "LabyMod": {
                            string = "labymod";
                            break;
                        }
                        case "Geyser": {
                            string = "geyser";
                            break;
                        }
                        default: {
                            break block21;
                        }
                    }
                    c17PacketCustomPayload.data = packetBuffer.writeString(string);
                }
                object = Result.constructor-impl(Unit.INSTANCE);
            }
            catch (Throwable bl) {
                object = Result.constructor-impl(ResultKt.createFailure(bl));
            }
            object2 = object;
            Throwable throwable = Result.exceptionOrNull-impl(object2);
            if (throwable == null) break block25;
            Object it = object = throwable;
            boolean bl = false;
            ClientUtils.INSTANCE.getLOGGER().error("Failed to handle packet on client fixes.", (Throwable)it);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientFixes.class, "fmlFixesEnabled", "getFmlFixesEnabled()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientFixes.class, "blockFML", "getBlockFML()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientFixes.class, "blockProxyPacket", "getBlockProxyPacket()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientFixes.class, "blockPayloadPackets", "getBlockPayloadPackets()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientFixes.class, "blockResourcePackExploit", "getBlockResourcePackExploit()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ClientFixes.class, "clientBrand", "getClientBrand()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new ClientFixes();
        fmlFixesEnabled$delegate = Configurable.boolean$default(INSTANCE, "AntiForge", true, null, 4, null);
        blockFML$delegate = Configurable.boolean$default(INSTANCE, "AntiForgeFML", true, null, 4, null);
        blockProxyPacket$delegate = Configurable.boolean$default(INSTANCE, "AntiForgeProxy", true, null, 4, null);
        blockPayloadPackets$delegate = Configurable.boolean$default(INSTANCE, "AntiForgePayloads", true, null, 4, null);
        blockResourcePackExploit$delegate = Configurable.boolean$default(INSTANCE, "FixResourcePackExploit", true, null, 4, null);
        object = new String[]{"Vanilla", "Forge", "LunarClient", "CheatBreaker", "LabyMod", "Geyser"};
        possibleBrands = object;
        clientBrand$delegate = Configurable.choices$default(INSTANCE, "ClientBrand", possibleBrands, "Vanilla", null, 8, null);
        bungeeSpoofValue = Configurable.boolean$default(INSTANCE, "BungeeSpoof", false, null, 4, null);
        autoReconnectDelayValue = Configurable.int$default(INSTANCE, "AutoReconnectDelay", 5000, new IntRange(1000, 60000), null, null, 24, null).onChanged(ClientFixes::autoReconnectDelayValue$lambda$0);
        object = INSTANCE;
        Function1<PacketEvent, Unit> action$iv = ClientFixes::onPacket$lambda$3;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

