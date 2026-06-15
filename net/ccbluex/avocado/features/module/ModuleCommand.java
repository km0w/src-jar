/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BlockValue;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.TextValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.kotlin.StringUtils;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016\u00a2\u0006\u0002\u0010\u0012J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016\u00a2\u0006\u0002\u0010\u0015J(\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00112\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/avocado/features/module/ModuleCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "module", "Lnet/ccbluex/avocado/features/module/Module;", "values", "", "Lnet/ccbluex/avocado/config/Value;", "<init>", "(Lnet/ccbluex/avocado/features/module/Module;Ljava/util/Collection;)V", "getModule", "()Lnet/ccbluex/avocado/features/module/Module;", "getValues", "()Ljava/util/Collection;", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "chatInvalid", "arg", "value", "reason", "Avocado"})
@SourceDebugExtension(value={"SMAP\nModuleCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleCommand.kt\nnet/ccbluex/avocado/features/module/ModuleCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,257:1\n774#2:258\n865#2,2:259\n1611#2,9:262\n1863#2:271\n1864#2:273\n1620#2:274\n1611#2,9:275\n1863#2:284\n1864#2:286\n1620#2:287\n1863#2:288\n1864#2:292\n1#3:261\n1#3:272\n1#3:285\n3829#4:289\n4344#4,2:290\n*S KotlinDebug\n*F\n+ 1 ModuleCommand.kt\nnet/ccbluex/avocado/features/module/ModuleCommand\n*L\n32#1:258\n32#1:259,2\n216#1:262,9\n216#1:271\n216#1:273\n216#1:274\n225#1:275,9\n225#1:284\n225#1:286\n225#1:287\n232#1:288\n232#1:292\n216#1:272\n225#1:285\n236#1:289\n236#1:290,2\n*E\n"})
public final class ModuleCommand
extends Command {
    @NotNull
    private final Module module;
    @NotNull
    private final Collection<Value<?>> values;

    public ModuleCommand(@NotNull Module module, @NotNull Collection<? extends Value<?>> values2) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(values2, "values");
        String string = module.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        super(string, new String[0]);
        this.module = module;
        this.values = values2;
        if (this.values.isEmpty()) {
            throw new IllegalArgumentException("Values are empty!");
        }
    }

    public /* synthetic */ ModuleCommand(Module module, Collection collection, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            collection = module.getValues();
        }
        this(module, collection);
    }

    @NotNull
    public final Module getModule() {
        return this.module;
    }

    @NotNull
    public final Collection<Value<?>> getValues() {
        return this.values;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void execute(@NotNull String[] args2) {
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(args2, "args");
        Iterable $this$filter$iv = this.values;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Value it = (Value)element$iv$iv;
            boolean bl = false;
            if (!(!(it instanceof FontValue))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        String valueNames = CollectionsKt.joinToString$default((List)destination$iv$iv, "/", null, null, 0, null, ModuleCommand::execute$lambda$1, 30, null);
        String string = this.module.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String moduleName = string;
        if (args2.length < 2) {
            this.chatSyntax(this.values.size() == 1 ? moduleName + " " + valueNames + " <value>" : moduleName + " <" + valueNames + ">");
            return;
        }
        Value<?> value = this.module.get(args2[1]);
        if (value == null) {
            this.chatSyntax(moduleName + " <" + valueNames + ">");
            return;
        }
        if (value instanceof BoolValue) {
            if (args2.length != 2) {
                String string2 = args2[1].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                this.chatSyntax(moduleName + " " + string2);
                return;
            }
            boolean newValue = (Boolean)((BoolValue)value).get() == false;
            Value.set$default(value, newValue, false, 2, null);
            this.chat("\u00a77" + Module.getName$default(this.module, false, 1, null) + " \u00a78" + args2[1] + "\u00a77 was toggled " + (newValue ? "\u00a78on\u00a77" : "\u00a78off\u00a77."));
            this.playEdit();
            return;
        }
        boolean bl = value instanceof TextValue ? args2.length < 3 : args2.length != 3;
        if (bl) {
            Value<?> newValue = value;
            if (newValue instanceof IntValue || newValue instanceof FloatValue || newValue instanceof TextValue) {
                String string3 = args2[1].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
                this.chatSyntax(moduleName + " " + string3 + " <value>");
                return;
            }
            if (newValue instanceof ListValue) {
                String string4 = args2[1].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string4, "toLowerCase(...)");
                String string5 = ArraysKt.joinToString$default(((ListValue)value).getValues(), (CharSequence)"/", null, null, 0, null, null, 62, null).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string5, "toLowerCase(...)");
                this.chatSyntax(moduleName + " " + string4 + " <" + string5 + ">");
                return;
            }
            if (!(newValue instanceof IntRangeValue) && !(newValue instanceof FloatRangeValue)) {
                this.chatInvalid(args2[1], value, "Unsupported Value type");
                return;
            }
            String string6 = args2[1].toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string6, "toLowerCase(...)");
            this.chatSyntax(moduleName + " " + string6 + " <min>-<max>");
            return;
        }
        try {
            Pair<Boolean, String> pair;
            Number end;
            Object start;
            Object it;
            Value<?> value2 = value;
            if (value2 instanceof IntRangeValue) {
                Object rangeParts;
                Object object = new String[]{"-"};
                it = object = StringsKt.split$default((CharSequence)args2[2], (String[])object, false, 0, 6, null);
                boolean bl2 = false;
                Object object2 = rangeParts = it.size() == 2 ? object : null;
                if (rangeParts == null) {
                    this.chat("\u00a77Invalid range format for " + args2[1] + ". Please use <start>-<end> with integer values.");
                    return;
                }
                start = StringsKt.toIntOrNull((String)rangeParts.get(0));
                end = StringsKt.toIntOrNull((String)rangeParts.get(1));
                if (start != null && end != null) {
                    IntRange newRange = new IntRange((Integer)start, (Integer)end);
                    if (!((Integer)start <= (Integer)end)) {
                        boolean bl3 = false;
                        this.chat("\u00a77Min (" + (Integer)start + ") cannot be greater than " + (Integer)end + "!");
                        return;
                    }
                    IntRange intRange = ((IntRangeValue)value).getRange();
                    int bl3 = intRange.getFirst();
                    int n = intRange.getLast();
                    int n2 = newRange.getFirst();
                    boolean bl4 = bl3 <= n2 ? n2 <= n : false;
                    if (bl4) {
                        intRange = ((IntRangeValue)value).getRange();
                        bl3 = intRange.getFirst();
                        n = intRange.getLast();
                        n2 = newRange.getLast();
                        boolean bl5 = bl3 <= n2 ? n2 <= n : false;
                        if (bl5) {
                            if (Value.set$default(value, newRange, false, 2, null)) {
                                this.chat("\u00a77" + Module.getName$default(this.module, false, 1, null) + " \u00a78" + args2[1] + "\u00a77 was set to \u00a78" + newRange.getFirst() + " - " + newRange.getLast() + "\u00a77.");
                                this.playEdit();
                                return;
                            }
                            ModuleCommand.chatInvalid$default(this, String.valueOf(newRange), value, null, 4, null);
                            return;
                        }
                    }
                    this.chat("\u00a77" + Module.getName$default(this.module, false, 1, null) + " \u00a78" + args2[1] + "\u00a77 range is out of bounds (" + ((IntRangeValue)value).getMinimum() + " - " + ((IntRangeValue)value).getMaximum() + ").");
                    return;
                }
                this.chat("\u00a77Invalid range format for " + args2[1] + ". Please use <start>-<end> with integer values.");
                return;
            }
            if (value2 instanceof FloatRangeValue) {
                Object rangeParts;
                start = new String[]{"-"};
                it = start = StringsKt.split$default((CharSequence)args2[2], (String[])start, false, 0, 6, null);
                boolean bl6 = false;
                Object object = rangeParts = it.size() == 2 ? start : null;
                if (rangeParts == null) {
                    this.chat("\u00a77Invalid range format for " + args2[1] + ". Please use <start>-<end> with float values.");
                    return;
                }
                start = StringsKt.toFloatOrNull((String)rangeParts.get(0));
                end = StringsKt.toFloatOrNull((String)rangeParts.get(1));
                if (start != null && end != null) {
                    ClosedFloatingPointRange<Float> newRange = RangesKt.rangeTo(((Float)start).floatValue(), ((Float)end).floatValue());
                    if (!(((Float)start).floatValue() <= ((Float)end).floatValue())) {
                        boolean bl7 = false;
                        this.chat("\u00a77Min (" + (Float)start + ") cannot be greater than " + (Float)end + "!");
                        return;
                    }
                    if (((FloatRangeValue)value).getRange().contains((Float)newRange.getStart()) && ((FloatRangeValue)value).getRange().contains((Float)newRange.getEndInclusive())) {
                        if (Value.set$default(value, newRange, false, 2, null)) {
                            this.chat("\u00a77" + Module.getName$default(this.module, false, 1, null) + " \u00a78" + args2[1] + "\u00a77 was set to \u00a78" + newRange.getStart() + " - " + newRange.getEndInclusive() + "\u00a77.");
                            this.playEdit();
                            return;
                        }
                        ModuleCommand.chatInvalid$default(this, String.valueOf(newRange), value, null, 4, null);
                        return;
                    }
                    this.chat("\u00a77" + Module.getName$default(this.module, false, 1, null) + " \u00a78" + args2[1] + "\u00a77 range is out of bounds (" + ((FloatRangeValue)value).getMinimum() + " - " + ((FloatRangeValue)value).getMaximum() + ").");
                    return;
                }
                this.chat("\u00a77Invalid range format for " + args2[1] + ". Please use <start>-<end> with float values.");
                return;
            }
            if (value2 instanceof BlockValue) {
                int n;
                try {
                    n = Integer.parseInt(args2[2]);
                }
                catch (NumberFormatException exception) {
                    Integer tmpId;
                    Block block = Block.getBlockFromName(args2[2]);
                    if (block != null) {
                        Block it2 = block;
                        boolean bl8 = false;
                        v12 = Block.getIdFromBlock(it2);
                    } else {
                        v12 = tmpId = null;
                    }
                    if (tmpId == null || tmpId <= 0) {
                        this.chat("\u00a77Block \u00a78" + args2[2] + "\u00a77 does not exist!");
                        return;
                    }
                    n = tmpId;
                }
                int id = n;
                if (!Value.set$default(value, id, false, 2, null)) {
                    ModuleCommand.chatInvalid$default(this, String.valueOf(id), value, null, 4, null);
                    return;
                }
                String string7 = Module.getName$default(this.module, false, 1, null);
                String string8 = args2[1].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string8, "toLowerCase(...)");
                this.chat("\u00a77" + string7 + " \u00a78" + string8 + "\u00a77 was set to \u00a78" + BlockUtils.INSTANCE.getBlockName(id) + "\u00a77.");
                this.playEdit();
                return;
            }
            if (value2 instanceof IntValue) {
                v15 = TuplesKt.to(Value.set$default(value, Integer.parseInt(args2[2]), false, 2, null), args2[2]);
            } else if (value2 instanceof FloatValue) {
                v15 = TuplesKt.to(Value.set$default(value, Float.valueOf(Float.parseFloat(args2[2])), false, 2, null), args2[2]);
            } else if (value2 instanceof ListValue) {
                if (!((ListValue)value).contains(args2[2])) {
                    String string9 = args2[1].toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string9, "toLowerCase(...)");
                    String string10 = ArraysKt.joinToString$default(((ListValue)value).getValues(), (CharSequence)"/", null, null, 0, null, null, 62, null).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string10, "toLowerCase(...)");
                    this.chatSyntax(moduleName + " " + string9 + " <" + string10 + ">");
                    return;
                }
                v15 = TuplesKt.to(Value.set$default(value, args2[2], false, 2, null), args2[2]);
            } else {
                if (!(value2 instanceof TextValue)) return;
                String string11 = StringUtils.INSTANCE.toCompleteString(args2, 2);
                v15 = pair = TuplesKt.to(Value.set$default(value, string11, false, 2, null), string11);
            }
            if (!pair.getFirst().booleanValue()) {
                ModuleCommand.chatInvalid$default(this, pair.getSecond(), value, null, 4, null);
                return;
            }
            this.chat("\u00a77" + Module.getName$default(this.module, false, 1, null) + " \u00a78" + args2[1] + "\u00a77 was set to \u00a78" + value.get() + "\u00a77.");
            this.playEdit();
            return;
        }
        catch (NumberFormatException e2) {
            this.chatInvalid(args2[2], value, "cannot be converted to a number for");
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] args2) {
        List<String> list;
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length == 0) {
            return CollectionsKt.emptyList();
        }
        switch (args2.length) {
            case 1: {
                void $this$mapNotNullTo$iv$iv;
                Iterable $this$mapNotNull$iv = this.values;
                boolean $i$f$mapNotNull = false;
                Iterable iterable = $this$mapNotNull$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$mapNotNullTo = false;
                void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                boolean $i$f$forEach = false;
                Iterator iterator2 = $this$forEach$iv$iv$iv.iterator();
                while (iterator2.hasNext()) {
                    String string;
                    Value value;
                    Object element$iv$iv$iv;
                    Object element$iv$iv = element$iv$iv$iv = iterator2.next();
                    boolean bl = false;
                    Value it = (Value)element$iv$iv;
                    boolean bl2 = false;
                    Object object = it;
                    Value it2 = object;
                    boolean bl3 = false;
                    Value value2 = value = !(it2 instanceof FontValue) && it2.shouldRender() && StringsKt.startsWith(it2.getName(), args2[0], true) ? object : null;
                    if (value != null && (object = value.getName()) != null) {
                        String string2 = ((String)object).toLowerCase(Locale.ROOT);
                        string = string2;
                        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                    } else {
                        string = null;
                    }
                    if (string == null) continue;
                    String it$iv$iv = string;
                    boolean bl4 = false;
                    destination$iv$iv.add(it$iv$iv);
                }
                list = (List)destination$iv$iv;
                break;
            }
            case 2: {
                Value<?> value = this.module.get(args2[0]);
                if (value instanceof BlockValue) {
                    void $this$mapNotNullTo$iv$iv;
                    Set set = Item.itemRegistry.getKeys();
                    Intrinsics.checkNotNullExpressionValue(set, "getKeys(...)");
                    Iterable $this$mapNotNull$iv = set;
                    boolean $i$f$mapNotNull = false;
                    Iterable destination$iv$iv = $this$mapNotNull$iv;
                    Collection destination$iv$iv2 = new ArrayList();
                    boolean $i$f$mapNotNullTo = false;
                    void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                    boolean $i$f$forEach = false;
                    Iterator element$iv$iv$iv = $this$forEach$iv$iv$iv.iterator();
                    while (element$iv$iv$iv.hasNext()) {
                        String it$iv$iv;
                        String it2;
                        Object element$iv$iv$iv2;
                        Object element$iv$iv = element$iv$iv$iv2 = element$iv$iv$iv.next();
                        boolean bl = false;
                        ResourceLocation it = (ResourceLocation)element$iv$iv;
                        boolean bl5 = false;
                        String string = it.getResourcePath();
                        Intrinsics.checkNotNullExpressionValue(string, "getResourcePath(...)");
                        Intrinsics.checkNotNullExpressionValue(string.toLowerCase(Locale.ROOT), "toLowerCase(...)");
                        String it3 = it2;
                        boolean bl6 = false;
                        if ((StringsKt.startsWith(it3, args2[1], true) ? it2 : null) == null) continue;
                        it$iv$iv = it$iv$iv;
                        boolean bl7 = false;
                        destination$iv$iv2.add(it$iv$iv);
                    }
                    return (List)destination$iv$iv2;
                }
                if (value instanceof ListValue) {
                    Iterable $this$forEach$iv = this.values;
                    boolean $i$f$forEach = false;
                    for (Object element$iv : $this$forEach$iv) {
                        void $this$filterTo$iv$iv;
                        Value value3 = (Value)element$iv;
                        boolean bl = false;
                        if (!StringsKt.equals(value3.getName(), args2[0], true) || !(value3 instanceof ListValue)) continue;
                        String[] $this$filter$iv = ((ListValue)value3).getValues();
                        boolean $i$f$filter = false;
                        String[] element$iv$iv$iv2 = $this$filter$iv;
                        Collection destination$iv$iv = new ArrayList();
                        boolean $i$f$filterTo = false;
                        int n = ((void)$this$filterTo$iv$iv).length;
                        for (int j = 0; j < n; ++j) {
                            void element$iv$iv;
                            void it = element$iv$iv = $this$filterTo$iv$iv[j];
                            boolean bl8 = false;
                            if (!StringsKt.startsWith((String)it, args2[1], true)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        return (List)destination$iv$iv;
                    }
                    return CollectionsKt.emptyList();
                }
                list = CollectionsKt.emptyList();
                break;
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    private final void chatInvalid(String arg, Value<?> value, String reason) {
        String string = reason;
        if (string == null) {
            string = StringsKt.equals(String.valueOf(value.get()), arg, true) ? "is already the value of" : "isn't a valid value for";
        }
        String finalReason = string;
        this.chat("\u00a78" + arg + "\u00a77 " + finalReason + " \u00a78" + value.getName() + "\u00a77!");
    }

    static /* synthetic */ void chatInvalid$default(ModuleCommand moduleCommand, String string, Value value, String string2, int n, Object object) {
        if ((n & 4) != 0) {
            string2 = null;
        }
        moduleCommand.chatInvalid(string, value, string2);
    }

    private static final CharSequence execute$lambda$1(Value it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String string = it.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        return string;
    }
}

