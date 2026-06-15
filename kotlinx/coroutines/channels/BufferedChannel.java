/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannelKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelSegment;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.ReceiveCatching;
import kotlinx.coroutines.channels.WaiterEB;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectClause1Impl;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectClause2Impl;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00c0\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b$\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0004\u00e0\u0001\u00e1\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\"\b\u0002\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010P\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\u0010H\u0002J\u0006\u0010R\u001a\u00020\u0007J\u0010\u0010R\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u0016J\u0016\u0010R\u001a\u00020\u00072\u000e\u0010S\u001a\n\u0018\u00010Tj\u0004\u0018\u0001`UJ\u0017\u0010V\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u0016H\u0010\u00a2\u0006\u0002\bWJ\u001e\u0010X\u001a\u00020\u00072\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010K\u001a\u00020\u0010H\u0002J\u0006\u0010Z\u001a\u00020\u0007J\u0012\u0010[\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\u001a\u0010]\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u00162\u0006\u0010R\u001a\u00020\u001cH\u0014J\u0010\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u0010H\u0002J\u0016\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010_\u001a\u00020\u0010H\u0002J\b\u0010a\u001a\u00020\u0007H\u0002J\u0010\u0010b\u001a\u00020\u00072\u0006\u0010c\u001a\u00020\u0010H\u0004J\b\u0010d\u001a\u00020\u0007H\u0002J.\u0010e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010h\u001a\u00020\u0010H\u0002J&\u0010i\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J&\u0010j\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\r\u0010k\u001a\u00020\u001cH\u0000\u00a2\u0006\u0002\blJ\u0012\u0010m\u001a\u00020\u00072\b\b\u0002\u0010n\u001a\u00020\u0010H\u0002J\b\u0010o\u001a\u00020\u0007H\u0002J-\u0010p\u001a\u00020\u00072#\u0010q\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0016\u00a2\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(S\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J&\u0010r\u001a\u00020\u001c2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0006\u0010u\u001a\u00020\u0010H\u0002J\u0018\u0010v\u001a\u00020\u001c2\u0006\u0010w\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000f\u0010x\u001a\b\u0012\u0004\u0012\u00028\u00000yH\u0096\u0002J\u0016\u0010z\u001a\u00020\u00102\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\b\u0010{\u001a\u00020\u0007H\u0002J\b\u0010|\u001a\u00020\u0007H\u0002J\b\u0010}\u001a\u00020\u0007H\u0002J\u001e\u0010~\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\b\u0010\u007f\u001a\u00020\u0007H\u0014J\u001f\u0010\u0080\u0001\u001a\u00020\u00072\u0014\u0010\u0081\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,0\u0082\u0001H\u0002J\u0019\u0010\u0083\u0001\u001a\u00020\u00072\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u0001H\u0002J\u0015\u0010\u0084\u0001\u001a\u00020\u00072\n\u0010<\u001a\u0006\u0012\u0002\b\u000309H\u0002J$\u0010\u0085\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u00002\n\u0010<\u001a\u0006\u0012\u0002\b\u000309H\u0002\u00a2\u0006\u0003\u0010\u0087\u0001J\u0019\u0010\u0088\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0082@\u00a2\u0006\u0003\u0010\u0089\u0001J(\u0010\u008a\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0082\u0001H\u0002\u00a2\u0006\u0003\u0010\u008b\u0001J\t\u0010\u008c\u0001\u001a\u00020\u0007H\u0014J\t\u0010\u008d\u0001\u001a\u00020\u0007H\u0014J!\u0010\u008e\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J!\u0010\u0091\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J!\u0010\u0092\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J!\u0010\u0093\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u0010\u0094\u0001\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0003\u0010\u0095\u0001J\u001f\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u0097\u0001\u0010\u0095\u0001J>\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000,2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u0010H\u0082@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u008c\u0002\u0010\u009c\u0001\u001a\u0003H\u009d\u0001\"\u0005\b\u0001\u0010\u009d\u00012\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2$\u0010\u009f\u0001\u001a\u001f\u0012\u0014\u0012\u00128\u0000\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0086\u0001\u0012\u0005\u0012\u0003H\u009d\u00010\u00062V\u0010\u00a0\u0001\u001aQ\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u00a1\u0001\u0012\u0014\u0012\u00120\u0004\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u00a2\u0001\u0012\u0014\u0012\u00120\u0010\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0099\u0001\u0012\u0005\u0012\u0003H\u009d\u0001082\u000f\u0010\u00a3\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009d\u00010\u00a4\u00012X\b\u0002\u0010\u00a5\u0001\u001aQ\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u00a1\u0001\u0012\u0014\u0012\u00120\u0004\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u00a2\u0001\u0012\u0014\u0012\u00120\u0010\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0099\u0001\u0012\u0005\u0012\u0003H\u009d\u000108H\u0082\b\u00a2\u0006\u0003\u0010\u00a6\u0001Jh\u0010\u00a7\u0001\u001a\u00020\u00072\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u00102\b\u0010\u009e\u0001\u001a\u00030\u00a8\u00012#\u0010\u009f\u0001\u001a\u001e\u0012\u0014\u0012\u00128\u0000\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0086\u0001\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\u00a3\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u00a4\u0001H\u0082\bJ/\u0010\u00a9\u0001\u001a\u00028\u00002\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0003\u0010\u009b\u0001J \u0010\u00aa\u0001\u001a\u00020\u00072\n\u0010<\u001a\u0006\u0012\u0002\b\u0003092\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\fH\u0002J \u0010\u00ab\u0001\u001a\u00020\u00072\n\u0010<\u001a\u0006\u0012\u0002\b\u0003092\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\fH\u0014J\u0017\u0010\u00ac\u0001\u001a\u00020\u00072\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\u0019\u0010\u00ad\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0096@\u00a2\u0006\u0003\u0010\u0089\u0001J\u001c\u0010\u00ae\u0001\u001a\u00020\u001c2\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0090@\u00a2\u0006\u0006\b\u00af\u0001\u0010\u0089\u0001J\u0082\u0002\u0010\u00b0\u0001\u001a\u0003H\u009d\u0001\"\u0005\b\u0001\u0010\u009d\u00012\u0007\u0010\u0086\u0001\u001a\u00028\u00002\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2\u000f\u0010\u00b1\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009d\u00010\u00a4\u00012A\u0010\u00a0\u0001\u001a<\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u00a1\u0001\u0012\u0014\u0012\u00120\u0004\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u00a2\u0001\u0012\u0005\u0012\u0003H\u009d\u00010\u00b2\u00012\u000f\u0010\u00a3\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009d\u00010\u00a4\u00012o\b\u0002\u0010\u00a5\u0001\u001ah\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u00a1\u0001\u0012\u0014\u0012\u00120\u0004\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u00a2\u0001\u0012\u0014\u0012\u00128\u0000\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0086\u0001\u0012\u0014\u0012\u00120\u0010\u00a2\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u00b4\u0001\u0012\u0005\u0012\u0003H\u009d\u00010\u00b3\u0001H\u0082\b\u00a2\u0006\u0003\u0010\u00b5\u0001Jb\u0010\u00b6\u0001\u001a\u00020\u00072\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010\u00b4\u0001\u001a\u00020\u00102\b\u0010\u009e\u0001\u001a\u00030\u00a8\u00012\u000e\u0010\u00b1\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u00a4\u00012\u000e\u0010\u00a3\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u00a4\u0001H\u0082\b\u00a2\u0006\u0003\u0010\u00b7\u0001J8\u0010\u00b8\u0001\u001a\u00020\u00072\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010\u00b4\u0001\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0003\u0010\u00b9\u0001J\u000f\u0010\u00ba\u0001\u001a\u00020\u001cH\u0010\u00a2\u0006\u0003\b\u00bb\u0001J\u0012\u0010\u00ba\u0001\u001a\u00020\u001c2\u0007\u0010\u00bc\u0001\u001a\u00020\u0010H\u0003J\n\u0010\u00bd\u0001\u001a\u00030\u00be\u0001H\u0016J\u0010\u0010\u00bf\u0001\u001a\u00030\u00be\u0001H\u0000\u00a2\u0006\u0003\b\u00c0\u0001J\u001e\u0010\u00c1\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u00c2\u0001\u0010\u00c3\u0001J'\u0010\u00c4\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070,2\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u00c5\u0001\u0010\u00c6\u0001J'\u0010\u00c7\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070,2\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u00c8\u0001\u0010\u00c6\u0001J(\u0010\u00c9\u0001\u001a\u00020\u001c2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u00ca\u0001\u001a\u00020\u0010H\u0002J(\u0010\u00cb\u0001\u001a\u00020\u001c2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u00ca\u0001\u001a\u00020\u0010H\u0002J5\u0010\u00cc\u0001\u001a\u0004\u0018\u00010\f2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\fH\u0002J5\u0010\u00cd\u0001\u001a\u0004\u0018\u00010\f2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\fH\u0002JK\u0010\u00ce\u0001\u001a\u00020\u00042\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010\u00b4\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2\u0007\u0010\u00cf\u0001\u001a\u00020\u001cH\u0002\u00a2\u0006\u0003\u0010\u00d0\u0001JK\u0010\u00d1\u0001\u001a\u00020\u00042\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010\u00b4\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2\u0007\u0010\u00cf\u0001\u001a\u00020\u001cH\u0002\u00a2\u0006\u0003\u0010\u00d0\u0001J\u0012\u0010\u00d2\u0001\u001a\u00020\u00072\u0007\u0010\u00d3\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010\u00d4\u0001\u001a\u00020\u00072\u0007\u0010\u00d3\u0001\u001a\u00020\u0010H\u0002J\u0017\u0010\u00d5\u0001\u001a\u00020\u00072\u0006\u0010u\u001a\u00020\u0010H\u0000\u00a2\u0006\u0003\b\u00d6\u0001J$\u0010\u00d7\u0001\u001a\u00020\u0007*\u00030\u00a8\u00012\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u0004H\u0002J$\u0010\u00d8\u0001\u001a\u00020\u0007*\u00030\u00a8\u00012\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u0004H\u0002J\u000e\u0010\u00d9\u0001\u001a\u00020\u0007*\u00030\u00a8\u0001H\u0002J\u000e\u0010\u00da\u0001\u001a\u00020\u0007*\u00030\u00a8\u0001H\u0002J\u0017\u0010\u00db\u0001\u001a\u00020\u0007*\u00030\u00a8\u00012\u0007\u0010\u00dc\u0001\u001a\u00020\u001cH\u0002J\u001c\u0010\u00dd\u0001\u001a\u00020\u001c*\u00020\f2\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0002\u00a2\u0006\u0003\u0010\u00de\u0001J#\u0010\u00df\u0001\u001a\u00020\u001c*\u00020\f2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u0004H\u0002R\u0011\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004R\t\u0010\r\u001a\u00020\u000eX\u0082\u0004R\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u000bX\u0082\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00168DX\u0084\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004R\t\u0010\u001a\u001a\u00020\u000eX\u0082\u0004R\u001a\u0010\u001b\u001a\u00020\u001c8VX\u0097\u0004\u00a2\u0006\f\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001fR\u001a\u0010 \u001a\u00020\u001c8VX\u0097\u0004\u00a2\u0006\f\u0012\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001fR\u0014\u0010\"\u001a\u00020\u001c8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u001fR\u001a\u0010#\u001a\u00020\u001c8VX\u0097\u0004\u00a2\u0006\f\u0012\u0004\b$\u0010\u001e\u001a\u0004\b#\u0010\u001fR\u0014\u0010%\u001a\u00020\u001c8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u001fR \u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000'8VX\u0096\u0004\u00a2\u0006\f\u0012\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010*R&\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,0'8VX\u0096\u0004\u00a2\u0006\f\u0012\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010*R\"\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000'8VX\u0096\u0004\u00a2\u0006\f\u0012\u0004\b0\u0010\u001e\u001a\u0004\b1\u0010*R,\u00102\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000038VX\u0096\u0004\u00a2\u0006\f\u0012\u0004\b4\u0010\u001e\u001a\u0004\b5\u00106R*\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b8\u0000X\u0081\u0004\u00a2\u0006\u0002\n\u0000Ru\u00107\u001ac\u0012\u0017\u0012\u0015\u0012\u0002\b\u000309\u00a2\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(<\u0012\u0015\u0012\u0013\u0018\u00010\f\u00a2\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(=\u0012\u0015\u0012\u0013\u0018\u00010\f\u00a2\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u000108j\u0004\u0018\u0001`?X\u0082\u0004\u00a2\u0006\b\n\u0000\u0012\u0004\b@\u0010\u001eR\u0014\u0010A\u001a\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bB\u0010\u0018R\u0015\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u000bX\u0082\u0004R\t\u0010D\u001a\u00020\u000eX\u0082\u0004R\u0014\u0010E\u001a\u00020\u00108@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\bF\u0010\u0012R\u0014\u0010G\u001a\u00020\u00168DX\u0084\u0004\u00a2\u0006\u0006\u001a\u0004\bH\u0010\u0018R\u0015\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u000bX\u0082\u0004R\t\u0010J\u001a\u00020\u000eX\u0082\u0004R\u0014\u0010K\u001a\u00020\u00108@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\bL\u0010\u0012R\u0018\u0010M\u001a\u00020\u001c*\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bM\u0010NR\u0018\u0010O\u001a\u00020\u001c*\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\bO\u0010N\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u00e2\u0001"}, d2={"Lkotlinx/coroutines/channels/BufferedChannel;", "E", "Lkotlinx/coroutines/channels/Channel;", "capacity", "", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "(ILkotlin/jvm/functions/Function1;)V", "_closeCause", "Lkotlinx/atomicfu/AtomicRef;", "", "bufferEnd", "Lkotlinx/atomicfu/AtomicLong;", "bufferEndCounter", "", "getBufferEndCounter", "()J", "bufferEndSegment", "Lkotlinx/coroutines/channels/ChannelSegment;", "closeCause", "", "getCloseCause", "()Ljava/lang/Throwable;", "closeHandler", "completedExpandBuffersAndPauseFlag", "isClosedForReceive", "", "isClosedForReceive$annotations", "()V", "()Z", "isClosedForSend", "isClosedForSend$annotations", "isConflatedDropOldest", "isEmpty", "isEmpty$annotations", "isRendezvousOrUnlimited", "onReceive", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive$annotations", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveCatching", "Lkotlinx/coroutines/channels/ChannelResult;", "getOnReceiveCatching$annotations", "getOnReceiveCatching", "onReceiveOrNull", "getOnReceiveOrNull$annotations", "getOnReceiveOrNull", "onSend", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend$annotations", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onUndeliveredElementReceiveCancellationConstructor", "Lkotlin/Function3;", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlin/ParameterName;", "name", "select", "param", "internalResult", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "receiveException", "getReceiveException", "receiveSegment", "receivers", "receiversCounter", "getReceiversCounter$kotlinx_coroutines_core", "sendException", "getSendException", "sendSegment", "sendersAndCloseStatus", "sendersCounter", "getSendersCounter$kotlinx_coroutines_core", "isClosedForReceive0", "(J)Z", "isClosedForSend0", "bufferOrRendezvousSend", "curSenders", "cancel", "cause", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelImpl", "cancelImpl$kotlinx_coroutines_core", "cancelSuspendedReceiveRequests", "lastSegment", "checkSegmentStructureInvariants", "close", "closeLinkedList", "closeOrCancelImpl", "completeCancel", "sendersCur", "completeClose", "completeCloseOrCancel", "dropFirstElementUntilTheSpecifiedCellIsInTheBuffer", "globalCellIndex", "expandBuffer", "findSegmentBufferEnd", "id", "startFrom", "currentBufferEndCounter", "findSegmentReceive", "findSegmentSend", "hasElements", "hasElements$kotlinx_coroutines_core", "incCompletedExpandBufferAttempts", "nAttempts", "invokeCloseHandler", "invokeOnClose", "handler", "isCellNonEmpty", "segment", "index", "globalIndex", "isClosed", "sendersAndCloseStatusCur", "iterator", "Lkotlinx/coroutines/channels/ChannelIterator;", "markAllEmptyCellsAsClosed", "markCancellationStarted", "markCancelled", "markClosed", "moveSegmentBufferEndToSpecifiedOrLast", "onClosedIdempotent", "onClosedReceiveCatchingOnNoWaiterSuspend", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "onClosedReceiveOnNoWaiterSuspend", "onClosedSelectOnReceive", "onClosedSelectOnSend", "element", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)V", "onClosedSend", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onClosedSendOnNoWaiterSuspend", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "onReceiveDequeued", "onReceiveEnqueued", "processResultSelectReceive", "ignoredParam", "selectResult", "processResultSelectReceiveCatching", "processResultSelectReceiveOrNull", "processResultSelectSend", "receive", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveCatching", "receiveCatching-JP2dKIU", "receiveCatchingOnNoWaiterSuspend", "r", "receiveCatchingOnNoWaiterSuspend-GKJJFZk", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveImpl", "R", "waiter", "onElementRetrieved", "onSuspend", "segm", "i", "onClosed", "Lkotlin/Function0;", "onNoWaiterSuspend", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "receiveImplOnNoWaiter", "Lkotlinx/coroutines/Waiter;", "receiveOnNoWaiterSuspend", "registerSelectForReceive", "registerSelectForSend", "removeUnprocessedElements", "send", "sendBroadcast", "sendBroadcast$kotlinx_coroutines_core", "sendImpl", "onRendezvousOrBuffered", "Lkotlin/Function2;", "Lkotlin/Function4;", "s", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "sendImplOnNoWaiter", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLkotlinx/coroutines/Waiter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "sendOnNoWaiterSuspend", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldSendSuspend", "shouldSendSuspend$kotlinx_coroutines_core", "curSendersAndCloseStatus", "toString", "", "toStringDebug", "toStringDebug$kotlinx_coroutines_core", "tryReceive", "tryReceive-PtdJZtk", "()Ljava/lang/Object;", "trySend", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "trySendDropOldest", "trySendDropOldest-JP2dKIU", "updateCellExpandBuffer", "b", "updateCellExpandBufferSlow", "updateCellReceive", "updateCellReceiveSlow", "updateCellSend", "closed", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLjava/lang/Object;Z)I", "updateCellSendSlow", "updateReceiversCounterIfLower", "value", "updateSendersCounterIfLower", "waitExpandBufferCompletion", "waitExpandBufferCompletion$kotlinx_coroutines_core", "prepareReceiverForSuspension", "prepareSenderForSuspension", "resumeReceiverOnClosedChannel", "resumeSenderOnCancelledChannel", "resumeWaiterOnClosedChannel", "receiver", "tryResumeReceiver", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "tryResumeSender", "BufferedChannelIterator", "SendBroadcast", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannelKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 6 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 7 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$sendImpl$1\n+ 8 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 9 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 10 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3086:1\n273#1,6:3089\n280#1,68:3096\n397#1,18:3187\n244#1:3205\n269#1,10:3206\n280#1,48:3217\n418#1:3265\n334#1,14:3266\n422#1,3:3281\n244#1:3294\n269#1,10:3295\n280#1,68:3306\n244#1:3384\n269#1,10:3385\n280#1,68:3396\n244#1:3468\n269#1,10:3469\n280#1,68:3480\n244#1:3549\n269#1,10:3550\n280#1,68:3561\n909#1,52:3631\n987#1,8:3687\n881#1:3695\n905#1,33:3696\n997#1:3729\n939#1,14:3730\n958#1,3:3745\n1002#1,6:3748\n909#1,52:3762\n987#1,8:3818\n881#1:3826\n905#1,33:3827\n997#1:3860\n939#1,14:3861\n958#1,3:3876\n1002#1,6:3879\n881#1:3894\n905#1,48:3895\n958#1,3:3944\n881#1:3947\n905#1,48:3948\n958#1,3:3997\n244#1:4009\n269#1,10:4010\n280#1,68:4021\n881#1:4090\n905#1,48:4091\n958#1,3:4140\n1#2:3087\n3069#3:3088\n3069#3:3095\n3069#3:3216\n3069#3:3305\n3069#3:3395\n3069#3:3467\n3069#3:3479\n3069#3:3560\n3069#3:3630\n3069#3:3893\n3069#3:4000\n3069#3:4001\n3083#3:4002\n3083#3:4003\n3082#3:4004\n3082#3:4005\n3082#3:4006\n3083#3:4007\n3082#3:4008\n3069#3:4020\n3070#3:4143\n3069#3:4144\n3069#3:4145\n3069#3:4146\n3070#3:4147\n3069#3:4148\n3070#3:4171\n3069#3:4172\n3069#3:4173\n3070#3:4174\n3069#3:4224\n3070#3:4225\n3070#3:4226\n3070#3:4244\n3070#3:4245\n318#4,9:3164\n327#4,2:3181\n336#4,4:3183\n340#4,8:3284\n318#4,9:3375\n327#4,2:3465\n336#4,4:3683\n340#4,8:3754\n336#4,4:3814\n340#4,8:3885\n216#5:3173\n217#5:3176\n216#5:3177\n217#5:3180\n57#6,2:3174\n57#6,2:3178\n57#6,2:3292\n269#7:3280\n269#7:3374\n269#7:3464\n269#7:3548\n269#7:3629\n269#7:4089\n905#8:3744\n905#8:3875\n905#8:3943\n905#8:3996\n905#8:4139\n33#9,11:4149\n33#9,11:4160\n68#10,3:4175\n42#10,8:4178\n68#10,3:4186\n42#10,8:4189\n42#10,8:4197\n68#10,3:4205\n42#10,8:4208\n42#10,8:4216\n766#11:4227\n857#11,2:4228\n2310#11,14:4230\n766#11:4246\n857#11,2:4247\n2310#11,14:4249\n766#11:4263\n857#11,2:4264\n2310#11,14:4266\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n*L\n113#1:3089,6\n113#1:3096,68\n154#1:3187,18\n154#1:3205\n154#1:3206,10\n154#1:3217,48\n154#1:3265\n154#1:3266,14\n154#1:3281,3\n194#1:3294\n194#1:3295,10\n194#1:3306,68\n225#1:3384\n225#1:3385,10\n225#1:3396,68\n356#1:3468\n356#1:3469,10\n356#1:3480,68\n414#1:3549\n414#1:3550,10\n414#1:3561,68\n690#1:3631,52\n719#1:3687,8\n719#1:3695\n719#1:3696,33\n719#1:3729\n719#1:3730,14\n719#1:3745,3\n719#1:3748,6\n755#1:3762,52\n771#1:3818,8\n771#1:3826\n771#1:3827,33\n771#1:3860\n771#1:3861,14\n771#1:3876,3\n771#1:3879,6\n804#1:3894\n804#1:3895,48\n804#1:3944,3\n994#1:3947\n994#1:3948,48\n994#1:3997,3\n1487#1:4009\n1487#1:4010,10\n1487#1:4021,68\n1535#1:4090\n1535#1:4091,48\n1535#1:4140,3\n70#1:3088\n113#1:3095\n154#1:3216\n194#1:3305\n225#1:3395\n278#1:3467\n356#1:3479\n414#1:3560\n629#1:3630\n794#1:3893\n1030#1:4000\n1079#1:4001\n1397#1:4002\n1399#1:4003\n1429#1:4004\n1439#1:4005\n1448#1:4006\n1449#1:4007\n1456#1:4008\n1487#1:4020\n1896#1:4143\n1898#1:4144\n1900#1:4145\n1913#1:4146\n1924#1:4147\n1925#1:4148\n2227#1:4171\n2240#1:4172\n2250#1:4173\n2253#1:4174\n2570#1:4224\n2572#1:4225\n2597#1:4226\n2659#1:4244\n2660#1:4245\n134#1:3164,9\n134#1:3181,2\n153#1:3183,4\n153#1:3284,8\n221#1:3375,9\n221#1:3465,2\n718#1:3683,4\n718#1:3754,8\n769#1:3814,4\n769#1:3885,8\n138#1:3173\n138#1:3176\n141#1:3177\n141#1:3180\n138#1:3174,2\n141#1:3178,2\n183#1:3292,2\n154#1:3280\n194#1:3374\n225#1:3464\n356#1:3548\n414#1:3629\n1487#1:4089\n719#1:3744\n771#1:3875\n804#1:3943\n994#1:3996\n1535#1:4139\n2129#1:4149,11\n2184#1:4160,11\n2392#1:4175,3\n2392#1:4178,8\n2447#1:4186,3\n2447#1:4189,8\n2466#1:4197,8\n2496#1:4205,3\n2496#1:4208,8\n2557#1:4216,8\n2606#1:4227\n2606#1:4228,2\n2607#1:4230,14\n2671#1:4246\n2671#1:4247,2\n2672#1:4249,14\n2712#1:4263\n2712#1:4264,2\n2713#1:4266,14\n*E\n"})
public class BufferedChannel<E>
implements Channel<E> {
    private final int capacity;
    @JvmField
    @Nullable
    public final Function1<E, Unit> onUndeliveredElement;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    @Nullable
    private final Function3<SelectInstance<?>, Object, Object, Function1<Throwable, Unit>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private static final /* synthetic */ AtomicLongFieldUpdater sendersAndCloseStatus$volatile$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater receivers$volatile$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater bufferEnd$volatile$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater completedExpandBuffersAndPauseFlag$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater sendSegment$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater receiveSegment$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater bufferEndSegment$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _closeCause$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater closeHandler$volatile$FU;

    public BufferedChannel(int capacity, @Nullable Function1<? super E, Unit> onUndeliveredElement) {
        Function3 function3;
        ChannelSegment channelSegment;
        ChannelSegment firstSegment;
        this.capacity = capacity;
        this.onUndeliveredElement = onUndeliveredElement;
        if (!(this.capacity >= 0)) {
            boolean bl = false;
            String string = "Invalid channel capacity: " + this.capacity + ", should be >=0";
            throw new IllegalArgumentException(string.toString());
        }
        this.bufferEnd$volatile = BufferedChannelKt.access$initialBufferEnd(this.capacity);
        this.completedExpandBuffersAndPauseFlag$volatile = this.getBufferEndCounter();
        this.sendSegment$volatile = firstSegment = new ChannelSegment(0L, null, this, 3);
        this.receiveSegment$volatile = firstSegment;
        if (this.isRendezvousOrUnlimited()) {
            ChannelSegment channelSegment2 = BufferedChannelKt.access$getNULL_SEGMENT$p();
            channelSegment = channelSegment2;
            Intrinsics.checkNotNull(channelSegment2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        } else {
            channelSegment = firstSegment;
        }
        this.bufferEndSegment$volatile = channelSegment;
        BufferedChannel bufferedChannel = this;
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null) {
            Function1<E, Unit> function12 = function1;
            BufferedChannel bufferedChannel2 = bufferedChannel;
            boolean bl = false;
            function3 = new Function3<SelectInstance<?>, Object, Object, Function1<? super Throwable, ? extends Unit>>(this){
                final /* synthetic */ BufferedChannel<E> this$0;
                {
                    this.this$0 = $receiver;
                    super(3);
                }

                @NotNull
                public final Function1<Throwable, Unit> invoke(@NotNull SelectInstance<?> select, @Nullable Object object, @Nullable Object element) {
                    return new Function1<Throwable, Unit>(element, this.this$0, select){
                        final /* synthetic */ Object $element;
                        final /* synthetic */ BufferedChannel<E> this$0;
                        final /* synthetic */ SelectInstance<?> $select;
                        {
                            this.$element = $element;
                            this.this$0 = $receiver;
                            this.$select = $select;
                            super(1);
                        }

                        public final void invoke(@NotNull Throwable it) {
                            if (this.$element != BufferedChannelKt.getCHANNEL_CLOSED()) {
                                OnUndeliveredElementKt.callUndeliveredElement(this.this$0.onUndeliveredElement, this.$element, this.$select.getContext());
                            }
                        }
                    };
                }
            };
            bufferedChannel = bufferedChannel2;
        } else {
            function3 = null;
        }
        bufferedChannel.onUndeliveredElementReceiveCancellationConstructor = function3;
        this._closeCause$volatile = BufferedChannelKt.access$getNO_CLOSE_CAUSE$p();
    }

    public /* synthetic */ BufferedChannel(int n, Function1 function1, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            function1 = null;
        }
        this(n, function1);
    }

    private final /* synthetic */ long getSendersAndCloseStatus$volatile() {
        return this.sendersAndCloseStatus$volatile;
    }

    private final /* synthetic */ void setSendersAndCloseStatus$volatile(long value) {
        this.sendersAndCloseStatus$volatile = value;
    }

    private final /* synthetic */ long getReceivers$volatile() {
        return this.receivers$volatile;
    }

    private final /* synthetic */ void setReceivers$volatile(long value) {
        this.receivers$volatile = value;
    }

    private final /* synthetic */ long getBufferEnd$volatile() {
        return this.bufferEnd$volatile;
    }

    private final /* synthetic */ void setBufferEnd$volatile(long value) {
        this.bufferEnd$volatile = value;
    }

    public final long getSendersCounter$kotlinx_coroutines_core() {
        long $this$sendersCounter$iv = BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this);
        boolean $i$f$getSendersCounter = false;
        return $this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL;
    }

    public final long getReceiversCounter$kotlinx_coroutines_core() {
        return BufferedChannel.receivers$volatile$FU.get(this);
    }

    private final long getBufferEndCounter() {
        return BufferedChannel.bufferEnd$volatile$FU.get(this);
    }

    private final /* synthetic */ long getCompletedExpandBuffersAndPauseFlag$volatile() {
        return this.completedExpandBuffersAndPauseFlag$volatile;
    }

    private final /* synthetic */ void setCompletedExpandBuffersAndPauseFlag$volatile(long value) {
        this.completedExpandBuffersAndPauseFlag$volatile = value;
    }

    private final boolean isRendezvousOrUnlimited() {
        long it = this.getBufferEndCounter();
        boolean bl = false;
        return it == 0L || it == Long.MAX_VALUE;
    }

    private final /* synthetic */ Object getSendSegment$volatile() {
        return this.sendSegment$volatile;
    }

    private final /* synthetic */ void setSendSegment$volatile(Object value) {
        this.sendSegment$volatile = value;
    }

    private final /* synthetic */ Object getReceiveSegment$volatile() {
        return this.receiveSegment$volatile;
    }

    private final /* synthetic */ void setReceiveSegment$volatile(Object value) {
        this.receiveSegment$volatile = value;
    }

    private final /* synthetic */ Object getBufferEndSegment$volatile() {
        return this.bufferEndSegment$volatile;
    }

    private final /* synthetic */ void setBufferEndSegment$volatile(Object value) {
        this.bufferEndSegment$volatile = value;
    }

    @Override
    @Nullable
    public Object send(E element, @NotNull Continuation<? super Unit> $completion) {
        return BufferedChannel.send$suspendImpl(this, element, $completion);
    }

    /*
     * WARNING - void declaration
     */
    static /* synthetic */ <E> Object send$suspendImpl(BufferedChannel<E> $this, E element, Continuation<? super Unit> $completion) {
        void this_$iv;
        BufferedChannel<E> bufferedChannel = $this;
        Object var4_4 = null;
        boolean $i$f$sendImpl = false;
        ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.getSendSegment$volatile$FU().get(this_$iv);
        block8: while (true) {
            void waiter$iv;
            long sendersAndCloseStatusCur$iv;
            long $this$sendersCounter$iv$iv = sendersAndCloseStatusCur$iv = BufferedChannel.getSendersAndCloseStatus$volatile$FU().getAndIncrement(this_$iv);
            boolean $i$f$getSendersCounter = false;
            long s$iv = $this$sendersCounter$iv$iv & 0xFFFFFFFFFFFFFFFL;
            boolean closed$iv = ((BufferedChannel)this_$iv).isClosedForSend0(sendersAndCloseStatusCur$iv);
            long id$iv = s$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
            int i$iv = (int)(s$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (segment$iv.id != id$iv && ((BufferedChannel)this_$iv).findSegmentSend(id$iv, segment$iv) == null) {
                if (!closed$iv) continue;
                boolean bl = false;
                Object object = super.onClosedSend(element, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                break;
            }
            switch (((BufferedChannel)this_$iv).updateCellSend(segment$iv, i$iv, element, s$iv, waiter$iv, closed$iv)) {
                case 0: {
                    segment$iv.cleanPrev();
                    boolean bl = false;
                    break block8;
                }
                case 1: {
                    boolean bl = false;
                    break block8;
                }
                case 2: {
                    if (closed$iv) {
                        segment$iv.onSlotCleaned();
                        boolean bl = false;
                        Object object = super.onClosedSend(element, $completion);
                        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return object;
                        }
                        break block8;
                    }
                    boolean bl = false;
                    if (!DebugKt.getASSERTIONS_ENABLED()) break block8;
                    boolean bl2 = false;
                    if (!false) {
                        throw new AssertionError();
                    }
                    break block8;
                }
                case 4: {
                    if (s$iv < this_$iv.getReceiversCounter$kotlinx_coroutines_core()) {
                        segment$iv.cleanPrev();
                    }
                    boolean bl = false;
                    Object object = super.onClosedSend(element, $completion);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    break block8;
                }
                case 5: {
                    segment$iv.cleanPrev();
                    continue block8;
                }
                case 3: {
                    void s;
                    void elem;
                    void i2;
                    long l = s$iv;
                    E bl = element;
                    int n = i$iv;
                    ChannelSegment segm = segment$iv;
                    boolean bl3 = false;
                    Object object = super.sendOnNoWaiterSuspend(segm, (int)i2, elem, (long)s, $completion);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    break block8;
                }
                default: {
                    continue block8;
                }
            }
            break;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private final Object onClosedSend(E element, Continuation<? super Unit> $completion) {
        boolean $i$f$suspendCancellableCoroutine = false;
        Continuation<? super Unit> uCont$iv = $completion;
        boolean bl = false;
        CancellableContinuationImpl<? super Unit> cancellable$iv = new CancellableContinuationImpl<Unit>(IntrinsicsKt.intercepted(uCont$iv), 1);
        cancellable$iv.initCancellability();
        CancellableContinuation continuation = cancellable$iv;
        boolean bl2 = false;
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null && (function1 = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(function1, element, null, 2, null)) != null) {
            Function1<E, Unit> it = function1;
            boolean bl3 = false;
            ExceptionsKt.addSuppressed((Throwable)((Object)it), this.getSendException());
            Continuation $this$resumeWithStackTrace$iv = continuation;
            boolean $i$f$resumeWithStackTrace = false;
            boolean $i$f$recoverStackTrace = false;
            $this$resumeWithStackTrace$iv.resumeWith(Result.constructor-impl(ResultKt.createFailure(!DebugKt.getRECOVER_STACK_TRACES() || !($this$resumeWithStackTrace$iv instanceof CoroutineStackFrame) ? (Throwable)((Object)it) : StackTraceRecoveryKt.access$recoverFromStackFrame((Throwable)((Object)it), (CoroutineStackFrame)((Object)$this$resumeWithStackTrace$iv)))));
        } else {
            void $this$resumeWithStackTrace$iv;
            Continuation continuation2 = continuation;
            Throwable exception$iv = this.getSendException();
            boolean $i$f$resumeWithStackTrace = false;
            boolean $i$f$recoverStackTrace = false;
            $this$resumeWithStackTrace$iv.resumeWith(Result.constructor-impl(ResultKt.createFailure(!DebugKt.getRECOVER_STACK_TRACES() || !($this$resumeWithStackTrace$iv instanceof CoroutineStackFrame) ? exception$iv : StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv, (CoroutineStackFrame)$this$resumeWithStackTrace$iv))));
        }
        Object object = cancellable$iv.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object sendOnNoWaiterSuspend(ChannelSegment<E> segment, int index, E element, long s, Continuation<? super Unit> $completion) {
        boolean $i$f$suspendCancellableCoroutineReusable = false;
        Continuation<? super Unit> uCont$iv = $completion;
        boolean bl = false;
        CancellableContinuationImpl<? super Unit> cancellable$iv = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(uCont$iv));
        try {
            CancellableContinuationImpl<? super Unit> cont = cancellable$iv;
            boolean bl2 = false;
            BufferedChannel this_$iv = this;
            boolean $i$f$sendImplOnNoWaiter = false;
            block1 : switch (this_$iv.updateCellSend(segment, index, element, s, cont, false)) {
                case 0: {
                    segment.cleanPrev();
                    boolean bl3 = false;
                    ((Continuation)cont).resumeWith(Result.constructor-impl(Unit.INSTANCE));
                    break;
                }
                case 1: {
                    boolean bl4 = false;
                    ((Continuation)cont).resumeWith(Result.constructor-impl(Unit.INSTANCE));
                    break;
                }
                case 2: {
                    this_$iv.prepareSenderForSuspension(cont, segment, index);
                    break;
                }
                case 4: {
                    if (s < this_$iv.getReceiversCounter$kotlinx_coroutines_core()) {
                        segment.cleanPrev();
                    }
                    boolean bl5 = false;
                    this.onClosedSendOnNoWaiterSuspend(element, cont);
                    break;
                }
                case 5: {
                    segment.cleanPrev();
                    boolean $i$f$sendImpl = false;
                    ChannelSegment segment$iv$iv = (ChannelSegment)BufferedChannel.getSendSegment$volatile$FU().get(this_$iv);
                    block17: while (true) {
                        long sendersAndCloseStatusCur$iv$iv;
                        long $this$sendersCounter$iv$iv$iv = sendersAndCloseStatusCur$iv$iv = BufferedChannel.getSendersAndCloseStatus$volatile$FU().getAndIncrement(this_$iv);
                        boolean $i$f$getSendersCounter = false;
                        long s$iv$iv = $this$sendersCounter$iv$iv$iv & 0xFFFFFFFFFFFFFFFL;
                        boolean closed$iv$iv = this_$iv.isClosedForSend0(sendersAndCloseStatusCur$iv$iv);
                        long id$iv$iv = s$iv$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
                        int i$iv$iv = (int)(s$iv$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
                        if (segment$iv$iv.id != id$iv$iv && this_$iv.findSegmentSend(id$iv$iv, segment$iv$iv) == null) {
                            if (!closed$iv$iv) continue;
                            boolean bl6 = false;
                            this.onClosedSendOnNoWaiterSuspend(element, cont);
                            break block1;
                        }
                        switch (this_$iv.updateCellSend(segment$iv$iv, i$iv$iv, element, s$iv$iv, cont, closed$iv$iv)) {
                            case 0: {
                                segment$iv$iv.cleanPrev();
                                boolean bl7 = false;
                                ((Continuation)cont).resumeWith(Result.constructor-impl(Unit.INSTANCE));
                                break block1;
                            }
                            case 1: {
                                boolean bl8 = false;
                                ((Continuation)cont).resumeWith(Result.constructor-impl(Unit.INSTANCE));
                                break block1;
                            }
                            case 2: {
                                if (closed$iv$iv) {
                                    segment$iv$iv.onSlotCleaned();
                                    boolean bl9 = false;
                                    this.onClosedSendOnNoWaiterSuspend(element, cont);
                                    break block1;
                                }
                                Waiter waiter = (Waiter)cont instanceof Waiter ? (Waiter)cont : null;
                                if (waiter != null) {
                                    this_$iv.prepareSenderForSuspension(waiter, segment$iv$iv, i$iv$iv);
                                }
                                boolean bl10 = false;
                                break block1;
                            }
                            case 4: {
                                if (s$iv$iv < this_$iv.getReceiversCounter$kotlinx_coroutines_core()) {
                                    segment$iv$iv.cleanPrev();
                                }
                                boolean bl11 = false;
                                this.onClosedSendOnNoWaiterSuspend(element, cont);
                                break block1;
                            }
                            case 5: {
                                segment$iv$iv.cleanPrev();
                                continue block17;
                            }
                            case 3: {
                                E e2 = element;
                                int n = i$iv$iv;
                                ChannelSegment channelSegment = segment$iv$iv;
                                boolean bl12 = false;
                                throw new IllegalStateException("unexpected".toString());
                            }
                        }
                    }
                }
                default: {
                    throw new IllegalStateException("unexpected".toString());
                }
            }
        }
        catch (Throwable e$iv) {
            cancellable$iv.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw e$iv;
        }
        Object object = cancellable$iv.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final void prepareSenderForSuspension(Waiter $this$prepareSenderForSuspension, ChannelSegment<E> segment, int index) {
        $this$prepareSenderForSuspension.invokeOnCancellation((Segment)segment, index + BufferedChannelKt.SEGMENT_SIZE);
    }

    private final void onClosedSendOnNoWaiterSuspend(E element, CancellableContinuation<? super Unit> cont) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElementKt.callUndeliveredElement(function1, element, cont.getContext());
        }
        Continuation continuation = cont;
        Throwable exception$iv = this.getSendException();
        boolean $i$f$recoverStackTrace = false;
        Throwable throwable = !DebugKt.getRECOVER_STACK_TRACES() || !((Continuation)cont instanceof CoroutineStackFrame) ? exception$iv : StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv, (CoroutineStackFrame)((Object)cont));
        continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(throwable)));
    }

    @Override
    @NotNull
    public Object trySend-JP2dKIU(E element) {
        Object object;
        if (this.shouldSendSuspend(BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this))) {
            return ChannelResult.Companion.failure-PtdJZtk();
        }
        Symbol waiter$iv = BufferedChannelKt.access$getINTERRUPTED_SEND$p();
        boolean $i$f$sendImpl = false;
        ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.getSendSegment$volatile$FU().get(this);
        block8: while (true) {
            long sendersAndCloseStatusCur$iv;
            long $this$sendersCounter$iv$iv = sendersAndCloseStatusCur$iv = BufferedChannel.getSendersAndCloseStatus$volatile$FU().getAndIncrement(this);
            boolean $i$f$getSendersCounter = false;
            long s$iv = $this$sendersCounter$iv$iv & 0xFFFFFFFFFFFFFFFL;
            boolean closed$iv = this.isClosedForSend0(sendersAndCloseStatusCur$iv);
            long id$iv = s$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
            int i$iv = (int)(s$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (segment$iv.id != id$iv && this.findSegmentSend(id$iv, segment$iv) == null) {
                if (!closed$iv) continue;
                boolean bl = false;
                object = ChannelResult.Companion.closed-JP2dKIU(this.getSendException());
                break;
            }
            switch (this.updateCellSend(segment$iv, i$iv, element, s$iv, waiter$iv, closed$iv)) {
                case 0: {
                    segment$iv.cleanPrev();
                    boolean bl = false;
                    object = ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
                    break block8;
                }
                case 1: {
                    boolean bl = false;
                    object = ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
                    break block8;
                }
                case 2: {
                    if (closed$iv) {
                        segment$iv.onSlotCleaned();
                        boolean bl = false;
                        object = ChannelResult.Companion.closed-JP2dKIU(this.getSendException());
                        break block8;
                    }
                    Waiter waiter = waiter$iv instanceof Waiter ? (Waiter)((Object)waiter$iv) : null;
                    if (waiter != null) {
                        this.prepareSenderForSuspension(waiter, segment$iv, i$iv);
                    }
                    ChannelSegment segm = segment$iv;
                    boolean bl = false;
                    segm.onSlotCleaned();
                    object = ChannelResult.Companion.failure-PtdJZtk();
                    break block8;
                }
                case 4: {
                    if (s$iv < this.getReceiversCounter$kotlinx_coroutines_core()) {
                        segment$iv.cleanPrev();
                    }
                    boolean bl = false;
                    object = ChannelResult.Companion.closed-JP2dKIU(this.getSendException());
                    break block8;
                }
                case 5: {
                    segment$iv.cleanPrev();
                    continue block8;
                }
                case 3: {
                    E e2 = element;
                    int n = i$iv;
                    ChannelSegment channelSegment = segment$iv;
                    boolean bl = false;
                    throw new IllegalStateException("unexpected".toString());
                }
                default: {
                    continue block8;
                }
            }
            break;
        }
        return object;
    }

    @Nullable
    public Object sendBroadcast$kotlinx_coroutines_core(E element, @NotNull Continuation<? super Boolean> $completion) {
        return BufferedChannel.sendBroadcast$suspendImpl(this, element, $completion);
    }

    /*
     * WARNING - void declaration
     */
    static /* synthetic */ <E> Object sendBroadcast$suspendImpl(BufferedChannel<E> $this, E element, Continuation<? super Boolean> $completion) {
        boolean $i$f$suspendCancellableCoroutine = false;
        Continuation<? super Boolean> uCont$iv = $completion;
        boolean bl = false;
        CancellableContinuationImpl<? super Boolean> cancellable$iv = new CancellableContinuationImpl<Boolean>(IntrinsicsKt.intercepted(uCont$iv), 1);
        cancellable$iv.initCancellability();
        CancellableContinuation cont = cancellable$iv;
        boolean bl2 = false;
        if (!($this.onUndeliveredElement == null)) {
            boolean bl3 = false;
            String string = "the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`";
            throw new IllegalStateException(string.toString());
        }
        SendBroadcast sendBroadcast = new SendBroadcast(cont);
        boolean $i$f$sendImpl = false;
        ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.getSendSegment$volatile$FU().get($this);
        block8: while (true) {
            void waiter$iv;
            long sendersAndCloseStatusCur$iv;
            long $this$sendersCounter$iv$iv = sendersAndCloseStatusCur$iv = BufferedChannel.getSendersAndCloseStatus$volatile$FU().getAndIncrement($this);
            boolean $i$f$getSendersCounter = false;
            long s$iv = $this$sendersCounter$iv$iv & 0xFFFFFFFFFFFFFFFL;
            boolean closed$iv = ((BufferedChannel)$this).isClosedForSend0(sendersAndCloseStatusCur$iv);
            long id$iv = s$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
            int i$iv = (int)(s$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (segment$iv.id != id$iv && ((BufferedChannel)$this).findSegmentSend(id$iv, segment$iv) == null) {
                if (!closed$iv) continue;
                boolean bl4 = false;
                ((Continuation)cont).resumeWith(Result.constructor-impl(Boxing.boxBoolean(false)));
                break;
            }
            switch (((BufferedChannel)$this).updateCellSend(segment$iv, i$iv, element, s$iv, waiter$iv, closed$iv)) {
                case 0: {
                    segment$iv.cleanPrev();
                    boolean bl5 = false;
                    ((Continuation)cont).resumeWith(Result.constructor-impl(Boxing.boxBoolean(true)));
                    break block8;
                }
                case 1: {
                    boolean bl6 = false;
                    ((Continuation)cont).resumeWith(Result.constructor-impl(Boxing.boxBoolean(true)));
                    break block8;
                }
                case 2: {
                    if (closed$iv) {
                        segment$iv.onSlotCleaned();
                        boolean bl7 = false;
                        ((Continuation)cont).resumeWith(Result.constructor-impl(Boxing.boxBoolean(false)));
                        break block8;
                    }
                    Waiter waiter = waiter$iv instanceof Waiter ? (Waiter)waiter$iv : null;
                    if (waiter != null) {
                        ((BufferedChannel)$this).prepareSenderForSuspension(waiter, segment$iv, i$iv);
                    }
                    boolean bl8 = false;
                    break block8;
                }
                case 4: {
                    if (s$iv < $this.getReceiversCounter$kotlinx_coroutines_core()) {
                        segment$iv.cleanPrev();
                    }
                    boolean bl9 = false;
                    ((Continuation)cont).resumeWith(Result.constructor-impl(Boxing.boxBoolean(false)));
                    break block8;
                }
                case 5: {
                    segment$iv.cleanPrev();
                    break;
                }
                case 3: {
                    E e2 = element;
                    int n = i$iv;
                    ChannelSegment channelSegment = segment$iv;
                    boolean bl10 = false;
                    throw new IllegalStateException("unexpected".toString());
                }
            }
        }
        Object object = cancellable$iv.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return object;
    }

    private final <R> R sendImpl(E element, Object waiter, Function0<? extends R> onRendezvousOrBuffered, Function2<? super ChannelSegment<E>, ? super Integer, ? extends R> onSuspend, Function0<? extends R> onClosed, Function4<? super ChannelSegment<E>, ? super Integer, ? super E, ? super Long, ? extends R> onNoWaiterSuspend) {
        boolean $i$f$sendImpl = false;
        ChannelSegment segment = (ChannelSegment)BufferedChannel.getSendSegment$volatile$FU().get(this);
        block8: while (true) {
            long sendersAndCloseStatusCur;
            long $this$sendersCounter$iv = sendersAndCloseStatusCur = BufferedChannel.getSendersAndCloseStatus$volatile$FU().getAndIncrement(this);
            boolean $i$f$getSendersCounter = false;
            long s = $this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL;
            boolean closed = this.isClosedForSend0(sendersAndCloseStatusCur);
            long id = s / (long)BufferedChannelKt.SEGMENT_SIZE;
            int i2 = (int)(s % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (segment.id != id && this.findSegmentSend(id, segment) == null) {
                if (!closed) continue;
                return onClosed.invoke();
            }
            switch (this.updateCellSend(segment, i2, element, s, waiter, closed)) {
                case 0: {
                    segment.cleanPrev();
                    return onRendezvousOrBuffered.invoke();
                }
                case 1: {
                    return onRendezvousOrBuffered.invoke();
                }
                case 2: {
                    if (closed) {
                        segment.onSlotCleaned();
                        return onClosed.invoke();
                    }
                    Waiter waiter2 = waiter instanceof Waiter ? (Waiter)waiter : null;
                    if (waiter2 != null) {
                        this.prepareSenderForSuspension(waiter2, segment, i2);
                    }
                    return onSuspend.invoke(segment, i2);
                }
                case 4: {
                    if (s < this.getReceiversCounter$kotlinx_coroutines_core()) {
                        segment.cleanPrev();
                    }
                    return onClosed.invoke();
                }
                case 5: {
                    segment.cleanPrev();
                    continue block8;
                }
                case 3: {
                    return onNoWaiterSuspend.invoke(segment, i2, element, s);
                }
            }
        }
    }

    static /* synthetic */ Object sendImpl$default(BufferedChannel $this, Object element, Object waiter, Function0 onRendezvousOrBuffered, Function2 onSuspend, Function0 onClosed, Function4 onNoWaiterSuspend, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendImpl");
        }
        if ((n & 0x20) != 0) {
            onNoWaiterSuspend = sendImpl.1.INSTANCE;
        }
        boolean $i$f$sendImpl = false;
        ChannelSegment segment = (ChannelSegment)BufferedChannel.getSendSegment$volatile$FU().get($this);
        block8: while (true) {
            long sendersAndCloseStatusCur;
            long $this$sendersCounter$iv = sendersAndCloseStatusCur = BufferedChannel.getSendersAndCloseStatus$volatile$FU().getAndIncrement($this);
            boolean $i$f$getSendersCounter = false;
            long s = $this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL;
            boolean closed = $this.isClosedForSend0(sendersAndCloseStatusCur);
            long id = s / (long)BufferedChannelKt.SEGMENT_SIZE;
            int i2 = (int)(s % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (segment.id != id && $this.findSegmentSend(id, segment) == null) {
                if (!closed) continue;
                return onClosed.invoke();
            }
            switch ($this.updateCellSend(segment, i2, element, s, waiter, closed)) {
                case 0: {
                    segment.cleanPrev();
                    return onRendezvousOrBuffered.invoke();
                }
                case 1: {
                    return onRendezvousOrBuffered.invoke();
                }
                case 2: {
                    if (closed) {
                        segment.onSlotCleaned();
                        return onClosed.invoke();
                    }
                    Waiter waiter2 = waiter instanceof Waiter ? (Waiter)waiter : null;
                    if (waiter2 != null) {
                        $this.prepareSenderForSuspension(waiter2, segment, i2);
                    }
                    return onSuspend.invoke(segment, i2);
                }
                case 4: {
                    if (s < $this.getReceiversCounter$kotlinx_coroutines_core()) {
                        segment.cleanPrev();
                    }
                    return onClosed.invoke();
                }
                case 5: {
                    segment.cleanPrev();
                    continue block8;
                }
                case 3: {
                    return onNoWaiterSuspend.invoke(segment, i2, element, s);
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    protected final Object trySendDropOldest-JP2dKIU(E element) {
        Symbol waiter$iv = BufferedChannelKt.BUFFERED;
        boolean $i$f$sendImpl = false;
        ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.getSendSegment$volatile$FU().get(this);
        block8: while (true) {
            long sendersAndCloseStatusCur$iv;
            long $this$sendersCounter$iv$iv = sendersAndCloseStatusCur$iv = BufferedChannel.getSendersAndCloseStatus$volatile$FU().getAndIncrement(this);
            boolean $i$f$getSendersCounter = false;
            long s$iv = $this$sendersCounter$iv$iv & 0xFFFFFFFFFFFFFFFL;
            boolean closed$iv = this.isClosedForSend0(sendersAndCloseStatusCur$iv);
            long id$iv = s$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
            int i$iv = (int)(s$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (segment$iv.id != id$iv && this.findSegmentSend(id$iv, segment$iv) == null) {
                if (!closed$iv) continue;
                boolean bl = false;
                return ChannelResult.Companion.closed-JP2dKIU(this.getSendException());
            }
            switch (this.updateCellSend(segment$iv, i$iv, element, s$iv, waiter$iv, closed$iv)) {
                case 0: {
                    segment$iv.cleanPrev();
                    boolean bl = false;
                    return ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
                }
                case 1: {
                    boolean bl = false;
                    return ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
                }
                case 2: {
                    void i2;
                    if (closed$iv) {
                        segment$iv.onSlotCleaned();
                        boolean bl = false;
                        return ChannelResult.Companion.closed-JP2dKIU(this.getSendException());
                    }
                    Waiter waiter = waiter$iv instanceof Waiter ? (Waiter)((Object)waiter$iv) : null;
                    if (waiter != null) {
                        this.prepareSenderForSuspension(waiter, segment$iv, i$iv);
                    }
                    int n = i$iv;
                    ChannelSegment segm = segment$iv;
                    boolean bl = false;
                    this.dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(segm.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)i2);
                    return ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
                }
                case 4: {
                    if (s$iv < this.getReceiversCounter$kotlinx_coroutines_core()) {
                        segment$iv.cleanPrev();
                    }
                    boolean bl = false;
                    return ChannelResult.Companion.closed-JP2dKIU(this.getSendException());
                }
                case 5: {
                    segment$iv.cleanPrev();
                    continue block8;
                }
                case 3: {
                    E e2 = element;
                    int n = i$iv;
                    ChannelSegment channelSegment = segment$iv;
                    boolean bl = false;
                    throw new IllegalStateException("unexpected".toString());
                }
            }
        }
    }

    private final void sendImplOnNoWaiter(ChannelSegment<E> segment, int index, E element, long s, Waiter waiter, Function0<Unit> onRendezvousOrBuffered, Function0<Unit> onClosed) {
        boolean $i$f$sendImplOnNoWaiter = false;
        switch (this.updateCellSend(segment, index, element, s, waiter, false)) {
            case 0: {
                segment.cleanPrev();
                onRendezvousOrBuffered.invoke();
                break;
            }
            case 1: {
                onRendezvousOrBuffered.invoke();
                break;
            }
            case 2: {
                this.prepareSenderForSuspension(waiter, segment, index);
                break;
            }
            case 4: {
                if (s < this.getReceiversCounter$kotlinx_coroutines_core()) {
                    segment.cleanPrev();
                }
                onClosed.invoke();
                break;
            }
            case 5: {
                segment.cleanPrev();
                boolean $i$f$sendImpl = false;
                ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.getSendSegment$volatile$FU().get(this);
                block15: while (true) {
                    Unit unit;
                    long sendersAndCloseStatusCur$iv;
                    long $this$sendersCounter$iv$iv = sendersAndCloseStatusCur$iv = BufferedChannel.getSendersAndCloseStatus$volatile$FU().getAndIncrement(this);
                    boolean $i$f$getSendersCounter = false;
                    long s$iv = $this$sendersCounter$iv$iv & 0xFFFFFFFFFFFFFFFL;
                    boolean closed$iv = this.isClosedForSend0(sendersAndCloseStatusCur$iv);
                    long id$iv = s$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
                    int i$iv = (int)(s$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
                    if (segment$iv.id != id$iv && this.findSegmentSend(id$iv, segment$iv) == null) {
                        if (!closed$iv) continue;
                        unit = onClosed.invoke();
                        break;
                    }
                    switch (this.updateCellSend(segment$iv, i$iv, element, s$iv, waiter, closed$iv)) {
                        case 0: {
                            segment$iv.cleanPrev();
                            unit = onRendezvousOrBuffered.invoke();
                            break block15;
                        }
                        case 1: {
                            unit = onRendezvousOrBuffered.invoke();
                            break block15;
                        }
                        case 2: {
                            if (closed$iv) {
                                segment$iv.onSlotCleaned();
                                unit = onClosed.invoke();
                                break block15;
                            }
                            Waiter waiter2 = waiter instanceof Waiter ? waiter : null;
                            if (waiter2 != null) {
                                this.prepareSenderForSuspension(waiter2, segment$iv, i$iv);
                            }
                            boolean bl = false;
                            unit = Unit.INSTANCE;
                            break block15;
                        }
                        case 4: {
                            if (s$iv < this.getReceiversCounter$kotlinx_coroutines_core()) {
                                segment$iv.cleanPrev();
                            }
                            unit = onClosed.invoke();
                            break block15;
                        }
                        case 5: {
                            segment$iv.cleanPrev();
                            continue block15;
                        }
                        case 3: {
                            E e2 = element;
                            int n = i$iv;
                            ChannelSegment channelSegment = segment$iv;
                            boolean bl = false;
                            throw new IllegalStateException("unexpected".toString());
                        }
                        default: {
                            continue block15;
                        }
                    }
                    break;
                }
                break;
            }
            default: {
                throw new IllegalStateException("unexpected".toString());
            }
        }
    }

    private final int updateCellSend(ChannelSegment<E> segment, int index, E element, long s, Object waiter, boolean closed) {
        segment.storeElement$kotlinx_coroutines_core(index, element);
        if (closed) {
            return this.updateCellSendSlow(segment, index, element, s, waiter, closed);
        }
        Object state = segment.getState$kotlinx_coroutines_core(index);
        if (state == null) {
            if (this.bufferOrRendezvousSend(s)) {
                if (segment.casState$kotlinx_coroutines_core(index, null, BufferedChannelKt.BUFFERED)) {
                    return 1;
                }
            } else {
                if (waiter == null) {
                    return 3;
                }
                if (segment.casState$kotlinx_coroutines_core(index, null, waiter)) {
                    return 2;
                }
            }
        } else if (state instanceof Waiter) {
            int n;
            segment.cleanElement$kotlinx_coroutines_core(index);
            if (this.tryResumeReceiver(state, element)) {
                segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.access$getDONE_RCV$p());
                this.onReceiveDequeued();
                n = 0;
            } else {
                if (segment.getAndSetState$kotlinx_coroutines_core(index, BufferedChannelKt.access$getINTERRUPTED_RCV$p()) != BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
                    segment.onCancelledRequest(index, true);
                }
                n = 5;
            }
            return n;
        }
        return this.updateCellSendSlow(segment, index, element, s, waiter, closed);
    }

    private final int updateCellSendSlow(ChannelSegment<E> segment, int index, E element, long s, Object waiter, boolean closed) {
        int n;
        Object receiver;
        Object state;
        block13: {
            while (true) {
                state = segment.getState$kotlinx_coroutines_core(index);
                if (state == null) {
                    if (this.bufferOrRendezvousSend(s) && !closed) {
                        if (!segment.casState$kotlinx_coroutines_core(index, null, BufferedChannelKt.BUFFERED)) continue;
                        return 1;
                    }
                    if (closed) {
                        if (!segment.casState$kotlinx_coroutines_core(index, null, BufferedChannelKt.access$getINTERRUPTED_SEND$p())) continue;
                        segment.onCancelledRequest(index, false);
                        return 4;
                    }
                    if (waiter == null) {
                        return 3;
                    }
                    if (!segment.casState$kotlinx_coroutines_core(index, null, waiter)) continue;
                    return 2;
                }
                if (state != BufferedChannelKt.access$getIN_BUFFER$p()) break block13;
                if (segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.BUFFERED)) break;
            }
            return 1;
        }
        if (state == BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
            segment.cleanElement$kotlinx_coroutines_core(index);
            return 5;
        }
        if (state == BufferedChannelKt.access$getPOISONED$p()) {
            segment.cleanElement$kotlinx_coroutines_core(index);
            return 5;
        }
        if (state == BufferedChannelKt.getCHANNEL_CLOSED()) {
            segment.cleanElement$kotlinx_coroutines_core(index);
            this.completeCloseOrCancel();
            return 4;
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl = false;
            if (!(state instanceof Waiter || state instanceof WaiterEB)) {
                throw new AssertionError();
            }
        }
        segment.cleanElement$kotlinx_coroutines_core(index);
        Object object = receiver = state instanceof WaiterEB ? ((WaiterEB)state).waiter : state;
        if (this.tryResumeReceiver(receiver, element)) {
            segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.access$getDONE_RCV$p());
            this.onReceiveDequeued();
            n = 0;
        } else {
            if (segment.getAndSetState$kotlinx_coroutines_core(index, BufferedChannelKt.access$getINTERRUPTED_RCV$p()) != BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
                segment.onCancelledRequest(index, true);
            }
            n = 5;
        }
        return n;
    }

    private final boolean shouldSendSuspend(long curSendersAndCloseStatus) {
        if (this.isClosedForSend0(curSendersAndCloseStatus)) {
            return false;
        }
        long $this$sendersCounter$iv = curSendersAndCloseStatus;
        boolean $i$f$getSendersCounter = false;
        return !this.bufferOrRendezvousSend($this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL);
    }

    private final boolean bufferOrRendezvousSend(long curSenders) {
        return curSenders < this.getBufferEndCounter() || curSenders < this.getReceiversCounter$kotlinx_coroutines_core() + (long)this.capacity;
    }

    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
        return this.shouldSendSuspend(BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this));
    }

    private final boolean tryResumeReceiver(Object $this$tryResumeReceiver, E element) {
        boolean bl;
        Object object = $this$tryResumeReceiver;
        if (object instanceof SelectInstance) {
            bl = ((SelectInstance)$this$tryResumeReceiver).trySelect(this, element);
        } else if (object instanceof ReceiveCatching) {
            Intrinsics.checkNotNull($this$tryResumeReceiver, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            ReceiveCatching cfr_ignored_0 = (ReceiveCatching)$this$tryResumeReceiver;
            Function1<E, Unit> function1 = this.onUndeliveredElement;
            bl = BufferedChannelKt.access$tryResume0(((ReceiveCatching)$this$tryResumeReceiver).cont, ChannelResult.box-impl(ChannelResult.Companion.success-JP2dKIU(element)), function1 != null ? OnUndeliveredElementKt.bindCancellationFun(function1, element, ((ReceiveCatching)$this$tryResumeReceiver).cont.getContext()) : null);
        } else if (object instanceof BufferedChannelIterator) {
            Intrinsics.checkNotNull($this$tryResumeReceiver, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            BufferedChannelIterator cfr_ignored_1 = (BufferedChannelIterator)$this$tryResumeReceiver;
            bl = ((BufferedChannelIterator)$this$tryResumeReceiver).tryResumeHasNext(element);
        } else if (object instanceof CancellableContinuation) {
            Intrinsics.checkNotNull($this$tryResumeReceiver, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            CancellableContinuation cfr_ignored_2 = (CancellableContinuation)$this$tryResumeReceiver;
            Function1<E, Unit> function1 = this.onUndeliveredElement;
            bl = BufferedChannelKt.access$tryResume0((CancellableContinuation)$this$tryResumeReceiver, element, function1 != null ? OnUndeliveredElementKt.bindCancellationFun(function1, element, ((CancellableContinuation)$this$tryResumeReceiver).getContext()) : null);
        } else {
            throw new IllegalStateException(("Unexpected receiver type: " + $this$tryResumeReceiver).toString());
        }
        return bl;
    }

    protected void onReceiveEnqueued() {
    }

    protected void onReceiveDequeued() {
    }

    @Override
    @Nullable
    public Object receive(@NotNull Continuation<? super E> $completion) {
        return BufferedChannel.receive$suspendImpl(this, $completion);
    }

    /*
     * WARNING - void declaration
     */
    static /* synthetic */ <E> Object receive$suspendImpl(BufferedChannel<E> $this, Continuation<? super E> $completion) {
        void r;
        void i2;
        Object updCellResult$iv;
        int i$iv;
        long r$iv;
        void this_$iv;
        BufferedChannel<E> bufferedChannel = $this;
        Object waiter$iv = null;
        boolean $i$f$receiveImpl = false;
        ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.getReceiveSegment$volatile$FU().get(this_$iv);
        while (true) {
            if (this_$iv.isClosedForReceive()) {
                boolean bl = false;
                throw StackTraceRecoveryKt.recoverStackTrace(super.getReceiveException());
            }
            r$iv = BufferedChannel.getReceivers$volatile$FU().getAndIncrement(this_$iv);
            long id$iv = r$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
            i$iv = (int)(r$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (segment$iv.id != id$iv && ((BufferedChannel)this_$iv).findSegmentReceive(id$iv, segment$iv) == null) continue;
            updCellResult$iv = ((BufferedChannel)this_$iv).updateCellReceive(segment$iv, i$iv, r$iv, waiter$iv);
            if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND$p()) {
                boolean bl = false;
                throw new IllegalStateException("unexpected".toString());
            }
            if (updCellResult$iv != BufferedChannelKt.access$getFAILED$p()) break;
            if (r$iv >= this_$iv.getSendersCounter$kotlinx_coroutines_core()) continue;
            segment$iv.cleanPrev();
        }
        if (updCellResult$iv != BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
            segment$iv.cleanPrev();
            Object element = updCellResult$iv;
            boolean bl = false;
            return element;
        }
        long l = r$iv;
        int n = i$iv;
        ChannelSegment segm = segment$iv;
        boolean bl = false;
        return super.receiveOnNoWaiterSuspend(segm, (int)i2, (long)r, $completion);
    }

    private final Object receiveOnNoWaiterSuspend(ChannelSegment<E> segment, int index, long r, Continuation<? super E> $completion) {
        CancellableContinuationImpl<E> cancellable$iv;
        block11: {
            boolean $i$f$suspendCancellableCoroutineReusable = false;
            Continuation<? super E> uCont$iv = $completion;
            boolean bl = false;
            cancellable$iv = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(uCont$iv));
            try {
                CancellableContinuationImpl<E> cont = cancellable$iv;
                boolean bl2 = false;
                BufferedChannel this_$iv = this;
                boolean $i$f$receiveImplOnNoWaiter = false;
                Object updCellResult$iv = this_$iv.updateCellReceive(segment, index, r, cont);
                if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND$p()) {
                    this_$iv.prepareReceiverForSuspension(cont, segment, index);
                    break block11;
                }
                if (updCellResult$iv == BufferedChannelKt.access$getFAILED$p()) {
                    Object updCellResult$iv$iv;
                    int i$iv$iv;
                    if (r < this_$iv.getSendersCounter$kotlinx_coroutines_core()) {
                        segment.cleanPrev();
                    }
                    boolean $i$f$receiveImpl = false;
                    ChannelSegment segment$iv$iv = (ChannelSegment)BufferedChannel.getReceiveSegment$volatile$FU().get(this_$iv);
                    while (true) {
                        if (this_$iv.isClosedForReceive()) {
                            boolean bl3 = false;
                            this.onClosedReceiveOnNoWaiterSuspend(cont);
                            break block11;
                        }
                        long r$iv$iv = BufferedChannel.getReceivers$volatile$FU().getAndIncrement(this_$iv);
                        long id$iv$iv = r$iv$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
                        i$iv$iv = (int)(r$iv$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
                        if (segment$iv$iv.id != id$iv$iv && this_$iv.findSegmentReceive(id$iv$iv, segment$iv$iv) == null) continue;
                        updCellResult$iv$iv = this_$iv.updateCellReceive(segment$iv$iv, i$iv$iv, r$iv$iv, cont);
                        if (updCellResult$iv$iv == BufferedChannelKt.access$getSUSPEND$p()) {
                            Waiter waiter = (Waiter)cont instanceof Waiter ? (Waiter)cont : null;
                            if (waiter != null) {
                                this_$iv.prepareReceiverForSuspension(waiter, segment$iv$iv, i$iv$iv);
                            }
                            boolean bl4 = false;
                            break block11;
                        }
                        if (updCellResult$iv$iv != BufferedChannelKt.access$getFAILED$p()) break;
                        if (r$iv$iv >= this_$iv.getSendersCounter$kotlinx_coroutines_core()) continue;
                        segment$iv$iv.cleanPrev();
                    }
                    if (updCellResult$iv$iv == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                        int n = i$iv$iv;
                        ChannelSegment channelSegment = segment$iv$iv;
                        boolean bl5 = false;
                        throw new IllegalStateException("unexpected".toString());
                    }
                    segment$iv$iv.cleanPrev();
                    Object element = updCellResult$iv$iv;
                    boolean bl6 = false;
                    Function1<E, Unit> function1 = this.onUndeliveredElement;
                    Function1<Throwable, Unit> onCancellation = function1 != null ? OnUndeliveredElementKt.bindCancellationFun(function1, element, cont.getContext()) : null;
                    cont.resume(element, onCancellation);
                    break block11;
                }
                segment.cleanPrev();
                Object element = updCellResult$iv;
                boolean bl7 = false;
                Function1<E, Unit> function1 = this.onUndeliveredElement;
                Function1<Throwable, Unit> onCancellation = function1 != null ? OnUndeliveredElementKt.bindCancellationFun(function1, element, cont.getContext()) : null;
                cont.resume(element, onCancellation);
            }
            catch (Throwable e$iv) {
                cancellable$iv.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                throw e$iv;
            }
        }
        Object object = cancellable$iv.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return object;
    }

    private final void prepareReceiverForSuspension(Waiter $this$prepareReceiverForSuspension, ChannelSegment<E> segment, int index) {
        this.onReceiveEnqueued();
        $this$prepareReceiverForSuspension.invokeOnCancellation((Segment)segment, index);
    }

    private final void onClosedReceiveOnNoWaiterSuspend(CancellableContinuation<? super E> cont) {
        ((Continuation)cont).resumeWith(Result.constructor-impl(ResultKt.createFailure(this.getReceiveException())));
    }

    @Override
    @Nullable
    public Object receiveCatching-JP2dKIU(@NotNull Continuation<? super ChannelResult<? extends E>> $completion) {
        return BufferedChannel.receiveCatching-JP2dKIU$suspendImpl(this, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ <E> Object receiveCatching-JP2dKIU$suspendImpl(BufferedChannel<E> var0, Continuation<? super ChannelResult<? extends E>> var1_1) {
        block10: {
            if (!(var1_1 instanceof receiveCatching.1)) ** GOTO lbl-1000
            var19_2 = var1_1;
            if ((var19_2.label & -2147483648) != 0) {
                var19_2.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(var0, var1_1){
                    /* synthetic */ Object result;
                    final /* synthetic */ BufferedChannel<E> this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        Object object = BufferedChannel.receiveCatching-JP2dKIU$suspendImpl(this.this$0, this);
                        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return object;
                        }
                        return ChannelResult.box-impl(object);
                    }
                };
            }
            $result = $continuation.result;
            var20_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure($result);
                    this_$iv = $this;
                    waiter$iv = null;
                    $i$f$receiveImpl = false;
                    segment$iv = (ChannelSegment)BufferedChannel.access$getReceiveSegment$volatile$FU().get(this_$iv);
                    while (true) {
                        if (this_$iv.isClosedForReceive()) {
                            $i$a$-receiveImpl-BufferedChannel$receiveCatching$4 = false;
                            v0 = ChannelResult.Companion.closed-JP2dKIU($this.getCloseCause());
                            break block10;
                        }
                        r$iv = BufferedChannel.access$getReceivers$volatile$FU().getAndIncrement(this_$iv);
                        id$iv = r$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
                        i$iv = (int)(r$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
                        if (segment$iv.id != id$iv && BufferedChannel.access$findSegmentReceive(this_$iv, id$iv, segment$iv) == null) continue;
                        updCellResult$iv = BufferedChannel.access$updateCellReceive(this_$iv, segment$iv, i$iv, r$iv, waiter$iv);
                        if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND$p()) {
                            $i$a$-receiveImpl-BufferedChannel$receiveCatching$3 = false;
                            throw new IllegalStateException("unexpected".toString());
                        }
                        if (updCellResult$iv != BufferedChannelKt.access$getFAILED$p()) break;
                        if (r$iv >= this_$iv.getSendersCounter$kotlinx_coroutines_core()) continue;
                        segment$iv.cleanPrev();
                    }
                    if (updCellResult$iv != BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) break;
                    var13_18 = r$iv;
                    var15_19 = i$iv;
                    segm = segment$iv;
                    $i$a$-receiveImpl-BufferedChannel$receiveCatching$5 = false;
                    $continuation.label = 1;
                    v0 = super.receiveCatchingOnNoWaiterSuspend-GKJJFZk(segm, (int)i, (long)r, $continuation);
                    if (v0 == var20_4) {
                        return var20_4;
                    }
                    break block10;
                }
                case 1: {
                    $i$f$receiveImpl = false;
                    $i$a$-receiveImpl-BufferedChannel$receiveCatching$5 = false;
                    ResultKt.throwOnFailure($result);
                    v0 = ((ChannelResult)$result).unbox-impl();
                    break block10;
                }
            }
            segment$iv.cleanPrev();
            element = updCellResult$iv;
            $i$a$-receiveImpl-BufferedChannel$receiveCatching$2 = false;
            v0 = ChannelResult.Companion.success-JP2dKIU(element);
        }
        return v0;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object receiveCatchingOnNoWaiterSuspend-GKJJFZk(ChannelSegment<E> var1_1, int var2_2, long var3_3, Continuation<? super ChannelResult<? extends E>> var5_4) {
        if (!(var5_4 instanceof receiveCatchingOnNoWaiterSuspend.1)) ** GOTO lbl-1000
        var32_5 = var5_4;
        if ((var32_5.label & -2147483648) != 0) {
            var32_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, var5_4){
                Object L$0;
                Object L$1;
                int I$0;
                long J$0;
                /* synthetic */ Object result;
                final /* synthetic */ BufferedChannel<E> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    Object object = BufferedChannel.access$receiveCatchingOnNoWaiterSuspend-GKJJFZk(this.this$0, null, 0, 0L, this);
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return ChannelResult.box-impl(object);
                }
            };
        }
        $result = $continuation.result;
        var33_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $i$f$suspendCancellableCoroutineReusable = false;
                $continuation.L$0 = this;
                $continuation.L$1 = segment;
                $continuation.I$0 = index;
                $continuation.J$0 = r;
                $continuation.label = 1;
                uCont$iv = $continuation;
                $i$a$-suspendCoroutineUninterceptedOrReturn-CancellableContinuationKt$suspendCancellableCoroutineReusable$2$iv = false;
                cancellable$iv = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(uCont$iv));
                try {
                    cont = cancellable$iv;
                    $i$a$-suspendCancellableCoroutineReusable-BufferedChannel$receiveCatchingOnNoWaiterSuspend$2 = false;
                    Intrinsics.checkNotNull(cont, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$38>>");
                    waiter = new ReceiveCatching<E>(cont);
                    this_$iv = this;
                    $i$f$receiveImplOnNoWaiter = false;
                    updCellResult$iv = BufferedChannel.access$updateCellReceive(this_$iv, (ChannelSegment)segment, (int)index, (long)r, waiter);
                    if (updCellResult$iv != BufferedChannelKt.access$getSUSPEND$p()) ** GOTO lbl34
                    BufferedChannel.access$prepareReceiverForSuspension(this_$iv, waiter, (ChannelSegment)segment, (int)index);
                    ** GOTO lbl89
lbl34:
                    // 1 sources

                    if (updCellResult$iv != BufferedChannelKt.access$getFAILED$p()) ** GOTO lbl76
                    if (r < this_$iv.getSendersCounter$kotlinx_coroutines_core()) {
                        segment.cleanPrev();
                    }
                    $i$f$receiveImpl = false;
                    segment$iv$iv = (ChannelSegment)BufferedChannel.access$getReceiveSegment$volatile$FU().get(this_$iv);
                    while (true) {
                        if (!this_$iv.isClosedForReceive()) ** GOTO lbl46
                        $i$a$-receiveImplOnNoWaiter-BufferedChannel$receiveCatchingOnNoWaiterSuspend$2$2 = false;
                        BufferedChannel.access$onClosedReceiveCatchingOnNoWaiterSuspend(this, cont);
                        ** GOTO lbl89
lbl46:
                        // 1 sources

                        r$iv$iv = BufferedChannel.access$getReceivers$volatile$FU().getAndIncrement(this_$iv);
                        id$iv$iv = r$iv$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
                        i$iv$iv = (int)(r$iv$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
                        if (segment$iv$iv.id != id$iv$iv && BufferedChannel.access$findSegmentReceive(this_$iv, id$iv$iv, segment$iv$iv) == null) continue;
                        updCellResult$iv$iv = BufferedChannel.access$updateCellReceive(this_$iv, segment$iv$iv, i$iv$iv, r$iv$iv, waiter);
                        if (updCellResult$iv$iv != BufferedChannelKt.access$getSUSPEND$p()) ** GOTO lbl59
                        v0 = (Waiter)waiter instanceof Waiter != false ? (Waiter)waiter : null;
                        if (v0 != null) {
                            BufferedChannel.access$prepareReceiverForSuspension(this_$iv, v0, segment$iv$iv, i$iv$iv);
                        }
                        $i$a$-receiveImpl$default-BufferedChannel$receiveImplOnNoWaiter$1$iv = false;
                        ** GOTO lbl89
lbl59:
                        // 1 sources

                        if (updCellResult$iv$iv != BufferedChannelKt.access$getFAILED$p()) break;
                        if (r$iv$iv >= this_$iv.getSendersCounter$kotlinx_coroutines_core()) continue;
                        segment$iv$iv.cleanPrev();
                    }
                    if (updCellResult$iv$iv == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                        var26_29 = i$iv$iv;
                        var27_30 = segment$iv$iv;
                        $i$a$-receiveImpl-BufferedChannel$receiveImpl$1$iv = false;
                        throw new IllegalStateException("unexpected".toString());
                    }
                    segment$iv$iv.cleanPrev();
                    element = updCellResult$iv$iv;
                    $i$a$-receiveImplOnNoWaiter-BufferedChannel$receiveCatchingOnNoWaiterSuspend$2$1 = false;
                    v1 = this.onUndeliveredElement;
                    cont.resume(ChannelResult.box-impl(ChannelResult.Companion.success-JP2dKIU(element)), v1 != null ? OnUndeliveredElementKt.bindCancellationFun(v1, element, cont.getContext()) : null);
                    ** GOTO lbl89
lbl76:
                    // 1 sources

                    segment.cleanPrev();
                    element = updCellResult$iv;
                    $i$a$-receiveImplOnNoWaiter-BufferedChannel$receiveCatchingOnNoWaiterSuspend$2$1 = false;
                    v2 = this.onUndeliveredElement;
                    cont.resume(ChannelResult.box-impl(ChannelResult.Companion.success-JP2dKIU(element)), v2 != null ? OnUndeliveredElementKt.bindCancellationFun(v2, element, cont.getContext()) : null);
                }
                catch (Throwable e$iv) {
                    cancellable$iv.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                    throw e$iv;
                }
lbl89:
                // 5 sources

                v3 = cancellable$iv.getResult();
                if (v3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended($continuation);
                }
                v4 = v3;
                if (v3 == var33_7) {
                    return var33_7;
                }
                ** GOTO lbl109
            }
            case 1: {
                $i$f$suspendCancellableCoroutineReusable = false;
                $continuation.J$0;
                $continuation.I$0;
                (ChannelSegment)$continuation.L$1;
                (BufferedChannel)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v4 = $result;
lbl109:
                // 2 sources

                return ((ChannelResult)v4).unbox-impl();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void onClosedReceiveCatchingOnNoWaiterSuspend(CancellableContinuation<? super ChannelResult<? extends E>> cont) {
        ((Continuation)cont).resumeWith(Result.constructor-impl(ChannelResult.box-impl(ChannelResult.Companion.closed-JP2dKIU(this.getCloseCause()))));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public Object tryReceive-PtdJZtk() {
        Object object;
        block7: {
            Object updCellResult$iv;
            int i$iv;
            long r = BufferedChannel.receivers$volatile$FU.get(this);
            long sendersAndCloseStatusCur = BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this);
            if (this.isClosedForReceive0(sendersAndCloseStatusCur)) {
                return ChannelResult.Companion.closed-JP2dKIU(this.getCloseCause());
            }
            long $this$sendersCounter$iv22 = sendersAndCloseStatusCur;
            boolean $i$f$getSendersCounter = false;
            long s = $this$sendersCounter$iv22 & 0xFFFFFFFFFFFFFFFL;
            if (r >= s) {
                return ChannelResult.Companion.failure-PtdJZtk();
            }
            Symbol $this$sendersCounter$iv22 = BufferedChannelKt.access$getINTERRUPTED_RCV$p();
            boolean $i$f$receiveImpl = false;
            ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.getReceiveSegment$volatile$FU().get(this);
            while (true) {
                void waiter$iv;
                if (this.isClosedForReceive()) {
                    boolean bl = false;
                    object = ChannelResult.Companion.closed-JP2dKIU(this.getCloseCause());
                    break block7;
                }
                long r$iv = BufferedChannel.getReceivers$volatile$FU().getAndIncrement(this);
                long id$iv = r$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
                i$iv = (int)(r$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
                if (segment$iv.id != id$iv && this.findSegmentReceive(id$iv, segment$iv) == null) continue;
                updCellResult$iv = this.updateCellReceive(segment$iv, i$iv, r$iv, waiter$iv);
                if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND$p()) {
                    void globalIndex;
                    Waiter waiter = waiter$iv instanceof Waiter ? (Waiter)waiter$iv : null;
                    if (waiter != null) {
                        this.prepareReceiverForSuspension(waiter, segment$iv, i$iv);
                    }
                    long l = r$iv;
                    ChannelSegment segm = segment$iv;
                    boolean bl = false;
                    this.waitExpandBufferCompletion$kotlinx_coroutines_core((long)globalIndex);
                    segm.onSlotCleaned();
                    object = ChannelResult.Companion.failure-PtdJZtk();
                    break block7;
                }
                if (updCellResult$iv != BufferedChannelKt.access$getFAILED$p()) break;
                if (r$iv >= this.getSendersCounter$kotlinx_coroutines_core()) continue;
                segment$iv.cleanPrev();
            }
            if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                int n = i$iv;
                ChannelSegment segm = segment$iv;
                boolean bl = false;
                throw new IllegalStateException("unexpected".toString());
            }
            segment$iv.cleanPrev();
            Object element = updCellResult$iv;
            boolean bl = false;
            object = ChannelResult.Companion.success-JP2dKIU(element);
        }
        return object;
    }

    protected final void dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(long globalCellIndex) {
        UndeliveredElementException undeliveredElementException;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl = false;
            if (!this.isConflatedDropOldest()) {
                throw new AssertionError();
            }
        }
        ChannelSegment<E> segment = (ChannelSegment<E>)BufferedChannel.receiveSegment$volatile$FU.get(this);
        while (true) {
            long r;
            if (globalCellIndex < Math.max((r = BufferedChannel.receivers$volatile$FU.get(this)) + (long)this.capacity, this.getBufferEndCounter())) {
                return;
            }
            if (!BufferedChannel.receivers$volatile$FU.compareAndSet(this, r, r + 1L)) continue;
            long id = r / (long)BufferedChannelKt.SEGMENT_SIZE;
            int i2 = (int)(r % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (segment.id != id && this.findSegmentReceive(id, segment) == null) continue;
            Object updCellResult = this.updateCellReceive(segment, i2, r, null);
            if (updCellResult == BufferedChannelKt.access$getFAILED$p()) {
                if (r >= this.getSendersCounter$kotlinx_coroutines_core()) continue;
                segment.cleanPrev();
                continue;
            }
            segment.cleanPrev();
            Function1<E, Unit> function1 = this.onUndeliveredElement;
            if (function1 != null && (undeliveredElementException = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(function1, updCellResult, null, 2, null)) != null) break;
        }
        UndeliveredElementException it = undeliveredElementException;
        boolean bl = false;
        throw it;
    }

    private final <R> R receiveImpl(Object waiter, Function1<? super E, ? extends R> onElementRetrieved, Function3<? super ChannelSegment<E>, ? super Integer, ? super Long, ? extends R> onSuspend, Function0<? extends R> onClosed, Function3<? super ChannelSegment<E>, ? super Integer, ? super Long, ? extends R> onNoWaiterSuspend) {
        R r;
        block6: {
            Object updCellResult;
            int i2;
            long r2;
            boolean $i$f$receiveImpl = false;
            ChannelSegment segment = (ChannelSegment)BufferedChannel.getReceiveSegment$volatile$FU().get(this);
            while (true) {
                if (this.isClosedForReceive()) {
                    return onClosed.invoke();
                }
                r2 = BufferedChannel.getReceivers$volatile$FU().getAndIncrement(this);
                long id = r2 / (long)BufferedChannelKt.SEGMENT_SIZE;
                i2 = (int)(r2 % (long)BufferedChannelKt.SEGMENT_SIZE);
                if (segment.id != id && this.findSegmentReceive(id, segment) == null) continue;
                updCellResult = this.updateCellReceive(segment, i2, r2, waiter);
                if (updCellResult == BufferedChannelKt.access$getSUSPEND$p()) {
                    Waiter waiter2 = waiter instanceof Waiter ? (Waiter)waiter : null;
                    if (waiter2 != null) {
                        this.prepareReceiverForSuspension(waiter2, segment, i2);
                    }
                    r = onSuspend.invoke(segment, i2, r2);
                    break block6;
                }
                if (updCellResult != BufferedChannelKt.access$getFAILED$p()) break;
                if (r2 >= this.getSendersCounter$kotlinx_coroutines_core()) continue;
                segment.cleanPrev();
            }
            if (updCellResult == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                r = onNoWaiterSuspend.invoke(segment, i2, r2);
            } else {
                segment.cleanPrev();
                r = onElementRetrieved.invoke(updCellResult);
            }
        }
        return r;
    }

    static /* synthetic */ Object receiveImpl$default(BufferedChannel $this, Object waiter, Function1 onElementRetrieved, Function3 onSuspend, Function0 onClosed, Function3 onNoWaiterSuspend, int n, Object object) {
        Object r;
        block8: {
            Object updCellResult;
            int i2;
            long r2;
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: receiveImpl");
            }
            if ((n & 0x10) != 0) {
                onNoWaiterSuspend = receiveImpl.1.INSTANCE;
            }
            boolean $i$f$receiveImpl = false;
            ChannelSegment segment = (ChannelSegment)BufferedChannel.getReceiveSegment$volatile$FU().get($this);
            while (true) {
                if ($this.isClosedForReceive()) {
                    return onClosed.invoke();
                }
                r2 = BufferedChannel.getReceivers$volatile$FU().getAndIncrement($this);
                long id = r2 / (long)BufferedChannelKt.SEGMENT_SIZE;
                i2 = (int)(r2 % (long)BufferedChannelKt.SEGMENT_SIZE);
                if (segment.id != id && $this.findSegmentReceive(id, segment) == null) continue;
                updCellResult = $this.updateCellReceive(segment, i2, r2, waiter);
                if (updCellResult == BufferedChannelKt.access$getSUSPEND$p()) {
                    Waiter waiter2 = waiter instanceof Waiter ? (Waiter)waiter : null;
                    if (waiter2 != null) {
                        $this.prepareReceiverForSuspension(waiter2, segment, i2);
                    }
                    r = onSuspend.invoke(segment, i2, r2);
                    break block8;
                }
                if (updCellResult != BufferedChannelKt.access$getFAILED$p()) break;
                if (r2 >= $this.getSendersCounter$kotlinx_coroutines_core()) continue;
                segment.cleanPrev();
            }
            if (updCellResult == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                r = onNoWaiterSuspend.invoke(segment, i2, r2);
            } else {
                segment.cleanPrev();
                r = onElementRetrieved.invoke(updCellResult);
            }
        }
        return r;
    }

    private final void receiveImplOnNoWaiter(ChannelSegment<E> segment, int index, long r, Waiter waiter, Function1<? super E, Unit> onElementRetrieved, Function0<Unit> onClosed) {
        block10: {
            boolean $i$f$receiveImplOnNoWaiter = false;
            Object updCellResult = this.updateCellReceive(segment, index, r, waiter);
            if (updCellResult == BufferedChannelKt.access$getSUSPEND$p()) {
                this.prepareReceiverForSuspension(waiter, segment, index);
            } else if (updCellResult == BufferedChannelKt.access$getFAILED$p()) {
                Object updCellResult$iv;
                int i$iv;
                Unit unit;
                if (r < this.getSendersCounter$kotlinx_coroutines_core()) {
                    segment.cleanPrev();
                }
                boolean $i$f$receiveImpl = false;
                ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.getReceiveSegment$volatile$FU().get(this);
                while (true) {
                    if (this.isClosedForReceive()) {
                        unit = onClosed.invoke();
                        break block10;
                    }
                    long r$iv = BufferedChannel.getReceivers$volatile$FU().getAndIncrement(this);
                    long id$iv = r$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
                    i$iv = (int)(r$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
                    if (segment$iv.id != id$iv && this.findSegmentReceive(id$iv, segment$iv) == null) continue;
                    updCellResult$iv = this.updateCellReceive(segment$iv, i$iv, r$iv, waiter);
                    if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND$p()) {
                        Waiter waiter2 = waiter instanceof Waiter ? waiter : null;
                        if (waiter2 != null) {
                            this.prepareReceiverForSuspension(waiter2, segment$iv, i$iv);
                        }
                        boolean bl = false;
                        unit = Unit.INSTANCE;
                        break block10;
                    }
                    if (updCellResult$iv != BufferedChannelKt.access$getFAILED$p()) break;
                    if (r$iv >= this.getSendersCounter$kotlinx_coroutines_core()) continue;
                    segment$iv.cleanPrev();
                }
                if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                    int n = i$iv;
                    ChannelSegment channelSegment = segment$iv;
                    boolean bl = false;
                    throw new IllegalStateException("unexpected".toString());
                }
                segment$iv.cleanPrev();
                unit = onElementRetrieved.invoke(updCellResult$iv);
            } else {
                segment.cleanPrev();
                onElementRetrieved.invoke(updCellResult);
            }
        }
    }

    private final Object updateCellReceive(ChannelSegment<E> segment, int index, long r, Object waiter) {
        Object state = segment.getState$kotlinx_coroutines_core(index);
        if (state == null) {
            long $this$sendersCounter$iv = BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this);
            boolean $i$f$getSendersCounter = false;
            long senders = $this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL;
            if (r >= senders) {
                if (waiter == null) {
                    return BufferedChannelKt.access$getSUSPEND_NO_WAITER$p();
                }
                if (segment.casState$kotlinx_coroutines_core(index, state, waiter)) {
                    this.expandBuffer();
                    return BufferedChannelKt.access$getSUSPEND$p();
                }
            }
        } else if (state == BufferedChannelKt.BUFFERED && segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.access$getDONE_RCV$p())) {
            this.expandBuffer();
            return segment.retrieveElement$kotlinx_coroutines_core(index);
        }
        return this.updateCellReceiveSlow(segment, index, r, waiter);
    }

    private final Object updateCellReceiveSlow(ChannelSegment<E> segment, int index, long r, Object waiter) {
        Object object;
        Object sender;
        Object state;
        while (true) {
            state = segment.getState$kotlinx_coroutines_core(index);
            if (state == null || state == BufferedChannelKt.access$getIN_BUFFER$p()) {
                long $this$sendersCounter$iv = BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this);
                boolean $i$f$getSendersCounter = false;
                long senders = $this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL;
                if (r < senders) {
                    if (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.access$getPOISONED$p())) continue;
                    this.expandBuffer();
                    return BufferedChannelKt.access$getFAILED$p();
                }
                if (waiter == null) {
                    return BufferedChannelKt.access$getSUSPEND_NO_WAITER$p();
                }
                if (!segment.casState$kotlinx_coroutines_core(index, state, waiter)) continue;
                this.expandBuffer();
                return BufferedChannelKt.access$getSUSPEND$p();
            }
            if (state == BufferedChannelKt.BUFFERED) {
                if (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.access$getDONE_RCV$p())) continue;
                this.expandBuffer();
                return segment.retrieveElement$kotlinx_coroutines_core(index);
            }
            if (state == BufferedChannelKt.access$getINTERRUPTED_SEND$p()) {
                return BufferedChannelKt.access$getFAILED$p();
            }
            if (state == BufferedChannelKt.access$getPOISONED$p()) {
                return BufferedChannelKt.access$getFAILED$p();
            }
            if (state == BufferedChannelKt.getCHANNEL_CLOSED()) {
                this.expandBuffer();
                return BufferedChannelKt.access$getFAILED$p();
            }
            if (state != BufferedChannelKt.access$getRESUMING_BY_EB$p() && segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.access$getRESUMING_BY_RCV$p())) break;
        }
        boolean helpExpandBuffer = state instanceof WaiterEB;
        Object object2 = sender = state instanceof WaiterEB ? ((WaiterEB)state).waiter : state;
        if (this.tryResumeSender(sender, segment, index)) {
            segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.access$getDONE_RCV$p());
            this.expandBuffer();
            object = segment.retrieveElement$kotlinx_coroutines_core(index);
        } else {
            segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.access$getINTERRUPTED_SEND$p());
            segment.onCancelledRequest(index, false);
            if (helpExpandBuffer) {
                this.expandBuffer();
            }
            object = BufferedChannelKt.access$getFAILED$p();
        }
        return object;
    }

    private final boolean tryResumeSender(Object $this$tryResumeSender, ChannelSegment<E> segment, int index) {
        boolean bl;
        Object object = $this$tryResumeSender;
        if (object instanceof CancellableContinuation) {
            Intrinsics.checkNotNull($this$tryResumeSender, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            CancellableContinuation cfr_ignored_0 = (CancellableContinuation)$this$tryResumeSender;
            bl = BufferedChannelKt.tryResume0$default((CancellableContinuation)$this$tryResumeSender, Unit.INSTANCE, null, 2, null);
        } else if (object instanceof SelectInstance) {
            Intrinsics.checkNotNull($this$tryResumeSender, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            SelectImplementation cfr_ignored_1 = (SelectImplementation)$this$tryResumeSender;
            TrySelectDetailedResult trySelectResult = ((SelectImplementation)$this$tryResumeSender).trySelectDetailed(this, Unit.INSTANCE);
            if (trySelectResult == TrySelectDetailedResult.REREGISTER) {
                segment.cleanElement$kotlinx_coroutines_core(index);
            }
            bl = trySelectResult == TrySelectDetailedResult.SUCCESSFUL;
        } else if (object instanceof SendBroadcast) {
            bl = BufferedChannelKt.tryResume0$default(((SendBroadcast)$this$tryResumeSender).getCont(), true, null, 2, null);
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + $this$tryResumeSender).toString());
        }
        return bl;
    }

    private final void expandBuffer() {
        if (this.isRendezvousOrUnlimited()) {
            return;
        }
        ChannelSegment<E> segment = (ChannelSegment<E>)BufferedChannel.bufferEndSegment$volatile$FU.get(this);
        while (true) {
            long b2 = BufferedChannel.bufferEnd$volatile$FU.getAndIncrement(this);
            long id = b2 / (long)BufferedChannelKt.SEGMENT_SIZE;
            long s = this.getSendersCounter$kotlinx_coroutines_core();
            if (s <= b2) {
                if (segment.id < id && segment.getNext() != null) {
                    this.moveSegmentBufferEndToSpecifiedOrLast(id, segment);
                }
                BufferedChannel.incCompletedExpandBufferAttempts$default(this, 0L, 1, null);
                return;
            }
            if (segment.id != id && this.findSegmentBufferEnd(id, segment, b2) == null) continue;
            int i2 = (int)(b2 % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (this.updateCellExpandBuffer(segment, i2, b2)) {
                BufferedChannel.incCompletedExpandBufferAttempts$default(this, 0L, 1, null);
                return;
            }
            BufferedChannel.incCompletedExpandBufferAttempts$default(this, 0L, 1, null);
        }
    }

    private final boolean updateCellExpandBuffer(ChannelSegment<E> segment, int index, long b2) {
        Object state = segment.getState$kotlinx_coroutines_core(index);
        if (state instanceof Waiter && b2 >= BufferedChannel.receivers$volatile$FU.get(this) && segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.access$getRESUMING_BY_EB$p())) {
            boolean bl;
            if (this.tryResumeSender(state, segment, index)) {
                segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.BUFFERED);
                bl = true;
            } else {
                segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.access$getINTERRUPTED_SEND$p());
                segment.onCancelledRequest(index, false);
                bl = false;
            }
            return bl;
        }
        return this.updateCellExpandBufferSlow(segment, index, b2);
    }

    private final boolean updateCellExpandBufferSlow(ChannelSegment<E> segment, int index, long b2) {
        Object state;
        while (true) {
            state = segment.getState$kotlinx_coroutines_core(index);
            if (state instanceof Waiter) {
                boolean bl;
                if (b2 < BufferedChannel.receivers$volatile$FU.get(this)) {
                    if (!segment.casState$kotlinx_coroutines_core(index, state, new WaiterEB((Waiter)state))) continue;
                    return true;
                }
                if (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.access$getRESUMING_BY_EB$p())) continue;
                if (this.tryResumeSender(state, segment, index)) {
                    segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.BUFFERED);
                    bl = true;
                } else {
                    segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.access$getINTERRUPTED_SEND$p());
                    segment.onCancelledRequest(index, false);
                    bl = false;
                }
                return bl;
            }
            if (state == BufferedChannelKt.access$getINTERRUPTED_SEND$p()) {
                return false;
            }
            if (state == null) {
                if (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.access$getIN_BUFFER$p())) continue;
                return true;
            }
            if (state == BufferedChannelKt.BUFFERED) {
                return true;
            }
            if (state == BufferedChannelKt.access$getPOISONED$p() || state == BufferedChannelKt.access$getDONE_RCV$p() || state == BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
                return true;
            }
            if (state == BufferedChannelKt.getCHANNEL_CLOSED()) {
                return true;
            }
            if (state != BufferedChannelKt.access$getRESUMING_BY_RCV$p()) break;
        }
        throw new IllegalStateException(("Unexpected cell state: " + state).toString());
    }

    private final void incCompletedExpandBufferAttempts(long nAttempts) {
        long l;
        long it = l = BufferedChannel.completedExpandBuffersAndPauseFlag$volatile$FU.addAndGet(this, nAttempts);
        boolean bl = false;
        long $this$ebPauseExpandBuffers$iv = it;
        boolean $i$f$getEbPauseExpandBuffers = false;
        if (($this$ebPauseExpandBuffers$iv & 0x4000000000000000L) != 0L) {
            do {
                $this$ebPauseExpandBuffers$iv = BufferedChannel.completedExpandBuffersAndPauseFlag$volatile$FU.get(this);
                $i$f$getEbPauseExpandBuffers = false;
            } while (($this$ebPauseExpandBuffers$iv & 0x4000000000000000L) != 0L);
        }
    }

    static /* synthetic */ void incCompletedExpandBufferAttempts$default(BufferedChannel bufferedChannel, long l, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((n & 1) != 0) {
            l = 1L;
        }
        bufferedChannel.incCompletedExpandBufferAttempts(l);
    }

    public final void waitExpandBufferCompletion$kotlinx_coroutines_core(long globalIndex) {
        long $this$ebCompletedCounter$iv;
        long l;
        long it2;
        boolean $i$f$getEbCompletedCounter;
        if (this.isRendezvousOrUnlimited()) {
            return;
        }
        while (this.getBufferEndCounter() <= globalIndex) {
        }
        int n = BufferedChannelKt.access$getEXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS$p();
        for (int j = 0; j < n; ++j) {
            int it2 = j;
            boolean bl = false;
            long b2 = this.getBufferEndCounter();
            long $this$ebCompletedCounter$iv2 = BufferedChannel.completedExpandBuffersAndPauseFlag$volatile$FU.get(this);
            $i$f$getEbCompletedCounter = false;
            long ebCompleted = $this$ebCompletedCounter$iv2 & 0x3FFFFFFFFFFFFFFFL;
            if (b2 != ebCompleted || b2 != this.getBufferEndCounter()) continue;
            return;
        }
        BufferedChannel bufferedChannel = this;
        AtomicLongFieldUpdater handler$atomicfu$iv = BufferedChannel.completedExpandBuffersAndPauseFlag$volatile$FU;
        do {
            long it3 = it2 = handler$atomicfu$iv.get(this);
            boolean bl = false;
            $this$ebCompletedCounter$iv = it3;
            boolean $i$f$getEbCompletedCounter2 = false;
        } while (!handler$atomicfu$iv.compareAndSet(this, it2, l = BufferedChannelKt.access$constructEBCompletedAndPauseFlag($this$ebCompletedCounter$iv & 0x3FFFFFFFFFFFFFFFL, true)));
        while (true) {
            boolean pauseExpandBuffers;
            long ebCompletedAndBit;
            long b3 = this.getBufferEndCounter();
            long $this$ebCompletedCounter$iv3 = ebCompletedAndBit = BufferedChannel.completedExpandBuffersAndPauseFlag$volatile$FU.get(this);
            $i$f$getEbCompletedCounter = false;
            long ebCompleted = $this$ebCompletedCounter$iv3 & 0x3FFFFFFFFFFFFFFFL;
            long $this$ebPauseExpandBuffers$iv2 = ebCompletedAndBit;
            boolean $i$f$getEbPauseExpandBuffers = false;
            boolean bl = pauseExpandBuffers = ($this$ebPauseExpandBuffers$iv2 & 0x4000000000000000L) != 0L;
            if (b3 == ebCompleted && b3 == this.getBufferEndCounter()) {
                long $this$ebCompletedCounter$iv4;
                long l2;
                long l3;
                BufferedChannel $this$ebPauseExpandBuffers$iv2 = this;
                AtomicLongFieldUpdater handler$atomicfu$iv2 = BufferedChannel.completedExpandBuffersAndPauseFlag$volatile$FU;
                do {
                    long it4 = l3 = handler$atomicfu$iv2.get(this);
                    boolean bl2 = false;
                    $this$ebCompletedCounter$iv4 = it4;
                    boolean $i$f$getEbCompletedCounter3 = false;
                } while (!handler$atomicfu$iv2.compareAndSet(this, l3, l2 = BufferedChannelKt.access$constructEBCompletedAndPauseFlag($this$ebCompletedCounter$iv4 & 0x3FFFFFFFFFFFFFFFL, false)));
                return;
            }
            if (pauseExpandBuffers) continue;
            BufferedChannel.completedExpandBuffersAndPauseFlag$volatile$FU.compareAndSet(this, ebCompletedAndBit, BufferedChannelKt.access$constructEBCompletedAndPauseFlag(ebCompleted, true));
        }
    }

    @Override
    @NotNull
    public SelectClause2<E, BufferedChannel<E>> getOnSend() {
        onSend.1 v0 = onSend.1.INSTANCE;
        Intrinsics.checkNotNull(v0, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        Function3 function3 = (Function3)TypeIntrinsics.beforeCheckcastToFunctionOfArity(v0, 3);
        onSend.2 v2 = onSend.2.INSTANCE;
        Intrinsics.checkNotNull(v2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new SelectClause2Impl(this, function3, (Function3)TypeIntrinsics.beforeCheckcastToFunctionOfArity(v2, 3), null, 8, null);
    }

    public static /* synthetic */ void getOnSend$annotations() {
    }

    protected void registerSelectForSend(@NotNull SelectInstance<?> select, @Nullable Object element) {
        Object element$iv = element;
        boolean $i$f$sendImpl = false;
        ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.getSendSegment$volatile$FU().get(this);
        block8: while (true) {
            long sendersAndCloseStatusCur$iv;
            long $this$sendersCounter$iv$iv = sendersAndCloseStatusCur$iv = BufferedChannel.getSendersAndCloseStatus$volatile$FU().getAndIncrement(this);
            boolean $i$f$getSendersCounter = false;
            long s$iv = $this$sendersCounter$iv$iv & 0xFFFFFFFFFFFFFFFL;
            boolean closed$iv = this.isClosedForSend0(sendersAndCloseStatusCur$iv);
            long id$iv = s$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
            int i$iv = (int)(s$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (segment$iv.id != id$iv && this.findSegmentSend(id$iv, segment$iv) == null) {
                if (!closed$iv) continue;
                boolean bl = false;
                this.onClosedSelectOnSend(element, select);
                break;
            }
            switch (this.updateCellSend(segment$iv, i$iv, element$iv, s$iv, select, closed$iv)) {
                case 0: {
                    segment$iv.cleanPrev();
                    boolean bl = false;
                    select.selectInRegistrationPhase(Unit.INSTANCE);
                    break block8;
                }
                case 1: {
                    boolean bl = false;
                    select.selectInRegistrationPhase(Unit.INSTANCE);
                    break block8;
                }
                case 2: {
                    if (closed$iv) {
                        segment$iv.onSlotCleaned();
                        boolean bl = false;
                        this.onClosedSelectOnSend(element, select);
                        break block8;
                    }
                    Waiter waiter = select instanceof Waiter ? (Waiter)((Object)select) : null;
                    if (waiter != null) {
                        this.prepareSenderForSuspension(waiter, segment$iv, i$iv);
                    }
                    boolean bl = false;
                    break block8;
                }
                case 4: {
                    if (s$iv < this.getReceiversCounter$kotlinx_coroutines_core()) {
                        segment$iv.cleanPrev();
                    }
                    boolean bl = false;
                    this.onClosedSelectOnSend(element, select);
                    break block8;
                }
                case 5: {
                    segment$iv.cleanPrev();
                    continue block8;
                }
                case 3: {
                    Object object = element$iv;
                    int n = i$iv;
                    ChannelSegment channelSegment = segment$iv;
                    boolean bl = false;
                    throw new IllegalStateException("unexpected".toString());
                }
                default: {
                    continue block8;
                }
            }
            break;
        }
    }

    private final void onClosedSelectOnSend(E element, SelectInstance<?> select) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElementKt.callUndeliveredElement(function1, element, select.getContext());
        }
        select.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
    }

    private final Object processResultSelectSend(Object ignoredParam, Object selectResult) {
        if (selectResult == BufferedChannelKt.getCHANNEL_CLOSED()) {
            throw this.getSendException();
        }
        return this;
    }

    @Override
    @NotNull
    public SelectClause1<E> getOnReceive() {
        onReceive.1 v0 = onReceive.1.INSTANCE;
        Intrinsics.checkNotNull(v0, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        Function3 function3 = (Function3)TypeIntrinsics.beforeCheckcastToFunctionOfArity(v0, 3);
        onReceive.2 v2 = onReceive.2.INSTANCE;
        Intrinsics.checkNotNull(v2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new SelectClause1Impl(this, function3, (Function3)TypeIntrinsics.beforeCheckcastToFunctionOfArity(v2, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    public static /* synthetic */ void getOnReceive$annotations() {
    }

    @Override
    @NotNull
    public SelectClause1<ChannelResult<E>> getOnReceiveCatching() {
        onReceiveCatching.1 v0 = onReceiveCatching.1.INSTANCE;
        Intrinsics.checkNotNull(v0, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        Function3 function3 = (Function3)TypeIntrinsics.beforeCheckcastToFunctionOfArity(v0, 3);
        onReceiveCatching.2 v2 = onReceiveCatching.2.INSTANCE;
        Intrinsics.checkNotNull(v2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new SelectClause1Impl(this, function3, (Function3)TypeIntrinsics.beforeCheckcastToFunctionOfArity(v2, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    public static /* synthetic */ void getOnReceiveCatching$annotations() {
    }

    @Override
    @NotNull
    public SelectClause1<E> getOnReceiveOrNull() {
        onReceiveOrNull.1 v0 = onReceiveOrNull.1.INSTANCE;
        Intrinsics.checkNotNull(v0, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        Function3 function3 = (Function3)TypeIntrinsics.beforeCheckcastToFunctionOfArity(v0, 3);
        onReceiveOrNull.2 v2 = onReceiveOrNull.2.INSTANCE;
        Intrinsics.checkNotNull(v2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new SelectClause1Impl(this, function3, (Function3)TypeIntrinsics.beforeCheckcastToFunctionOfArity(v2, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    public static /* synthetic */ void getOnReceiveOrNull$annotations() {
    }

    private final void registerSelectForReceive(SelectInstance<?> select, Object ignoredParam) {
        block5: {
            Object updCellResult$iv;
            int i$iv;
            boolean $i$f$receiveImpl = false;
            ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.getReceiveSegment$volatile$FU().get(this);
            while (true) {
                if (this.isClosedForReceive()) {
                    boolean bl = false;
                    this.onClosedSelectOnReceive(select);
                    break block5;
                }
                long r$iv = BufferedChannel.getReceivers$volatile$FU().getAndIncrement(this);
                long id$iv = r$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
                i$iv = (int)(r$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
                if (segment$iv.id != id$iv && this.findSegmentReceive(id$iv, segment$iv) == null) continue;
                updCellResult$iv = this.updateCellReceive(segment$iv, i$iv, r$iv, select);
                if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND$p()) {
                    Waiter waiter = select instanceof Waiter ? (Waiter)((Object)select) : null;
                    if (waiter != null) {
                        this.prepareReceiverForSuspension(waiter, segment$iv, i$iv);
                    }
                    boolean bl = false;
                    break block5;
                }
                if (updCellResult$iv != BufferedChannelKt.access$getFAILED$p()) break;
                if (r$iv >= this.getSendersCounter$kotlinx_coroutines_core()) continue;
                segment$iv.cleanPrev();
            }
            if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                int n = i$iv;
                ChannelSegment channelSegment = segment$iv;
                boolean bl = false;
                throw new IllegalStateException("unexpected".toString());
            }
            segment$iv.cleanPrev();
            Object elem = updCellResult$iv;
            boolean bl = false;
            select.selectInRegistrationPhase(elem);
        }
    }

    private final void onClosedSelectOnReceive(SelectInstance<?> select) {
        select.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
    }

    private final Object processResultSelectReceive(Object ignoredParam, Object selectResult) {
        if (selectResult == BufferedChannelKt.getCHANNEL_CLOSED()) {
            throw this.getReceiveException();
        }
        return selectResult;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final Object processResultSelectReceiveOrNull(Object ignoredParam, Object selectResult) {
        if (selectResult == BufferedChannelKt.getCHANNEL_CLOSED()) {
            if (this.getCloseCause() != null) throw this.getReceiveException();
            return null;
        }
        Object object = selectResult;
        return object;
    }

    private final Object processResultSelectReceiveCatching(Object ignoredParam, Object selectResult) {
        return ChannelResult.box-impl(selectResult == BufferedChannelKt.getCHANNEL_CLOSED() ? ChannelResult.Companion.closed-JP2dKIU(this.getCloseCause()) : ChannelResult.Companion.success-JP2dKIU(selectResult));
    }

    private static /* synthetic */ void getOnUndeliveredElementReceiveCancellationConstructor$annotations() {
    }

    @Override
    @NotNull
    public ChannelIterator<E> iterator() {
        return new BufferedChannelIterator();
    }

    private final /* synthetic */ Object get_closeCause$volatile() {
        return this._closeCause$volatile;
    }

    private final /* synthetic */ void set_closeCause$volatile(Object value) {
        this._closeCause$volatile = value;
    }

    @Nullable
    protected final Throwable getCloseCause() {
        return (Throwable)BufferedChannel._closeCause$volatile$FU.get(this);
    }

    @NotNull
    protected final Throwable getSendException() {
        Throwable throwable = this.getCloseCause();
        if (throwable == null) {
            throwable = new ClosedSendChannelException("Channel was closed");
        }
        return throwable;
    }

    private final Throwable getReceiveException() {
        Throwable throwable = this.getCloseCause();
        if (throwable == null) {
            throwable = new ClosedReceiveChannelException("Channel was closed");
        }
        return throwable;
    }

    private final /* synthetic */ Object getCloseHandler$volatile() {
        return this.closeHandler$volatile;
    }

    private final /* synthetic */ void setCloseHandler$volatile(Object value) {
        this.closeHandler$volatile = value;
    }

    protected void onClosedIdempotent() {
    }

    @Override
    public boolean close(@Nullable Throwable cause) {
        return this.closeOrCancelImpl(cause, false);
    }

    @Override
    public final boolean cancel(@Nullable Throwable cause) {
        return this.cancelImpl$kotlinx_coroutines_core(cause);
    }

    @Override
    public final void cancel() {
        this.cancelImpl$kotlinx_coroutines_core(null);
    }

    @Override
    public final void cancel(@Nullable CancellationException cause) {
        this.cancelImpl$kotlinx_coroutines_core(cause);
    }

    public boolean cancelImpl$kotlinx_coroutines_core(@Nullable Throwable cause) {
        Throwable throwable = cause;
        if (throwable == null) {
            throwable = new CancellationException("Channel was cancelled");
        }
        return this.closeOrCancelImpl(throwable, true);
    }

    protected boolean closeOrCancelImpl(@Nullable Throwable cause, boolean cancel) {
        boolean bl;
        if (cancel) {
            this.markCancellationStarted();
        }
        boolean closedByThisOperation = BufferedChannel._closeCause$volatile$FU.compareAndSet(this, BufferedChannelKt.access$getNO_CLOSE_CAUSE$p(), cause);
        if (cancel) {
            this.markCancelled();
        } else {
            this.markClosed();
        }
        this.completeCloseOrCancel();
        boolean it = bl = closedByThisOperation;
        boolean bl2 = false;
        this.onClosedIdempotent();
        if (it) {
            this.invokeCloseHandler();
        }
        return bl;
    }

    private final void invokeCloseHandler() {
        Symbol symbol;
        Symbol symbol2;
        Object v;
        BufferedChannel bufferedChannel = this;
        AtomicReferenceFieldUpdater handler$atomicfu$iv = BufferedChannel.closeHandler$volatile$FU;
        do {
            Object it = v = handler$atomicfu$iv.get(this);
            boolean bl = false;
            if (it == null) {
                symbol = BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p();
                continue;
            }
            symbol = BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p();
        } while (!handler$atomicfu$iv.compareAndSet(this, v, symbol2 = symbol));
        Object v2 = v;
        if (v2 == null) {
            return;
        }
        Object closeHandler = v2;
        Function1 cfr_ignored_0 = (Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(closeHandler, 1);
        ((Function1)closeHandler).invoke(this.getCloseCause());
    }

    @Override
    public void invokeOnClose(@NotNull Function1<? super Throwable, Unit> handler2) {
        Object cur;
        block3: {
            if (BufferedChannel.closeHandler$volatile$FU.compareAndSet(this, null, handler2)) {
                return;
            }
            BufferedChannel bufferedChannel = this;
            AtomicReferenceFieldUpdater handler$atomicfu$iv = BufferedChannel.closeHandler$volatile$FU;
            do {
                cur = handler$atomicfu$iv.get(this);
                boolean bl = false;
                if (cur != BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p()) break block3;
            } while (!BufferedChannel.closeHandler$volatile$FU.compareAndSet(this, BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p(), BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p()));
            handler2.invoke(this.getCloseCause());
            return;
        }
        if (cur == BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p()) {
            throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
        }
        throw new IllegalStateException(("Another handler is already registered: " + cur).toString());
    }

    private final void markClosed() {
        long l;
        long l2;
        long l3;
        BufferedChannel bufferedChannel = this;
        AtomicLongFieldUpdater handler$atomicfu$iv = BufferedChannel.sendersAndCloseStatus$volatile$FU;
        do {
            long cur = l3 = handler$atomicfu$iv.get(this);
            boolean bl = false;
            long $this$sendersCloseStatus$iv = cur;
            boolean $i$f$getSendersCloseStatus = false;
            switch ((int)($this$sendersCloseStatus$iv >> 60)) {
                case 0: {
                    long $this$sendersCounter$iv = cur;
                    boolean $i$f$getSendersCounter = false;
                    l = BufferedChannelKt.access$constructSendersAndCloseStatus($this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL, 2);
                    break;
                }
                case 1: {
                    long $this$sendersCounter$iv = cur;
                    boolean $i$f$getSendersCounter = false;
                    l = BufferedChannelKt.access$constructSendersAndCloseStatus($this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL, 3);
                    break;
                }
                default: {
                    return;
                }
            }
        } while (!handler$atomicfu$iv.compareAndSet(this, l3, l2 = l));
    }

    private final void markCancelled() {
        long $this$sendersCounter$iv;
        long l;
        long l2;
        BufferedChannel bufferedChannel = this;
        AtomicLongFieldUpdater handler$atomicfu$iv = BufferedChannel.sendersAndCloseStatus$volatile$FU;
        do {
            long cur = l2 = handler$atomicfu$iv.get(this);
            boolean bl = false;
            $this$sendersCounter$iv = cur;
            boolean $i$f$getSendersCounter = false;
        } while (!handler$atomicfu$iv.compareAndSet(this, l2, l = BufferedChannelKt.access$constructSendersAndCloseStatus($this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL, 3)));
    }

    private final void markCancellationStarted() {
        long $this$sendersCounter$iv;
        long l;
        long l2;
        BufferedChannel bufferedChannel = this;
        AtomicLongFieldUpdater handler$atomicfu$iv = BufferedChannel.sendersAndCloseStatus$volatile$FU;
        do {
            long cur = l2 = handler$atomicfu$iv.get(this);
            boolean bl = false;
            long $this$sendersCloseStatus$iv = cur;
            boolean $i$f$getSendersCloseStatus = false;
            if ((int)($this$sendersCloseStatus$iv >> 60) != 0) {
                return;
            }
            $this$sendersCounter$iv = cur;
            boolean $i$f$getSendersCounter = false;
        } while (!handler$atomicfu$iv.compareAndSet(this, l2, l = BufferedChannelKt.access$constructSendersAndCloseStatus($this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL, 1)));
    }

    private final void completeCloseOrCancel() {
        this.isClosedForSend();
    }

    protected boolean isConflatedDropOldest() {
        return false;
    }

    private final ChannelSegment<E> completeClose(long sendersCur) {
        long lastBufferedCellGlobalIndex;
        ChannelSegment<E> lastSegment = this.closeLinkedList();
        if (this.isConflatedDropOldest() && (lastBufferedCellGlobalIndex = this.markAllEmptyCellsAsClosed(lastSegment)) != -1L) {
            this.dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(lastBufferedCellGlobalIndex);
        }
        this.cancelSuspendedReceiveRequests(lastSegment, sendersCur);
        return lastSegment;
    }

    private final void completeCancel(long sendersCur) {
        ChannelSegment<E> lastSegment = this.completeClose(sendersCur);
        this.removeUnprocessedElements(lastSegment);
    }

    private final ChannelSegment<E> closeLinkedList() {
        ChannelSegment lastSegment = null;
        lastSegment = (ChannelSegment)BufferedChannel.bufferEndSegment$volatile$FU.get(this);
        ChannelSegment it = (ChannelSegment)BufferedChannel.sendSegment$volatile$FU.get(this);
        boolean bl = false;
        if (it.id > ((ChannelSegment)lastSegment).id) {
            lastSegment = it;
        }
        it = (ChannelSegment)BufferedChannel.receiveSegment$volatile$FU.get(this);
        boolean bl2 = false;
        if (it.id > lastSegment.id) {
            lastSegment = it;
        }
        return (ChannelSegment)ConcurrentLinkedListKt.close((ConcurrentLinkedListNode)lastSegment);
    }

    private final long markAllEmptyCellsAsClosed(ChannelSegment<E> lastSegment) {
        ChannelSegment segment = lastSegment;
        while (true) {
            for (int index = BufferedChannelKt.SEGMENT_SIZE - 1; -1 < index; --index) {
                Object state;
                long globalIndex;
                block4: {
                    globalIndex = segment.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)index;
                    if (globalIndex < this.getReceiversCounter$kotlinx_coroutines_core()) {
                        return -1L;
                    }
                    do {
                        state = segment.getState$kotlinx_coroutines_core(index);
                        if (state != null && state != BufferedChannelKt.access$getIN_BUFFER$p()) break block4;
                    } while (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.getCHANNEL_CLOSED()));
                    segment.onSlotCleaned();
                    continue;
                }
                if (state != BufferedChannelKt.BUFFERED) continue;
                return globalIndex;
            }
            if ((ChannelSegment)segment.getPrev() != null) continue;
            return -1L;
        }
    }

    private final void removeUnprocessedElements(ChannelSegment<E> lastSegment) {
        UndeliveredElementException undeliveredElementException;
        Waiter it;
        Function1<E, Unit> onUndeliveredElement = this.onUndeliveredElement;
        UndeliveredElementException undeliveredElementException2 = null;
        Object suspendedSenders = InlineList.constructor-impl$default(null, 1, null);
        ChannelSegment segment = lastSegment;
        block0: while (true) {
            block1: for (int index = BufferedChannelKt.SEGMENT_SIZE - 1; -1 < index; --index) {
                long globalIndex = segment.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)index;
                while (true) {
                    Object state = segment.getState$kotlinx_coroutines_core(index);
                    if (state == BufferedChannelKt.access$getDONE_RCV$p()) break block0;
                    if (state == BufferedChannelKt.BUFFERED) {
                        if (globalIndex < this.getReceiversCounter$kotlinx_coroutines_core()) break block0;
                        if (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.getCHANNEL_CLOSED())) continue;
                        if (onUndeliveredElement != null) {
                            Object element = segment.getElement$kotlinx_coroutines_core(index);
                            undeliveredElementException2 = OnUndeliveredElementKt.callUndeliveredElementCatchingException(onUndeliveredElement, element, undeliveredElementException2);
                        }
                        segment.cleanElement$kotlinx_coroutines_core(index);
                        segment.onSlotCleaned();
                        continue block1;
                    }
                    if (state == BufferedChannelKt.access$getIN_BUFFER$p() || state == null) {
                        if (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.getCHANNEL_CLOSED())) continue;
                        segment.onSlotCleaned();
                        continue block1;
                    }
                    if (state instanceof Waiter || state instanceof WaiterEB) {
                        Waiter sender;
                        if (globalIndex < this.getReceiversCounter$kotlinx_coroutines_core()) break block0;
                        Waiter waiter = sender = state instanceof WaiterEB ? ((WaiterEB)state).waiter : (Waiter)state;
                        if (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.getCHANNEL_CLOSED())) continue;
                        if (onUndeliveredElement != null) {
                            Object element = segment.getElement$kotlinx_coroutines_core(index);
                            undeliveredElementException2 = OnUndeliveredElementKt.callUndeliveredElementCatchingException(onUndeliveredElement, element, undeliveredElementException2);
                        }
                        suspendedSenders = InlineList.plus-FjFbRPM(suspendedSenders, sender);
                        segment.cleanElement$kotlinx_coroutines_core(index);
                        segment.onSlotCleaned();
                        continue block1;
                    }
                    if (state == BufferedChannelKt.access$getRESUMING_BY_EB$p() || state == BufferedChannelKt.access$getRESUMING_BY_RCV$p()) break block0;
                    if (state != BufferedChannelKt.access$getRESUMING_BY_EB$p()) continue block1;
                }
            }
            if ((ChannelSegment)segment.getPrev() == null) break;
        }
        boolean bl = false;
        Object object = suspendedSenders;
        if (object != null) {
            if (!(object instanceof ArrayList)) {
                it = (Waiter)suspendedSenders;
                boolean bl2 = false;
                this.resumeSenderOnCancelledChannel(it);
            } else {
                Object object2 = suspendedSenders;
                Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                ArrayList list$iv = (ArrayList)object2;
                for (int i$iv = list$iv.size() - 1; -1 < i$iv; --i$iv) {
                    Waiter it2 = (Waiter)list$iv.get(i$iv);
                    boolean bl3 = false;
                    this.resumeSenderOnCancelledChannel(it2);
                }
            }
        }
        if ((undeliveredElementException = undeliveredElementException2) != null) {
            it = undeliveredElementException;
            boolean bl4 = false;
            throw it;
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void cancelSuspendedReceiveRequests(ChannelSegment<E> lastSegment, long sendersCounter) {
        suspendedReceivers = InlineList.constructor-impl$default(null, 1, null);
        block0: for (segment = lastSegment; segment != null; segment = (ChannelSegment)segment.getPrev()) {
            block1: for (index = BufferedChannelKt.SEGMENT_SIZE - 1; -1 < index; --index) {
                if (segment.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)index < sendersCounter) break block0;
                do lbl-1000:
                // 4 sources

                {
                    block8: {
                        block7: {
                            state = segment.getState$kotlinx_coroutines_core(index);
                            if (state != null && state != BufferedChannelKt.access$getIN_BUFFER$p()) break block7;
                            if (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.getCHANNEL_CLOSED())) ** GOTO lbl-1000
                            segment.onSlotCleaned();
                            continue block1;
                        }
                        if (!(state instanceof WaiterEB)) break block8;
                        if (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.getCHANNEL_CLOSED())) ** GOTO lbl-1000
                        suspendedReceivers = InlineList.plus-FjFbRPM(suspendedReceivers, ((WaiterEB)state).waiter);
                        segment.onCancelledRequest(index, true);
                        continue block1;
                    }
                    if (!(state instanceof Waiter)) continue block1;
                } while (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.getCHANNEL_CLOSED()));
                suspendedReceivers = InlineList.plus-FjFbRPM(suspendedReceivers, state);
                segment.onCancelledRequest(index, true);
            }
        }
        $i$f$forEachReversed-impl = false;
        var7_6 = suspendedReceivers;
        if (var7_6 != null) {
            if (!(var7_6 instanceof ArrayList)) {
                it = (Waiter)suspendedReceivers;
                $i$a$-forEachReversed-impl-BufferedChannel$cancelSuspendedReceiveRequests$1 = false;
                this.resumeReceiverOnClosedChannel(it);
            } else {
                v0 = suspendedReceivers;
                Intrinsics.checkNotNull(v0, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                list$iv = (ArrayList)v0;
                for (i$iv = list$iv.size() - 1; -1 < i$iv; --i$iv) {
                    it = (Waiter)list$iv.get(i$iv);
                    $i$a$-forEachReversed-impl-BufferedChannel$cancelSuspendedReceiveRequests$1 = false;
                    this.resumeReceiverOnClosedChannel(it);
                }
            }
        }
    }

    private final void resumeReceiverOnClosedChannel(Waiter $this$resumeReceiverOnClosedChannel) {
        this.resumeWaiterOnClosedChannel($this$resumeReceiverOnClosedChannel, true);
    }

    private final void resumeSenderOnCancelledChannel(Waiter $this$resumeSenderOnCancelledChannel) {
        this.resumeWaiterOnClosedChannel($this$resumeSenderOnCancelledChannel, false);
    }

    private final void resumeWaiterOnClosedChannel(Waiter $this$resumeWaiterOnClosedChannel, boolean receiver) {
        Waiter waiter = $this$resumeWaiterOnClosedChannel;
        if (waiter instanceof SendBroadcast) {
            ((Continuation)((SendBroadcast)$this$resumeWaiterOnClosedChannel).getCont()).resumeWith(Result.constructor-impl(false));
        } else if (waiter instanceof CancellableContinuation) {
            ((Continuation)((Object)$this$resumeWaiterOnClosedChannel)).resumeWith(Result.constructor-impl(ResultKt.createFailure(receiver ? this.getReceiveException() : this.getSendException())));
        } else if (waiter instanceof ReceiveCatching) {
            ((Continuation)((ReceiveCatching)$this$resumeWaiterOnClosedChannel).cont).resumeWith(Result.constructor-impl(ChannelResult.box-impl(ChannelResult.Companion.closed-JP2dKIU(this.getCloseCause()))));
        } else if (waiter instanceof BufferedChannelIterator) {
            ((BufferedChannelIterator)$this$resumeWaiterOnClosedChannel).tryResumeHasNextOnClosedChannel();
        } else if (waiter instanceof SelectInstance) {
            ((SelectInstance)((Object)$this$resumeWaiterOnClosedChannel)).trySelect(this, BufferedChannelKt.getCHANNEL_CLOSED());
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + $this$resumeWaiterOnClosedChannel).toString());
        }
    }

    @Override
    public boolean isClosedForSend() {
        return this.isClosedForSend0(BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this));
    }

    @ExperimentalCoroutinesApi
    public static /* synthetic */ void isClosedForSend$annotations() {
    }

    private final boolean isClosedForSend0(long $this$isClosedForSend0) {
        return this.isClosed($this$isClosedForSend0, false);
    }

    @Override
    public boolean isClosedForReceive() {
        return this.isClosedForReceive0(BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this));
    }

    @ExperimentalCoroutinesApi
    public static /* synthetic */ void isClosedForReceive$annotations() {
    }

    private final boolean isClosedForReceive0(long $this$isClosedForReceive0) {
        return this.isClosed($this$isClosedForReceive0, true);
    }

    private final boolean isClosed(long sendersAndCloseStatusCur, boolean isClosedForReceive) {
        boolean bl;
        long $this$sendersCloseStatus$iv = sendersAndCloseStatusCur;
        boolean $i$f$getSendersCloseStatus = false;
        switch ((int)($this$sendersCloseStatus$iv >> 60)) {
            case 0: {
                bl = false;
                break;
            }
            case 1: {
                bl = false;
                break;
            }
            case 2: {
                long $this$sendersCounter$iv = sendersAndCloseStatusCur;
                boolean $i$f$getSendersCounter = false;
                this.completeClose($this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL);
                if (isClosedForReceive) {
                    if (!this.hasElements$kotlinx_coroutines_core()) {
                        bl = true;
                        break;
                    }
                    bl = false;
                    break;
                }
                bl = true;
                break;
            }
            case 3: {
                long $this$sendersCounter$iv = sendersAndCloseStatusCur;
                boolean $i$f$getSendersCounter = false;
                this.completeCancel($this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL);
                bl = true;
                break;
            }
            default: {
                $this$sendersCloseStatus$iv = sendersAndCloseStatusCur;
                $i$f$getSendersCloseStatus = false;
                String string = "unexpected close status: " + (int)($this$sendersCloseStatus$iv >> 60);
                throw new IllegalStateException(string.toString());
            }
        }
        return bl;
    }

    @Override
    public boolean isEmpty() {
        if (this.isClosedForReceive()) {
            return false;
        }
        if (this.hasElements$kotlinx_coroutines_core()) {
            return false;
        }
        return !this.isClosedForReceive();
    }

    @ExperimentalCoroutinesApi
    public static /* synthetic */ void isEmpty$annotations() {
    }

    public final boolean hasElements$kotlinx_coroutines_core() {
        while (true) {
            ChannelSegment<E> segment = (ChannelSegment<E>)BufferedChannel.receiveSegment$volatile$FU.get(this);
            long r = this.getReceiversCounter$kotlinx_coroutines_core();
            long s = this.getSendersCounter$kotlinx_coroutines_core();
            if (s <= r) {
                return false;
            }
            long id = r / (long)BufferedChannelKt.SEGMENT_SIZE;
            if (segment.id != id) {
                ChannelSegment<E> channelSegment = this.findSegmentReceive(id, segment);
                if (channelSegment == null) {
                    if (((ChannelSegment)BufferedChannel.receiveSegment$volatile$FU.get(this)).id >= id) continue;
                    return false;
                }
                segment = channelSegment;
            }
            segment.cleanPrev();
            int i2 = (int)(r % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (this.isCellNonEmpty(segment, i2, r)) {
                return true;
            }
            BufferedChannel.receivers$volatile$FU.compareAndSet(this, r, r + 1L);
        }
    }

    private final boolean isCellNonEmpty(ChannelSegment<E> segment, int index, long globalIndex) {
        Object state;
        block8: {
            do {
                state = segment.getState$kotlinx_coroutines_core(index);
                if (state != null && state != BufferedChannelKt.access$getIN_BUFFER$p()) break block8;
            } while (!segment.casState$kotlinx_coroutines_core(index, state, BufferedChannelKt.access$getPOISONED$p()));
            this.expandBuffer();
            return false;
        }
        if (state == BufferedChannelKt.BUFFERED) {
            return true;
        }
        if (state == BufferedChannelKt.access$getINTERRUPTED_SEND$p()) {
            return false;
        }
        if (state == BufferedChannelKt.getCHANNEL_CLOSED()) {
            return false;
        }
        if (state == BufferedChannelKt.access$getDONE_RCV$p()) {
            return false;
        }
        if (state == BufferedChannelKt.access$getPOISONED$p()) {
            return false;
        }
        if (state == BufferedChannelKt.access$getRESUMING_BY_EB$p()) {
            return true;
        }
        if (state == BufferedChannelKt.access$getRESUMING_BY_RCV$p()) {
            return false;
        }
        return globalIndex == this.getReceiversCounter$kotlinx_coroutines_core();
    }

    /*
     * WARNING - void declaration
     */
    private final ChannelSegment<E> findSegmentSend(long id, ChannelSegment<E> startFrom) {
        ChannelSegment channelSegment;
        Object s$iv;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = BufferedChannel.sendSegment$volatile$FU;
        Function2 createNewSegment$iv = (Function2)((Object)BufferedChannelKt.createSegmentFunction());
        while (!SegmentOrClosed.isClosed-impl(s$iv = ConcurrentLinkedListKt.findSegmentInternal((Segment)startFrom, id, createNewSegment$iv))) {
            boolean bl;
            Object to$iv$iv = SegmentOrClosed.getSegment-impl(s$iv);
            while (true) {
                void handler$atomicfu$iv;
                Segment cur$iv$iv = (Segment)handler$atomicfu$iv.get(this);
                boolean bl2 = false;
                if (cur$iv$iv.id >= ((Segment)to$iv$iv).id) {
                    bl = true;
                    break;
                }
                if (!((Segment)to$iv$iv).tryIncPointers$kotlinx_coroutines_core()) {
                    bl = false;
                    break;
                }
                if (handler$atomicfu$iv.compareAndSet(this, cur$iv$iv, to$iv$iv)) {
                    if (cur$iv$iv.decPointers$kotlinx_coroutines_core()) {
                        cur$iv$iv.remove();
                    }
                    bl = true;
                    break;
                }
                if (!((Segment)to$iv$iv).decPointers$kotlinx_coroutines_core()) continue;
                ((ConcurrentLinkedListNode)to$iv$iv).remove();
            }
            if (!bl) continue;
        }
        Object it = s$iv;
        boolean bl = false;
        if (SegmentOrClosed.isClosed-impl(it)) {
            this.completeCloseOrCancel();
            if (startFrom.id * (long)BufferedChannelKt.SEGMENT_SIZE < this.getReceiversCounter$kotlinx_coroutines_core()) {
                startFrom.cleanPrev();
            }
            channelSegment = null;
        } else {
            ChannelSegment segment = (ChannelSegment)SegmentOrClosed.getSegment-impl(it);
            if (segment.id > id) {
                this.updateSendersCounterIfLower(segment.id * (long)BufferedChannelKt.SEGMENT_SIZE);
                if (segment.id * (long)BufferedChannelKt.SEGMENT_SIZE < this.getReceiversCounter$kotlinx_coroutines_core()) {
                    segment.cleanPrev();
                }
                channelSegment = null;
            } else {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    boolean bl3 = false;
                    if (!(segment.id == id)) {
                        throw new AssertionError();
                    }
                }
                channelSegment = segment;
            }
        }
        return channelSegment;
    }

    /*
     * WARNING - void declaration
     */
    private final ChannelSegment<E> findSegmentReceive(long id, ChannelSegment<E> startFrom) {
        ChannelSegment channelSegment;
        Object s$iv;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = BufferedChannel.receiveSegment$volatile$FU;
        Function2 createNewSegment$iv = (Function2)((Object)BufferedChannelKt.createSegmentFunction());
        while (!SegmentOrClosed.isClosed-impl(s$iv = ConcurrentLinkedListKt.findSegmentInternal((Segment)startFrom, id, createNewSegment$iv))) {
            boolean bl;
            Object to$iv$iv = SegmentOrClosed.getSegment-impl(s$iv);
            while (true) {
                void handler$atomicfu$iv;
                Segment cur$iv$iv = (Segment)handler$atomicfu$iv.get(this);
                boolean bl2 = false;
                if (cur$iv$iv.id >= ((Segment)to$iv$iv).id) {
                    bl = true;
                    break;
                }
                if (!((Segment)to$iv$iv).tryIncPointers$kotlinx_coroutines_core()) {
                    bl = false;
                    break;
                }
                if (handler$atomicfu$iv.compareAndSet(this, cur$iv$iv, to$iv$iv)) {
                    if (cur$iv$iv.decPointers$kotlinx_coroutines_core()) {
                        cur$iv$iv.remove();
                    }
                    bl = true;
                    break;
                }
                if (!((Segment)to$iv$iv).decPointers$kotlinx_coroutines_core()) continue;
                ((ConcurrentLinkedListNode)to$iv$iv).remove();
            }
            if (!bl) continue;
        }
        Object it = s$iv;
        boolean bl = false;
        if (SegmentOrClosed.isClosed-impl(it)) {
            this.completeCloseOrCancel();
            if (startFrom.id * (long)BufferedChannelKt.SEGMENT_SIZE < this.getSendersCounter$kotlinx_coroutines_core()) {
                startFrom.cleanPrev();
            }
            channelSegment = null;
        } else {
            ChannelSegment segment = (ChannelSegment)SegmentOrClosed.getSegment-impl(it);
            if (!this.isRendezvousOrUnlimited() && id <= this.getBufferEndCounter() / (long)BufferedChannelKt.SEGMENT_SIZE) {
                AtomicReferenceFieldUpdater handler$atomicfu$iv = BufferedChannel.bufferEndSegment$volatile$FU;
                while (true) {
                    Segment cur$iv = (Segment)handler$atomicfu$iv.get(this);
                    boolean bl3 = false;
                    if (cur$iv.id >= ((Segment)segment).id || !((Segment)segment).tryIncPointers$kotlinx_coroutines_core()) break;
                    if (handler$atomicfu$iv.compareAndSet(this, cur$iv, (Segment)segment)) {
                        if (!cur$iv.decPointers$kotlinx_coroutines_core()) break;
                        cur$iv.remove();
                        break;
                    }
                    if (!((Segment)segment).decPointers$kotlinx_coroutines_core()) continue;
                    ((Segment)segment).remove();
                }
            }
            if (segment.id > id) {
                this.updateReceiversCounterIfLower(segment.id * (long)BufferedChannelKt.SEGMENT_SIZE);
                if (segment.id * (long)BufferedChannelKt.SEGMENT_SIZE < this.getSendersCounter$kotlinx_coroutines_core()) {
                    segment.cleanPrev();
                }
                channelSegment = null;
            } else {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    boolean bl4 = false;
                    if (!(segment.id == id)) {
                        throw new AssertionError();
                    }
                }
                channelSegment = segment;
            }
        }
        return channelSegment;
    }

    /*
     * WARNING - void declaration
     */
    private final ChannelSegment<E> findSegmentBufferEnd(long id, ChannelSegment<E> startFrom, long currentBufferEndCounter) {
        ChannelSegment channelSegment;
        Object s$iv;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = BufferedChannel.bufferEndSegment$volatile$FU;
        Function2 createNewSegment$iv = (Function2)((Object)BufferedChannelKt.createSegmentFunction());
        while (!SegmentOrClosed.isClosed-impl(s$iv = ConcurrentLinkedListKt.findSegmentInternal((Segment)startFrom, id, createNewSegment$iv))) {
            boolean bl;
            Object to$iv$iv = SegmentOrClosed.getSegment-impl(s$iv);
            while (true) {
                void handler$atomicfu$iv;
                Segment cur$iv$iv = (Segment)handler$atomicfu$iv.get(this);
                boolean bl2 = false;
                if (cur$iv$iv.id >= ((Segment)to$iv$iv).id) {
                    bl = true;
                    break;
                }
                if (!((Segment)to$iv$iv).tryIncPointers$kotlinx_coroutines_core()) {
                    bl = false;
                    break;
                }
                if (handler$atomicfu$iv.compareAndSet(this, cur$iv$iv, to$iv$iv)) {
                    if (cur$iv$iv.decPointers$kotlinx_coroutines_core()) {
                        cur$iv$iv.remove();
                    }
                    bl = true;
                    break;
                }
                if (!((Segment)to$iv$iv).decPointers$kotlinx_coroutines_core()) continue;
                ((ConcurrentLinkedListNode)to$iv$iv).remove();
            }
            if (!bl) continue;
        }
        Object it = s$iv;
        boolean bl = false;
        if (SegmentOrClosed.isClosed-impl(it)) {
            this.completeCloseOrCancel();
            this.moveSegmentBufferEndToSpecifiedOrLast(id, startFrom);
            BufferedChannel.incCompletedExpandBufferAttempts$default(this, 0L, 1, null);
            channelSegment = null;
        } else {
            ChannelSegment segment = (ChannelSegment)SegmentOrClosed.getSegment-impl(it);
            if (segment.id > id) {
                if (BufferedChannel.bufferEnd$volatile$FU.compareAndSet(this, currentBufferEndCounter + 1L, segment.id * (long)BufferedChannelKt.SEGMENT_SIZE)) {
                    this.incCompletedExpandBufferAttempts(segment.id * (long)BufferedChannelKt.SEGMENT_SIZE - currentBufferEndCounter);
                } else {
                    BufferedChannel.incCompletedExpandBufferAttempts$default(this, 0L, 1, null);
                }
                channelSegment = null;
            } else {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    boolean bl3 = false;
                    if (!(segment.id == id)) {
                        throw new AssertionError();
                    }
                }
                channelSegment = segment;
            }
        }
        return channelSegment;
    }

    private final void moveSegmentBufferEndToSpecifiedOrLast(long id, ChannelSegment<E> startFrom) {
        ChannelSegment segment = startFrom;
        while (segment.id < id && (ChannelSegment)segment.getNext() != null) {
        }
        while (true) {
            boolean bl;
            if (segment.isRemoved() && (ChannelSegment)segment.getNext() != null) {
                continue;
            }
            AtomicReferenceFieldUpdater handler$atomicfu$iv = BufferedChannel.bufferEndSegment$volatile$FU;
            while (true) {
                Segment cur$iv = (Segment)handler$atomicfu$iv.get(this);
                boolean bl2 = false;
                if (cur$iv.id >= ((Segment)segment).id) {
                    bl = true;
                    break;
                }
                if (!((Segment)segment).tryIncPointers$kotlinx_coroutines_core()) {
                    bl = false;
                    break;
                }
                if (handler$atomicfu$iv.compareAndSet(this, cur$iv, (Segment)segment)) {
                    if (cur$iv.decPointers$kotlinx_coroutines_core()) {
                        cur$iv.remove();
                    }
                    bl = true;
                    break;
                }
                if (!((Segment)segment).decPointers$kotlinx_coroutines_core()) continue;
                ((Segment)segment).remove();
            }
            if (bl) break;
        }
    }

    private final void updateSendersCounterIfLower(long value) {
        long update;
        long cur;
        BufferedChannel bufferedChannel = this;
        AtomicLongFieldUpdater handler$atomicfu$iv = BufferedChannel.sendersAndCloseStatus$volatile$FU;
        do {
            cur = handler$atomicfu$iv.get(this);
            boolean bl = false;
            long $this$sendersCounter$iv = cur;
            boolean $i$f$getSendersCounter = false;
            long curCounter = $this$sendersCounter$iv & 0xFFFFFFFFFFFFFFFL;
            if (curCounter >= value) {
                return;
            }
            long $this$sendersCloseStatus$iv = cur;
            boolean $i$f$getSendersCloseStatus = false;
            update = BufferedChannelKt.access$constructSendersAndCloseStatus(curCounter, (int)($this$sendersCloseStatus$iv >> 60));
        } while (!BufferedChannel.sendersAndCloseStatus$volatile$FU.compareAndSet(this, cur, update));
    }

    private final void updateReceiversCounterIfLower(long value) {
        long cur;
        BufferedChannel bufferedChannel = this;
        AtomicLongFieldUpdater handler$atomicfu$iv = BufferedChannel.receivers$volatile$FU;
        do {
            cur = handler$atomicfu$iv.get(this);
            boolean bl = false;
            if (cur < value) continue;
            return;
        } while (!BufferedChannel.receivers$volatile$FU.compareAndSet(this, cur, value));
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public String toString() {
        Object t;
        void $this$filterTo$iv$iv;
        StringBuilder sb = new StringBuilder();
        long $this$sendersCloseStatus$iv22 = BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this);
        boolean $i$f$getSendersCloseStatus22 = false;
        switch ((int)($this$sendersCloseStatus$iv22 >> 60)) {
            case 2: {
                sb.append("closed,");
                break;
            }
            case 3: {
                sb.append("cancelled,");
            }
        }
        sb.append("capacity=" + this.capacity + ',');
        sb.append("data=[");
        ChannelSegment[] $this$sendersCloseStatus$iv22 = new ChannelSegment[]{BufferedChannel.receiveSegment$volatile$FU.get(this), BufferedChannel.sendSegment$volatile$FU.get(this), BufferedChannel.bufferEndSegment$volatile$FU.get(this)};
        Iterable $this$filter$iv = CollectionsKt.listOf($this$sendersCloseStatus$iv22);
        boolean $i$f$filter = false;
        Iterable $i$f$getSendersCloseStatus22 = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ChannelSegment it = (ChannelSegment)element$iv$iv;
            boolean bl = false;
            if (!(it != BufferedChannelKt.access$getNULL_SEGMENT$p())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$minBy$iv = (List)destination$iv$iv;
        boolean $i$f$minByOrThrow = false;
        Iterator iterator$iv = $this$minBy$iv.iterator();
        if (!iterator$iv.hasNext()) {
            throw new NoSuchElementException();
        }
        Object minElem$iv = iterator$iv.next();
        if (!iterator$iv.hasNext()) {
            t = minElem$iv;
        } else {
            ChannelSegment it = (ChannelSegment)minElem$iv;
            boolean bl = false;
            long minValue$iv = it.id;
            do {
                Object e$iv = iterator$iv.next();
                ChannelSegment it2 = (ChannelSegment)e$iv;
                $i$a$-minByOrThrow-BufferedChannel$toString$firstSegment$2 = false;
                long v$iv = it2.id;
                if (minValue$iv <= v$iv) continue;
                minElem$iv = e$iv;
                minValue$iv = v$iv;
            } while (iterator$iv.hasNext());
            t = minElem$iv;
        }
        ChannelSegment firstSegment = (ChannelSegment)t;
        long r = this.getReceiversCounter$kotlinx_coroutines_core();
        long s = this.getSendersCounter$kotlinx_coroutines_core();
        ChannelSegment segment = firstSegment;
        block6: while (true) {
            int n = BufferedChannelKt.SEGMENT_SIZE;
            for (int i2 = 0; i2 < n; ++i2) {
                String cellStateString;
                String string;
                long globalCellIndex = segment.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)i2;
                if (globalCellIndex >= s && globalCellIndex >= r) break block6;
                Object cellState = segment.getState$kotlinx_coroutines_core(i2);
                Object element = segment.getElement$kotlinx_coroutines_core(i2);
                Object object = cellState;
                if (object instanceof CancellableContinuation) {
                    string = globalCellIndex < r && globalCellIndex >= s ? "receive" : (globalCellIndex < s && globalCellIndex >= r ? "send" : "cont");
                } else if (object instanceof SelectInstance) {
                    string = globalCellIndex < r && globalCellIndex >= s ? "onReceive" : (globalCellIndex < s && globalCellIndex >= r ? "onSend" : "select");
                } else if (object instanceof ReceiveCatching) {
                    string = "receiveCatching";
                } else if (object instanceof SendBroadcast) {
                    string = "sendBroadcast";
                } else if (object instanceof WaiterEB) {
                    string = "EB(" + cellState + ')';
                } else if (Intrinsics.areEqual(object, BufferedChannelKt.access$getRESUMING_BY_RCV$p()) ? true : Intrinsics.areEqual(object, BufferedChannelKt.access$getRESUMING_BY_EB$p())) {
                    string = "resuming_sender";
                } else {
                    Object object2 = object;
                    if ((((((object2 == null ? true : Intrinsics.areEqual(object2, BufferedChannelKt.access$getIN_BUFFER$p())) ? true : Intrinsics.areEqual(object, BufferedChannelKt.access$getDONE_RCV$p())) ? true : Intrinsics.areEqual(object, BufferedChannelKt.access$getPOISONED$p())) ? true : Intrinsics.areEqual(object, BufferedChannelKt.access$getINTERRUPTED_RCV$p())) ? true : Intrinsics.areEqual(object, BufferedChannelKt.access$getINTERRUPTED_SEND$p())) ? true : Intrinsics.areEqual(object, BufferedChannelKt.getCHANNEL_CLOSED())) continue;
                    string = cellStateString = cellState.toString();
                }
                if (element != null) {
                    sb.append('(' + cellStateString + ',' + element + "),");
                    continue;
                }
                sb.append(cellStateString + ',');
            }
            if ((ChannelSegment)segment.getNext() == null) break;
        }
        if (StringsKt.last(sb) == ',') {
            Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final String toStringDebug$kotlinx_coroutines_core() {
        Object t;
        void $this$filterTo$iv$iv;
        StringBuilder sb = new StringBuilder();
        long $this$sendersCloseStatus$iv = BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this);
        boolean $i$f$getSendersCloseStatus = false;
        sb.append("S=" + this.getSendersCounter$kotlinx_coroutines_core() + ",R=" + this.getReceiversCounter$kotlinx_coroutines_core() + ",B=" + this.getBufferEndCounter() + ",B'=" + BufferedChannel.completedExpandBuffersAndPauseFlag$volatile$FU.get(this) + ",C=" + (int)($this$sendersCloseStatus$iv >> 60) + ',');
        long $this$sendersCloseStatus$iv22 = BufferedChannel.sendersAndCloseStatus$volatile$FU.get(this);
        boolean $i$f$getSendersCloseStatus22 = false;
        switch ((int)($this$sendersCloseStatus$iv22 >> 60)) {
            case 1: {
                sb.append("CANCELLATION_STARTED,");
                break;
            }
            case 2: {
                sb.append("CLOSED,");
                break;
            }
            case 3: {
                sb.append("CANCELLED,");
            }
        }
        sb.append("SEND_SEGM=" + DebugStringsKt.getHexAddress(BufferedChannel.sendSegment$volatile$FU.get(this)) + ",RCV_SEGM=" + DebugStringsKt.getHexAddress(BufferedChannel.receiveSegment$volatile$FU.get(this)));
        if (!this.isRendezvousOrUnlimited()) {
            sb.append(",EB_SEGM=" + DebugStringsKt.getHexAddress(BufferedChannel.bufferEndSegment$volatile$FU.get(this)));
        }
        sb.append("  ");
        ChannelSegment[] $this$sendersCloseStatus$iv22 = new ChannelSegment[]{BufferedChannel.receiveSegment$volatile$FU.get(this), BufferedChannel.sendSegment$volatile$FU.get(this), BufferedChannel.bufferEndSegment$volatile$FU.get(this)};
        Iterable $this$filter$iv = CollectionsKt.listOf($this$sendersCloseStatus$iv22);
        boolean $i$f$filter = false;
        Iterable $i$f$getSendersCloseStatus22 = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ChannelSegment it = (ChannelSegment)element$iv$iv;
            boolean bl = false;
            if (!(it != BufferedChannelKt.access$getNULL_SEGMENT$p())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$minBy$iv = (List)destination$iv$iv;
        boolean $i$f$minByOrThrow = false;
        Iterator iterator$iv = $this$minBy$iv.iterator();
        if (!iterator$iv.hasNext()) {
            throw new NoSuchElementException();
        }
        Object minElem$iv = iterator$iv.next();
        if (!iterator$iv.hasNext()) {
            t = minElem$iv;
        } else {
            ChannelSegment it = (ChannelSegment)minElem$iv;
            boolean bl = false;
            long minValue$iv = it.id;
            do {
                Object e$iv = iterator$iv.next();
                ChannelSegment it2 = (ChannelSegment)e$iv;
                $i$a$-minByOrThrow-BufferedChannel$toStringDebug$firstSegment$2 = false;
                long v$iv = it2.id;
                if (minValue$iv <= v$iv) continue;
                minElem$iv = e$iv;
                minValue$iv = v$iv;
            } while (iterator$iv.hasNext());
            t = minElem$iv;
        }
        ChannelSegment firstSegment = (ChannelSegment)t;
        ChannelSegment segment = null;
        segment = firstSegment;
        while (true) {
            ChannelSegment channelSegment = (ChannelSegment)segment.getPrev();
            sb.append(DebugStringsKt.getHexAddress(segment) + "=[" + (segment.isRemoved() ? "*" : "") + segment.id + ",prev=" + (channelSegment != null ? DebugStringsKt.getHexAddress(channelSegment) : null) + ',');
            int n = BufferedChannelKt.SEGMENT_SIZE;
            for (int j = 0; j < n; ++j) {
                int i2 = j;
                boolean bl = false;
                Object cellState = segment.getState$kotlinx_coroutines_core(i2);
                Object element = segment.getElement$kotlinx_coroutines_core(i2);
                Object object = cellState;
                String cellStateString = object instanceof CancellableContinuation ? "cont" : (object instanceof SelectInstance ? "select" : (object instanceof ReceiveCatching ? "receiveCatching" : (object instanceof SendBroadcast ? "send(broadcast)" : (object instanceof WaiterEB ? "EB(" + cellState + ')' : String.valueOf(cellState)))));
                sb.append("" + '[' + i2 + "]=(" + cellStateString + ',' + element + "),");
            }
            ChannelSegment channelSegment2 = (ChannelSegment)segment.getNext();
            sb.append("next=" + (channelSegment2 != null ? DebugStringsKt.getHexAddress(channelSegment2) : null) + "]  ");
            if ((ChannelSegment)segment.getNext() == null) break;
        }
        return sb.toString();
    }

    /*
     * Unable to fully structure code
     */
    public final void checkSegmentStructureInvariants() {
        if (this.isRendezvousOrUnlimited()) {
            if (!(BufferedChannel.getBufferEndSegment$volatile$FU().get(this) == BufferedChannelKt.access$getNULL_SEGMENT$p())) {
                $i$a$-check-BufferedChannel$checkSegmentStructureInvariants$1 = false;
                $i$a$-check-BufferedChannel$checkSegmentStructureInvariants$1 = "bufferEndSegment must be NULL_SEGMENT for rendezvous and unlimited channels; they do not manipulate it.\nChannel state: " + this;
                throw new IllegalStateException($i$a$-check-BufferedChannel$checkSegmentStructureInvariants$1.toString());
            }
        } else if (!(((ChannelSegment)BufferedChannel.getReceiveSegment$volatile$FU().get(this)).id <= ((ChannelSegment)BufferedChannel.getBufferEndSegment$volatile$FU().get(this)).id)) {
            $i$a$-check-BufferedChannel$checkSegmentStructureInvariants$2 = false;
            $i$a$-check-BufferedChannel$checkSegmentStructureInvariants$2 = "bufferEndSegment should not have lower id than receiveSegment.\nChannel state: " + this;
            throw new IllegalStateException($i$a$-check-BufferedChannel$checkSegmentStructureInvariants$2.toString());
        }
        $i$a$-check-BufferedChannel$checkSegmentStructureInvariants$2 = new ChannelSegment[]{BufferedChannel.getReceiveSegment$volatile$FU().get(this), BufferedChannel.getSendSegment$volatile$FU().get(this), BufferedChannel.getBufferEndSegment$volatile$FU().get(this)};
        $this$filter$iv = CollectionsKt.listOf($i$a$-check-BufferedChannel$checkSegmentStructureInvariants$2);
        $i$f$filter = false;
        var4_8 = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            it = (ChannelSegment)element$iv$iv;
            $i$a$-filter-BufferedChannel$checkSegmentStructureInvariants$firstSegment$1 = false;
            if (!(it != BufferedChannelKt.access$getNULL_SEGMENT$p())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$minBy$iv = (List)destination$iv$iv;
        $i$f$minByOrThrow = false;
        iterator$iv = $this$minBy$iv.iterator();
        if (!iterator$iv.hasNext()) {
            throw new NoSuchElementException();
        }
        minElem$iv = iterator$iv.next();
        if (!iterator$iv.hasNext()) {
            v0 = minElem$iv;
        } else {
            it = (ChannelSegment)minElem$iv;
            $i$a$-minByOrThrow-BufferedChannel$checkSegmentStructureInvariants$firstSegment$2 = false;
            minValue$iv = it.id;
            do {
                e$iv = iterator$iv.next();
                it = (ChannelSegment)e$iv;
                $i$a$-minByOrThrow-BufferedChannel$checkSegmentStructureInvariants$firstSegment$2 = false;
                v$iv = it.id;
                if (minValue$iv <= v$iv) continue;
                minElem$iv = e$iv;
                minValue$iv = v$iv;
            } while (iterator$iv.hasNext());
            v0 = minElem$iv;
        }
        firstSegment = (ChannelSegment)v0;
        if (!(firstSegment.getPrev() == null)) {
            $i$a$-check-BufferedChannel$checkSegmentStructureInvariants$3 = false;
            $i$a$-check-BufferedChannel$checkSegmentStructureInvariants$3 = "All processed segments should be unreachable from the data structure, but the `prev` link of the leftmost segment is non-null.\nChannel state: " + this;
            throw new IllegalStateException($i$a$-check-BufferedChannel$checkSegmentStructureInvariants$3.toString());
        }
        segment = firstSegment;
        while (segment.getNext() != null) {
            v1 = segment.getNext();
            Intrinsics.checkNotNull(v1);
            if (((ChannelSegment)v1).getPrev() == null) ** GOTO lbl-1000
            v2 = segment.getNext();
            Intrinsics.checkNotNull(v2);
            if (((ChannelSegment)v2).getPrev() == segment) lbl-1000:
            // 2 sources

            {
                v3 = true;
            } else {
                v3 = false;
            }
            if (!v3) {
                $i$a$-check-BufferedChannel$checkSegmentStructureInvariants$4 = false;
                $i$a$-check-BufferedChannel$checkSegmentStructureInvariants$4 = "The `segment.next.prev === segment` invariant is violated.\nChannel state: " + this;
                throw new IllegalStateException($i$a$-check-BufferedChannel$checkSegmentStructureInvariants$4.toString());
            }
            interruptedOrClosedCells = 0;
            minElem$iv = BufferedChannelKt.SEGMENT_SIZE;
            for (i = 0; i < minElem$iv; ++i) {
                state = segment.getState$kotlinx_coroutines_core(i);
                if (Intrinsics.areEqual(state, BufferedChannelKt.BUFFERED) || state instanceof Waiter) continue;
                if ((Intrinsics.areEqual(state, BufferedChannelKt.access$getINTERRUPTED_RCV$p()) != false ? true : Intrinsics.areEqual(state, BufferedChannelKt.access$getINTERRUPTED_SEND$p())) != false ? true : Intrinsics.areEqual(state, BufferedChannelKt.getCHANNEL_CLOSED())) {
                    if (!(segment.getElement$kotlinx_coroutines_core(i) == null)) {
                        var9_24 = "Check failed.";
                        throw new IllegalStateException(var9_24.toString());
                    }
                    ++interruptedOrClosedCells;
                    continue;
                }
                if (Intrinsics.areEqual(state, BufferedChannelKt.access$getPOISONED$p()) != false ? true : Intrinsics.areEqual(state, BufferedChannelKt.access$getDONE_RCV$p())) {
                    if (segment.getElement$kotlinx_coroutines_core(i) == null) continue;
                    var9_25 = "Check failed.";
                    throw new IllegalStateException(var9_25.toString());
                }
                throw new IllegalStateException(("Unexpected segment cell state: " + state + ".\nChannel state: " + this).toString());
            }
            if (interruptedOrClosedCells == BufferedChannelKt.SEGMENT_SIZE && !(segment == BufferedChannel.getReceiveSegment$volatile$FU().get(this) || segment == BufferedChannel.getSendSegment$volatile$FU().get(this) || segment == BufferedChannel.getBufferEndSegment$volatile$FU().get(this))) {
                $i$a$-check-BufferedChannel$checkSegmentStructureInvariants$5 = false;
                var5_14 = "Logically removed segment is reachable.\nChannel state: " + this;
                throw new IllegalStateException(var5_14.toString());
            }
            v4 = segment.getNext();
            Intrinsics.checkNotNull(v4);
            segment = (ChannelSegment)v4;
        }
    }

    @Override
    @Deprecated(message="Deprecated in the favour of 'trySend' method", replaceWith=@ReplaceWith(expression="trySend(element).isSuccess", imports={}), level=DeprecationLevel.ERROR)
    public boolean offer(E element) {
        return Channel.DefaultImpls.offer(this, element);
    }

    @Override
    @Deprecated(message="Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith=@ReplaceWith(expression="tryReceive().getOrNull()", imports={}), level=DeprecationLevel.ERROR)
    @Nullable
    public E poll() {
        return Channel.DefaultImpls.poll(this);
    }

    @Override
    @Deprecated(message="Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith=@ReplaceWith(expression="receiveCatching().getOrNull()", imports={}), level=DeprecationLevel.ERROR)
    @LowPriorityInOverloadResolution
    @Nullable
    public Object receiveOrNull(@NotNull Continuation<? super E> $completion) {
        return Channel.DefaultImpls.receiveOrNull(this, $completion);
    }

    private final /* synthetic */ void update$atomicfu(Object dispatchReceiver$atomicfu, AtomicLongFieldUpdater handler$atomicfu, Function1<? super Long, Long> action$atomicfu) {
        Long l;
        long l2;
        while (!handler$atomicfu.compareAndSet(dispatchReceiver$atomicfu, l2 = handler$atomicfu.get(dispatchReceiver$atomicfu), ((Number)(l = action$atomicfu.invoke((Long)l2))).longValue())) {
        }
    }

    private final /* synthetic */ Object getAndUpdate$atomicfu(Object dispatchReceiver$atomicfu, AtomicReferenceFieldUpdater handler$atomicfu, Function1<Object, ? extends Object> action$atomicfu) {
        Object object;
        Object v;
        while (!handler$atomicfu.compareAndSet(dispatchReceiver$atomicfu, v = handler$atomicfu.get(dispatchReceiver$atomicfu), object = action$atomicfu.invoke(v))) {
        }
        return v;
    }

    private final /* synthetic */ void loop$atomicfu(Object dispatchReceiver$atomicfu, AtomicReferenceFieldUpdater handler$atomicfu, Function1<Object, Unit> action$atomicfu) {
        while (true) {
            action$atomicfu.invoke(handler$atomicfu.get(dispatchReceiver$atomicfu));
        }
    }

    private final /* synthetic */ void loop$atomicfu(Object dispatchReceiver$atomicfu, AtomicLongFieldUpdater handler$atomicfu, Function1<? super Long, Unit> action$atomicfu) {
        while (true) {
            long l = handler$atomicfu.get(dispatchReceiver$atomicfu);
            action$atomicfu.invoke((Long)l);
        }
    }

    public static final /* synthetic */ Object access$onClosedSend(BufferedChannel $this, Object element, Continuation $completion) {
        return $this.onClosedSend(element, $completion);
    }

    public static final /* synthetic */ Object access$sendOnNoWaiterSuspend(BufferedChannel $this, ChannelSegment segment, int index, Object element, long s, Continuation $completion) {
        return $this.sendOnNoWaiterSuspend(segment, index, element, s, $completion);
    }

    public static final /* synthetic */ Object access$receiveOnNoWaiterSuspend(BufferedChannel $this, ChannelSegment segment, int index, long r, Continuation $completion) {
        return $this.receiveOnNoWaiterSuspend(segment, index, r, $completion);
    }

    public static final /* synthetic */ Object access$receiveCatchingOnNoWaiterSuspend-GKJJFZk(BufferedChannel $this, ChannelSegment segment, int index, long r, Continuation $completion) {
        return $this.receiveCatchingOnNoWaiterSuspend-GKJJFZk(segment, index, r, $completion);
    }

    public static final /* synthetic */ Object access$processResultSelectSend(BufferedChannel $this, Object ignoredParam, Object selectResult) {
        return $this.processResultSelectSend(ignoredParam, selectResult);
    }

    public static final /* synthetic */ void access$registerSelectForReceive(BufferedChannel $this, SelectInstance select, Object ignoredParam) {
        $this.registerSelectForReceive(select, ignoredParam);
    }

    public static final /* synthetic */ Object access$processResultSelectReceive(BufferedChannel $this, Object ignoredParam, Object selectResult) {
        return $this.processResultSelectReceive(ignoredParam, selectResult);
    }

    public static final /* synthetic */ Object access$processResultSelectReceiveCatching(BufferedChannel $this, Object ignoredParam, Object selectResult) {
        return $this.processResultSelectReceiveCatching(ignoredParam, selectResult);
    }

    public static final /* synthetic */ Object access$processResultSelectReceiveOrNull(BufferedChannel $this, Object ignoredParam, Object selectResult) {
        return $this.processResultSelectReceiveOrNull(ignoredParam, selectResult);
    }

    public static final /* synthetic */ void access$onClosedReceiveCatchingOnNoWaiterSuspend(BufferedChannel $this, CancellableContinuation cont) {
        $this.onClosedReceiveCatchingOnNoWaiterSuspend(cont);
    }

    static {
        sendersAndCloseStatus$volatile$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus$volatile");
        receivers$volatile$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers$volatile");
        bufferEnd$volatile$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd$volatile");
        completedExpandBuffersAndPauseFlag$volatile$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag$volatile");
        sendSegment$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment$volatile");
        receiveSegment$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment$volatile");
        bufferEndSegment$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment$volatile");
        _closeCause$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause$volatile");
        closeHandler$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler$volatile");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u0006H\u0096B\u00a2\u0006\u0002\u0010\nJ,\u0010\u000b\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00142\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0016\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\u0013\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0014R\u001a\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;", "Lkotlinx/coroutines/channels/ChannelIterator;", "Lkotlinx/coroutines/Waiter;", "(Lkotlinx/coroutines/channels/BufferedChannel;)V", "continuation", "Lkotlinx/coroutines/CancellableContinuationImpl;", "", "receiveResult", "", "hasNext", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasNextOnNoWaiterSuspend", "segment", "Lkotlinx/coroutines/channels/ChannelSegment;", "index", "", "r", "", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeOnCancellation", "", "Lkotlinx/coroutines/internal/Segment;", "next", "()Ljava/lang/Object;", "onClosedHasNext", "onClosedHasNextNoWaiterSuspend", "tryResumeHasNext", "element", "(Ljava/lang/Object;)Z", "tryResumeHasNextOnClosedChannel", "kotlinx-coroutines-core"})
    @SourceDebugExtension(value={"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n+ 2 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3086:1\n909#2,52:3087\n987#2,8:3143\n881#2:3151\n905#2,33:3152\n997#2:3185\n939#2,14:3186\n958#2,3:3201\n1002#2,6:3204\n336#3,4:3139\n340#3,8:3210\n905#4:3200\n57#5,2:3218\n57#5,2:3221\n1#6:3220\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n*L\n1618#1:3087,52\n1655#1:3143,8\n1655#1:3151\n1655#1:3152,33\n1655#1:3185\n1655#1:3186,14\n1655#1:3201,3\n1655#1:3204,6\n1653#1:3139,4\n1653#1:3210,8\n1655#1:3200\n1691#1:3218,2\n1739#1:3221,2\n*E\n"})
    private final class BufferedChannelIterator
    implements ChannelIterator<E>,
    Waiter {
        @Nullable
        private Object receiveResult = BufferedChannelKt.access$getNO_RECEIVE_RESULT$p();
        @Nullable
        private CancellableContinuationImpl<? super Boolean> continuation;

        /*
         * WARNING - void declaration
         */
        @Override
        @Nullable
        public Object hasNext(@NotNull Continuation<? super Boolean> $completion) {
            Boolean bl;
            block4: {
                Object updCellResult$iv;
                int i$iv;
                long r$iv;
                void this_$iv;
                BufferedChannel bufferedChannel = BufferedChannel.this;
                Object waiter$iv = null;
                boolean $i$f$receiveImpl = false;
                ChannelSegment segment$iv = (ChannelSegment)BufferedChannel.receiveSegment$volatile$FU.get(this_$iv);
                while (true) {
                    if (this_$iv.isClosedForReceive()) {
                        boolean bl2 = false;
                        bl = Boxing.boxBoolean(this.onClosedHasNext());
                        break block4;
                    }
                    r$iv = BufferedChannel.receivers$volatile$FU.getAndIncrement(this_$iv);
                    long id$iv = r$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
                    i$iv = (int)(r$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
                    if (segment$iv.id != id$iv && ((BufferedChannel)this_$iv).findSegmentReceive(id$iv, segment$iv) == null) continue;
                    updCellResult$iv = ((BufferedChannel)this_$iv).updateCellReceive(segment$iv, i$iv, r$iv, waiter$iv);
                    if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND$p()) {
                        boolean bl3 = false;
                        throw new IllegalStateException("unreachable".toString());
                    }
                    if (updCellResult$iv != BufferedChannelKt.access$getFAILED$p()) break;
                    if (r$iv >= this_$iv.getSendersCounter$kotlinx_coroutines_core()) continue;
                    segment$iv.cleanPrev();
                }
                if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                    void r;
                    void i2;
                    long l = r$iv;
                    int n = i$iv;
                    ChannelSegment segm = segment$iv;
                    boolean bl4 = false;
                    return this.hasNextOnNoWaiterSuspend(segm, (int)i2, (long)r, $completion);
                }
                segment$iv.cleanPrev();
                Object element = updCellResult$iv;
                boolean bl5 = false;
                this.receiveResult = element;
                bl = Boxing.boxBoolean(true);
            }
            return bl;
        }

        private final boolean onClosedHasNext() {
            this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
            Throwable throwable = BufferedChannel.this.getCloseCause();
            if (throwable == null) {
                return false;
            }
            Throwable cause = throwable;
            throw StackTraceRecoveryKt.recoverStackTrace(cause);
        }

        private final Object hasNextOnNoWaiterSuspend(ChannelSegment<E> segment, int index, long r, Continuation<? super Boolean> $completion) {
            CancellableContinuationImpl<? super Boolean> cancellable$iv;
            block11: {
                BufferedChannel bufferedChannel = BufferedChannel.this;
                boolean $i$f$suspendCancellableCoroutineReusable = false;
                Continuation<? super Boolean> uCont$iv = $completion;
                boolean bl = false;
                cancellable$iv = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(uCont$iv));
                try {
                    CancellableContinuationImpl<? super Boolean> cont = cancellable$iv;
                    boolean bl2 = false;
                    this.continuation = cont;
                    BufferedChannel this_$iv = bufferedChannel;
                    boolean $i$f$receiveImplOnNoWaiter = false;
                    Object updCellResult$iv = this_$iv.updateCellReceive(segment, index, r, this);
                    if (updCellResult$iv == BufferedChannelKt.access$getSUSPEND$p()) {
                        this_$iv.prepareReceiverForSuspension(this, segment, index);
                        break block11;
                    }
                    if (updCellResult$iv == BufferedChannelKt.access$getFAILED$p()) {
                        Object updCellResult$iv$iv;
                        int i$iv$iv;
                        if (r < this_$iv.getSendersCounter$kotlinx_coroutines_core()) {
                            segment.cleanPrev();
                        }
                        boolean $i$f$receiveImpl = false;
                        ChannelSegment segment$iv$iv = (ChannelSegment)BufferedChannel.receiveSegment$volatile$FU.get(this_$iv);
                        while (true) {
                            if (this_$iv.isClosedForReceive()) {
                                boolean bl3 = false;
                                this.onClosedHasNextNoWaiterSuspend();
                                break block11;
                            }
                            long r$iv$iv = BufferedChannel.receivers$volatile$FU.getAndIncrement(this_$iv);
                            long id$iv$iv = r$iv$iv / (long)BufferedChannelKt.SEGMENT_SIZE;
                            i$iv$iv = (int)(r$iv$iv % (long)BufferedChannelKt.SEGMENT_SIZE);
                            if (segment$iv$iv.id != id$iv$iv && this_$iv.findSegmentReceive(id$iv$iv, segment$iv$iv) == null) continue;
                            updCellResult$iv$iv = this_$iv.updateCellReceive(segment$iv$iv, i$iv$iv, r$iv$iv, this);
                            if (updCellResult$iv$iv == BufferedChannelKt.access$getSUSPEND$p()) {
                                Waiter waiter = (Waiter)this instanceof Waiter ? (Waiter)this : null;
                                if (waiter != null) {
                                    this_$iv.prepareReceiverForSuspension(waiter, segment$iv$iv, i$iv$iv);
                                }
                                boolean bl4 = false;
                                break block11;
                            }
                            if (updCellResult$iv$iv != BufferedChannelKt.access$getFAILED$p()) break;
                            if (r$iv$iv >= this_$iv.getSendersCounter$kotlinx_coroutines_core()) continue;
                            segment$iv$iv.cleanPrev();
                        }
                        if (updCellResult$iv$iv == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                            int n = i$iv$iv;
                            ChannelSegment channelSegment = segment$iv$iv;
                            boolean bl5 = false;
                            throw new IllegalStateException("unexpected".toString());
                        }
                        segment$iv$iv.cleanPrev();
                        Object element = updCellResult$iv$iv;
                        boolean bl6 = false;
                        this.receiveResult = element;
                        this.continuation = null;
                        Function1 function1 = bufferedChannel.onUndeliveredElement;
                        cont.resume(Boxing.boxBoolean(true), function1 != null ? OnUndeliveredElementKt.bindCancellationFun(function1, element, cont.getContext()) : null);
                        break block11;
                    }
                    segment.cleanPrev();
                    Object element = updCellResult$iv;
                    boolean bl7 = false;
                    this.receiveResult = element;
                    this.continuation = null;
                    Function1 function1 = bufferedChannel.onUndeliveredElement;
                    cont.resume(Boxing.boxBoolean(true), function1 != null ? OnUndeliveredElementKt.bindCancellationFun(function1, element, cont.getContext()) : null);
                }
                catch (Throwable e$iv) {
                    cancellable$iv.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                    throw e$iv;
                }
            }
            Object object = cancellable$iv.getResult();
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended($completion);
            }
            return object;
        }

        @Override
        public void invokeOnCancellation(@NotNull Segment<?> segment, int index) {
            block0: {
                CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.continuation;
                if (cancellableContinuationImpl == null) break block0;
                cancellableContinuationImpl.invokeOnCancellation(segment, index);
            }
        }

        private final void onClosedHasNextNoWaiterSuspend() {
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.continuation;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            CancellableContinuationImpl<? super Boolean> cont = cancellableContinuationImpl;
            this.continuation = null;
            this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
            Throwable cause = BufferedChannel.this.getCloseCause();
            if (cause == null) {
                ((Continuation)cont).resumeWith(Result.constructor-impl(false));
            } else {
                Continuation continuation = cont;
                boolean $i$f$recoverStackTrace = false;
                Throwable throwable = !DebugKt.getRECOVER_STACK_TRACES() || !((Continuation)cont instanceof CoroutineStackFrame) ? cause : StackTraceRecoveryKt.access$recoverFromStackFrame(cause, (CoroutineStackFrame)((Object)((Continuation)cont)));
                continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(throwable)));
            }
        }

        @Override
        public E next() {
            Object result2 = this.receiveResult;
            if (!(result2 != BufferedChannelKt.access$getNO_RECEIVE_RESULT$p())) {
                boolean bl = false;
                String string = "`hasNext()` has not been invoked";
                throw new IllegalStateException(string.toString());
            }
            this.receiveResult = BufferedChannelKt.access$getNO_RECEIVE_RESULT$p();
            if (result2 == BufferedChannelKt.getCHANNEL_CLOSED()) {
                throw StackTraceRecoveryKt.recoverStackTrace(BufferedChannel.this.getReceiveException());
            }
            return result2;
        }

        public final boolean tryResumeHasNext(E element) {
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.continuation;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            CancellableContinuationImpl<? super Boolean> cont = cancellableContinuationImpl;
            this.continuation = null;
            this.receiveResult = element;
            Function1 function1 = BufferedChannel.this.onUndeliveredElement;
            return BufferedChannelKt.access$tryResume0(cont, true, function1 != null ? OnUndeliveredElementKt.bindCancellationFun(function1, element, cont.getContext()) : null);
        }

        public final void tryResumeHasNextOnClosedChannel() {
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.continuation;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            CancellableContinuationImpl<? super Boolean> cont = cancellableContinuationImpl;
            this.continuation = null;
            this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
            Throwable cause = BufferedChannel.this.getCloseCause();
            if (cause == null) {
                ((Continuation)cont).resumeWith(Result.constructor-impl(false));
            } else {
                Continuation continuation = cont;
                boolean $i$f$recoverStackTrace = false;
                Throwable throwable = !DebugKt.getRECOVER_STACK_TRACES() || !((Continuation)cont instanceof CoroutineStackFrame) ? cause : StackTraceRecoveryKt.access$recoverFromStackFrame(cause, (CoroutineStackFrame)((Object)((Continuation)cont)));
                continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(throwable)));
            }
        }

        @Override
        @Deprecated(message="Since 1.3.0, binary compatibility with versions <= 1.2.x", level=DeprecationLevel.HIDDEN)
        @JvmName(name="next")
        public /* synthetic */ Object next(Continuation $completion) {
            return ChannelIterator.DefaultImpls.next(this, $completion);
        }

        public static final /* synthetic */ Object access$hasNextOnNoWaiterSuspend(BufferedChannelIterator $this, ChannelSegment segment, int index, long r, Continuation $completion) {
            return $this.hasNextOnNoWaiterSuspend(segment, index, r, $completion);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u001d\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000e"}, d2={"Lkotlinx/coroutines/channels/BufferedChannel$SendBroadcast;", "Lkotlinx/coroutines/Waiter;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/CancellableContinuation;)V", "getCont", "()Lkotlinx/coroutines/CancellableContinuation;", "invokeOnCancellation", "", "segment", "Lkotlinx/coroutines/internal/Segment;", "index", "", "kotlinx-coroutines-core"})
    private static final class SendBroadcast
    implements Waiter {
        @NotNull
        private final CancellableContinuation<Boolean> cont;
        private final /* synthetic */ CancellableContinuationImpl<Boolean> $$delegate_0;

        public SendBroadcast(@NotNull CancellableContinuation<? super Boolean> cont) {
            this.cont = cont;
            Intrinsics.checkNotNull(cont, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
            this.$$delegate_0 = (CancellableContinuationImpl)cont;
        }

        @NotNull
        public final CancellableContinuation<Boolean> getCont() {
            return this.cont;
        }

        @Override
        public void invokeOnCancellation(@NotNull Segment<?> segment, int index) {
            this.$$delegate_0.invokeOnCancellation(segment, index);
        }
    }
}

