/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.script.api;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import jdk.nashorn.api.scripting.JSObject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventsKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.extensions.TextExtensionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\bJ\b\u0010$\u001a\u00020!H\u0016J\b\u0010%\u001a\u00020!H\u0016J\b\u0010&\u001a\u00020!H\u0016J\u001a\u0010'\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010)H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b`\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R5\u0010\u000f\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u0010j\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011`\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00020\u00180\u00190\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R(\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00038V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f\u00a8\u0006*"}, d2={"Lnet/ccbluex/avocado/script/api/ScriptModule;", "Lnet/ccbluex/avocado/features/module/Module;", "name", "", "category", "Lnet/ccbluex/avocado/features/module/Category;", "description", "moduleObject", "Ljdk/nashorn/api/scripting/JSObject;", "<init>", "(Ljava/lang/String;Lnet/ccbluex/avocado/features/module/Category;Ljava/lang/String;Ljdk/nashorn/api/scripting/JSObject;)V", "events", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "_tag", "settings", "Ljava/util/LinkedHashMap;", "Lnet/ccbluex/avocado/config/Value;", "Lkotlin/collections/LinkedHashMap;", "getSettings", "()Ljava/util/LinkedHashMap;", "eventHooks", "", "Ljava/lang/Class;", "Lnet/ccbluex/avocado/event/Event;", "Lnet/ccbluex/avocado/event/EventHook;", "value", "tag", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "on", "", "eventName", "handler", "onEnable", "onDisable", "onUnregister", "callEvent", "payload", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nScriptModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScriptModule.kt\nnet/ccbluex/avocado/script/api/ScriptModule\n+ 2 EventManager.kt\nnet/ccbluex/avocado/event/EventManagerKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,84:1\n37#2:85\n9476#3,4:86\n*S KotlinDebug\n*F\n+ 1 ScriptModule.kt\nnet/ccbluex/avocado/script/api/ScriptModule\n*L\n40#1:85\n40#1:86,4\n*E\n"})
public final class ScriptModule
extends Module {
    @NotNull
    private final JSObject moduleObject;
    @NotNull
    private final HashMap<String, JSObject> events;
    @Nullable
    private String _tag;
    @NotNull
    private final LinkedHashMap<String, Value<?>> settings;
    @NotNull
    private final Map<Class<? extends Event>, EventHook<? super Event>> eventHooks;

    /*
     * WARNING - void declaration
     */
    public ScriptModule(@NotNull String name, @NotNull Category category, @NotNull String description, @NotNull JSObject moduleObject) {
        void $this$associateWithTo$iv$iv;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter((Object)category, "category");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(moduleObject, "moduleObject");
        super(name, category, 0, false, description, null, false, false, false, false, 1004, null);
        this.moduleObject = moduleObject;
        this.events = new HashMap();
        this.settings = new LinkedHashMap();
        if (this.moduleObject.hasMember("settings")) {
            Object object = this.moduleObject.getMember("settings");
            Intrinsics.checkNotNull(object, "null cannot be cast to non-null type jdk.nashorn.api.scripting.JSObject");
            JSObject settings2 = (JSObject)object;
            for (String settingName : settings2.keySet()) {
                Map map2 = this.settings;
                Object object2 = settings2.getMember(settingName);
                Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type net.ccbluex.avocado.config.Value<*>");
                Value value = this.unaryPlus((Value)object2);
                map2.put(settingName, value);
            }
        }
        if (this.moduleObject.hasMember("tag")) {
            Object object = this.moduleObject.getMember("tag");
            Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
            this._tag = (String)object;
        }
        ScriptModule scriptModule = this;
        boolean $i$f$createEventMap = false;
        Class<? extends Event>[] classArray = EventsKt.getALL_EVENT_CLASSES();
        Map destination$iv$iv = new IdentityHashMap(EventsKt.getALL_EVENT_CLASSES().length);
        boolean $i$f$associateWithTo = false;
        int n = ((void)$this$associateWithTo$iv$iv).length;
        for (int j = 0; j < n; ++j) {
            EventHook eventHook;
            void eventClass;
            void element$iv$iv;
            void var12_16 = element$iv$iv = $this$associateWithTo$iv$iv[j];
            void var20_23 = element$iv$iv;
            Map map3 = destination$iv$iv;
            boolean bl = false;
            String string = eventClass.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(string, "getSimpleName(...)");
            String eventName = TextExtensionsKt.toLowerCamelCase(StringsKt.removeSuffix(string, (CharSequence)"Event"));
            EventHook it = eventHook = new EventHook(this, false, 0, arg_0 -> ScriptModule.lambda$2$lambda$0(this, eventName, arg_0), 6, null);
            boolean bl2 = false;
            EventManager.INSTANCE.registerEventHook(eventClass, it);
            EventHook eventHook2 = eventHook;
            map3.put(var20_23, eventHook2);
        }
        scriptModule.eventHooks = destination$iv$iv;
    }

    @NotNull
    public final LinkedHashMap<String, Value<?>> getSettings() {
        return this.settings;
    }

    @Override
    @Nullable
    public String getTag() {
        return this._tag;
    }

    public void setTag(@Nullable String value) {
        this._tag = value;
    }

    public final void on(@NotNull String eventName, @NotNull JSObject handler2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(handler2, "handler");
        ((Map)this.events).put(eventName, handler2);
    }

    @Override
    public void onEnable() {
        this.callEvent("enable", null);
    }

    @Override
    public void onDisable() {
        this.callEvent("disable", null);
    }

    @Override
    public void onUnregister() {
        this.eventHooks.forEach((arg_0, arg_1) -> ScriptModule.onUnregister$lambda$3(new Function2<Class<? extends Event>, EventHook<? super Event>, Unit>((Object)EventManager.INSTANCE){

            public final void invoke(Class<? extends Event> p0, EventHook<? super Event> p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                ((EventManager)this.receiver).unregisterEventHook(p0, p1);
            }
        }, arg_0, arg_1));
    }

    private final void callEvent(String eventName, Object payload) {
        try {
            JSObject jSObject = this.events.get(eventName);
            if (jSObject != null) {
                Object[] objectArray = new Object[]{payload};
                jSObject.call(this.moduleObject, objectArray);
            }
        }
        catch (Throwable throwable) {
            ClientUtils.INSTANCE.getLOGGER().error("[ScriptAPI] Exception in module '" + Module.getName$default(this, false, 1, null) + "'!", throwable);
        }
    }

    private static final Unit lambda$2$lambda$0(ScriptModule this$0, String $eventName, Event it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.callEvent($eventName, it);
        return Unit.INSTANCE;
    }

    private static final void onUnregister$lambda$3(Function2 $tmp0, Object p0, Object p1) {
        $tmp0.invoke(p0, p1);
    }
}

