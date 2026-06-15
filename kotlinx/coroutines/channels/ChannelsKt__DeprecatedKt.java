/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=5, xi=48, d1={"\u0000\u00ae\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aJ\u0010\u0000\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0002\u00a2\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u00072\u001a\u0010\b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\t\"\u0006\u0012\u0002\b\u00030\nH\u0001\u00a2\u0006\u0002\u0010\u000b\u001a\u001e\u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001aC\u0010\u0010\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u000e0\u00122\u001d\u0010\u0013\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\n\u0012\u0004\u0012\u0002H\u00110\u0001\u00a2\u0006\u0002\b\u0014H\u0087\b\u00a2\u0006\u0002\u0010\u0015\u001a2\u0010\u0016\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u00020\u00060\u0001H\u0087H\u00a2\u0006\u0002\u0010\u0018\u001a1\u0010\u0019\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0002\u00a2\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u0007*\u0006\u0012\u0002\b\u00030\nH\u0001\u001a\u001e\u0010\u001a\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001a\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0007\u001aW\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u001e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001e0#\u0012\u0006\u0012\u0004\u0018\u00010$0\"H\u0001\u00a2\u0006\u0002\u0010%\u001a0\u0010&\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0007\u001aQ\u0010(\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 2\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0#\u0012\u0006\u0012\u0004\u0018\u00010$0\"H\u0007\u00a2\u0006\u0002\u0010%\u001a&\u0010*\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010+\u001a\u00020\u001bH\u0087@\u00a2\u0006\u0002\u0010,\u001a(\u0010-\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010+\u001a\u00020\u001bH\u0087@\u00a2\u0006\u0002\u0010,\u001aQ\u0010.\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 2\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0#\u0012\u0006\u0012\u0004\u0018\u00010$0\"H\u0001\u00a2\u0006\u0002\u0010%\u001af\u0010/\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 27\u0010)\u001a3\b\u0001\u0012\u0013\u0012\u00110\u001b\u00a2\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0#\u0012\u0006\u0012\u0004\u0018\u00010$00H\u0007\u00a2\u0006\u0002\u00101\u001aQ\u00102\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 2\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0#\u0012\u0006\u0012\u0004\u0018\u00010$0\"H\u0007\u00a2\u0006\u0002\u0010%\u001a$\u00103\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\b\b\u0000\u0010\u000e*\u00020$*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000e0\nH\u0001\u001a>\u00104\u001a\u0002H5\"\b\b\u0000\u0010\u000e*\u00020$\"\u0010\b\u0001\u00105*\n\u0012\u0006\b\u0000\u0012\u0002H\u000e06*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000e0\n2\u0006\u00107\u001a\u0002H5H\u0087@\u00a2\u0006\u0002\u00108\u001a<\u00104\u001a\u0002H5\"\b\b\u0000\u0010\u000e*\u00020$\"\u000e\b\u0001\u00105*\b\u0012\u0004\u0012\u0002H\u000e09*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000e0\n2\u0006\u00107\u001a\u0002H5H\u0087@\u00a2\u0006\u0002\u0010:\u001a\u001e\u0010;\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001a \u0010<\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001a]\u0010=\u001a\b\u0012\u0004\u0012\u0002H\u00110\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 2(\u0010>\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\n0#\u0012\u0006\u0012\u0004\u0018\u00010$0\"H\u0007\u00a2\u0006\u0002\u0010%\u001a&\u0010?\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010@\u001a\u0002H\u000eH\u0087@\u00a2\u0006\u0002\u0010A\u001a\u001e\u0010B\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001a&\u0010C\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010@\u001a\u0002H\u000eH\u0087@\u00a2\u0006\u0002\u0010A\u001a \u0010D\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001aW\u0010E\u001a\b\u0012\u0004\u0012\u0002H\u00110\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 2\"\u0010>\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110#\u0012\u0006\u0012\u0004\u0018\u00010$0\"H\u0001\u00a2\u0006\u0002\u0010%\u001al\u0010F\u001a\b\u0012\u0004\u0012\u0002H\u00110\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 27\u0010>\u001a3\b\u0001\u0012\u0013\u0012\u00110\u001b\u00a2\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110#\u0012\u0006\u0012\u0004\u0018\u00010$00H\u0001\u00a2\u0006\u0002\u00101\u001ar\u0010G\u001a\b\u0012\u0004\u0012\u0002H\u00110\n\"\u0004\b\u0000\u0010\u000e\"\b\b\u0001\u0010\u0011*\u00020$*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 29\u0010>\u001a5\b\u0001\u0012\u0013\u0012\u00110\u001b\u00a2\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(+\u0012\u0004\u0012\u0002H\u000e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00110#\u0012\u0006\u0012\u0004\u0018\u00010$00H\u0007\u00a2\u0006\u0002\u00101\u001a]\u0010H\u001a\b\u0012\u0004\u0012\u0002H\u00110\n\"\u0004\b\u0000\u0010\u000e\"\b\b\u0001\u0010\u0011*\u00020$*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 2$\u0010>\u001a \b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00110#\u0012\u0006\u0012\u0004\u0018\u00010$0\"H\u0007\u00a2\u0006\u0002\u0010%\u001a<\u0010I\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u001a\u0010J\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u000e0Kj\n\u0012\u0006\b\u0000\u0012\u0002H\u000e`LH\u0087@\u00a2\u0006\u0002\u0010M\u001a<\u0010N\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u001a\u0010J\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u000e0Kj\n\u0012\u0006\b\u0000\u0012\u0002H\u000e`LH\u0087@\u00a2\u0006\u0002\u0010M\u001a\u001e\u0010O\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001a$\u0010P\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\b\b\u0000\u0010\u000e*\u00020$*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000e0\nH\u0007\u001a\u001e\u0010Q\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001a \u0010R\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001a0\u0010S\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0007\u001aQ\u0010T\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 2\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0#\u0012\u0006\u0012\u0004\u0018\u00010$0\"H\u0007\u00a2\u0006\u0002\u0010%\u001a6\u0010U\u001a\u0002H5\"\u0004\b\u0000\u0010\u000e\"\u000e\b\u0001\u00105*\b\u0012\u0004\u0012\u0002H\u000e09*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u00107\u001a\u0002H5H\u0081@\u00a2\u0006\u0002\u0010:\u001a8\u0010V\u001a\u0002H5\"\u0004\b\u0000\u0010\u000e\"\u0010\b\u0001\u00105*\n\u0012\u0006\b\u0000\u0012\u0002H\u000e06*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u00107\u001a\u0002H5H\u0081@\u00a2\u0006\u0002\u00108\u001a<\u0010W\u001a\u000e\u0012\u0004\u0012\u0002H\u001e\u0012\u0004\u0012\u0002HY0X\"\u0004\b\u0000\u0010\u001e\"\u0004\b\u0001\u0010Y*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u001e\u0012\u0004\u0012\u0002HY0Z0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001aR\u0010W\u001a\u0002H[\"\u0004\b\u0000\u0010\u001e\"\u0004\b\u0001\u0010Y\"\u0018\b\u0002\u0010[*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u001e\u0012\u0006\b\u0000\u0012\u0002HY0\\*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u001e\u0012\u0004\u0012\u0002HY0Z0\n2\u0006\u00107\u001a\u0002H[H\u0081@\u00a2\u0006\u0002\u0010]\u001a$\u0010^\u001a\b\u0012\u0004\u0012\u0002H\u000e0_\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001a$\u0010`\u001a\b\u0012\u0004\u0012\u0002H\u000e0a\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0081@\u00a2\u0006\u0002\u0010\u000f\u001a$\u0010b\u001a\b\u0012\u0004\u0012\u0002H\u000e0c\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@\u00a2\u0006\u0002\u0010\u000f\u001a.\u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0007\u001a?\u0010f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u00110Z0\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u000e0\n2\f\u0010g\u001a\b\u0012\u0004\u0012\u0002H\u00110\nH\u0087\u0004\u001az\u0010f\u001a\b\u0012\u0004\u0012\u0002HY0\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0011\"\u0004\b\u0002\u0010Y*\b\u0012\u0004\u0012\u0002H\u000e0\n2\f\u0010g\u001a\b\u0012\u0004\u0012\u0002H\u00110\n2\b\b\u0002\u0010\u001f\u001a\u00020 26\u0010>\u001a2\u0012\u0013\u0012\u0011H\u000e\u00a2\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(h\u0012\u0013\u0012\u0011H\u0011\u00a2\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(i\u0012\u0004\u0012\u0002HY0\"H\u0001\u00a8\u0006j"}, d2={"consumesAll", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "channels", "", "Lkotlinx/coroutines/channels/ReceiveChannel;", "([Lkotlinx/coroutines/channels/ReceiveChannel;)Lkotlin/jvm/functions/Function1;", "any", "", "E", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consume", "R", "Lkotlinx/coroutines/channels/BroadcastChannel;", "block", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/channels/BroadcastChannel;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "consumeEach", "action", "(Lkotlinx/coroutines/channels/BroadcastChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumes", "count", "", "distinct", "distinctBy", "K", "context", "Lkotlin/coroutines/CoroutineContext;", "selector", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/ReceiveChannel;", "drop", "n", "dropWhile", "predicate", "elementAt", "index", "(Lkotlinx/coroutines/channels/ReceiveChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "elementAtOrNull", "filter", "filterIndexed", "Lkotlin/Function3;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/channels/ReceiveChannel;", "filterNot", "filterNotNull", "filterNotNullTo", "C", "", "destination", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/SendChannel;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "first", "firstOrNull", "flatMap", "transform", "indexOf", "element", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "last", "lastIndexOf", "lastOrNull", "map", "mapIndexed", "mapIndexedNotNull", "mapNotNull", "maxWith", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Comparator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "minWith", "none", "requireNoNulls", "single", "singleOrNull", "take", "takeWhile", "toChannel", "toCollection", "toMap", "", "V", "Lkotlin/Pair;", "M", "", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toMutableList", "", "toMutableSet", "", "toSet", "", "withIndex", "Lkotlin/collections/IndexedValue;", "zip", "other", "a", "b", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/channels/ChannelsKt")
@SourceDebugExtension(value={"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,509:1\n24#1,5:510\n58#2,11:515\n58#2,11:526\n58#2,11:537\n58#2,11:548\n81#2:559\n58#2,6:560\n82#2:566\n68#2:567\n83#2:568\n64#2,3:569\n58#2,11:572\n81#2:583\n58#2,6:584\n82#2,2:590\n68#2:592\n64#2,3:593\n58#2,11:596\n58#2,11:607\n58#2,11:618\n81#2:629\n58#2,6:630\n82#2,2:636\n68#2:638\n64#2,3:639\n81#2:642\n58#2,6:643\n82#2,2:649\n68#2:651\n64#2,3:652\n81#2:655\n58#2,6:656\n82#2,2:662\n68#2:664\n64#2,3:665\n81#2:668\n58#2,6:669\n82#2,2:675\n68#2:677\n64#2,3:678\n81#2:681\n58#2,6:682\n82#2,2:688\n68#2:690\n64#2,3:691\n58#2,11:694\n81#2:705\n58#2,6:706\n82#2,2:712\n68#2:714\n64#2,3:715\n58#2,11:718\n58#2,11:729\n58#2,11:740\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt\n*L\n40#1:510,5\n64#1:515,11\n79#1:526,11\n93#1:537,11\n103#1:548,11\n114#1:559\n114#1:560,6\n114#1:566\n114#1:567\n114#1:568\n114#1:569,3\n125#1:572,11\n140#1:583\n140#1:584,6\n140#1:590,2\n140#1:592\n140#1:593,3\n151#1:596,11\n164#1:607,11\n177#1:618,11\n262#1:629\n262#1:630,6\n262#1:636,2\n262#1:638\n262#1:639,3\n271#1:642\n271#1:643,6\n271#1:649,2\n271#1:651\n271#1:652,3\n307#1:655\n307#1:656,6\n307#1:662,2\n307#1:664\n307#1:665,3\n315#1:668\n315#1:669,6\n315#1:675,2\n315#1:677\n315#1:678,3\n328#1:681\n328#1:682,6\n328#1:688,2\n328#1:690\n328#1:691,3\n433#1:694,11\n441#1:705\n441#1:706,6\n441#1:712,2\n441#1:714\n441#1:715,3\n448#1:718,11\n462#1:729,11\n476#1:740,11\n*E\n"})
final class ChannelsKt__DeprecatedKt {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Deprecated(message="BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported", level=DeprecationLevel.ERROR)
    @ObsoleteCoroutinesApi
    public static final <E, R> R consume(@NotNull BroadcastChannel<E> $this$consume, @NotNull Function1<? super ReceiveChannel<? extends E>, ? extends R> block) {
        boolean $i$f$consume = false;
        ReceiveChannel<E> channel = $this$consume.openSubscription();
        try {
            R r = block.invoke(channel);
            return r;
        }
        finally {
            InlineMarker.finallyStart(1);
            ReceiveChannel.DefaultImpls.cancel$default(channel, null, 1, null);
            InlineMarker.finallyEnd(1);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Deprecated(message="BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported", level=DeprecationLevel.ERROR)
    @Nullable
    public static final <E> Object consumeEach(@NotNull BroadcastChannel<E> var0, @NotNull Function1<? super E, Unit> var1_1, @NotNull Continuation<? super Unit> var2_2) {
        if (!(var2_2 instanceof consumeEach.1)) ** GOTO lbl-1000
        var12_3 = var2_2;
        if ((var12_3.label & -2147483648) != 0) {
            var12_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super consumeEach.1>)var2_2){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt__DeprecatedKt.consumeEach(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $i$f$consumeEach = false;
                $this$consume$iv = $this$consumeEach;
                $i$f$consume = false;
                channel$iv = $this$consume$iv.openSubscription();
                try {
                    $this$consumeEach_u24lambda_u240 = channel$iv;
                    $i$a$-consume-ChannelsKt__DeprecatedKt$consumeEach$2 = false;
                    var9_13 = $this$consumeEach_u24lambda_u240.iterator();
                }
                catch (Throwable var7_11) {
                    InlineMarker.finallyStart(1);
                    ReceiveChannel.DefaultImpls.cancel$default(channel$iv, null, 1, null);
                    InlineMarker.finallyEnd(1);
                    throw var7_11;
                }
lbl27:
                // 2 sources

                while (true) {
                    $continuation.L$0 = action;
                    $continuation.L$1 = channel$iv;
                    $continuation.L$2 = var9_13;
                    $continuation.label = 1;
                    v0 = var9_13.hasNext($continuation);
                    if (v0 == var13_5) {
                        return var13_5;
                    }
                    ** GOTO lbl46
                    break;
                }
            }
            case 1: {
                $i$f$consumeEach = false;
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__DeprecatedKt$consumeEach$2 = false;
                var9_13 = (ChannelIterator<E>)$continuation.L$2;
                channel$iv = (ReceiveChannel)$continuation.L$1;
                action = (Function1)$continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl46:
                    // 2 sources

                    if (((Boolean)v0).booleanValue()) {
                        element = var9_13.next();
                        action.invoke(element);
                        ** continue;
                    }
                    var7_10 = Unit.INSTANCE;
                }
                InlineMarker.finallyStart(1);
                ReceiveChannel.DefaultImpls.cancel$default(channel$iv, null, 1, null);
                InlineMarker.finallyEnd(1);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Deprecated(message="BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported", level=DeprecationLevel.ERROR)
    private static final <E> Object consumeEach$$forInline(BroadcastChannel<E> $this$consumeEach, Function1<? super E, Unit> action, Continuation<? super Unit> $completion) {
        block4: {
            void $this$consume$iv;
            boolean $i$f$consumeEach = false;
            BroadcastChannel<E> broadcastChannel = $this$consumeEach;
            boolean $i$f$consume = false;
            ReceiveChannel channel$iv = $this$consume$iv.openSubscription();
            ReceiveChannel $this$consumeEach_u24lambda_u240 = channel$iv;
            boolean bl = false;
            ChannelIterator channelIterator = $this$consumeEach_u24lambda_u240.iterator();
            while (true) {
                InlineMarker.mark(3);
                InlineMarker.mark(0);
                Object object = channelIterator.hasNext(null);
                InlineMarker.mark(1);
                if (!((Boolean)object).booleanValue()) break;
                Object element = channelIterator.next();
                action.invoke(element);
            }
            Unit unit = Unit.INSTANCE;
            break block4;
            finally {
                InlineMarker.finallyStart(1);
                ReceiveChannel.DefaultImpls.cancel$default(channel$iv, null, 1, null);
                InlineMarker.finallyEnd(1);
            }
        }
        return Unit.INSTANCE;
    }

    @PublishedApi
    @NotNull
    public static final Function1<Throwable, Unit> consumesAll(ReceiveChannel<?> ... channels) {
        return new Function1<Throwable, Unit>(channels){
            final /* synthetic */ ReceiveChannel<?>[] $channels;
            {
                this.$channels = $channels;
                super(1);
            }

            public final void invoke(@Nullable Throwable cause) {
                Throwable exception = null;
                for (ReceiveChannel<?> channel : this.$channels) {
                    try {
                        ChannelsKt.cancelConsumed(channel, cause);
                    }
                    catch (Throwable e2) {
                        if (exception == null) {
                            exception = e2;
                            continue;
                        }
                        ExceptionsKt.addSuppressed(exception, e2);
                    }
                }
                Throwable throwable = exception;
                if (throwable != null) {
                    Throwable it = throwable;
                    boolean bl = false;
                    throw it;
                }
            }
        };
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object elementAt(ReceiveChannel var0, int var1_1, Continuation var2_2) {
        if (!(var2_2 instanceof elementAt.1)) ** GOTO lbl-1000
        var13_3 = var2_2;
        if ((var13_3.label & -2147483648) != 0) {
            var13_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var2_2){
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.elementAt(null, 0, this);
                }
            };
        }
        $result = $continuation.result;
        var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$consume$iv = $this$elementAt;
                $i$f$consume = false;
                cause$iv = null;
                try {
                    $this$elementAt_u24lambda_u241 = $this$consume$iv;
                    $i$a$-consume-ChannelsKt__DeprecatedKt$elementAt$2 = false;
                    if (index < 0) {
                        throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + index + '.');
                    }
                    count = 0;
                    var9_14 = $this$elementAt_u24lambda_u241.iterator();
                }
                catch (Throwable e$iv) {
                    cause$iv = e$iv;
                    throw e$iv;
                }
                catch (Throwable var6_11) {
                    ChannelsKt.cancelConsumed($this$consume$iv, cause$iv);
                    throw var6_11;
                }
                while (true) {
                    $continuation.L$0 = $this$consume$iv;
                    $continuation.L$1 = var9_14;
                    $continuation.I$0 = index;
                    $continuation.I$1 = count;
                    $continuation.label = 1;
                    v0 = var9_14.hasNext($continuation);
                    if (v0 == var14_5) {
                        return var14_5;
                    }
                    ** GOTO lbl52
                    break;
                }
            }
            case 1: {
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__DeprecatedKt$elementAt$2 = false;
                count = $continuation.I$1;
                index = $continuation.I$0;
                var9_14 = (ChannelIterator<E>)$continuation.L$1;
                cause$iv = null;
                $this$consume$iv = (ReceiveChannel)$continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) ** GOTO lbl-1000
                    element = var9_14.next();
                    if (index != count++) ** continue;
                    var11_16 = element;
                }
                ChannelsKt.cancelConsumed($this$consume$iv, cause$iv);
                return var11_16;
lbl-1000:
                // 1 sources

                {
                    throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + index + '.');
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object elementAtOrNull(ReceiveChannel var0, int var1_1, Continuation var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 12[DOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object first(ReceiveChannel var0, Continuation var1_1) {
        if (!(var1_1 instanceof first.1)) ** GOTO lbl-1000
        var10_2 = var1_1;
        if ((var10_2.label & -2147483648) != 0) {
            var10_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var1_1){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.first(null, this);
                }
            };
        }
        $result = $continuation.result;
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$consume$iv = $this$first;
                $i$f$consume = false;
                cause$iv = null;
                $this$first_u24lambda_u243 = $this$consume$iv;
                $i$a$-consume-ChannelsKt__DeprecatedKt$first$2 = false;
                iterator = $this$first_u24lambda_u243.iterator();
                $continuation.L$0 = $this$consume$iv;
                $continuation.L$1 = iterator;
                $continuation.label = 1;
                v0 = iterator.hasNext($continuation);
                ** if (v0 != var11_4) goto lbl27
lbl26:
                // 1 sources

                return var11_4;
lbl27:
                // 1 sources

                ** GOTO lbl38
            }
            case 1: {
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__DeprecatedKt$first$2 = false;
                iterator = (ChannelIterator<E>)$continuation.L$1;
                cause$iv = null;
                $this$consume$iv = (ReceiveChannel)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl38:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) {
                        throw new NoSuchElementException("ReceiveChannel is empty.");
                    }
                    var8_15 = iterator.next();
                    return var8_15;
                }
                catch (Throwable e$iv) {
                    cause$iv = e$iv;
                    throw e$iv;
                }
            }
            catch (Throwable var5_11) {
                throw var5_11;
            }
            {
                finally {
                    ChannelsKt.cancelConsumed($this$consume$iv, cause$iv);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object firstOrNull(ReceiveChannel var0, Continuation var1_1) {
        if (!(var1_1 instanceof firstOrNull.1)) ** GOTO lbl-1000
        var11_2 = var1_1;
        if ((var11_2.label & -2147483648) != 0) {
            var11_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var1_1){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.firstOrNull(null, this);
                }
            };
        }
        $result = $continuation.result;
        var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$consume$iv = $this$firstOrNull;
                $i$f$consume = false;
                cause$iv = null;
                $this$firstOrNull_u24lambda_u244 = $this$consume$iv;
                $i$a$-consume-ChannelsKt__DeprecatedKt$firstOrNull$2 = false;
                iterator = $this$firstOrNull_u24lambda_u244.iterator();
                $continuation.L$0 = $this$consume$iv;
                $continuation.L$1 = iterator;
                $continuation.label = 1;
                v0 = iterator.hasNext($continuation);
                ** if (v0 != var12_4) goto lbl27
lbl26:
                // 1 sources

                return var12_4;
lbl27:
                // 1 sources

                ** GOTO lbl38
            }
            case 1: {
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__DeprecatedKt$firstOrNull$2 = false;
                iterator = (ChannelIterator<E>)$continuation.L$1;
                cause$iv = null;
                $this$consume$iv = (ReceiveChannel)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl38:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) {
                        var9_15 = null;
                        return var9_15;
                    }
                    var8_16 = iterator.next();
                    return var8_16;
                }
                catch (Throwable e$iv) {
                    cause$iv = e$iv;
                    throw e$iv;
                }
            }
            catch (Throwable var5_11) {
                throw var5_11;
            }
            {
                finally {
                    ChannelsKt.cancelConsumed($this$consume$iv, cause$iv);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object indexOf(ReceiveChannel var0, Object var1_1, Continuation var2_2) {
        if (!(var2_2 instanceof indexOf.1)) ** GOTO lbl-1000
        var18_3 = var2_2;
        if ((var18_3.label & -2147483648) != 0) {
            var18_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var2_2){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.indexOf(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var19_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                index = new Ref.IntRef();
                $this$consumeEach$iv = $this$indexOf;
                $i$f$consumeEach = false;
                $this$consume$iv$iv = $this$consumeEach$iv;
                $i$f$consume = false;
                cause$iv$iv = null;
                try {
                    $this$consumeEach_u24lambda_u241$iv = $this$consume$iv$iv;
                    $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                    var11_16 = $this$consumeEach_u24lambda_u241$iv.iterator();
                }
                catch (Throwable e$iv$iv) {
                    try {
                        cause$iv$iv = e$iv$iv;
                        throw e$iv$iv;
                    }
                    catch (Throwable var9_14) {
                        ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                        throw var9_14;
                    }
                }
lbl32:
                // 2 sources

                while (true) {
                    $continuation.L$0 = element;
                    $continuation.L$1 = index;
                    $continuation.L$2 = $this$consume$iv$iv;
                    $continuation.L$3 = var11_16;
                    $continuation.label = 1;
                    v0 = var11_16.hasNext($continuation);
                    if (v0 == var19_5) {
                        return var19_5;
                    }
                    ** GOTO lbl54
                    break;
                }
            }
            case 1: {
                $i$f$consumeEach = false;
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                var11_16 = (ChannelIterator<E>)$continuation.L$3;
                cause$iv$iv = null;
                $this$consume$iv$iv = (ReceiveChannel)$continuation.L$2;
                index = (Ref.IntRef)$continuation.L$1;
                element = $continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl54:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) ** GOTO lbl65
                    it = e$iv = var11_16.next();
                    $i$a$-consumeEach-ChannelsKt__DeprecatedKt$indexOf$2 = false;
                    if (!Intrinsics.areEqual(element, it)) ** GOTO lbl-1000
                    var16_21 = Boxing.boxInt(index.element);
                }
                ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                return var16_21;
lbl-1000:
                // 1 sources

                {
                    var15_20 = index.element;
                    index.element = var15_20 + 1;
                    ** continue;
lbl65:
                    // 1 sources

                    $this$consumeEach_u24lambda_u241$iv = Unit.INSTANCE;
                }
                ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                return Boxing.boxInt(-1);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object last(ReceiveChannel var0, Continuation var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 11[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object lastIndexOf(ReceiveChannel var0, Object var1_1, Continuation var2_2) {
        if (!(var2_2 instanceof lastIndexOf.1)) ** GOTO lbl-1000
        var18_3 = var2_2;
        if ((var18_3.label & -2147483648) != 0) {
            var18_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var2_2){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.lastIndexOf(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var19_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                lastIndex = new Ref.IntRef();
                lastIndex.element = -1;
                index = new Ref.IntRef();
                $this$consumeEach$iv = $this$lastIndexOf;
                $i$f$consumeEach = false;
                $this$consume$iv$iv = $this$consumeEach$iv;
                $i$f$consume = false;
                cause$iv$iv = null;
                try {
                    $this$consumeEach_u24lambda_u241$iv = $this$consume$iv$iv;
                    $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                    var12_17 = $this$consumeEach_u24lambda_u241$iv.iterator();
                }
                catch (Throwable e$iv$iv) {
                    try {
                        cause$iv$iv = e$iv$iv;
                        throw e$iv$iv;
                    }
                    catch (Throwable var10_15) {
                        ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                        throw var10_15;
                    }
                }
lbl34:
                // 2 sources

                while (true) {
                    $continuation.L$0 = element;
                    $continuation.L$1 = lastIndex;
                    $continuation.L$2 = index;
                    $continuation.L$3 = $this$consume$iv$iv;
                    $continuation.L$4 = var12_17;
                    $continuation.label = 1;
                    v0 = var12_17.hasNext($continuation);
                    if (v0 == var19_5) {
                        return var19_5;
                    }
                    ** GOTO lbl58
                    break;
                }
            }
            case 1: {
                $i$f$consumeEach = false;
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                var12_17 = (ChannelIterator<E>)$continuation.L$4;
                cause$iv$iv = null;
                $this$consume$iv$iv = (ReceiveChannel)$continuation.L$3;
                index = (Ref.IntRef)$continuation.L$2;
                lastIndex = (Ref.IntRef)$continuation.L$1;
                element = $continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl58:
                    // 2 sources

                    if (((Boolean)v0).booleanValue()) {
                        it = e$iv = var12_17.next();
                        $i$a$-consumeEach-ChannelsKt__DeprecatedKt$lastIndexOf$2 = false;
                        if (Intrinsics.areEqual(element, it)) {
                            lastIndex.element = index.element;
                        }
                        var16_21 = index.element;
                        index.element = var16_21 + 1;
                        ** continue;
                    }
                    $this$consumeEach_u24lambda_u241$iv = Unit.INSTANCE;
                }
                ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                return Boxing.boxInt(lastIndex.element);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object lastOrNull(ReceiveChannel var0, Continuation var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 12[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object single(ReceiveChannel var0, Continuation var1_1) {
        if (!(var1_1 instanceof single.1)) ** GOTO lbl-1000
        var11_2 = var1_1;
        if ((var11_2.label & -2147483648) != 0) {
            var11_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var1_1){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.single(null, this);
                }
            };
        }
        $result = $continuation.result;
        var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$consume$iv = $this$single;
                $i$f$consume = false;
                cause$iv = null;
                $this$single_u24lambda_u249 = $this$consume$iv;
                $i$a$-consume-ChannelsKt__DeprecatedKt$single$2 = false;
                iterator = $this$single_u24lambda_u249.iterator();
                $continuation.L$0 = $this$consume$iv;
                $continuation.L$1 = iterator;
                $continuation.label = 1;
                v0 = iterator.hasNext($continuation);
                ** if (v0 != var12_4) goto lbl27
lbl26:
                // 1 sources

                return var12_4;
lbl27:
                // 1 sources

                ** GOTO lbl38
            }
            case 1: {
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__DeprecatedKt$single$2 = false;
                iterator = (ChannelIterator<E>)$continuation.L$1;
                cause$iv = null;
                $this$consume$iv = (ReceiveChannel)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl38:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                single = iterator.next();
                $continuation.L$0 = $this$consume$iv;
                $continuation.L$1 = single;
                $continuation.label = 2;
                v1 = iterator.hasNext($continuation);
                ** if (v1 != var12_4) goto lbl47
lbl46:
                // 1 sources

                return var12_4;
lbl47:
                // 1 sources

                ** GOTO lbl58
            }
            case 2: {
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__DeprecatedKt$single$2 = false;
                single = $continuation.L$1;
                cause$iv = null;
                $this$consume$iv = (ReceiveChannel)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v1 = $result;
lbl58:
                    // 2 sources

                    if (((Boolean)v1).booleanValue()) {
                        throw new IllegalArgumentException("ReceiveChannel has more than one element.");
                    }
                    var9_18 = single;
                    return var9_18;
                }
                catch (Throwable e$iv) {
                    cause$iv = e$iv;
                    throw e$iv;
                }
            }
            catch (Throwable var5_12) {
                throw var5_12;
            }
            {
                finally {
                    ChannelsKt.cancelConsumed($this$consume$iv, cause$iv);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object singleOrNull(ReceiveChannel var0, Continuation var1_1) {
        if (!(var1_1 instanceof singleOrNull.1)) ** GOTO lbl-1000
        var13_2 = var1_1;
        if ((var13_2.label & -2147483648) != 0) {
            var13_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var1_1){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.singleOrNull(null, this);
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$consume$iv = $this$singleOrNull;
                $i$f$consume = false;
                cause$iv = null;
                $this$singleOrNull_u24lambda_u2410 = $this$consume$iv;
                $i$a$-consume-ChannelsKt__DeprecatedKt$singleOrNull$2 = false;
                iterator = $this$singleOrNull_u24lambda_u2410.iterator();
                $continuation.L$0 = $this$consume$iv;
                $continuation.L$1 = iterator;
                $continuation.label = 1;
                v0 = iterator.hasNext($continuation);
                ** if (v0 != var14_4) goto lbl27
lbl26:
                // 1 sources

                return var14_4;
lbl27:
                // 1 sources

                ** GOTO lbl38
            }
            case 1: {
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__DeprecatedKt$singleOrNull$2 = false;
                iterator = (ChannelIterator<E>)$continuation.L$1;
                cause$iv = null;
                $this$consume$iv = (ReceiveChannel)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl38:
                // 2 sources

                if (((Boolean)v0).booleanValue()) ** GOTO lbl43
                var11_17 = null;
                ChannelsKt.cancelConsumed($this$consume$iv, cause$iv);
                return var11_17;
lbl43:
                // 2 sources

                single = iterator.next();
                $continuation.L$0 = $this$consume$iv;
                $continuation.L$1 = single;
                $continuation.label = 2;
                v1 = iterator.hasNext($continuation);
                ** if (v1 != var14_4) goto lbl50
lbl49:
                // 1 sources

                return var14_4;
lbl50:
                // 1 sources

                ** GOTO lbl61
            }
            case 2: {
                $i$a$-consume-ChannelsKt__DeprecatedKt$singleOrNull$2 = false;
                $i$f$consume = false;
                single = $continuation.L$1;
                cause$iv = null;
                $this$consume$iv = (ReceiveChannel)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v1 = $result;
lbl61:
                    // 2 sources

                    if (((Boolean)v1).booleanValue()) {
                        var10_19 = null;
                        return var10_19;
                    }
                    var9_20 = single;
                    return var9_20;
                }
                catch (Throwable e$iv) {
                    cause$iv = e$iv;
                    throw e$iv;
                }
            }
            catch (Throwable var5_12) {
                throw var5_12;
            }
            {
                finally {
                    ChannelsKt.cancelConsumed($this$consume$iv, cause$iv);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel drop(ReceiveChannel $this$drop, int n, CoroutineContext context) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$drop), new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(n, $this$drop, null){
            Object L$1;
            int I$0;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ int $n;
            final /* synthetic */ ReceiveChannel<E> $this_drop;
            {
                this.$n = $n;
                this.$this_drop = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$produce = (ProducerScope)this.L$0;
                        var3_4 = this.$n >= 0;
                        var4_5 = this.$n;
                        if (!var3_4) {
                            $i$a$-require-ChannelsKt__DeprecatedKt$drop$1$1 = false;
                            $i$a$-require-ChannelsKt__DeprecatedKt$drop$1$1 = "Requested element count " + var4_5 + " is less than zero.";
                            throw new IllegalArgumentException($i$a$-require-ChannelsKt__DeprecatedKt$drop$1$1.toString());
                        }
                        remaining = this.$n;
                        if (remaining <= 0) ** GOTO lbl34
                        var4_6 = this.$this_drop.iterator();
                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var4_6;
                            this.I$0 = remaining;
                            this.label = 1;
                            v0 = var4_6.hasNext(this);
                            if (v0 == var6_2) {
                                return var6_2;
                            }
                            ** GOTO lbl30
                            break;
                        }
                    }
                    case 1: {
                        remaining = this.I$0;
                        var4_6 = (ChannelIterator<E>)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl30:
                        // 2 sources

                        if (((Boolean)v0).booleanValue()) {
                            var4_6.next();
                            if (--remaining != 0) ** continue;
                        }
lbl34:
                        // 4 sources

                        var4_7 = this.$this_drop.iterator();
lbl35:
                        // 2 sources

                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var4_7;
                            this.label = 2;
                            v1 = var4_7.hasNext(this);
                            if (v1 == var6_2) {
                                return var6_2;
                            }
                            ** GOTO lbl48
                            break;
                        }
                    }
                    case 2: {
                        var4_7 = (ChannelIterator<E>)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl48:
                        // 2 sources

                        if (!((Boolean)v1).booleanValue()) break;
                        e = var4_7.next();
                        this.L$0 = $this$produce;
                        this.L$1 = var4_7;
                        this.label = 3;
                        v2 = $this$produce.send(e, this);
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl62
                    }
                    case 3: {
                        var4_7 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl62:
                        // 2 sources

                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super E> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel drop$default(ReceiveChannel receiveChannel, int n, CoroutineContext coroutineContext, int n2, Object object) {
        if ((n2 & 2) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.drop(receiveChannel, n, coroutineContext);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel dropWhile(ReceiveChannel $this$dropWhile, CoroutineContext context, Function2 predicate) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$dropWhile), new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>($this$dropWhile, predicate, null){
            Object L$1;
            Object L$2;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<E> $this_dropWhile;
            final /* synthetic */ Function2<E, Continuation<? super Boolean>, Object> $predicate;
            {
                this.$this_dropWhile = $receiver;
                this.$predicate = $predicate;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$produce = (ProducerScope)this.L$0;
                        var3_4 = this.$this_dropWhile.iterator();
                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var3_4;
                            this.L$2 = null;
                            this.label = 1;
                            v0 = var3_4.hasNext(this);
                            if (v0 == var5_2) {
                                return var5_2;
                            }
                            ** GOTO lbl21
                            break;
                        }
                    }
                    case 1: {
                        var3_4 = (ChannelIterator<E>)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl21:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) ** GOTO lbl50
                        e = var3_4.next();
                        this.L$0 = $this$produce;
                        this.L$1 = var3_4;
                        this.L$2 = e;
                        this.label = 2;
                        v1 = this.$predicate.invoke(e, this);
                        if (v1 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl37
                    }
                    case 2: {
                        e = this.L$2;
                        var3_4 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl37:
                        // 2 sources

                        if (((Boolean)v1).booleanValue()) ** continue;
                        this.L$0 = $this$produce;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        v2 = $this$produce.send(e, this);
                        if (v2 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl50
                    }
                    case 3: {
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl50:
                        // 3 sources

                        var3_4 = this.$this_dropWhile.iterator();
lbl51:
                        // 2 sources

                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var3_4;
                            this.label = 4;
                            v3 = var3_4.hasNext(this);
                            if (v3 == var5_2) {
                                return var5_2;
                            }
                            ** GOTO lbl64
                            break;
                        }
                    }
                    case 4: {
                        var3_4 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v3 = $result;
lbl64:
                        // 2 sources

                        if (!((Boolean)v3).booleanValue()) break;
                        e = var3_4.next();
                        this.L$0 = $this$produce;
                        this.L$1 = var3_4;
                        this.label = 5;
                        v4 = $this$produce.send(e, this);
                        if (v4 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl78
                    }
                    case 5: {
                        var3_4 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v4 = $result;
lbl78:
                        // 2 sources

                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super E> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel dropWhile$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.dropWhile(receiveChannel, coroutineContext, function2);
    }

    @PublishedApi
    @NotNull
    public static final <E> ReceiveChannel<E> filter(@NotNull ReceiveChannel<? extends E> $this$filter, @NotNull CoroutineContext context, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$filter), new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>($this$filter, predicate, null){
            Object L$1;
            Object L$2;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<E> $this_filter;
            final /* synthetic */ Function2<E, Continuation<? super Boolean>, Object> $predicate;
            {
                this.$this_filter = $receiver;
                this.$predicate = $predicate;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$produce = (ProducerScope)this.L$0;
                        var3_4 = this.$this_filter.iterator();
lbl7:
                        // 3 sources

                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var3_4;
                            this.L$2 = null;
                            this.label = 1;
                            v0 = var3_4.hasNext(this);
                            if (v0 == var5_2) {
                                return var5_2;
                            }
                            ** GOTO lbl21
                            break;
                        }
                    }
                    case 1: {
                        var3_4 = (ChannelIterator<E>)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl21:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) break;
                        e = var3_4.next();
                        this.L$0 = $this$produce;
                        this.L$1 = var3_4;
                        this.L$2 = e;
                        this.label = 2;
                        v1 = this.$predicate.invoke(e, this);
                        if (v1 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl37
                    }
                    case 2: {
                        e = this.L$2;
                        var3_4 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl37:
                        // 2 sources

                        if (!((Boolean)v1).booleanValue()) ** GOTO lbl7
                        this.L$0 = $this$produce;
                        this.L$1 = var3_4;
                        this.L$2 = null;
                        this.label = 3;
                        v2 = $this$produce.send(e, this);
                        if (v2 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl51
                    }
                    case 3: {
                        var3_4 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl51:
                        // 2 sources

                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super E> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel filter$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.filter(receiveChannel, coroutineContext, function2);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel filterIndexed(ReceiveChannel $this$filterIndexed, CoroutineContext context, Function3 predicate) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$filterIndexed), new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>($this$filterIndexed, predicate, null){
            Object L$1;
            Object L$2;
            int I$0;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<E> $this_filterIndexed;
            final /* synthetic */ Function3<Integer, E, Continuation<? super Boolean>, Object> $predicate;
            {
                this.$this_filterIndexed = $receiver;
                this.$predicate = $predicate;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$produce = (ProducerScope)this.L$0;
                        index = 0;
                        var4_5 = this.$this_filterIndexed.iterator();
lbl8:
                        // 3 sources

                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var4_5;
                            this.L$2 = null;
                            this.I$0 = index;
                            this.label = 1;
                            v0 = var4_5.hasNext(this);
                            if (v0 == var6_2) {
                                return var6_2;
                            }
                            ** GOTO lbl24
                            break;
                        }
                    }
                    case 1: {
                        index = this.I$0;
                        var4_5 = (ChannelIterator<E>)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl24:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) break;
                        e = var4_5.next();
                        v1 = index++;
                        this.L$0 = $this$produce;
                        this.L$1 = var4_5;
                        this.L$2 = e;
                        this.I$0 = index;
                        this.label = 2;
                        v2 = this.$predicate.invoke(Boxing.boxInt(v1), e, this);
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl43
                    }
                    case 2: {
                        index = this.I$0;
                        e = this.L$2;
                        var4_5 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl43:
                        // 2 sources

                        if (!((Boolean)v2).booleanValue()) ** GOTO lbl8
                        this.L$0 = $this$produce;
                        this.L$1 = var4_5;
                        this.L$2 = null;
                        this.I$0 = index;
                        this.label = 3;
                        v3 = $this$produce.send(e, this);
                        if (v3 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl59
                    }
                    case 3: {
                        index = this.I$0;
                        var4_5 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v3 = $result;
lbl59:
                        // 2 sources

                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super E> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel filterIndexed$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.filterIndexed(receiveChannel, coroutineContext, function3);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel filterNot(ReceiveChannel $this$filterNot, CoroutineContext context, Function2 predicate) {
        return ChannelsKt.filter($this$filterNot, context, new Function2<E, Continuation<? super Boolean>, Object>(predicate, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ Function2<E, Continuation<? super Boolean>, Object> $predicate;
            {
                this.$predicate = $predicate;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        Object it = this.L$0;
                        this.label = 1;
                        Object object3 = this.$predicate.invoke(it, this);
                        if (object3 != object2) return Boxing.boxBoolean((Boolean)object3 == false);
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure($result);
                        Object object3 = $result;
                        return Boxing.boxBoolean((Boolean)object3 == false);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<E, Continuation<? super Boolean>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(E p1, @Nullable Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    public static /* synthetic */ ReceiveChannel filterNot$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.filterNot(receiveChannel, coroutineContext, function2);
    }

    @PublishedApi
    @NotNull
    public static final <E> ReceiveChannel<E> filterNotNull(@NotNull ReceiveChannel<? extends E> $this$filterNotNull) {
        ReceiveChannel receiveChannel = ChannelsKt.filter$default($this$filterNotNull, null, new Function2<E, Continuation<? super Boolean>, Object>(null){
            int label;
            /* synthetic */ Object L$0;

            @Nullable
            public final Object invokeSuspend(@NotNull Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        Object it = this.L$0;
                        return Boxing.boxBoolean(it != null);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<E, Continuation<? super Boolean>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@Nullable E p1, @Nullable Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 1, null);
        Intrinsics.checkNotNull(receiveChannel, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E of kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNull>");
        return receiveChannel;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object filterNotNullTo(ReceiveChannel var0, Collection var1_1, Continuation var2_2) {
        if (!(var2_2 instanceof filterNotNullTo.1)) ** GOTO lbl-1000
        var15_3 = var2_2;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var2_2){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.filterNotNullTo(null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$consumeEach$iv = $this$filterNotNullTo;
                $i$f$consumeEach = false;
                $this$consume$iv$iv = $this$consumeEach$iv;
                $i$f$consume = false;
                cause$iv$iv = null;
                try {
                    $this$consumeEach_u24lambda_u241$iv = $this$consume$iv$iv;
                    $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                    var10_15 = $this$consumeEach_u24lambda_u241$iv.iterator();
                }
                catch (Throwable e$iv$iv) {
                    try {
                        cause$iv$iv = e$iv$iv;
                        throw e$iv$iv;
                    }
                    catch (Throwable var8_13) {
                        ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                        throw var8_13;
                    }
                }
lbl31:
                // 3 sources

                while (true) {
                    $continuation.L$0 = destination;
                    $continuation.L$1 = $this$consume$iv$iv;
                    $continuation.L$2 = var10_15;
                    $continuation.label = 1;
                    v0 = var10_15.hasNext($continuation);
                    if (v0 == var16_5) {
                        return var16_5;
                    }
                    ** GOTO lbl51
                    break;
                }
            }
            case 1: {
                $i$f$consumeEach = false;
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                var10_15 = (ChannelIterator<E>)$continuation.L$2;
                cause$iv$iv = null;
                $this$consume$iv$iv = (ReceiveChannel)$continuation.L$1;
                destination = (Collection)$continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl51:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) ** GOTO lbl59
                    it = e$iv = var10_15.next();
                    $i$a$-consumeEach-ChannelsKt__DeprecatedKt$filterNotNullTo$2 = false;
                    if (it == null) ** GOTO lbl31
                    destination.add(it);
                    ** continue;
lbl59:
                    // 1 sources

                    $this$consumeEach_u24lambda_u241$iv = Unit.INSTANCE;
                }
                ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                return destination;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object filterNotNullTo(ReceiveChannel var0, SendChannel var1_1, Continuation var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 11[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel take(ReceiveChannel $this$take, int n, CoroutineContext context) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$take), new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(n, $this$take, null){
            Object L$1;
            int I$0;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ int $n;
            final /* synthetic */ ReceiveChannel<E> $this_take;
            {
                this.$n = $n;
                this.$this_take = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$produce = (ProducerScope)this.L$0;
                        if (this.$n == 0) {
                            return Unit.INSTANCE;
                        }
                        var3_4 = this.$n >= 0;
                        var4_5 = this.$n;
                        if (!var3_4) {
                            $i$a$-require-ChannelsKt__DeprecatedKt$take$1$1 = false;
                            $i$a$-require-ChannelsKt__DeprecatedKt$take$1$1 = "Requested element count " + var4_5 + " is less than zero.";
                            throw new IllegalArgumentException($i$a$-require-ChannelsKt__DeprecatedKt$take$1$1.toString());
                        }
                        remaining = this.$n;
                        var4_6 = this.$this_take.iterator();
                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var4_6;
                            this.I$0 = remaining;
                            this.label = 1;
                            v0 = var4_6.hasNext(this);
                            if (v0 == var6_2) {
                                return var6_2;
                            }
                            ** GOTO lbl31
                            break;
                        }
                    }
                    case 1: {
                        remaining = this.I$0;
                        var4_6 = (ChannelIterator<E>)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl31:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) break;
                        e = var4_6.next();
                        this.L$0 = $this$produce;
                        this.L$1 = var4_6;
                        this.I$0 = remaining;
                        this.label = 2;
                        v1 = $this$produce.send(e, this);
                        if (v1 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl47
                    }
                    case 2: {
                        remaining = this.I$0;
                        var4_6 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl47:
                        // 2 sources

                        if (--remaining != 0) ** continue;
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super E> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel take$default(ReceiveChannel receiveChannel, int n, CoroutineContext coroutineContext, int n2, Object object) {
        if ((n2 & 2) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.take(receiveChannel, n, coroutineContext);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel takeWhile(ReceiveChannel $this$takeWhile, CoroutineContext context, Function2 predicate) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$takeWhile), new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>($this$takeWhile, predicate, null){
            Object L$1;
            Object L$2;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<E> $this_takeWhile;
            final /* synthetic */ Function2<E, Continuation<? super Boolean>, Object> $predicate;
            {
                this.$this_takeWhile = $receiver;
                this.$predicate = $predicate;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$produce = (ProducerScope)this.L$0;
                        var3_4 = this.$this_takeWhile.iterator();
lbl7:
                        // 2 sources

                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var3_4;
                            this.label = 1;
                            v0 = var3_4.hasNext(this);
                            if (v0 == var5_2) {
                                return var5_2;
                            }
                            ** GOTO lbl20
                            break;
                        }
                    }
                    case 1: {
                        var3_4 = (ChannelIterator<E>)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl20:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) break;
                        e = var3_4.next();
                        this.L$0 = $this$produce;
                        this.L$1 = var3_4;
                        this.L$2 = e;
                        this.label = 2;
                        v1 = this.$predicate.invoke(e, this);
                        if (v1 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl36
                    }
                    case 2: {
                        e = this.L$2;
                        var3_4 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl36:
                        // 2 sources

                        if (!((Boolean)v1).booleanValue()) {
                            return Unit.INSTANCE;
                        }
                        this.L$0 = $this$produce;
                        this.L$1 = var3_4;
                        this.L$2 = null;
                        this.label = 3;
                        v2 = $this$produce.send(e, this);
                        if (v2 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl51
                    }
                    case 3: {
                        var3_4 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl51:
                        // 2 sources

                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super E> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel takeWhile$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.takeWhile(receiveChannel, coroutineContext, function2);
    }

    /*
     * Exception decompiling
     */
    @PublishedApi
    @Nullable
    public static final <E, C extends SendChannel<? super E>> Object toChannel(@NotNull ReceiveChannel<? extends E> var0, @NotNull C var1_1, @NotNull Continuation<? super C> var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 11[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @PublishedApi
    @Nullable
    public static final <E, C extends Collection<? super E>> Object toCollection(@NotNull ReceiveChannel<? extends E> var0, @NotNull C var1_1, @NotNull Continuation<? super C> var2_2) {
        if (!(var2_2 instanceof toCollection.1)) ** GOTO lbl-1000
        var15_3 = var2_2;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super toCollection.1>)var2_2){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.toCollection(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$consumeEach$iv = $this$toCollection;
                $i$f$consumeEach = false;
                $this$consume$iv$iv = $this$consumeEach$iv;
                $i$f$consume = false;
                cause$iv$iv = null;
                try {
                    $this$consumeEach_u24lambda_u241$iv = $this$consume$iv$iv;
                    $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                    var10_15 = $this$consumeEach_u24lambda_u241$iv.iterator();
                }
                catch (Throwable e$iv$iv) {
                    try {
                        cause$iv$iv = e$iv$iv;
                        throw e$iv$iv;
                    }
                    catch (Throwable var8_13) {
                        ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                        throw var8_13;
                    }
                }
lbl31:
                // 2 sources

                while (true) {
                    $continuation.L$0 = destination;
                    $continuation.L$1 = $this$consume$iv$iv;
                    $continuation.L$2 = var10_15;
                    $continuation.label = 1;
                    v0 = var10_15.hasNext($continuation);
                    if (v0 == var16_5) {
                        return var16_5;
                    }
                    ** GOTO lbl51
                    break;
                }
            }
            case 1: {
                $i$f$consumeEach = false;
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                var10_15 = (ChannelIterator<E>)$continuation.L$2;
                cause$iv$iv = null;
                $this$consume$iv$iv = (ReceiveChannel)$continuation.L$1;
                destination = (Collection)$continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl51:
                    // 2 sources

                    if (((Boolean)v0).booleanValue()) {
                        it = e$iv = var10_15.next();
                        $i$a$-consumeEach-ChannelsKt__DeprecatedKt$toCollection$2 = false;
                        destination.add(it);
                        ** continue;
                    }
                    $this$consumeEach_u24lambda_u241$iv = Unit.INSTANCE;
                }
                ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                return destination;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object toMap(ReceiveChannel $this$toMap, Continuation $completion) {
        return ChannelsKt.toMap($this$toMap, (Map)new LinkedHashMap(), $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @PublishedApi
    @Nullable
    public static final <K, V, M extends Map<? super K, ? super V>> Object toMap(@NotNull ReceiveChannel<? extends Pair<? extends K, ? extends V>> var0, @NotNull M var1_1, @NotNull Continuation<? super M> var2_2) {
        if (!(var2_2 instanceof toMap.2)) ** GOTO lbl-1000
        var15_3 = var2_2;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super toMap.2>)var2_2){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.toMap(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$consumeEach$iv = $this$toMap;
                $i$f$consumeEach = false;
                $this$consume$iv$iv = $this$consumeEach$iv;
                $i$f$consume = false;
                cause$iv$iv = null;
                try {
                    $this$consumeEach_u24lambda_u241$iv = $this$consume$iv$iv;
                    $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                    var10_15 = $this$consumeEach_u24lambda_u241$iv.iterator();
                }
                catch (Throwable e$iv$iv) {
                    try {
                        cause$iv$iv = e$iv$iv;
                        throw e$iv$iv;
                    }
                    catch (Throwable var8_13) {
                        ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                        throw var8_13;
                    }
                }
lbl31:
                // 2 sources

                while (true) {
                    $continuation.L$0 = destination;
                    $continuation.L$1 = $this$consume$iv$iv;
                    $continuation.L$2 = var10_15;
                    $continuation.label = 1;
                    v0 = var10_15.hasNext($continuation);
                    if (v0 == var16_5) {
                        return var16_5;
                    }
                    ** GOTO lbl51
                    break;
                }
            }
            case 1: {
                $i$f$consumeEach = false;
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                var10_15 = (ChannelIterator<E>)$continuation.L$2;
                cause$iv$iv = null;
                $this$consume$iv$iv = (ReceiveChannel)$continuation.L$1;
                destination = (Map)$continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl51:
                    // 2 sources

                    if (((Boolean)v0).booleanValue()) {
                        e$iv = var10_15.next();
                        it = (Pair)e$iv;
                        $i$a$-consumeEach-ChannelsKt__DeprecatedKt$toMap$3 = false;
                        destination.put(it.getFirst(), it.getSecond());
                        ** continue;
                    }
                    $this$consumeEach_u24lambda_u241$iv = Unit.INSTANCE;
                }
                ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                return destination;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object toMutableList(ReceiveChannel $this$toMutableList, Continuation $completion) {
        return ChannelsKt.toCollection($this$toMutableList, (Collection)new ArrayList(), $completion);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object toSet(ReceiveChannel $this$toSet, Continuation $completion) {
        return ChannelsKt.toMutableSet($this$toSet, $completion);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel flatMap(ReceiveChannel $this$flatMap, CoroutineContext context, Function2 transform2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$flatMap), new Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object>($this$flatMap, transform2, null){
            Object L$1;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<E> $this_flatMap;
            final /* synthetic */ Function2<E, Continuation<? super ReceiveChannel<? extends R>>, Object> $transform;
            {
                this.$this_flatMap = $receiver;
                this.$transform = $transform;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$produce = (ProducerScope)this.L$0;
                        var3_4 = this.$this_flatMap.iterator();
lbl7:
                        // 2 sources

                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var3_4;
                            this.label = 1;
                            v0 = var3_4.hasNext(this);
                            if (v0 == var5_2) {
                                return var5_2;
                            }
                            ** GOTO lbl20
                            break;
                        }
                    }
                    case 1: {
                        var3_4 = (ChannelIterator<E>)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl20:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) break;
                        e = var3_4.next();
                        this.L$0 = $this$produce;
                        this.L$1 = var3_4;
                        this.label = 2;
                        v1 = this.$transform.invoke(e, this);
                        if (v1 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl34
                    }
                    case 2: {
                        var3_4 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl34:
                        // 2 sources

                        this.L$0 = $this$produce;
                        this.L$1 = var3_4;
                        this.label = 3;
                        v2 = ChannelsKt.toChannel((ReceiveChannel)v1, (SendChannel)$this$produce, this);
                        if (v2 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl46
                    }
                    case 3: {
                        var3_4 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl46:
                        // 2 sources

                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super R> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel flatMap$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.flatMap(receiveChannel, coroutineContext, function2);
    }

    @PublishedApi
    @NotNull
    public static final <E, R> ReceiveChannel<R> map(@NotNull ReceiveChannel<? extends E> $this$map, @NotNull CoroutineContext context, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> transform2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$map), new Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object>($this$map, transform2, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<E> $this_map;
            final /* synthetic */ Function2<E, Continuation<? super R>, Object> $transform;
            {
                this.$this_map = $receiver;
                this.$transform = $transform;
                super(2, $completion);
            }

            /*
             * Exception decompiling
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 13[UNCONDITIONALDOLOOP]
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredReturn.dump(StructuredReturn.java:60)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                 *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super R> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel map$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.map(receiveChannel, coroutineContext, function2);
    }

    @PublishedApi
    @NotNull
    public static final <E, R> ReceiveChannel<R> mapIndexed(@NotNull ReceiveChannel<? extends E> $this$mapIndexed, @NotNull CoroutineContext context, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> transform2) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$mapIndexed), new Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object>($this$mapIndexed, transform2, null){
            Object L$1;
            Object L$2;
            int I$0;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<E> $this_mapIndexed;
            final /* synthetic */ Function3<Integer, E, Continuation<? super R>, Object> $transform;
            {
                this.$this_mapIndexed = $receiver;
                this.$transform = $transform;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$produce = (ProducerScope)this.L$0;
                        index = 0;
                        var4_5 = this.$this_mapIndexed.iterator();
lbl8:
                        // 2 sources

                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var4_5;
                            this.I$0 = index;
                            this.label = 1;
                            v0 = var4_5.hasNext(this);
                            if (v0 == var7_2) {
                                return var7_2;
                            }
                            ** GOTO lbl23
                            break;
                        }
                    }
                    case 1: {
                        index = this.I$0;
                        var4_5 = (ChannelIterator<E>)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl23:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) break;
                        e = var4_5.next();
                        var6_7 = $this$produce;
                        v1 = index++;
                        this.L$0 = $this$produce;
                        this.L$1 = var4_5;
                        this.L$2 = var6_7;
                        this.I$0 = index;
                        this.label = 2;
                        v2 = this.$transform.invoke(Boxing.boxInt(v1), e, this);
                        if (v2 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl43
                    }
                    case 2: {
                        index = this.I$0;
                        var6_7 = (ProducerScope)this.L$2;
                        var4_5 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl43:
                        // 2 sources

                        this.L$0 = $this$produce;
                        this.L$1 = var4_5;
                        this.L$2 = null;
                        this.I$0 = index;
                        this.label = 3;
                        v3 = var6_7.send(v2, this);
                        if (v3 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl58
                    }
                    case 3: {
                        index = this.I$0;
                        var4_5 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v3 = $result;
lbl58:
                        // 2 sources

                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super R> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel mapIndexed$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.mapIndexed(receiveChannel, coroutineContext, function3);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel mapIndexedNotNull(ReceiveChannel $this$mapIndexedNotNull, CoroutineContext context, Function3 transform2) {
        return ChannelsKt.filterNotNull(ChannelsKt.mapIndexed($this$mapIndexedNotNull, context, transform2));
    }

    public static /* synthetic */ ReceiveChannel mapIndexedNotNull$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.mapIndexedNotNull(receiveChannel, coroutineContext, function3);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel mapNotNull(ReceiveChannel $this$mapNotNull, CoroutineContext context, Function2 transform2) {
        return ChannelsKt.filterNotNull(ChannelsKt.map($this$mapNotNull, context, transform2));
    }

    public static /* synthetic */ ReceiveChannel mapNotNull$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.mapNotNull(receiveChannel, coroutineContext, function2);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel withIndex(ReceiveChannel $this$withIndex, CoroutineContext context) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$withIndex), new Function2<ProducerScope<? super IndexedValue<? extends E>>, Continuation<? super Unit>, Object>($this$withIndex, null){
            Object L$1;
            int I$0;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<E> $this_withIndex;
            {
                this.$this_withIndex = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$produce = (ProducerScope)this.L$0;
                        index = 0;
                        var4_5 = this.$this_withIndex.iterator();
lbl8:
                        // 2 sources

                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = var4_5;
                            this.I$0 = index;
                            this.label = 1;
                            v0 = var4_5.hasNext(this);
                            if (v0 == var6_2) {
                                return var6_2;
                            }
                            ** GOTO lbl23
                            break;
                        }
                    }
                    case 1: {
                        index = this.I$0;
                        var4_5 = (ChannelIterator<E>)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl23:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) break;
                        e = var4_5.next();
                        v1 = index++;
                        this.L$0 = $this$produce;
                        this.L$1 = var4_5;
                        this.I$0 = index;
                        this.label = 2;
                        v2 = $this$produce.send(new IndexedValue<E>(v1, e), this);
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl40
                    }
                    case 2: {
                        index = this.I$0;
                        var4_5 = (ChannelIterator)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl40:
                        // 2 sources

                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super IndexedValue<? extends E>>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super IndexedValue<? extends E>> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel withIndex$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.withIndex(receiveChannel, coroutineContext);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel distinct(ReceiveChannel $this$distinct) {
        return ChannelsKt.distinctBy$default($this$distinct, null, new Function2<E, Continuation<? super E>, Object>(null){
            int label;
            /* synthetic */ Object L$0;

            @Nullable
            public final Object invokeSuspend(@NotNull Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        Object it = this.L$0;
                        return it;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<E, Continuation<? super E>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(E p1, @Nullable Continuation<? super E> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 1, null);
    }

    @PublishedApi
    @NotNull
    public static final <E, K> ReceiveChannel<E> distinctBy(@NotNull ReceiveChannel<? extends E> $this$distinctBy, @NotNull CoroutineContext context, @NotNull Function2<? super E, ? super Continuation<? super K>, ? extends Object> selector) {
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumes($this$distinctBy), new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>($this$distinctBy, selector, null){
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<E> $this_distinctBy;
            final /* synthetic */ Function2<E, Continuation<? super K>, Object> $selector;
            {
                this.$this_distinctBy = $receiver;
                this.$selector = $selector;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$produce = (ProducerScope)this.L$0;
                        keys = new HashSet();
                        var4_5 = this.$this_distinctBy.iterator();
lbl8:
                        // 3 sources

                        while (true) {
                            this.L$0 = $this$produce;
                            this.L$1 = keys;
                            this.L$2 = var4_5;
                            this.L$3 = null;
                            this.label = 1;
                            v0 = var4_5.hasNext(this);
                            if (v0 == var7_2) {
                                return var7_2;
                            }
                            ** GOTO lbl24
                            break;
                        }
                    }
                    case 1: {
                        var4_5 = (ChannelIterator<E>)this.L$2;
                        keys = (HashSet)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl24:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) break;
                        e = var4_5.next();
                        this.L$0 = $this$produce;
                        this.L$1 = keys;
                        this.L$2 = var4_5;
                        this.L$3 = e;
                        this.label = 2;
                        v1 = this.$selector.invoke(e, this);
                        if (v1 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl42
                    }
                    case 2: {
                        e = this.L$3;
                        var4_5 = (ChannelIterator)this.L$2;
                        keys = (HashSet)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl42:
                        // 2 sources

                        if (keys.contains(k = v1)) ** GOTO lbl8
                        this.L$0 = $this$produce;
                        this.L$1 = keys;
                        this.L$2 = var4_5;
                        this.L$3 = k;
                        this.label = 3;
                        v2 = $this$produce.send(e, this);
                        if (v2 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl59
                    }
                    case 3: {
                        k = this.L$3;
                        var4_5 = (ChannelIterator)this.L$2;
                        keys = (HashSet)this.L$1;
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl59:
                        // 2 sources

                        ((Collection)keys).add(k);
                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super E> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel distinctBy$default(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.distinctBy(receiveChannel, coroutineContext, function2);
    }

    @PublishedApi
    @Nullable
    public static final <E> Object toMutableSet(@NotNull ReceiveChannel<? extends E> $this$toMutableSet, @NotNull Continuation<? super Set<E>> $completion) {
        return ChannelsKt.toCollection($this$toMutableSet, (Collection)new LinkedHashSet(), $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object any(ReceiveChannel var0, Continuation var1_1) {
        if (!(var1_1 instanceof any.1)) ** GOTO lbl-1000
        var9_2 = var1_1;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var1_1){
                Object L$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.any(null, this);
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$consume$iv = $this$any;
                $i$f$consume = false;
                cause$iv = null;
                $this$any_u24lambda_u2416 = $this$consume$iv;
                $i$a$-consume-ChannelsKt__DeprecatedKt$any$2 = false;
                $continuation.L$0 = $this$consume$iv;
                $continuation.label = 1;
                v0 = $this$any_u24lambda_u2416.iterator().hasNext($continuation);
                ** if (v0 != var10_4) goto lbl25
lbl24:
                // 1 sources

                return var10_4;
lbl25:
                // 1 sources

                ** GOTO lbl35
            }
            case 1: {
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__DeprecatedKt$any$2 = false;
                cause$iv = null;
                $this$consume$iv = (ReceiveChannel)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl35:
                    // 2 sources

                    var7_12 = v0;
                    return var7_12;
                }
                catch (Throwable e$iv) {
                    cause$iv = e$iv;
                    throw e$iv;
                }
            }
            catch (Throwable var5_10) {
                throw var5_10;
            }
            {
                finally {
                    ChannelsKt.cancelConsumed($this$consume$iv, cause$iv);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object count(ReceiveChannel var0, Continuation var1_1) {
        if (!(var1_1 instanceof count.1)) ** GOTO lbl-1000
        var15_2 = var1_1;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var1_1){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.count(null, this);
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                count = new Ref.IntRef();
                $this$consumeEach$iv = $this$count;
                $i$f$consumeEach = false;
                $this$consume$iv$iv = $this$consumeEach$iv;
                $i$f$consume = false;
                cause$iv$iv = null;
                try {
                    $this$consumeEach_u24lambda_u241$iv = $this$consume$iv$iv;
                    $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                    var10_15 = $this$consumeEach_u24lambda_u241$iv.iterator();
                }
                catch (Throwable e$iv$iv) {
                    try {
                        cause$iv$iv = e$iv$iv;
                        throw e$iv$iv;
                    }
                    catch (Throwable var8_13) {
                        ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                        throw var8_13;
                    }
                }
lbl32:
                // 2 sources

                while (true) {
                    $continuation.L$0 = count;
                    $continuation.L$1 = $this$consume$iv$iv;
                    $continuation.L$2 = var10_15;
                    $continuation.label = 1;
                    v0 = var10_15.hasNext($continuation);
                    if (v0 == var16_4) {
                        return var16_4;
                    }
                    ** GOTO lbl52
                    break;
                }
            }
            case 1: {
                $i$f$consumeEach = false;
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv = false;
                var10_15 = (ChannelIterator<E>)$continuation.L$2;
                cause$iv$iv = null;
                $this$consume$iv$iv = (ReceiveChannel)$continuation.L$1;
                count = (Ref.IntRef)$continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    if (((Boolean)v0).booleanValue()) {
                        e$iv = var10_15.next();
                        $i$a$-consumeEach-ChannelsKt__DeprecatedKt$count$2 = false;
                        var13_18 = count.element;
                        count.element = var13_18 + 1;
                        ** continue;
                    }
                    $this$consumeEach_u24lambda_u241$iv = Unit.INSTANCE;
                }
                ChannelsKt.cancelConsumed($this$consume$iv$iv, cause$iv$iv);
                return Boxing.boxInt(count.element);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object maxWith(ReceiveChannel var0, Comparator var1_1, Continuation var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 12[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object minWith(ReceiveChannel var0, Comparator var1_1, Continuation var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 12[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ Object none(ReceiveChannel var0, Continuation var1_1) {
        if (!(var1_1 instanceof none.1)) ** GOTO lbl-1000
        var9_2 = var1_1;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var1_1){
                Object L$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChannelsKt.none(null, this);
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$consume$iv = $this$none;
                $i$f$consume = false;
                cause$iv = null;
                $this$none_u24lambda_u2420 = $this$consume$iv;
                $i$a$-consume-ChannelsKt__DeprecatedKt$none$2 = false;
                $continuation.L$0 = $this$consume$iv;
                $continuation.label = 1;
                v0 = $this$none_u24lambda_u2420.iterator().hasNext($continuation);
                ** if (v0 != var10_4) goto lbl25
lbl24:
                // 1 sources

                return var10_4;
lbl25:
                // 1 sources

                ** GOTO lbl35
            }
            case 1: {
                $i$f$consume = false;
                $i$a$-consume-ChannelsKt__DeprecatedKt$none$2 = false;
                cause$iv = null;
                $this$consume$iv = (ReceiveChannel)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl35:
                    // 2 sources

                    var7_14 = Boxing.boxBoolean((Boolean)v0 == false);
                    return var7_14;
                }
                catch (Throwable e$iv) {
                    cause$iv = e$iv;
                    throw e$iv;
                }
            }
            catch (Throwable var5_11) {
                throw var5_11;
            }
            {
                finally {
                    ChannelsKt.cancelConsumed($this$consume$iv, cause$iv);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Deprecated(message="Left for binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel requireNoNulls(ReceiveChannel $this$requireNoNulls) {
        return ChannelsKt.map$default($this$requireNoNulls, null, new Function2<E, Continuation<? super E>, Object>($this$requireNoNulls, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<E> $this_requireNoNulls;
            {
                this.$this_requireNoNulls = $receiver;
                super(2, $completion);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        Object it;
                        ResultKt.throwOnFailure(object);
                        Object object2 = it = this.L$0;
                        if (object2 == null) {
                            throw new IllegalArgumentException("null element found in " + this.$this_requireNoNulls + '.');
                        }
                        return object2;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<E, Continuation<? super E>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@Nullable E p1, @Nullable Continuation<? super E> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 1, null);
    }

    @Deprecated(message="Binary compatibility", level=DeprecationLevel.HIDDEN)
    public static final /* synthetic */ ReceiveChannel zip(ReceiveChannel $this$zip, ReceiveChannel other) {
        return ChannelsKt.zip$default($this$zip, other, null, zip.1.INSTANCE, 2, null);
    }

    @PublishedApi
    @NotNull
    public static final <E, R, V> ReceiveChannel<V> zip(@NotNull ReceiveChannel<? extends E> $this$zip, @NotNull ReceiveChannel<? extends R> other, @NotNull CoroutineContext context, @NotNull Function2<? super E, ? super R, ? extends V> transform2) {
        ReceiveChannel[] receiveChannelArray = new ReceiveChannel[]{$this$zip, other};
        return ProduceKt.produce$default(GlobalScope.INSTANCE, context, 0, null, ChannelsKt.consumesAll(receiveChannelArray), new Function2<ProducerScope<? super V>, Continuation<? super Unit>, Object>(other, $this$zip, transform2, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ReceiveChannel<R> $other;
            final /* synthetic */ ReceiveChannel<E> $this_zip;
            final /* synthetic */ Function2<E, R, V> $transform;
            {
                this.$other = $other;
                this.$this_zip = $receiver;
                this.$transform = $transform;
                super(2, $completion);
            }

            /*
             * Exception decompiling
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object var1_1) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 13[UNCONDITIONALDOLOOP]
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredReturn.dump(StructuredReturn.java:60)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                 *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                Function2<ProducerScope<? super V>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = value;
                return (Continuation)((Object)function2);
            }

            @Nullable
            public final Object invoke(@NotNull ProducerScope<? super V> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 6, null);
    }

    public static /* synthetic */ ReceiveChannel zip$default(ReceiveChannel receiveChannel, ReceiveChannel receiveChannel2, CoroutineContext coroutineContext, Function2 function2, int n, Object object) {
        if ((n & 2) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return ChannelsKt.zip(receiveChannel, receiveChannel2, coroutineContext, function2);
    }

    @PublishedApi
    @NotNull
    public static final Function1<Throwable, Unit> consumes(@NotNull ReceiveChannel<?> $this$consumes) {
        return new Function1<Throwable, Unit>($this$consumes){
            final /* synthetic */ ReceiveChannel<?> $this_consumes;
            {
                this.$this_consumes = $receiver;
                super(1);
            }

            public final void invoke(@Nullable Throwable cause) {
                ChannelsKt.cancelConsumed(this.$this_consumes, cause);
            }
        };
    }
}

