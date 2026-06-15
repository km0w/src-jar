/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import me.liuli.elixir.account.CrackedAccount;
import me.liuli.elixir.account.MinecraftAccount;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.SessionUpdateEvent;
import net.ccbluex.avocado.event.StartupEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.hud.HUD;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notification;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.ServerUtils;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001AB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00101\u001a\u0002022\b\b\u0002\u00103\u001a\u00020\u000eH\u0002J\u0010\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u000eH\u0002J\b\u0010>\u001a\u000202H\u0002J\b\u0010?\u001a\u000202H\u0002J\b\u0010@\u001a\u000202H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\r\u001a\u00020\u000eX\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\u001a\u0004\b\u0014\u0010\u0015*\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001d\u0010\u0007R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\u001a\u0004\b(\u0010)*\u0004\b'\u0010\u0013R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010+\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\u001a\u0004\b-\u0010\u0015*\u0004\b,\u0010\u0013R\u000e\u0010.\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u00106\u001a\u000202\u00a2\u0006\n\n\u0002\u00109\u001a\u0004\b7\u00108R\u0013\u0010:\u001a\u000202\u00a2\u0006\n\n\u0002\u00109\u001a\u0004\b;\u00108R\u0013\u0010<\u001a\u000202\u00a2\u0006\n\n\u0002\u00109\u001a\u0004\b=\u00108\u00a8\u0006B"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/AutoAccount;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "register", "", "getRegister", "()Z", "register$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "login", "getLogin", "login$delegate", "DEFAULT_PASSWORD", "", "passwordValue", "Lnet/ccbluex/avocado/config/Value;", "password", "getPassword$delegate", "(Lnet/ccbluex/avocado/features/module/modules/misc/AutoAccount;)Ljava/lang/Object;", "getPassword", "()Ljava/lang/String;", "sendDelay", "Lkotlin/ranges/IntRange;", "getSendDelay", "()Lkotlin/ranges/IntRange;", "sendDelay$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "autoSession", "getAutoSession", "autoSession$delegate", "startupValue", "Lnet/ccbluex/avocado/config/BoolValue;", "relogInvalidValue", "relogKickedValue", "reconnectDelayValue", "Lnet/ccbluex/avocado/config/IntValue;", "reconnectDelay", "", "getReconnectDelay$delegate", "getReconnectDelay", "()I", "accountModeValue", "accountMode", "getAccountMode$delegate", "getAccountMode", "saveValue", "status", "Lnet/ccbluex/avocado/features/module/modules/misc/AutoAccount$Status;", "relog", "", "info", "respond", "msg", "onPacket", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onWorld", "getOnWorld", "onStartup", "getOnStartup", "success", "fail", "changeAccount", "Status", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoAccount.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoAccount.kt\nnet/ccbluex/avocado/features/module/modules/misc/AutoAccount\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,248:1\n774#2:249\n865#2,2:250\n808#2,11:254\n1088#3,2:252\n22#4,7:265\n22#4,7:272\n22#4,7:279\n*S KotlinDebug\n*F\n+ 1 AutoAccount.kt\nnet/ccbluex/avocado/features/module/modules/misc/AutoAccount\n*L\n223#1:249\n223#1:250,2\n72#1:254,11\n36#1:252,2\n126#1:265,7\n176#1:272,7\n193#1:279,7\n*E\n"})
public final class AutoAccount
extends Module {
    @NotNull
    public static final AutoAccount INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue register$delegate;
    @NotNull
    private static final BoolValue login$delegate;
    @NotNull
    private static final String DEFAULT_PASSWORD = "axolotlaxolotl";
    @NotNull
    private static final Value<String> passwordValue;
    @NotNull
    private static final IntRangeValue sendDelay$delegate;
    @NotNull
    private static final BoolValue autoSession$delegate;
    @NotNull
    private static final BoolValue startupValue;
    @NotNull
    private static final BoolValue relogInvalidValue;
    @NotNull
    private static final BoolValue relogKickedValue;
    @NotNull
    private static final IntValue reconnectDelayValue;
    @NotNull
    private static final Value<String> accountModeValue;
    @NotNull
    private static final BoolValue saveValue;
    @NotNull
    private static Status status;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onWorld;
    @NotNull
    private static final Unit onStartup;

    private AutoAccount() {
        super("AutoAccount", Category.MISC, 0, false, null, null, true, false, false, false, 828, null);
    }

    private final boolean getRegister() {
        return (Boolean)register$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getLogin() {
        return (Boolean)login$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final String getPassword() {
        return passwordValue.getValue(this, $$delegatedProperties[2]);
    }

    private static Object getPassword$delegate(AutoAccount autoAccount) {
        return passwordValue;
    }

    private final IntRange getSendDelay() {
        return (IntRange)sendDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final boolean getAutoSession() {
        return (Boolean)autoSession$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final int getReconnectDelay() {
        return ((Number)reconnectDelayValue.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    private static Object getReconnectDelay$delegate(AutoAccount autoAccount) {
        return reconnectDelayValue;
    }

    private final String getAccountMode() {
        return accountModeValue.getValue(this, $$delegatedProperties[6]);
    }

    private static Object getAccountMode$delegate(AutoAccount autoAccount) {
        return accountModeValue;
    }

    private final void relog(String info) {
        if (this.getMc().getCurrentServerData() != null && this.getMc().theWorld != null) {
            this.getMc().getNetHandler().getNetworkManager().closeChannel(new ChatComponentText(info + "\n\nReconnecting with a random account in " + this.getReconnectDelay() + "ms"));
        }
        this.changeAccount();
        ExtensionsKt.launchSequence$default(this, Dispatchers.getMain(), false, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        this.label = 1;
                        v0 = DelayKt.delay(RangesKt.random(AutoAccount.access$getSendDelay(AutoAccount.INSTANCE), (Random)Random.Default), this);
                        if (v0 == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        ServerUtils.connectToLastServer$default(ServerUtils.INSTANCE, false, 1, null);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 2, null);
    }

    static /* synthetic */ void relog$default(AutoAccount autoAccount, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = "";
        }
        autoAccount.relog(string);
    }

    private final boolean respond(String msg) {
        boolean bl;
        if (this.getRegister() && StringsKt.contains$default((CharSequence)msg, "/reg", false, 2, null)) {
            HUD.INSTANCE.addNotification(Notification.Companion.informative$default(Notification.Companion, this, "Trying to register.", 0L, 4, null));
            ExtensionsKt.launchSequence$default(this, Dispatchers.getIO(), false, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
                int label;

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object var1_1) {
                    var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure(var1_1);
                            this.label = 1;
                            v0 = DelayKt.delay(RangesKt.random(AutoAccount.access$getSendDelay(AutoAccount.INSTANCE), (Random)Random.Default), this);
                            if (v0 == var2_2) {
                                return var2_2;
                            }
                            ** GOTO lbl13
                        }
                        case 1: {
                            ResultKt.throwOnFailure($result);
                            v0 = $result;
lbl13:
                            // 2 sources

                            AutoAccount.INSTANCE.getMc().thePlayer.sendChatMessage("/register " + AutoAccount.access$getPassword(AutoAccount.INSTANCE) + " " + AutoAccount.access$getPassword(AutoAccount.INSTANCE));
                            return Unit.INSTANCE;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                }

                public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }, 2, null);
            bl = true;
        } else if (this.getLogin() && StringsKt.contains$default((CharSequence)msg, "/log", false, 2, null)) {
            HUD.INSTANCE.addNotification(Notification.Companion.informative$default(Notification.Companion, this, "Trying to log in.", 0L, 4, null));
            ExtensionsKt.launchSequence$default(this, Dispatchers.getIO(), false, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
                int label;

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object var1_1) {
                    var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure(var1_1);
                            this.label = 1;
                            v0 = DelayKt.delay(RangesKt.random(AutoAccount.access$getSendDelay(AutoAccount.INSTANCE), (Random)Random.Default), this);
                            if (v0 == var2_2) {
                                return var2_2;
                            }
                            ** GOTO lbl13
                        }
                        case 1: {
                            ResultKt.throwOnFailure($result);
                            v0 = $result;
lbl13:
                            // 2 sources

                            AutoAccount.INSTANCE.getMc().thePlayer.sendChatMessage("/login " + AutoAccount.access$getPassword(AutoAccount.INSTANCE));
                            return Unit.INSTANCE;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                }

                public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }, 2, null);
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    @NotNull
    public final Unit getOnStartup() {
        return onStartup;
    }

    private final void success() {
        if (status == Status.SENT_COMMAND) {
            HUD.INSTANCE.addNotification(Notification.Companion.informative$default(Notification.Companion, this, "Logged in as " + this.getMc().session.getUsername(), 0L, 4, null));
            status = Status.STOPPED;
        }
    }

    private final void fail() {
        if (status == Status.SENT_COMMAND) {
            HUD.INSTANCE.addNotification(Notification.Companion.error$default(Notification.Companion, this, "Failed to log in as " + this.getMc().session.getUsername(), 0L, 4, null));
            status = Status.STOPPED;
            if (relogInvalidValue.isActive()) {
                AutoAccount.relog$default(this, null, 1, null);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void changeAccount() {
        if (Intrinsics.areEqual(this.getAccountMode(), "RandomAlt")) {
            void $this$filterTo$iv$iv;
            Iterable $this$filter$iv = FileManager.INSTANCE.getAccountsConfig().getAccounts();
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                MinecraftAccount it = (MinecraftAccount)element$iv$iv;
                boolean bl = false;
                if (!(it instanceof CrackedAccount && !Intrinsics.areEqual(((CrackedAccount)it).getName(), AutoAccount.INSTANCE.getMc().session.getUsername()))) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            MinecraftAccount minecraftAccount = (MinecraftAccount)CollectionsKt.randomOrNull((List)destination$iv$iv, Random.Default);
            if (minecraftAccount == null) {
                return;
            }
            MinecraftAccount account = minecraftAccount;
            this.getMc().session = new Session(account.getSession().getUsername(), account.getSession().getUuid(), account.getSession().getToken(), account.getSession().getType());
            EventManager.INSTANCE.call((Event)SessionUpdateEvent.INSTANCE);
            return;
        }
        CrackedAccount account = RandomUtils.randomAccount$default(RandomUtils.INSTANCE, false, 1, null);
        if (saveValue.isActive() && !FileManager.INSTANCE.getAccountsConfig().accountExists(account)) {
            FileManager.INSTANCE.getAccountsConfig().addAccount(account);
            FileManager.INSTANCE.getAccountsConfig().saveConfig();
            HUD.INSTANCE.addNotification(Notification.Companion.informative$default(Notification.Companion, this, "Saved alt " + account.getName(), 0L, 4, null));
        }
    }

    private static final boolean passwordValue$lambda$0() {
        return INSTANCE.getRegister() || INSTANCE.getLogin();
    }

    private static final String passwordValue$lambda$2(String old, String string) {
        String string2;
        boolean bl;
        block7: {
            Intrinsics.checkNotNullParameter(old, "old");
            Intrinsics.checkNotNullParameter(string, "new");
            CharSequence $this$any$iv = string;
            boolean $i$f$any = false;
            for (int j = 0; j < $this$any$iv.length(); ++j) {
                char element$iv;
                char it = element$iv = $this$any$iv.charAt(j);
                boolean bl2 = false;
                if (!CharsKt.isWhitespace(it)) continue;
                bl = true;
                break block7;
            }
            bl = false;
        }
        if (bl) {
            ClientUtilsKt.chat("\u00a77[\u00a7a\u00a7lAutoAccount\u00a77] \u00a7cPassword cannot contain a space!");
            string2 = old;
        } else {
            String string3 = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
            if (Intrinsics.areEqual(string3, "reset")) {
                ClientUtilsKt.chat("\u00a77[\u00a7a\u00a7lAutoAccount\u00a77] \u00a73Password reset to its default value.");
                string2 = DEFAULT_PASSWORD;
            } else if (string.length() < 4) {
                ClientUtilsKt.chat("\u00a77[\u00a7a\u00a7lAutoAccount\u00a77] \u00a7cPassword must be longer than 4 characters!");
                string2 = old;
            } else {
                string2 = string;
            }
        }
        return string2;
    }

    private static final boolean sendDelay_delegate$lambda$3() {
        return passwordValue.isSupported();
    }

    private static final boolean startupValue$lambda$4() {
        return INSTANCE.getAutoSession();
    }

    private static final boolean relogInvalidValue$lambda$5() {
        return INSTANCE.getAutoSession();
    }

    private static final boolean relogKickedValue$lambda$6() {
        return INSTANCE.getAutoSession();
    }

    private static final boolean reconnectDelayValue$lambda$7() {
        return relogInvalidValue.isActive() || relogKickedValue.isActive();
    }

    private static final boolean accountModeValue$lambda$8() {
        return reconnectDelayValue.isSupported() || startupValue.isActive();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private static final String accountModeValue$lambda$9(String old, String string) {
        String string2;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(string, "new");
        if (Intrinsics.areEqual(string, "RandomAlt")) {
            void $this$filterIsInstanceTo$iv$iv;
            Iterable $this$filterIsInstance$iv = FileManager.INSTANCE.getAccountsConfig().getAccounts();
            boolean $i$f$filterIsInstance = false;
            Iterable iterable = $this$filterIsInstance$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterIsInstanceTo = false;
            for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                if (!(element$iv$iv instanceof CrackedAccount)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            if (((List)destination$iv$iv).size() <= 1) {
                ClientUtilsKt.chat("\u00a77[\u00a7a\u00a7lAutoAccount\u00a77] \u00a7cAdd more cracked accounts in AltManager to use RandomAlt option!");
                string2 = old;
                return string2;
            }
        }
        string2 = string;
        return string2;
    }

    private static final boolean saveValue$lambda$10() {
        return accountModeValue.isSupported() && !Intrinsics.areEqual(INSTANCE.getAccountMode(), "RandomAlt");
    }

    private static final Unit onPacket$lambda$11(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S02PacketChat || packet instanceof S45PacketTitle) {
            String string;
            if (!passwordValue.isSupported() || status == Status.STOPPED) {
                return Unit.INSTANCE;
            }
            Packet<?> packet2 = packet;
            if (packet2 instanceof S02PacketChat) {
                Object object = ((S02PacketChat)packet).getChatComponent();
                if (object != null && (object = object.getUnformattedText()) != null) {
                    String string2 = ((String)object).toLowerCase(Locale.ROOT);
                    string = string2;
                    Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                } else {
                    string = null;
                }
            } else if (packet2 instanceof S45PacketTitle) {
                Object object = ((S45PacketTitle)packet).getMessage();
                if (object != null && (object = object.getUnformattedText()) != null) {
                    String string3 = ((String)object).toLowerCase(Locale.ROOT);
                    string = string3;
                    Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
                } else {
                    string = null;
                }
            } else {
                return Unit.INSTANCE;
            }
            if (string == null) {
                return Unit.INSTANCE;
            }
            String msg = string;
            if (status == Status.WAITING) {
                if (!INSTANCE.respond(msg)) {
                    return Unit.INSTANCE;
                }
                event2.cancelEvent();
                status = Status.SENT_COMMAND;
            } else if (StringsKt.contains$default((CharSequence)msg, "success", false, 2, null) || StringsKt.contains$default((CharSequence)msg, "logged", false, 2, null) || StringsKt.contains$default((CharSequence)msg, "registered", false, 2, null)) {
                INSTANCE.success();
                event2.cancelEvent();
            } else if (StringsKt.contains$default((CharSequence)msg, "incorrect", false, 2, null) || StringsKt.contains$default((CharSequence)msg, "wrong", false, 2, null) || StringsKt.contains$default((CharSequence)msg, "spatne", false, 2, null)) {
                INSTANCE.fail();
            } else if (StringsKt.contains$default((CharSequence)msg, "unknown", false, 2, null) || StringsKt.contains$default((CharSequence)msg, "command", false, 2, null) || StringsKt.contains$default((CharSequence)msg, "allow", false, 2, null) || StringsKt.contains$default((CharSequence)msg, "already", false, 2, null)) {
                status = Status.STOPPED;
                event2.cancelEvent();
            }
        } else if (packet instanceof S40PacketDisconnect && relogKickedValue.isActive() && status != Status.SENT_COMMAND) {
            String reason = ((S40PacketDisconnect)packet).getReason().getUnformattedText();
            Intrinsics.checkNotNull(reason);
            if (StringsKt.contains$default((CharSequence)reason, "ban", false, 2, null)) {
                return Unit.INSTANCE;
            }
            String string = ((S40PacketDisconnect)packet).getReason().getUnformattedText();
            Intrinsics.checkNotNullExpressionValue(string, "getUnformattedText(...)");
            INSTANCE.relog(string);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$12(WorldEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!passwordValue.isSupported()) {
            return Unit.INSTANCE;
        }
        if (AutoAccount.INSTANCE.getMc().theWorld == null) {
            status = Status.WAITING;
            return Unit.INSTANCE;
        }
        if (status == Status.SENT_COMMAND) {
            if (event2.getWorldClient() != null && !Intrinsics.areEqual(AutoAccount.INSTANCE.getMc().theWorld, event2.getWorldClient())) {
                INSTANCE.success();
            } else {
                INSTANCE.fail();
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onStartup$lambda$13(StartupEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (startupValue.isActive()) {
            INSTANCE.changeAccount();
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ IntRange access$getSendDelay(AutoAccount $this) {
        return $this.getSendDelay();
    }

    public static final /* synthetic */ String access$getPassword(AutoAccount $this) {
        return $this.getPassword();
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoAccount.class, "register", "getRegister()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoAccount.class, "login", "getLogin()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoAccount.class, "password", "getPassword()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AutoAccount.class, "sendDelay", "getSendDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(AutoAccount.class, "autoSession", "getAutoSession()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoAccount.class, "reconnectDelay", "getReconnectDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoAccount.class, "accountMode", "getAccountMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoAccount();
        register$delegate = Configurable.boolean$default(INSTANCE, "AutoRegister", true, null, 4, null);
        login$delegate = Configurable.boolean$default(INSTANCE, "AutoLogin", true, null, 4, null);
        passwordValue = INSTANCE.text("Password", DEFAULT_PASSWORD, AutoAccount::passwordValue$lambda$0).onChange(AutoAccount::passwordValue$lambda$2).subjective();
        sendDelay$delegate = Configurable.intRange$default(INSTANCE, "SendDelay", new IntRange(150, 300), new IntRange(0, 500), null, AutoAccount::sendDelay_delegate$lambda$3, 8, null);
        autoSession$delegate = Configurable.boolean$default(INSTANCE, "AutoSession", false, null, 4, null);
        startupValue = INSTANCE.boolean("RandomAccountOnStart", false, AutoAccount::startupValue$lambda$4);
        relogInvalidValue = INSTANCE.boolean("RelogWhenPasswordInvalid", true, AutoAccount::relogInvalidValue$lambda$5);
        relogKickedValue = INSTANCE.boolean("RelogWhenKicked", false, AutoAccount::relogKickedValue$lambda$6);
        reconnectDelayValue = Configurable.int$default(INSTANCE, "ReconnectDelay", 1000, new IntRange(0, 2500), null, AutoAccount::reconnectDelayValue$lambda$7, 8, null);
        object = new String[]{"RandomName", "RandomAlt"};
        accountModeValue = INSTANCE.choices("AccountMode", (String[])object, "RandomName", AutoAccount::accountModeValue$lambda$8).onChange(AutoAccount::accountModeValue$lambda$9);
        saveValue = INSTANCE.boolean("SaveToAlts", false, AutoAccount::saveValue$lambda$10);
        status = Status.WAITING;
        object = INSTANCE;
        Function1<Event, Unit> action$iv = AutoAccount::onPacket$lambda$11;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AutoAccount::onWorld$lambda$12;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AutoAccount::onStartup$lambda$13;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StartupEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStartup = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/AutoAccount$Status;", "", "<init>", "(Ljava/lang/String;I)V", "WAITING", "SENT_COMMAND", "STOPPED", "Avocado"})
    private static final class Status
    extends Enum<Status> {
        public static final /* enum */ Status WAITING = new Status();
        public static final /* enum */ Status SENT_COMMAND = new Status();
        public static final /* enum */ Status STOPPED = new Status();
        private static final /* synthetic */ Status[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static Status[] values() {
            return (Status[])$VALUES.clone();
        }

        public static Status valueOf(String value) {
            return Enum.valueOf(Status.class, value);
        }

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = statusArray = new Status[]{Status.WAITING, Status.SENT_COMMAND, Status.STOPPED};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

