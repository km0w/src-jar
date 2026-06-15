/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.fun;

import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.entity.player.EnumPlayerModelParts;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u001b\u0010\u0016\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u001b\u0010\u0019\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001a\u0010\rR\u001b\u0010\u001c\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010%\u001a\u00020#\u00a2\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'\u00a8\u0006)"}, d2={"Lnet/ccbluex/avocado/features/module/modules/fun/SkinDerp;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "delay", "", "getDelay", "()I", "delay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "hat", "", "getHat", "()Z", "hat$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "jacket", "getJacket", "jacket$delegate", "leftPants", "getLeftPants", "leftPants$delegate", "rightPants", "getRightPants", "rightPants$delegate", "leftSleeve", "getLeftSleeve", "leftSleeve$delegate", "rightSleeve", "getRightSleeve", "rightSleeve$delegate", "prevModelParts", "", "Lnet/minecraft/entity/player/EnumPlayerModelParts;", "onEnable", "", "onDisable", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
public final class SkinDerp
extends Module {
    @NotNull
    public static final SkinDerp INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntValue delay$delegate;
    @NotNull
    private static final BoolValue hat$delegate;
    @NotNull
    private static final BoolValue jacket$delegate;
    @NotNull
    private static final BoolValue leftPants$delegate;
    @NotNull
    private static final BoolValue rightPants$delegate;
    @NotNull
    private static final BoolValue leftSleeve$delegate;
    @NotNull
    private static final BoolValue rightSleeve$delegate;
    @NotNull
    private static Set<? extends EnumPlayerModelParts> prevModelParts;
    @NotNull
    private static final Unit onUpdate;

    private SkinDerp() {
        super("SkinDerp", Category.FUN, 0, false, null, null, true, false, false, false, 956, null);
    }

    private final int getDelay() {
        return ((Number)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    private final boolean getHat() {
        return (Boolean)hat$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getJacket() {
        return (Boolean)jacket$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getLeftPants() {
        return (Boolean)leftPants$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getRightPants() {
        return (Boolean)rightPants$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getLeftSleeve() {
        return (Boolean)leftSleeve$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getRightSleeve() {
        return (Boolean)rightSleeve$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    @Override
    public void onEnable() {
        prevModelParts = this.getMc().gameSettings.getModelParts();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        for (EnumPlayerModelParts enumPlayerModelParts : this.getMc().gameSettings.getModelParts()) {
            this.getMc().gameSettings.setModelPartEnabled(enumPlayerModelParts, false);
        }
        for (EnumPlayerModelParts enumPlayerModelParts : prevModelParts) {
            this.getMc().gameSettings.setModelPartEnabled(enumPlayerModelParts, true);
        }
        super.onDisable();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    public static final /* synthetic */ boolean access$getHat(SkinDerp $this) {
        return $this.getHat();
    }

    public static final /* synthetic */ boolean access$getJacket(SkinDerp $this) {
        return $this.getJacket();
    }

    public static final /* synthetic */ boolean access$getLeftPants(SkinDerp $this) {
        return $this.getLeftPants();
    }

    public static final /* synthetic */ boolean access$getRightPants(SkinDerp $this) {
        return $this.getRightPants();
    }

    public static final /* synthetic */ boolean access$getLeftSleeve(SkinDerp $this) {
        return $this.getLeftSleeve();
    }

    public static final /* synthetic */ boolean access$getRightSleeve(SkinDerp $this) {
        return $this.getRightSleeve();
    }

    public static final /* synthetic */ int access$getDelay(SkinDerp $this) {
        return $this.getDelay();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(SkinDerp.class, "delay", "getDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(SkinDerp.class, "hat", "getHat()Z", 0)), Reflection.property1(new PropertyReference1Impl(SkinDerp.class, "jacket", "getJacket()Z", 0)), Reflection.property1(new PropertyReference1Impl(SkinDerp.class, "leftPants", "getLeftPants()Z", 0)), Reflection.property1(new PropertyReference1Impl(SkinDerp.class, "rightPants", "getRightPants()Z", 0)), Reflection.property1(new PropertyReference1Impl(SkinDerp.class, "leftSleeve", "getLeftSleeve()Z", 0)), Reflection.property1(new PropertyReference1Impl(SkinDerp.class, "rightSleeve", "getRightSleeve()Z", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new SkinDerp();
        delay$delegate = Configurable.int$default(INSTANCE, "Delay", 0, new IntRange(0, 1000), null, null, 24, null);
        hat$delegate = Configurable.boolean$default(INSTANCE, "Hat", true, null, 4, null);
        jacket$delegate = Configurable.boolean$default(INSTANCE, "Jacket", true, null, 4, null);
        leftPants$delegate = Configurable.boolean$default(INSTANCE, "LeftPants", true, null, 4, null);
        rightPants$delegate = Configurable.boolean$default(INSTANCE, "RightPants", true, null, 4, null);
        leftSleeve$delegate = Configurable.boolean$default(INSTANCE, "LeftSleeve", true, null, 4, null);
        rightSleeve$delegate = Configurable.boolean$default(INSTANCE, "RightSleeve", true, null, 4, null);
        prevModelParts = SetsKt.emptySet();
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
                        if (SkinDerp.access$getHat(SkinDerp.INSTANCE)) {
                            SkinDerp.INSTANCE.getMc().gameSettings.setModelPartEnabled(EnumPlayerModelParts.HAT, Random.Default.nextBoolean());
                        }
                        if (SkinDerp.access$getJacket(SkinDerp.INSTANCE)) {
                            SkinDerp.INSTANCE.getMc().gameSettings.setModelPartEnabled(EnumPlayerModelParts.JACKET, Random.Default.nextBoolean());
                        }
                        if (SkinDerp.access$getLeftPants(SkinDerp.INSTANCE)) {
                            SkinDerp.INSTANCE.getMc().gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_PANTS_LEG, Random.Default.nextBoolean());
                        }
                        if (SkinDerp.access$getRightPants(SkinDerp.INSTANCE)) {
                            SkinDerp.INSTANCE.getMc().gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_PANTS_LEG, Random.Default.nextBoolean());
                        }
                        if (SkinDerp.access$getLeftSleeve(SkinDerp.INSTANCE)) {
                            SkinDerp.INSTANCE.getMc().gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_SLEEVE, Random.Default.nextBoolean());
                        }
                        if (SkinDerp.access$getRightSleeve(SkinDerp.INSTANCE)) {
                            SkinDerp.INSTANCE.getMc().gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_SLEEVE, Random.Default.nextBoolean());
                        }
                        this.label = 1;
                        Object object3 = DelayKt.delay(SkinDerp.access$getDelay(SkinDerp.INSTANCE), this);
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
    }
}

