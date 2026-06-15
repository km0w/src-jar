/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apiguardian.api.API;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.AssertionsKt;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.api.function.ThrowingSupplier;

@API(status=API.Status.STABLE, since="5.7")
@Metadata(mv={1, 1, 18}, bv={1, 0, 3}, k=2, d1={"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u0003\"\b\u0012\u0004\u0012\u00020\u00010\u0004\u00a2\u0006\u0002\u0010\u0005\u001a5\u0010\u0000\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u001e\u0010\u0002\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u0003\"\b\u0012\u0004\u0012\u00020\u00010\u0004\u00a2\u0006\u0002\u0010\b\u001a(\u0010\u0000\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\u0010\u0002\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\tj\u0002`\n\u001a(\u0010\u0000\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\u0010\u0002\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u000bj\u0002`\f\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\tj\u0002`\n\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u000bj\u0002`\f\u001a\"\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0087\b\u00a2\u0006\u0002\u0010\u0010\u001a2\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u000e\b\b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0087\b\u00a2\u0006\u0002\u0010\u0012\u001a*\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0087\b\u00a2\u0006\u0002\u0010\u0013\u001a8\u0010\u0014\u001a\u0002H\u0015\"\n\b\u0000\u0010\u0015\u0018\u0001*\u00020\u00162\u000e\b\b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u00a2\u0006\u0002\u0010\u0017\u001a(\u0010\u0014\u001a\u0002H\u0015\"\n\b\u0000\u0010\u0015\u0018\u0001*\u00020\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u00a2\u0006\u0002\u0010\u0018\u001a0\u0010\u0014\u001a\u0002H\u0015\"\n\b\u0000\u0010\u0015\u0018\u0001*\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u00a2\u0006\u0002\u0010\u0019\u001a)\u0010\u001a\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0007\u00a2\u0006\u0002\u0010\u001d\u001a7\u0010\u001a\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0007\u00a2\u0006\u0002\u0010\u001e\u001a1\u0010\u001a\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0007\u00a2\u0006\u0002\u0010\u001f\u001a)\u0010 \u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0007\u00a2\u0006\u0002\u0010\u001d\u001a7\u0010 \u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0007\u00a2\u0006\u0002\u0010\u001e\u001a1\u0010 \u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0007\u00a2\u0006\u0002\u0010\u001f\u001a#\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u000e0\"\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0081\b\u001a\u0016\u0010#\u001a\u00020$2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u001a\u001c\u0010#\u001a\u00020$2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0016\u001a\u0010\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0016\u001a\"\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'*\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\tj\u0002`\nH\u0002\u001a@\u0010&\u001a&\u0012\f\u0012\n )*\u0004\u0018\u00010(0( )*\u0012\u0012\f\u0012\n )*\u0004\u0018\u00010(0(\u0018\u00010\u000b0\u000b*\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u000bj\u0002`\fH\u0002*$\b\u0002\u0010*\"\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\t2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\t*$\b\u0002\u0010+\"\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u000b2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u000b\u00a8\u0006,"}, d2={"assertAll", "", "executables", "", "Lkotlin/Function0;", "([Lkotlin/jvm/functions/Function0;)V", "heading", "", "(Ljava/lang/String;[Lkotlin/jvm/functions/Function0;)V", "", "Lorg/junit/jupiter/api/ExecutableCollection;", "Ljava/util/stream/Stream;", "Lorg/junit/jupiter/api/ExecutableStream;", "assertDoesNotThrow", "R", "executable", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "message", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "assertThrows", "T", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Throwable;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Throwable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Throwable;", "assertTimeout", "timeout", "Ljava/time/Duration;", "(Ljava/time/Duration;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Ljava/time/Duration;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Ljava/time/Duration;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "assertTimeoutPreemptively", "evaluateAndWrap", "Lorg/junit/jupiter/api/function/ThrowingSupplier;", "fail", "", "throwable", "convert", "", "Lorg/junit/jupiter/api/function/Executable;", "kotlin.jvm.PlatformType", "ExecutableCollection", "ExecutableStream", "junit-jupiter-api"})
@SourceDebugExtension(value={"SMAP\nAssertions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Assertions.kt\norg/junit/jupiter/api/AssertionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n137#1,14:295\n200#1,6:309\n194#1,12:315\n200#1,6:327\n1549#2:291\n1620#2,3:292\n*E\n*S KotlinDebug\n*F\n+ 1 Assertions.kt\norg/junit/jupiter/api/AssertionsKt\n*L\n124#1,14:295\n166#1,6:309\n180#1,12:315\n195#1,6:327\n63#1:291\n63#1,3:292\n*E\n"})
public final class AssertionsKt {
    @NotNull
    public static final Void fail(@Nullable String message, @Nullable Throwable throwable) {
        Object v = Assertions.fail(message, throwable);
        Intrinsics.checkExpressionValueIsNotNull(v, "Assertions.fail<Nothing>(message, throwable)");
        return (Void)v;
    }

    public static /* synthetic */ Void fail$default(String string, Throwable throwable, int n, Object object) {
        if ((n & 2) != 0) {
            throwable = null;
        }
        return AssertionsKt.fail(string, throwable);
    }

    @NotNull
    public static final Void fail(@Nullable Function0<String> message) {
        Function0<String> function0 = message;
        if (function0 != null) {
            Function0<String> function02 = function0;
            function0 = new Supplier(function02){
                private final /* synthetic */ Function0 function;
                {
                    this.function = function0;
                }

                public final /* synthetic */ Object get() {
                    return this.function.invoke();
                }
            };
        }
        Object v = Assertions.fail((Supplier)((Object)function0));
        Intrinsics.checkExpressionValueIsNotNull(v, "Assertions.fail<Nothing>(message)");
        return (Void)v;
    }

    @NotNull
    public static final Void fail(@Nullable Throwable throwable) {
        Object v = Assertions.fail(throwable);
        Intrinsics.checkExpressionValueIsNotNull(v, "Assertions.fail<Nothing>(throwable)");
        return (Void)v;
    }

    private static final Stream<Executable> convert(Stream<Function0<Unit>> $this$convert) {
        return $this$convert.map(convert.1.INSTANCE);
    }

    public static final void assertAll(@NotNull Stream<Function0<Unit>> executables) {
        Intrinsics.checkParameterIsNotNull(executables, "executables");
        Assertions.assertAll(AssertionsKt.convert(executables));
    }

    public static final void assertAll(@Nullable String heading, @NotNull Stream<Function0<Unit>> executables) {
        Intrinsics.checkParameterIsNotNull(executables, "executables");
        Assertions.assertAll(heading, AssertionsKt.convert(executables));
    }

    /*
     * WARNING - void declaration
     */
    private static final List<Executable> convert(Collection<? extends Function0<Unit>> $this$convert) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = $this$convert;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Function0 function0 = (Function0)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Executable executable = it;
            if (executable != null) {
                void var10_10 = executable;
                executable = new Executable((Function0)var10_10){
                    private final /* synthetic */ Function0 function;
                    {
                        this.function = function0;
                    }

                    public final /* synthetic */ void execute() {
                        Intrinsics.checkExpressionValueIsNotNull(this.function.invoke(), "invoke(...)");
                    }
                };
            }
            Executable executable2 = executable;
            collection.add(executable2);
        }
        return (List)destination$iv$iv;
    }

    public static final void assertAll(@NotNull Collection<? extends Function0<Unit>> executables) {
        Intrinsics.checkParameterIsNotNull(executables, "executables");
        Assertions.assertAll((Collection<Executable>)AssertionsKt.convert(executables));
    }

    public static final void assertAll(@Nullable String heading, @NotNull Collection<? extends Function0<Unit>> executables) {
        Intrinsics.checkParameterIsNotNull(executables, "executables");
        Assertions.assertAll(heading, (Collection<Executable>)AssertionsKt.convert(executables));
    }

    public static final void assertAll(Function0<Unit> ... executables) {
        Intrinsics.checkParameterIsNotNull(executables, "executables");
        Stream<Function0<Unit>> stream = ArraysKt.toList(executables).stream();
        Intrinsics.checkExpressionValueIsNotNull(stream, "executables.toList().stream()");
        AssertionsKt.assertAll(stream);
    }

    public static final void assertAll(@Nullable String heading, Function0<Unit> ... executables) {
        Intrinsics.checkParameterIsNotNull(executables, "executables");
        Stream<Function0<Unit>> stream = ArraysKt.toList(executables).stream();
        Intrinsics.checkExpressionValueIsNotNull(stream, "executables.toList().stream()");
        AssertionsKt.assertAll(heading, stream);
    }

    public static final /* synthetic */ <T extends Throwable> T assertThrows(Function0<Unit> executable) {
        Object object;
        Object object2;
        int $i$f$assertThrows = 0;
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        try {
            object2 = executable.invoke();
        }
        catch (Throwable caught) {
            object2 = caught;
        }
        if (!((object = object2) instanceof Throwable)) {
            object = null;
        }
        Throwable throwable = (Throwable)object;
        Intrinsics.reifiedOperationMarker(4, "T");
        Throwable throwable2 = Assertions.assertThrows(Throwable.class, new Executable(throwable){
            final /* synthetic */ Throwable $throwable;

            public final void execute() {
                if (this.$throwable != null) {
                    throw this.$throwable;
                }
            }
            {
                this.$throwable = throwable;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(throwable2, "Assertions.assertThrows(\u2026throwable\n        }\n    }");
        return (T)throwable2;
    }

    public static final /* synthetic */ <T extends Throwable> T assertThrows(String message, Function0<Unit> executable) {
        Object object;
        Object object2;
        int $i$f$assertThrows = 0;
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        Function0 message$iv = new Function0<String>(message){
            final /* synthetic */ String $message;

            @NotNull
            public final String invoke() {
                return this.$message;
            }
            {
                this.$message = string;
                super(0);
            }
        };
        boolean $i$f$assertThrows2 = false;
        try {
            object2 = executable.invoke();
        }
        catch (Throwable caught$iv) {
            object2 = caught$iv;
        }
        if (!((object = object2) instanceof Throwable)) {
            object = null;
        }
        Throwable throwable$iv = (Throwable)object;
        Intrinsics.reifiedOperationMarker(4, "T");
        object2 = message$iv;
        Throwable throwable = Assertions.assertThrows(Throwable.class, new Executable(throwable$iv){
            final /* synthetic */ Throwable $throwable;

            public final void execute() {
                if (this.$throwable != null) {
                    throw this.$throwable;
                }
            }
            {
                this.$throwable = throwable;
            }
        }, new Supplier((Function0)object2){
            private final /* synthetic */ Function0 function;
            {
                this.function = function0;
            }

            public final /* synthetic */ Object get() {
                return this.function.invoke();
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(throwable, "Assertions.assertThrows(\u2026  Supplier(message)\n    )");
        return (T)throwable;
    }

    public static final /* synthetic */ <T extends Throwable> T assertThrows(Function0<String> message, Function0<Unit> executable) {
        Function0<String> function0;
        Function0<String> function02;
        int $i$f$assertThrows = 0;
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        try {
            function02 = executable.invoke();
        }
        catch (Throwable caught) {
            function02 = caught;
        }
        if (!((function0 = function02) instanceof Throwable)) {
            function0 = null;
        }
        Throwable throwable = (Throwable)((Object)function0);
        Intrinsics.reifiedOperationMarker(4, "T");
        function02 = message;
        Throwable throwable2 = Assertions.assertThrows(Throwable.class, new /* invalid duplicate definition of identical inner class */, new /* invalid duplicate definition of identical inner class */);
        Intrinsics.checkExpressionValueIsNotNull(throwable2, "Assertions.assertThrows(\u2026  Supplier(message)\n    )");
        return (T)throwable2;
    }

    @API(status=API.Status.EXPERIMENTAL, since="5.5")
    public static final <R> R assertDoesNotThrow(@NotNull Function0<? extends R> executable) {
        ThrowingSupplier throwingSupplier;
        int $i$f$assertDoesNotThrow = 0;
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        boolean $i$f$evaluateAndWrap = false;
        try {
            R result$iv = executable.invoke();
            throwingSupplier = new ThrowingSupplier(result$iv){
                final /* synthetic */ Object $result;

                public final R get() {
                    return (R)this.$result;
                }
                {
                    this.$result = object;
                }
            };
        }
        catch (Throwable throwable$iv) {
            throwingSupplier = new ThrowingSupplier(throwable$iv){
                final /* synthetic */ Throwable $throwable;

                @NotNull
                public final Void get() {
                    throw this.$throwable;
                }
                {
                    this.$throwable = throwable;
                }
            };
        }
        return (R)Assertions.assertDoesNotThrow(throwingSupplier);
    }

    @API(status=API.Status.EXPERIMENTAL, since="5.5")
    public static final <R> R assertDoesNotThrow(@NotNull String message, @NotNull Function0<? extends R> executable) {
        ThrowingSupplier throwingSupplier;
        int $i$f$assertDoesNotThrow = 0;
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        Function0 message$iv = new Function0<String>(message){
            final /* synthetic */ String $message;

            @NotNull
            public final String invoke() {
                return this.$message;
            }
            {
                this.$message = string;
                super(0);
            }
        };
        boolean $i$f$assertDoesNotThrow2 = false;
        boolean $i$f$evaluateAndWrap = false;
        try {
            R result$iv$iv = executable.invoke();
            throwingSupplier = new /* invalid duplicate definition of identical inner class */;
        }
        catch (Throwable throwable$iv$iv) {
            throwingSupplier = new /* invalid duplicate definition of identical inner class */;
        }
        Function0 function0 = message$iv;
        return (R)Assertions.assertDoesNotThrow(throwingSupplier, (Supplier<String>)new /* invalid duplicate definition of identical inner class */);
    }

    @API(status=API.Status.EXPERIMENTAL, since="5.5")
    public static final <R> R assertDoesNotThrow(@NotNull Function0<String> message, @NotNull Function0<? extends R> executable) {
        ThrowingSupplier throwingSupplier;
        int $i$f$assertDoesNotThrow = 0;
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        boolean $i$f$evaluateAndWrap = false;
        try {
            R result$iv = executable.invoke();
            throwingSupplier = new /* invalid duplicate definition of identical inner class */;
        }
        catch (Throwable throwable$iv) {
            throwingSupplier = new /* invalid duplicate definition of identical inner class */;
        }
        Function0<String> function0 = message;
        return (R)Assertions.assertDoesNotThrow(throwingSupplier, (Supplier<String>)new /* invalid duplicate definition of identical inner class */);
    }

    @PublishedApi
    @NotNull
    public static final <R> ThrowingSupplier<R> evaluateAndWrap(@NotNull Function0<? extends R> executable) {
        ThrowingSupplier throwingSupplier;
        int $i$f$evaluateAndWrap = 0;
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        try {
            R result2 = executable.invoke();
            throwingSupplier = new /* invalid duplicate definition of identical inner class */;
        }
        catch (Throwable throwable) {
            throwingSupplier = new /* invalid duplicate definition of identical inner class */;
        }
        return throwingSupplier;
    }

    @API(status=API.Status.EXPERIMENTAL, since="5.5")
    public static final <R> R assertTimeout(@NotNull Duration timeout2, @NotNull Function0<? extends R> executable) {
        Intrinsics.checkParameterIsNotNull(timeout2, "timeout");
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        Function0<? extends R> function0 = executable;
        return (R)Assertions.assertTimeout(timeout2, new ThrowingSupplier(function0){
            private final /* synthetic */ Function0 function;
            {
                this.function = function0;
            }

            public final /* synthetic */ Object get() {
                return this.function.invoke();
            }
        });
    }

    @API(status=API.Status.EXPERIMENTAL, since="5.5")
    public static final <R> R assertTimeout(@NotNull Duration timeout2, @NotNull String message, @NotNull Function0<? extends R> executable) {
        Intrinsics.checkParameterIsNotNull(timeout2, "timeout");
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        Function0<? extends R> function0 = executable;
        return (R)Assertions.assertTimeout(timeout2, (ThrowingSupplier)new /* invalid duplicate definition of identical inner class */, message);
    }

    @API(status=API.Status.EXPERIMENTAL, since="5.5")
    public static final <R> R assertTimeout(@NotNull Duration timeout2, @NotNull Function0<String> message, @NotNull Function0<? extends R> executable) {
        Intrinsics.checkParameterIsNotNull(timeout2, "timeout");
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        Function0<Object> function0 = executable;
        ThrowingSupplier throwingSupplier = new /* invalid duplicate definition of identical inner class */;
        function0 = message;
        return (R)Assertions.assertTimeout(timeout2, (ThrowingSupplier)throwingSupplier, (Supplier<String>)new /* invalid duplicate definition of identical inner class */);
    }

    @API(status=API.Status.EXPERIMENTAL, since="5.5")
    public static final <R> R assertTimeoutPreemptively(@NotNull Duration timeout2, @NotNull Function0<? extends R> executable) {
        Intrinsics.checkParameterIsNotNull(timeout2, "timeout");
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        Function0<? extends R> function0 = executable;
        return (R)Assertions.assertTimeoutPreemptively(timeout2, new /* invalid duplicate definition of identical inner class */);
    }

    @API(status=API.Status.EXPERIMENTAL, since="5.5")
    public static final <R> R assertTimeoutPreemptively(@NotNull Duration timeout2, @NotNull String message, @NotNull Function0<? extends R> executable) {
        Intrinsics.checkParameterIsNotNull(timeout2, "timeout");
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        Function0<? extends R> function0 = executable;
        return (R)Assertions.assertTimeoutPreemptively(timeout2, (ThrowingSupplier)new /* invalid duplicate definition of identical inner class */, message);
    }

    @API(status=API.Status.EXPERIMENTAL, since="5.5")
    public static final <R> R assertTimeoutPreemptively(@NotNull Duration timeout2, @NotNull Function0<String> message, @NotNull Function0<? extends R> executable) {
        Intrinsics.checkParameterIsNotNull(timeout2, "timeout");
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(executable, "executable");
        Function0<Object> function0 = executable;
        ThrowingSupplier throwingSupplier = new /* invalid duplicate definition of identical inner class */;
        function0 = message;
        return (R)Assertions.assertTimeoutPreemptively(timeout2, (ThrowingSupplier)throwingSupplier, (Supplier<String>)new /* invalid duplicate definition of identical inner class */);
    }
}

