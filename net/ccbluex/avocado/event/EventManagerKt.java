/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.event;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000,\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00022\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001aF\u0010\u0005\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\u0012\u0004\u0012\u0002H\t0\u0006\"\b\b\u0000\u0010\t*\u00020\n2\u001a\u0010\u000b\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\u0012\u0004\u0012\u0002H\t0\fH\u0080\b\u00f8\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\r"}, d2={"findIndexByPriority", "", "", "Lnet/ccbluex/avocado/event/EventHook;", "item", "createEventMap", "", "Ljava/lang/Class;", "Lnet/ccbluex/avocado/event/Event;", "T", "", "valueSelector", "Lkotlin/Function1;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nEventManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventManager.kt\nnet/ccbluex/avocado/event/EventManagerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,100:1\n9476#2,4:101\n*S KotlinDebug\n*F\n+ 1 EventManager.kt\nnet/ccbluex/avocado/event/EventManagerKt\n*L\n37#1:101,4\n*E\n"})
public final class EventManagerKt {
    private static final int findIndexByPriority(List<? extends EventHook<?>> $this$findIndexByPriority, EventHook<?> item) {
        int low = 0;
        int high = $this$findIndexByPriority.size() - 1;
        while (low <= high) {
            int mid = low + high >>> 1;
            EventHook<?> midVal = $this$findIndexByPriority.get(mid);
            if (item.getPriority() < midVal.getPriority()) {
                low = mid + 1;
                continue;
            }
            if (item.getPriority() > midVal.getPriority()) {
                high = mid - 1;
                continue;
            }
            return mid;
        }
        return ~low;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final <T> Map<Class<? extends Event>, T> createEventMap(@NotNull Function1<? super Class<? extends Event>, ? extends T> valueSelector) {
        void var3_3;
        void $this$associateWithTo$iv;
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        boolean $i$f$createEventMap = false;
        Class<? extends Event>[] classArray = EventsKt.getALL_EVENT_CLASSES();
        Map destination$iv = new IdentityHashMap(EventsKt.getALL_EVENT_CLASSES().length);
        boolean $i$f$associateWithTo = false;
        for (void element$iv : $this$associateWithTo$iv) {
            destination$iv.put(element$iv, valueSelector.invoke((Class<Event>)element$iv));
        }
        return var3_3;
    }

    public static final /* synthetic */ int access$findIndexByPriority(List $receiver, EventHook item) {
        return EventManagerKt.findIndexByPriority($receiver, item);
    }
}

