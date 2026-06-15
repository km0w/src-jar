/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.render.Animation;
import net.ccbluex.avocado.features.module.modules.render.ArgonAnimation;
import net.ccbluex.avocado.features.module.modules.render.CesiumAnimation;
import net.ccbluex.avocado.features.module.modules.render.HeliumAnimation;
import net.ccbluex.avocado.features.module.modules.render.NewPushdownAnimation;
import net.ccbluex.avocado.features.module.modules.render.OldAnimation;
import net.ccbluex.avocado.features.module.modules.render.OldPushdownAnimation;
import net.ccbluex.avocado.features.module.modules.render.OneSevenAnimation;
import net.ccbluex.avocado.features.module.modules.render.SulfurAnimation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0015\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u00103\u001a\u0004\u0018\u00010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001e\u001a\u00020\u001f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u001b\u0010$\u001a\u00020\u001f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b%\u0010!R\u001b\u0010'\u001a\u00020\u001f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b(\u0010!R\u001b\u0010*\u001a\u00020\u001f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b+\u0010!R\u001b\u0010-\u001a\u00020\u001f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b.\u0010!R\u001b\u00100\u001a\u00020\u001f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b1\u0010!\u00a8\u00064"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/Animations;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "defaultAnimation", "Lnet/ccbluex/avocado/features/module/modules/render/OneSevenAnimation;", "getDefaultAnimation", "()Lnet/ccbluex/avocado/features/module/modules/render/OneSevenAnimation;", "animations", "", "Lnet/ccbluex/avocado/features/module/modules/render/Animation;", "[Lnet/ccbluex/avocado/features/module/modules/render/Animation;", "animationMode", "", "getAnimationMode", "()Ljava/lang/String;", "animationMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "oddSwing", "", "getOddSwing", "()Z", "oddSwing$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "swingSpeed", "", "getSwingSpeed", "()I", "swingSpeed$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "handItemScale", "", "getHandItemScale", "()F", "handItemScale$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "handX", "getHandX", "handX$delegate", "handY", "getHandY", "handY$delegate", "handPosX", "getHandPosX", "handPosX$delegate", "handPosY", "getHandPosY", "handPosY$delegate", "handPosZ", "getHandPosZ", "handPosZ$delegate", "getAnimation", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAnimations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animations.kt\nnet/ccbluex/avocado/features/module/modules/render/Animations\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,249:1\n1310#2,2:250\n11165#2:252\n11500#2,3:253\n37#3,2:256\n*S KotlinDebug\n*F\n+ 1 Animations.kt\nnet/ccbluex/avocado/features/module/modules/render/Animations\n*L\n64#1:250,2\n53#1:252\n53#1:253,3\n53#1:256,2\n*E\n"})
public final class Animations
extends Module {
    @NotNull
    public static final Animations INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final OneSevenAnimation defaultAnimation;
    @NotNull
    private static final Animation[] animations;
    @NotNull
    private static final ListValue animationMode$delegate;
    @NotNull
    private static final BoolValue oddSwing$delegate;
    @NotNull
    private static final IntValue swingSpeed$delegate;
    @NotNull
    private static final FloatValue handItemScale$delegate;
    @NotNull
    private static final FloatValue handX$delegate;
    @NotNull
    private static final FloatValue handY$delegate;
    @NotNull
    private static final FloatValue handPosX$delegate;
    @NotNull
    private static final FloatValue handPosY$delegate;
    @NotNull
    private static final FloatValue handPosZ$delegate;

    private Animations() {
        super("Animations", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    @NotNull
    public final OneSevenAnimation getDefaultAnimation() {
        return defaultAnimation;
    }

    private final String getAnimationMode() {
        return (String)animationMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final boolean getOddSwing() {
        return (Boolean)oddSwing$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    public final int getSwingSpeed() {
        return ((Number)swingSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    public final float getHandItemScale() {
        return ((Number)handItemScale$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    public final float getHandX() {
        return ((Number)handX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    public final float getHandY() {
        return ((Number)handY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    public final float getHandPosX() {
        return ((Number)handPosX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    public final float getHandPosY() {
        return ((Number)handPosY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).floatValue();
    }

    public final float getHandPosZ() {
        return ((Number)handPosZ$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    @Nullable
    public final Animation getAnimation() {
        Animation animation;
        block1: {
            Animation[] $this$firstOrNull$iv = animations;
            boolean $i$f$firstOrNull = false;
            int n = $this$firstOrNull$iv.length;
            for (int j = 0; j < n; ++j) {
                Animation element$iv;
                Animation it = element$iv = $this$firstOrNull$iv[j];
                boolean bl = false;
                if (!Intrinsics.areEqual(it.getName(), INSTANCE.getAnimationMode())) continue;
                animation = element$iv;
                break block1;
            }
            animation = null;
        }
        return animation;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void var3_5;
        Collection<String> collection;
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Animations.class, "animationMode", "getAnimationMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Animations.class, "oddSwing", "getOddSwing()Z", 0)), Reflection.property1(new PropertyReference1Impl(Animations.class, "swingSpeed", "getSwingSpeed()I", 0)), Reflection.property1(new PropertyReference1Impl(Animations.class, "handItemScale", "getHandItemScale()F", 0)), Reflection.property1(new PropertyReference1Impl(Animations.class, "handX", "getHandX()F", 0)), Reflection.property1(new PropertyReference1Impl(Animations.class, "handY", "getHandY()F", 0)), Reflection.property1(new PropertyReference1Impl(Animations.class, "handPosX", "getHandPosX()F", 0)), Reflection.property1(new PropertyReference1Impl(Animations.class, "handPosY", "getHandPosY()F", 0)), Reflection.property1(new PropertyReference1Impl(Animations.class, "handPosZ", "getHandPosZ()F", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new Animations();
        defaultAnimation = new OneSevenAnimation();
        objectArray = new Animation[]{new OneSevenAnimation(), new OldPushdownAnimation(), new NewPushdownAnimation(), new OldAnimation(), new HeliumAnimation(), new ArgonAnimation(), new CesiumAnimation(), new SulfurAnimation()};
        animations = objectArray;
        objectArray = animations;
        String string = "Mode";
        Configurable configurable = INSTANCE;
        boolean $i$f$map = false;
        void var2_4 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(((void)$this$map$iv).length);
        boolean $i$f$mapTo = false;
        int n = ((void)$this$mapTo$iv$iv).length;
        for (int j = 0; j < n; ++j) {
            void it;
            void item$iv$iv;
            void var8_10 = item$iv$iv = $this$mapTo$iv$iv[j];
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getName());
        }
        collection = (List)var3_5;
        Collection $this$toTypedArray$iv = collection;
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        animationMode$delegate = Configurable.choices$default(configurable, string, thisCollection$iv.toArray(new String[0]), "NewPushdown", null, 8, null);
        oddSwing$delegate = Configurable.boolean$default(INSTANCE, "OddSwing", false, null, 4, null);
        swingSpeed$delegate = Configurable.int$default(INSTANCE, "SwingSpeed", 15, new IntRange(0, 20), null, null, 24, null);
        handItemScale$delegate = Configurable.float$default(INSTANCE, "ItemScale", 0.0f, RangesKt.rangeTo(-5.0f, 5.0f), null, null, 24, null);
        handX$delegate = Configurable.float$default(INSTANCE, "X", 0.0f, RangesKt.rangeTo(-5.0f, 5.0f), null, null, 24, null);
        handY$delegate = Configurable.float$default(INSTANCE, "Y", 0.0f, RangesKt.rangeTo(-5.0f, 5.0f), null, null, 24, null);
        handPosX$delegate = Configurable.float$default(INSTANCE, "PositionRotationX", 0.0f, RangesKt.rangeTo(-50.0f, 50.0f), null, null, 24, null);
        handPosY$delegate = Configurable.float$default(INSTANCE, "PositionRotationY", 0.0f, RangesKt.rangeTo(-50.0f, 50.0f), null, null, 24, null);
        handPosZ$delegate = Configurable.float$default(INSTANCE, "PositionRotationZ", 0.0f, RangesKt.rangeTo(-50.0f, 50.0f), null, null, 24, null);
    }
}

