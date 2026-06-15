/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notification;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u001e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0014H\u0002J\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0001J\u000e\u0010&\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0001J\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0005j\b\u0012\u0004\u0012\u00020\u0001`\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\nR\u001b\u0010\u0010\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0011\u0010\nR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001e\u001a\u00020\u001a\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010 \u001a\u00020\u001a\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b!\u0010\u001c\u00a8\u0006)"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/AutoDisable;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "modulesList", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "onFlagged", "", "getOnFlagged", "()Z", "onFlagged$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onWorldChange", "getOnWorldChange", "onWorldChange$delegate", "onDeath", "getOnDeath", "onDeath$delegate", "warn", "", "getWarn", "()Ljava/lang/String;", "warn$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onUpdate", "getOnUpdate", "onWorld", "getOnWorld", "disabled", "reason", "addModule", "module", "removeModule", "getModules", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoDisable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoDisable.kt\nnet/ccbluex/avocado/features/module/modules/misc/AutoDisable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,84:1\n774#2:85\n865#2,2:86\n1863#2,2:88\n22#3,7:90\n22#3,7:97\n22#3,7:104\n*S KotlinDebug\n*F\n+ 1 AutoDisable.kt\nnet/ccbluex/avocado/features/module/modules/misc/AutoDisable\n*L\n55#1:85\n55#1:86,2\n58#1:88,2\n32#1:90,7\n40#1:97,7\n48#1:104,7\n*E\n"})
public final class AutoDisable
extends Module {
    @NotNull
    public static final AutoDisable INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final HashSet<Module> modulesList;
    @NotNull
    private static final BoolValue onFlagged$delegate;
    @NotNull
    private static final BoolValue onWorldChange$delegate;
    @NotNull
    private static final BoolValue onDeath$delegate;
    @NotNull
    private static final ListValue warn$delegate;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onWorld;

    private AutoDisable() {
        super("AutoDisable", Category.MISC, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final boolean getOnFlagged() {
        return (Boolean)onFlagged$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getOnWorldChange() {
        return (Boolean)onWorldChange$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getOnDeath() {
        return (Boolean)onDeath$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final String getWarn() {
        return (String)warn$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    /*
     * WARNING - void declaration
     */
    private final void disabled(String reason) {
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv = modulesList;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Module it = (Module)element$iv$iv;
            boolean bl = false;
            if (!it.getState()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List enabledModules = (List)destination$iv$iv;
        if (!((Collection)enabledModules).isEmpty()) {
            Iterable $this$forEach$iv = enabledModules;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Module module = (Module)element$iv;
                boolean bl = false;
                module.setState(false);
            }
            if (Intrinsics.areEqual(this.getWarn(), "Chat")) {
                ClientUtilsKt.chat("\u00a7eModules have been disabled due to \u00a7c" + reason);
            } else {
                Avocado.INSTANCE.getHud().addNotification(Notification.Companion.informative(this, "Modules have been disabled due to " + reason, 2000L));
            }
        }
    }

    public final void addModule(@NotNull Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        if (!modulesList.contains(module)) {
            modulesList.add(module);
        }
    }

    public final void removeModule(@NotNull Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        modulesList.remove(module);
    }

    @NotNull
    public final Collection<Module> getModules() {
        return modulesList;
    }

    private static final Unit onPacket$lambda$0(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S08PacketPlayerPosLook && INSTANCE.getOnFlagged()) {
            INSTANCE.disabled("flagged");
        }
        return Unit.INSTANCE;
    }

    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = AutoDisable.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (INSTANCE.getOnDeath() && player.isDead) {
            INSTANCE.disabled("deaths");
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$2(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (INSTANCE.getOnWorldChange()) {
            INSTANCE.disabled("world changed");
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoDisable.class, "onFlagged", "getOnFlagged()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoDisable.class, "onWorldChange", "getOnWorldChange()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoDisable.class, "onDeath", "getOnDeath()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoDisable.class, "warn", "getWarn()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoDisable();
        object = new Module[]{KillAura.INSTANCE, Scaffold.INSTANCE, Fly.INSTANCE, Speed.INSTANCE};
        modulesList = SetsKt.hashSetOf(object);
        onFlagged$delegate = Configurable.boolean$default(INSTANCE, "onFlag", true, null, 4, null);
        onWorldChange$delegate = Configurable.boolean$default(INSTANCE, "onWorldChange", false, null, 4, null);
        onDeath$delegate = Configurable.boolean$default(INSTANCE, "onDeath", false, null, 4, null);
        object = new String[]{"Chat", "Notification"};
        warn$delegate = Configurable.choices$default(INSTANCE, "Warn", (String[])object, "Chat", null, 8, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = AutoDisable::onPacket$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AutoDisable::onUpdate$lambda$1;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AutoDisable::onWorld$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

