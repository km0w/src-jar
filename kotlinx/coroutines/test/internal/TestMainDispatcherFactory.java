/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.test.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.internal.MainDispatcherFactory;
import kotlinx.coroutines.internal.MainDispatchersKt;
import kotlinx.coroutines.internal.MissingMainCoroutineDispatcherFactory;
import kotlinx.coroutines.test.internal.TestMainDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b"}, d2={"Lkotlinx/coroutines/test/internal/TestMainDispatcherFactory;", "Lkotlinx/coroutines/internal/MainDispatcherFactory;", "()V", "loadPriority", "", "getLoadPriority", "()I", "createDispatcher", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "allFactories", "", "kotlinx-coroutines-test"})
@SourceDebugExtension(value={"SMAP\nTestMainDispatcherJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestMainDispatcherJvm.kt\nkotlinx/coroutines/test/internal/TestMainDispatcherFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,27:1\n766#2:28\n857#2,2:29\n1963#2,14:31\n*S KotlinDebug\n*F\n+ 1 TestMainDispatcherJvm.kt\nkotlinx/coroutines/test/internal/TestMainDispatcherFactory\n*L\n9#1:28\n9#1:29,2\n10#1:31,14\n*E\n"})
public final class TestMainDispatcherFactory
implements MainDispatcherFactory {
    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public MainCoroutineDispatcher createDispatcher(@NotNull List<? extends MainDispatcherFactory> allFactories) {
        MainDispatcherFactory mainDispatcherFactory;
        Object v0;
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv = allFactories;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            MainDispatcherFactory it = (MainDispatcherFactory)element$iv$iv;
            boolean bl = false;
            if (!(it != this)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List otherFactories = (List)destination$iv$iv;
        Iterable $this$maxByOrNull$iv = otherFactories;
        boolean $i$f$maxByOrNull = false;
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            v0 = null;
        } else {
            Object maxElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v0 = maxElem$iv;
            } else {
                MainDispatcherFactory it = (MainDispatcherFactory)maxElem$iv;
                boolean bl = false;
                int maxValue$iv = it.getLoadPriority();
                do {
                    Object e$iv = iterator$iv.next();
                    MainDispatcherFactory it2 = (MainDispatcherFactory)e$iv;
                    $i$a$-maxByOrNull-TestMainDispatcherFactory$createDispatcher$secondBestFactory$1 = false;
                    int v$iv = it2.getLoadPriority();
                    if (maxValue$iv >= v$iv) continue;
                    maxElem$iv = e$iv;
                    maxValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v0 = maxElem$iv;
            }
        }
        if ((mainDispatcherFactory = (MainDispatcherFactory)v0) == null) {
            mainDispatcherFactory = MissingMainCoroutineDispatcherFactory.INSTANCE;
        }
        MainDispatcherFactory secondBestFactory = mainDispatcherFactory;
        MainCoroutineDispatcher dispatcher = MainDispatchersKt.tryCreateDispatcher(secondBestFactory, otherFactories);
        return new TestMainDispatcher(dispatcher);
    }

    @Override
    public int getLoadPriority() {
        return Integer.MAX_VALUE;
    }

    @Override
    @Nullable
    public String hintOnError() {
        return MainDispatcherFactory.DefaultImpls.hintOnError(this);
    }
}

