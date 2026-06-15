/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notification;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.ServerUtils;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\fH\u0002J\b\u0010\u0018\u001a\u00020\u0010H\u0002J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0010H\u0002J\b\u0010\u001d\u001a\u00020\u0010H\u0002J\b\u0010\u001e\u001a\u00020\u0010H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0014\u001a\u00020\u0010\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012\u00a8\u0006\u001f"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/AnticheatDetector;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "debug", "", "getDebug", "()Z", "debug$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "actionNumbers", "", "", "check", "ticksPassed", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onTick", "getOnTick", "handleTransaction", "action", "analyzeActionNumbers", "notify", "message", "", "logNumbers", "reset", "onEnable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAnticheatDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnticheatDetector.kt\nnet/ccbluex/avocado/features/module/modules/misc/AnticheatDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,109:1\n1#2:110\n1734#3,3:111\n1734#3,3:114\n1734#3,3:117\n1755#3,3:120\n1734#3,3:123\n22#4,7:126\n22#4,7:133\n*S KotlinDebug\n*F\n+ 1 AnticheatDetector.kt\nnet/ccbluex/avocado/features/module/modules/misc/AnticheatDetector\n*L\n55#1:111,3\n74#1:114,3\n78#1:117,3\n81#1:120,3\n85#1:123,3\n27#1:126,7\n36#1:133,7\n*E\n"})
public final class AnticheatDetector
extends Module {
    @NotNull
    public static final AnticheatDetector INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue debug$delegate;
    @NotNull
    private static final List<Integer> actionNumbers;
    private static boolean check;
    private static int ticksPassed;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onTick;

    private AnticheatDetector() {
        super("AnticheatDetector", Category.MISC, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getDebug() {
        return (Boolean)debug$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    private final void handleTransaction(int action) {
        boolean bl;
        boolean it = bl = actionNumbers.add(action);
        boolean bl2 = false;
        if (INSTANCE.getDebug()) {
            ClientUtilsKt.chat("ID: " + action);
        }
        ticksPassed = 0;
        if (actionNumbers.size() >= 5) {
            this.analyzeActionNumbers();
        }
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    private final void analyzeActionNumbers() {
        block40: {
            block38: {
                block44: {
                    block37: {
                        block43: {
                            block36: {
                                block42: {
                                    block35: {
                                        block41: {
                                            block34: {
                                                block39: {
                                                    diffs = CollectionsKt.windowed$default(AnticheatDetector.actionNumbers, 2, 0, false, (Function1<List, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, analyzeActionNumbers$lambda$5(java.util.List ), (Ljava/util/List;)Ljava/lang/Integer;)(), 6, null);
                                                    first = ((Number)CollectionsKt.first(AnticheatDetector.actionNumbers)).intValue();
                                                    v0 = ServerUtils.INSTANCE.getRemoteIp().toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue(v0, "toLowerCase(...)");
                                                    if (!StringsKt.equals(v0, "hypixel.net", true)) break block39;
                                                    this.notify("Watchdog");
                                                    break block40;
                                                }
                                                $this$all$iv = diffs;
                                                $i$f$all = false;
                                                if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                                                    v1 = true;
                                                } else {
                                                    for (T element$iv : $this$all$iv) {
                                                        it = ((Number)element$iv).intValue();
                                                        $i$a$-all-AnticheatDetector$analyzeActionNumbers$1 = false;
                                                        if (it == ((Number)CollectionsKt.first(diffs)).intValue()) continue;
                                                        v1 = false;
                                                        break block34;
                                                    }
                                                    v1 = true;
                                                }
                                            }
                                            if (!v1) break block41;
                                            switch (((Number)CollectionsKt.first(diffs)).intValue()) {
                                                case 1: {
                                                    var5_13 = first;
                                                    v2 = -23772 <= var5_13 ? var5_13 < -23761 : false;
                                                    if (v2) {
                                                        v3 = "Vulcan";
                                                        break;
                                                    }
                                                    if (95 <= var5_13 ? var5_13 < 106 : false) ** GOTO lbl35
                                                    v4 = -20005 <= var5_13 ? var5_13 < -19994 : false;
                                                    if (!v4) ** GOTO lbl37
lbl35:
                                                    // 2 sources

                                                    v3 = "Matrix";
                                                    break;
lbl37:
                                                    // 1 sources

                                                    v5 = -32773 <= var5_13 ? var5_13 < -32761 : false;
                                                    if (v5) {
                                                        v3 = "Grizzly";
                                                        break;
                                                    }
                                                    v3 = "Verus";
                                                    break;
                                                }
                                                case -1: {
                                                    v6 = -8287 <= first ? first < -8279 : false;
                                                    if (v6) {
                                                        v3 = "Errata";
                                                        break;
                                                    }
                                                    if (first < -3000) {
                                                        v3 = "Intave";
                                                        break;
                                                    }
                                                    v7 = -5 <= first ? first < 1 : false;
                                                    if (v7) {
                                                        v3 = "Grim";
                                                        break;
                                                    }
                                                    v8 = -3000 <= first ? first < -2994 : false;
                                                    if (v8) {
                                                        v3 = "Karhu";
                                                        break;
                                                    }
                                                    v3 = "Polar";
                                                    break;
                                                }
                                                default: {
                                                    v3 = $this$all$iv = null;
                                                }
                                            }
                                            if ($this$all$iv != null) {
                                                it = $this$all$iv;
                                                $i$a$-let-AnticheatDetector$analyzeActionNumbers$2 = false;
                                                AnticheatDetector.INSTANCE.notify(String.valueOf(it));
                                            }
                                            break block40;
                                        }
                                        it = CollectionsKt.take((Iterable)AnticheatDetector.actionNumbers, 2);
                                        $i$a$-let-AnticheatDetector$analyzeActionNumbers$3 = false;
                                        v9 = ((Number)it.get(0)).intValue() == ((Number)it.get(1)).intValue();
                                        if (!v9) break block42;
                                        $this$all$iv = CollectionsKt.windowed$default(CollectionsKt.drop((Iterable)AnticheatDetector.actionNumbers, 2), 2, 0, false, 6, null);
                                        $i$f$all = false;
                                        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                                            v10 = true;
                                        } else {
                                            for (T element$iv : $this$all$iv) {
                                                it = (List)element$iv;
                                                $i$a$-all-AnticheatDetector$analyzeActionNumbers$4 = false;
                                                if (((Number)it.get(1)).intValue() - ((Number)it.get(0)).intValue() == 1) continue;
                                                v10 = false;
                                                break block35;
                                            }
                                            v10 = true;
                                        }
                                    }
                                    if (!v10) break block42;
                                    this.notify("Verus");
                                    break block40;
                                }
                                it = CollectionsKt.take(diffs, 2);
                                $i$a$-let-AnticheatDetector$analyzeActionNumbers$5 = false;
                                v11 = ((Number)it.get(0)).intValue() >= 100 && ((Number)it.get(1)).intValue() == -1;
                                if (!v11) break block43;
                                $this$all$iv = CollectionsKt.drop(diffs, 2);
                                $i$f$all = false;
                                if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                                    v12 = true;
                                } else {
                                    for (T element$iv : $this$all$iv) {
                                        it = ((Number)element$iv).intValue();
                                        $i$a$-all-AnticheatDetector$analyzeActionNumbers$6 = false;
                                        if (it == -1) continue;
                                        v12 = false;
                                        break block36;
                                    }
                                    v12 = true;
                                }
                            }
                            if (!v12) break block43;
                            this.notify("Polar");
                            break block40;
                        }
                        if (((Number)CollectionsKt.first(AnticheatDetector.actionNumbers)).intValue() >= -3000) break block44;
                        $this$any$iv = (Integer[])AnticheatDetector.actionNumbers;
                        $i$f$any = false;
                        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                            v13 = false;
                        } else {
                            for (T element$iv : $this$any$iv) {
                                it = ((Number)element$iv).intValue();
                                $i$a$-any-AnticheatDetector$analyzeActionNumbers$7 = false;
                                if (!(it == 0)) continue;
                                v13 = true;
                                break block37;
                            }
                            v13 = false;
                        }
                    }
                    if (!v13) break block44;
                    this.notify("Intave");
                    break block40;
                }
                $this$any$iv = new Integer[]{-30767, -30766, -25767};
                if (!Intrinsics.areEqual(CollectionsKt.take((Iterable)AnticheatDetector.actionNumbers, 3), CollectionsKt.listOf($this$any$iv))) ** GOTO lbl-1000
                $this$all$iv = CollectionsKt.windowed$default(CollectionsKt.drop((Iterable)AnticheatDetector.actionNumbers, 3), 2, 0, false, 6, null);
                $i$f$all = false;
                if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                    v14 = true;
                } else {
                    for (T element$iv : $this$all$iv) {
                        it = (List)element$iv;
                        $i$a$-all-AnticheatDetector$analyzeActionNumbers$8 = false;
                        if (((Number)it.get(1)).intValue() - ((Number)it.get(0)).intValue() == 1) continue;
                        v14 = false;
                        break block38;
                    }
                    v14 = true;
                }
            }
            if (v14) {
                this.notify("Old Vulcan");
            } else lbl-1000:
            // 2 sources

            {
                var3_3 = this.notify("Unknown");
                it = var3_3;
                $i$a$-also-AnticheatDetector$analyzeActionNumbers$9 = false;
                if (AnticheatDetector.INSTANCE.getDebug()) {
                    AnticheatDetector.INSTANCE.logNumbers();
                }
            }
        }
        this.reset();
    }

    private final boolean notify(String message) {
        return Avocado.INSTANCE.getHud().addNotification(Notification.Companion.informative(this, "Anticheat detected: " + message, 3000L));
    }

    private final void logNumbers() {
        ClientUtilsKt.chat("Action Numbers: " + CollectionsKt.joinToString$default(actionNumbers, null, null, null, 0, null, null, 63, null));
        ClientUtilsKt.chat("Differences: " + CollectionsKt.joinToString$default(CollectionsKt.windowed$default(actionNumbers, 2, 0, false, AnticheatDetector::logNumbers$lambda$15, 6, null), null, null, null, 0, null, null, 63, null));
    }

    private final void reset() {
        actionNumbers.clear();
        ticksPassed = 0;
        check = false;
    }

    @Override
    public void onEnable() {
        this.reset();
    }

    private static final Unit onPacket$lambda$1(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S32PacketConfirmTransaction) {
            if (check) {
                INSTANCE.handleTransaction(((S32PacketConfirmTransaction)event2.getPacket()).getActionNumber());
            }
        } else if (packet instanceof S01PacketJoinGame) {
            Unit unit;
            INSTANCE.reset();
            Unit it = unit = Unit.INSTANCE;
            boolean bl = false;
            check = true;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$3(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (check) {
            int n = ticksPassed;
            ticksPassed = n + 1;
            if (n > 40) {
                int it2 = n = (int)(INSTANCE.notify("None") ? 1 : 0);
                boolean bl = false;
                INSTANCE.reset();
            }
        }
        return Unit.INSTANCE;
    }

    private static final int analyzeActionNumbers$lambda$5(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((Number)it.get(1)).intValue() - ((Number)it.get(0)).intValue();
    }

    private static final int logNumbers$lambda$15(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((Number)it.get(1)).intValue() - ((Number)it.get(0)).intValue();
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AnticheatDetector.class, "debug", "getDebug()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AnticheatDetector();
        debug$delegate = Configurable.boolean$default(INSTANCE, "Debug", true, null, 4, null);
        actionNumbers = new ArrayList();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = AnticheatDetector::onPacket$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AnticheatDetector::onTick$lambda$3;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
    }
}

