/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.TextValue;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002J#\u0010\u001b\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0082\bJ\b\u0010!\u001a\u00020\u000bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R \u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f0#X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/Spammer;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "delay", "Lkotlin/ranges/IntRange;", "getDelay", "()Lkotlin/ranges/IntRange;", "delay$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "message", "", "getMessage", "()Ljava/lang/String;", "message$delegate", "Lnet/ccbluex/avocado/config/TextValue;", "custom", "", "getCustom", "()Z", "custom$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "replace", "text", "oldValue", "newValueProvider", "Lkotlin/Function0;", "", "randomPlayer", "replaceMap", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSpammer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Spammer.kt\nnet/ccbluex/avocado/features/module/modules/misc/Spammer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n45#1,15:78\n216#2:77\n217#2:93\n1557#3:94\n1628#3,3:95\n774#3:98\n865#3,2:99\n*S KotlinDebug\n*F\n+ 1 Spammer.kt\nnet/ccbluex/avocado/features/module/modules/misc/Spammer\n*L\n38#1:78,15\n37#1:77\n37#1:93\n64#1:94\n64#1:95,3\n65#1:98\n65#1:99,2\n*E\n"})
public final class Spammer
extends Module {
    @NotNull
    public static final Spammer INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntRangeValue delay$delegate;
    @NotNull
    private static final TextValue message$delegate;
    @NotNull
    private static final BoolValue custom$delegate;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Map<String, Function0<String>> replaceMap;

    private Spammer() {
        super("Spammer", Category.MISC, 0, false, null, null, true, false, false, false, 956, null);
    }

    private final IntRange getDelay() {
        return (IntRange)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final String getMessage() {
        return (String)message$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final boolean getCustom() {
        return (Boolean)custom$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    /*
     * WARNING - void declaration
     */
    private final String replace(String text) {
        Ref.ObjectRef replacedStr = new Ref.ObjectRef();
        replacedStr.element = text;
        Map<String, Function0<String>> $this$forEach$iv = replaceMap;
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<String, Function0<String>>> iterator2 = $this$forEach$iv.entrySet().iterator();
        while (iterator2.hasNext()) {
            void $this$replace$iv;
            Map.Entry<String, Function0<String>> element$iv;
            Map.Entry<String, Function0<String>> entry = element$iv = iterator2.next();
            boolean bl = false;
            String key = entry.getKey();
            Function0<String> valueFunc = entry.getValue();
            Spammer spammer = INSTANCE;
            String string = (String)replacedStr.element;
            Ref.ObjectRef objectRef = replacedStr;
            boolean $i$f$replace = false;
            int index$iv = 0;
            StringBuilder newString$iv = new StringBuilder((String)$this$replace$iv);
            while ((index$iv = StringsKt.indexOf$default((CharSequence)newString$iv, key, index$iv, false, 4, null)) != -1) {
                String newValue$iv = valueFunc.invoke().toString();
                newString$iv.replace(index$iv, index$iv + key.length(), newValue$iv);
                index$iv += newValue$iv.length();
            }
            Intrinsics.checkNotNullExpressionValue(newString$iv.toString(), "toString(...)");
            objectRef.element = objectRef.element;
        }
        return (String)replacedStr.element;
    }

    private final String replace(String $this$replace, String oldValue, Function0<? extends Object> newValueProvider) {
        boolean $i$f$replace = false;
        int index = 0;
        StringBuilder newString = new StringBuilder($this$replace);
        while ((index = StringsKt.indexOf$default((CharSequence)newString, oldValue, index, false, 4, null)) != -1) {
            String newValue = newValueProvider.invoke().toString();
            newString.replace(index, index + oldValue.length(), newValue);
            index += newValue.length();
        }
        String string = newString.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /*
     * WARNING - void declaration
     */
    private final String randomPlayer() {
        void $this$filterTo$iv$iv;
        Iterable $this$mapTo$iv$iv;
        Collection<NetworkPlayerInfo> collection = this.getMc().getNetHandler().getPlayerInfoMap();
        Intrinsics.checkNotNullExpressionValue(collection, "getPlayerInfoMap(...)");
        Iterable $this$map$iv = collection;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void playerInfo;
            NetworkPlayerInfo networkPlayerInfo = (NetworkPlayerInfo)item$iv$iv;
            Collection collection2 = destination$iv$iv;
            boolean bl = false;
            collection2.add(playerInfo.getGameProfile().getName());
        }
        Iterable $this$filter$iv = (List)destination$iv$iv;
        boolean $i$f$filter = false;
        $this$mapTo$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            String name = (String)element$iv$iv;
            boolean bl = false;
            if (!(!Intrinsics.areEqual(name, Spammer.INSTANCE.getMc().thePlayer.getName()))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        String string = (String)CollectionsKt.randomOrNull((List)destination$iv$iv, Random.Default);
        if (string == null) {
            string = "none";
        }
        return string;
    }

    private static final String replaceMap$lambda$3() {
        return String.valueOf(RandomUtils.nextFloat$default(RandomUtils.INSTANCE, 0.0f, 0.0f, 3, null));
    }

    private static final String replaceMap$lambda$4() {
        return String.valueOf(RandomUtils.INSTANCE.nextInt(0, 10000));
    }

    private static final String replaceMap$lambda$5() {
        return RandomUtils.INSTANCE.randomString(RandomUtils.INSTANCE.nextInt(1, 6));
    }

    private static final String replaceMap$lambda$6() {
        return RandomUtils.INSTANCE.randomString(RandomUtils.INSTANCE.nextInt(1, 10));
    }

    private static final String replaceMap$lambda$7() {
        return RandomUtils.INSTANCE.randomString(RandomUtils.INSTANCE.nextInt(1, 17));
    }

    private static final String replaceMap$lambda$8() {
        return INSTANCE.randomPlayer();
    }

    public static final /* synthetic */ boolean access$getCustom(Spammer $this) {
        return $this.getCustom();
    }

    public static final /* synthetic */ String access$replace(Spammer $this, String text) {
        return $this.replace(text);
    }

    public static final /* synthetic */ String access$getMessage(Spammer $this) {
        return $this.getMessage();
    }

    public static final /* synthetic */ IntRange access$getDelay(Spammer $this) {
        return $this.getDelay();
    }

    static {
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Spammer.class, "delay", "getDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Spammer.class, "message", "getMessage()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Spammer.class, "custom", "getCustom()Z", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new Spammer();
        delay$delegate = Configurable.intRange$default(INSTANCE, "Delay", new IntRange(500, 1000), new IntRange(0, 5000), null, null, 24, null);
        message$delegate = Configurable.text$default(INSTANCE, "Message", "Avocado Client | github.com/AvocadoClient | BPM on yt", null, 4, null);
        custom$delegate = Configurable.boolean$default(INSTANCE, "Custom", false, null, 4, null);
        ExtensionsKt.loopSequence$default(INSTANCE, null, false, (byte)0, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        EntityPlayerSP entityPlayerSP = Spammer.INSTANCE.getMc().thePlayer;
                        if (entityPlayerSP != null) {
                            entityPlayerSP.sendChatMessage((String)(Spammer.access$getCustom(Spammer.INSTANCE) ? Spammer.access$replace(Spammer.INSTANCE, Spammer.access$getMessage(Spammer.INSTANCE)) : Spammer.access$getMessage(Spammer.INSTANCE) + " >" + RandomUtils.INSTANCE.randomString(RandomUtils.INSTANCE.nextInt(5, 11)) + "<"));
                        }
                        this.label = 1;
                        Object object3 = DelayKt.delay(RangesKt.random(Spammer.access$getDelay(Spammer.INSTANCE), (Random)Random.Default), this);
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure($result);
                        Object object3 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 7, null);
        onUpdate = Unit.INSTANCE;
        objectArray = new Pair[]{TuplesKt.to("%f", Spammer::replaceMap$lambda$3), TuplesKt.to("%i", Spammer::replaceMap$lambda$4), TuplesKt.to("%ss", Spammer::replaceMap$lambda$5), TuplesKt.to("%s", Spammer::replaceMap$lambda$6), TuplesKt.to("%ls", Spammer::replaceMap$lambda$7), TuplesKt.to("%p", Spammer::replaceMap$lambda$8)};
        replaceMap = MapsKt.mapOf(objectArray);
    }
}

