/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.config;

import com.google.gson.JsonElement;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.client.ClientUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u0002H\u00010\u0002B/\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00028\u0000\u00a2\u0006\u0004\b\t\u0010\nJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010(\u001a\u00020\u001bJ\u0013\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00028\u0000\u00a2\u0006\u0002\u0010+J\u001d\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00028\u00002\b\b\u0002\u0010.\u001a\u00020\u001b\u00a2\u0006\u0002\u0010/J\u0015\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0010J\u0015\u00103\u001a\u0002012\b\b\u0002\u00102\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0010J\u000b\u00104\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u000eJ\u0013\u00105\u001a\u0002012\u0006\u0010-\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0010J\n\u00106\u001a\u0004\u0018\u000107H&J\b\u00108\u001a\u00020\u0005H\u0016J\u0017\u00109\u001a\u0004\u0018\u00018\u00002\u0006\u0010:\u001a\u000207H$\u00a2\u0006\u0002\u0010;J\u0017\u0010<\u001a\u0004\u0018\u00018\u00002\u0006\u0010=\u001a\u00020\u0005H$\u00a2\u0006\u0002\u0010>J\u000e\u0010?\u001a\u0002012\u0006\u0010:\u001a\u000207J\u000e\u0010@\u001a\u0002012\u0006\u0010=\u001a\u00020\u0005JN\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002@\u0010M\u001a<\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\f\bD\u0012\b\b\u0004\u0012\u0004\b\b(E\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\f\bD\u0012\b\b\u0004\u0012\u0004\b\b(*\u0012\u0004\u0012\u00028\u00000Cj\b\u0012\u0004\u0012\u00028\u0000`FJ9\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002+\u0010O\u001a'\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\f\bD\u0012\b\b\u0004\u0012\u0004\b\b(*\u0012\u0004\u0012\u0002010Ij\b\u0012\u0004\u0012\u00028\u0000`JJ\u0006\u0010R\u001a\u00020\u001bJ \u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0IJ\u0015\u0010T\u001a\u00028\u00002\u0006\u0010-\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010UJ$\u0010\r\u001a\u00028\u00002\b\u0010V\u001a\u0004\u0018\u00010\u00032\n\u0010W\u001a\u0006\u0012\u0002\b\u00030XH\u0096\u0002\u00a2\u0006\u0002\u0010YJ,\u0010\u000f\u001a\u0002012\b\u0010V\u001a\u0004\u0018\u00010\u00032\n\u0010W\u001a\u0006\u0012\u0002\b\u00030X2\u0006\u0010\u0006\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0002\u0010ZJ\u0006\u0010[\u001a\u00020\u001bJ\u0006\u0010\\\u001a\u00020\u001bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u00028\u0000X\u0084\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u001c\u0010\b\u001a\u00028\u0000X\u0084\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u001b@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u001b@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR$\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u001b@BX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010%RP\u0010A\u001aB\u0012>\u0012<\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\f\bD\u0012\b\b\u0004\u0012\u0004\b\b(E\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\f\bD\u0012\b\b\u0004\u0012\u0004\b\b(*\u0012\u0004\u0012\u00028\u00000Cj\b\u0012\u0004\u0012\u00028\u0000`F0BX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010GR;\u0010H\u001a-\u0012)\u0012'\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\f\bD\u0012\b\b\u0004\u0012\u0004\b\b(*\u0012\u0004\u0012\u0002010Ij\b\u0012\u0004\u0012\u00028\u0000`J0BX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010KR\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001b0QX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0001\u000b]^_\u0016`abcdef\u00a8\u0006g"}, d2={"Lnet/ccbluex/avocado/config/Value;", "T", "Lkotlin/properties/ReadWriteProperty;", "", "name", "", "value", "suffix", "default", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getSuffix", "getDefault", "setDefault", "owner", "Lnet/ccbluex/avocado/config/Configurable;", "getOwner", "()Lnet/ccbluex/avocado/config/Configurable;", "setOwner", "(Lnet/ccbluex/avocado/config/Configurable;)V", "", "subjective", "getSubjective", "()Z", "hidden", "getHidden", "hide", "excluded", "getExcluded", "setExcluded", "(Z)V", "exclude", "excludeWhen", "condition", "setAndUpdateDefault", "new", "(Ljava/lang/Object;)Z", "set", "newValue", "saveImmediately", "(Ljava/lang/Object;Z)Z", "excludeWithState", "", "state", "hideWithState", "get", "changeValue", "toJson", "Lcom/google/gson/JsonElement;", "toText", "fromJsonF", "element", "(Lcom/google/gson/JsonElement;)Ljava/lang/Object;", "fromTextF", "text", "(Ljava/lang/String;)Ljava/lang/Object;", "fromJson", "fromText", "onChangeInterceptors", "", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "old", "Lnet/ccbluex/avocado/config/OnChangeInterceptor;", "[Lkotlin/jvm/functions/Function2;", "onChangedListeners", "Lkotlin/Function1;", "Lnet/ccbluex/avocado/config/OnChangedHandler;", "[Lkotlin/jvm/functions/Function1;", "onChange", "interceptor", "onChanged", "handler", "supportCondition", "Lkotlin/Function0;", "isSupported", "setSupport", "validate", "(Ljava/lang/Object;)Ljava/lang/Object;", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "shouldRender", "resetValue", "Lnet/ccbluex/avocado/config/BlockValue;", "Lnet/ccbluex/avocado/config/BoolValue;", "Lnet/ccbluex/avocado/config/ColorValue;", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "Lnet/ccbluex/avocado/config/FloatValue;", "Lnet/ccbluex/avocado/config/FontValue;", "Lnet/ccbluex/avocado/config/IntRangeValue;", "Lnet/ccbluex/avocado/config/IntValue;", "Lnet/ccbluex/avocado/config/ListValue;", "Lnet/ccbluex/avocado/config/TextValue;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Value.kt\nnet/ccbluex/avocado/config/Value\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,175:1\n1#2:176\n13409#3,2:177\n13409#3,2:179\n13409#3,2:181\n13409#3,2:183\n*S KotlinDebug\n*F\n+ 1 Value.kt\nnet/ccbluex/avocado/config/Value\n*L\n74#1:177,2\n81#1:179,2\n128#1:181,2\n135#1:183,2\n*E\n"})
public abstract class Value<T>
implements ReadWriteProperty<Object, T> {
    @NotNull
    private final String name;
    private T value;
    @Nullable
    private final String suffix;
    private T default;
    @Nullable
    private Configurable owner;
    private boolean subjective;
    private boolean hidden;
    private boolean excluded;
    @NotNull
    private Function2<T, T, T>[] onChangeInterceptors;
    @NotNull
    private Function1<T, Unit>[] onChangedListeners;
    @NotNull
    private Function0<Boolean> supportCondition;

    private Value(String name, T value, String suffix, T t) {
        this.name = name;
        this.value = value;
        this.suffix = suffix;
        this.default = t;
        this.onChangeInterceptors = new Function2[0];
        this.onChangedListeners = new Function1[0];
        this.supportCondition = Value::supportCondition$lambda$10;
    }

    public /* synthetic */ Value(String string, Object object, String string2, Object object2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            object2 = object;
        }
        this(string, object, string2, object2, null);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    protected final T getValue() {
        return this.value;
    }

    protected final void setValue(T t) {
        this.value = t;
    }

    @Nullable
    public final String getSuffix() {
        return this.suffix;
    }

    protected final T getDefault() {
        return this.default;
    }

    protected final void setDefault(T t) {
        this.default = t;
    }

    @Nullable
    public final Configurable getOwner() {
        return this.owner;
    }

    public final void setOwner(@Nullable Configurable configurable) {
        this.owner = configurable;
    }

    public final boolean getSubjective() {
        return this.subjective;
    }

    public final boolean getHidden() {
        return this.hidden;
    }

    @NotNull
    public final Value<T> subjective() {
        Value value;
        Value $this$subjective_u24lambda_u240 = value = this;
        boolean bl = false;
        $this$subjective_u24lambda_u240.subjective = true;
        return value;
    }

    @NotNull
    public final Value<T> hide() {
        Value value;
        Value $this$hide_u24lambda_u241 = value = this;
        boolean bl = false;
        $this$hide_u24lambda_u241.hidden = true;
        return value;
    }

    public final boolean getExcluded() {
        return this.excluded;
    }

    private final void setExcluded(boolean value) {
        Object object;
        if (value && (object = this.owner) != null && (object = (List)((Value)object).get()) != null) {
            object.remove(this);
        }
        this.excluded = value;
    }

    @NotNull
    public final Value<T> exclude() {
        Value value;
        Value $this$exclude_u24lambda_u242 = value = this;
        boolean bl = false;
        $this$exclude_u24lambda_u242.setExcluded(true);
        return value;
    }

    @NotNull
    public final Value<T> excludeWhen(boolean condition) {
        Value value;
        Value $this$excludeWhen_u24lambda_u243 = value = this;
        boolean bl = false;
        if (condition) {
            $this$excludeWhen_u24lambda_u243.setExcluded(true);
        }
        return value;
    }

    public final boolean setAndUpdateDefault(T t) {
        this.default = t;
        return Value.set$default(this, t, false, 2, null);
    }

    public final boolean set(T newValue, boolean saveImmediately) {
        if (Intrinsics.areEqual(newValue, this.value) || this.excluded || this.hidden) {
            return false;
        }
        T oldValue = this.value;
        try {
            Function2<T, T, T> it;
            Function element$iv;
            int n;
            Object handledValue = null;
            handledValue = this.validate(newValue);
            Function<R>[] $this$forEach$iv = this.onChangeInterceptors;
            boolean $i$f$forEach = false;
            int n2 = $this$forEach$iv.length;
            for (n = 0; n < n2; ++n) {
                it = element$iv = $this$forEach$iv[n];
                boolean bl = false;
                handledValue = it.invoke(oldValue, handledValue);
            }
            if (Intrinsics.areEqual(handledValue, oldValue)) {
                return false;
            }
            this.changeValue(handledValue);
            $this$forEach$iv = this.onChangedListeners;
            $i$f$forEach = false;
            n2 = $this$forEach$iv.length;
            for (n = 0; n < n2; ++n) {
                it = element$iv = $this$forEach$iv[n];
                boolean bl = false;
                it.invoke(handledValue);
            }
            if (saveImmediately) {
                FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getValuesConfig(), false, 2, null);
            }
            return true;
        }
        catch (Exception e2) {
            ClientUtils.INSTANCE.getLOGGER().error("[ValueSystem (" + this.name + ")]: " + e2.getClass().getName() + " (" + e2.getMessage() + ") [" + oldValue + " >> " + newValue + "]");
            return false;
        }
    }

    public static /* synthetic */ boolean set$default(Value value, Object object, boolean bl, int n, Object object2) {
        if (object2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: set");
        }
        if ((n & 2) != 0) {
            bl = true;
        }
        return value.set(object, bl);
    }

    public final void excludeWithState(T state) {
        this.setAndUpdateDefault(state);
        this.setExcluded(true);
    }

    public static /* synthetic */ void excludeWithState$default(Value value, Object object, int n, Object object2) {
        if (object2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: excludeWithState");
        }
        if ((n & 1) != 0) {
            object = value.value;
        }
        value.excludeWithState(object);
    }

    public final void hideWithState(T state) {
        this.setAndUpdateDefault(state);
        this.hidden = true;
    }

    public static /* synthetic */ void hideWithState$default(Value value, Object object, int n, Object object2) {
        if (object2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideWithState");
        }
        if ((n & 1) != 0) {
            object = value.value;
        }
        value.hideWithState(object);
    }

    public final T get() {
        return this.value;
    }

    public final void changeValue(T newValue) {
        this.value = newValue;
    }

    @Nullable
    public abstract JsonElement toJson();

    @NotNull
    public String toText() {
        return String.valueOf(this.value);
    }

    @Nullable
    protected abstract T fromJsonF(@NotNull JsonElement var1);

    @Nullable
    protected abstract T fromTextF(@NotNull String var1);

    public final void fromJson(@NotNull JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        T t = this.fromJsonF(element);
        if (t == null) {
            return;
        }
        T result2 = t;
        this.changeValue(result2);
        Function1<T, Unit>[] $this$forEach$iv = this.onChangedListeners;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv.length;
        for (int j = 0; j < n; ++j) {
            Function1<T, Unit> element$iv;
            Function1<T, Unit> it = element$iv = $this$forEach$iv[j];
            boolean bl = false;
            it.invoke(result2);
        }
    }

    public final void fromText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        T t = this.fromTextF(text);
        if (t == null) {
            return;
        }
        T result2 = t;
        this.changeValue(result2);
        Function1<T, Unit>[] $this$forEach$iv = this.onChangedListeners;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv.length;
        for (int j = 0; j < n; ++j) {
            Function1<T, Unit> element$iv;
            Function1<T, Unit> it = element$iv = $this$forEach$iv[j];
            boolean bl = false;
            it.invoke(result2);
        }
    }

    @NotNull
    public final Value<T> onChange(@NotNull Function2<? super T, ? super T, ? extends T> interceptor) {
        Value value;
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Value $this$onChange_u24lambda_u248 = value = this;
        boolean bl = false;
        $this$onChange_u24lambda_u248.onChangeInterceptors = ArraysKt.plus($this$onChange_u24lambda_u248.onChangeInterceptors, interceptor);
        return value;
    }

    @NotNull
    public final Value<T> onChanged(@NotNull Function1<? super T, Unit> handler2) {
        Value value;
        Intrinsics.checkNotNullParameter(handler2, "handler");
        Value $this$onChanged_u24lambda_u249 = value = this;
        boolean bl = false;
        $this$onChanged_u24lambda_u249.onChangedListeners = ArraysKt.plus($this$onChanged_u24lambda_u249.onChangedListeners, handler2);
        return value;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isSupported() {
        if (this.owner != null) {
            Configurable configurable = this.owner;
            Intrinsics.checkNotNull(configurable);
            if (!configurable.isSupported()) return false;
        }
        if (this.supportCondition.invoke() == false) return false;
        return true;
    }

    @NotNull
    public final Value<T> setSupport(@NotNull Function1<? super Boolean, Boolean> condition) {
        Value value;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Value $this$setSupport_u24lambda_u2412 = value = this;
        boolean bl = false;
        Function0<Boolean> oldCondition = $this$setSupport_u24lambda_u2412.supportCondition;
        $this$setSupport_u24lambda_u2412.supportCondition = () -> Value.setSupport$lambda$12$lambda$11(condition, oldCondition);
        return value;
    }

    public T validate(T newValue) {
        return newValue;
    }

    @Override
    public T getValue(@Nullable Object thisRef, @NotNull KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.value;
    }

    @Override
    public void setValue(@Nullable Object thisRef, @NotNull KProperty<?> property, T value) {
        Intrinsics.checkNotNullParameter(property, "property");
        Value.set$default(this, value, false, 2, null);
    }

    public final boolean shouldRender() {
        return this.isSupported() && !this.excluded && !this.hidden;
    }

    public final boolean resetValue() {
        return Value.set$default(this, this.default, false, 2, null);
    }

    private static final boolean supportCondition$lambda$10() {
        return true;
    }

    private static final boolean setSupport$lambda$12$lambda$11(Function1 $condition, Function0 $oldCondition) {
        return (Boolean)$condition.invoke($oldCondition.invoke());
    }

    public /* synthetic */ Value(String name, Object value, String suffix, Object object, DefaultConstructorMarker $constructor_marker) {
        this(name, value, suffix, object);
    }
}

