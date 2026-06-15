/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManagerKt;
import net.ccbluex.avocado.event.EventsKt;
import net.ccbluex.avocado.event.Listenable;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J0\u0010\n\u001a\u00020\u000b\"\b\b\u0000\u0010\f*\u00020\u00072\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\f0\u00062\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\f0\tJ4\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\f0\t\"\b\b\u0000\u0010\f*\u00020\u00072\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\f0\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\tJ\u001d\u0010\u0010\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\u00072\u0006\u0010\u0011\u001a\u0002H\f\u00a2\u0006\u0002\u0010\u0012J%\u0010\u0010\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\u00072\u0006\u0010\u0011\u001a\u0002H\f2\u0006\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\u0002\u0010\u0015R0\u0010\u0004\u001a$\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00020\u00070\t0\b0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\u0017X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/avocado/event/EventManager;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "registry", "", "Ljava/lang/Class;", "Lnet/ccbluex/avocado/event/Event;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lnet/ccbluex/avocado/event/EventHook;", "unregisterEventHook", "", "T", "eventClass", "eventHook", "registerEventHook", "call", "event", "(Lnet/ccbluex/avocado/event/Event;)Lnet/ccbluex/avocado/event/Event;", "listener", "Lnet/ccbluex/avocado/event/Listenable;", "(Lnet/ccbluex/avocado/event/Event;Lnet/ccbluex/avocado/event/Listenable;)Lnet/ccbluex/avocado/event/Event;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nEventManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventManager.kt\nnet/ccbluex/avocado/event/EventManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 EventManager.kt\nnet/ccbluex/avocado/event/EventManagerKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,100:1\n1863#2,2:101\n1863#2,2:103\n37#3:105\n9476#4,4:106\n*S KotlinDebug\n*F\n+ 1 EventManager.kt\nnet/ccbluex/avocado/event/EventManager\n*L\n78#1:101,2\n90#1:103,2\n46#1:105\n46#1:106,4\n*E\n"})
public final class EventManager
implements CoroutineScope {
    @NotNull
    public static final EventManager INSTANCE;
    private final /* synthetic */ CoroutineScope $$delegate_0;
    @NotNull
    private static final Map<Class<? extends Event>, CopyOnWriteArrayList<EventHook<? super Event>>> registry;

    private EventManager() {
        this.$$delegate_0 = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null));
    }

    public final <T extends Event> boolean unregisterEventHook(@NotNull Class<? extends T> eventClass, @NotNull EventHook<? super T> eventHook) {
        Intrinsics.checkNotNullParameter(eventClass, "eventClass");
        Intrinsics.checkNotNullParameter(eventHook, "eventHook");
        CopyOnWriteArrayList<EventHook<? super Event>> copyOnWriteArrayList = registry.get(eventClass);
        Intrinsics.checkNotNull(copyOnWriteArrayList);
        return TypeIntrinsics.asMutableCollection(copyOnWriteArrayList).remove(eventHook);
    }

    @NotNull
    public final <T extends Event> EventHook<T> registerEventHook(@NotNull Class<? extends T> eventClass, @NotNull EventHook<T> eventHook) {
        Intrinsics.checkNotNullParameter(eventClass, "eventClass");
        Intrinsics.checkNotNullParameter(eventHook, "eventHook");
        CopyOnWriteArrayList<EventHook<? super Event>> copyOnWriteArrayList = registry.get(eventClass);
        if (copyOnWriteArrayList == null) {
            throw new IllegalStateException(("Unsupported Event type: " + eventClass.getSimpleName()).toString());
        }
        CopyOnWriteArrayList<EventHook<? super Event>> container = copyOnWriteArrayList;
        if (!(!container.contains(eventHook))) {
            boolean bl = false;
            String string = "The EventHook of " + eventHook.getOwner() + " has already been registered";
            throw new IllegalStateException(string.toString());
        }
        int it = EventManagerKt.access$findIndexByPriority(container, eventHook);
        boolean bl = false;
        int insertIndex = it < 0 ? ~it : it;
        container.add(insertIndex, eventHook);
        return eventHook;
    }

    @NotNull
    public final <T extends Event> T call(@NotNull T event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Class<?> eventClass = event2.getClass();
        CopyOnWriteArrayList<EventHook<? super Event>> copyOnWriteArrayList = registry.get(eventClass);
        Intrinsics.checkNotNull(copyOnWriteArrayList);
        CopyOnWriteArrayList<EventHook<? super Event>> hooks = copyOnWriteArrayList;
        Iterable $this$forEach$iv = hooks;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            EventHook it = (EventHook)element$iv;
            boolean bl = false;
            it.processEvent$Avocado(event2);
        }
        return event2;
    }

    @NotNull
    public final <T extends Event> T call(@NotNull T event2, @NotNull Listenable listener) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Class<?> eventClass = event2.getClass();
        CopyOnWriteArrayList<EventHook<? super Event>> copyOnWriteArrayList = registry.get(eventClass);
        Intrinsics.checkNotNull(copyOnWriteArrayList);
        CopyOnWriteArrayList<EventHook<? super Event>> hooks = copyOnWriteArrayList;
        Iterable $this$forEach$iv = hooks;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            EventHook it = (EventHook)element$iv;
            boolean bl = false;
            if (it.getOwner() != listener) continue;
            it.processEvent$Avocado(event2);
        }
        return event2;
    }

    @Override
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    /*
     * WARNING - void declaration
     */
    static {
        void var2_2;
        void $this$associateWithTo$iv$iv;
        INSTANCE = new EventManager();
        boolean $i$f$createEventMap = false;
        Class<? extends Event>[] classArray = EventsKt.getALL_EVENT_CLASSES();
        Map destination$iv$iv = new IdentityHashMap(EventsKt.getALL_EVENT_CLASSES().length);
        boolean $i$f$associateWithTo = false;
        int n = ((void)$this$associateWithTo$iv$iv).length;
        for (int j = 0; j < n; ++j) {
            void element$iv$iv;
            void var7_7 = element$iv$iv = $this$associateWithTo$iv$iv[j];
            void var10_10 = element$iv$iv;
            Map map2 = destination$iv$iv;
            boolean bl = false;
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            map2.put(var10_10, copyOnWriteArrayList);
        }
        registry = var2_2;
    }
}

