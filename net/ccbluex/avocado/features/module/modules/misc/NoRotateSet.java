/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.rotation.AlwaysRotationSettings;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.WaitTickUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/NoRotateSet;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "savedRotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "getSavedRotation", "()Lnet/ccbluex/avocado/utils/rotation/Rotation;", "setSavedRotation", "(Lnet/ccbluex/avocado/utils/rotation/Rotation;)V", "ignoreOnSpawn", "", "getIgnoreOnSpawn", "()Z", "ignoreOnSpawn$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "affectRotation", "getAffectRotation", "affectRotation$delegate", "ticksUntilStart", "Lnet/ccbluex/avocado/config/IntRangeValue;", "options", "Lnet/ccbluex/avocado/utils/rotation/AlwaysRotationSettings;", "shouldModify", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "rotateBackToPlayerRotation", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNoRotateSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoRotateSet.kt\nnet/ccbluex/avocado/features/module/modules/misc/NoRotateSet\n+ 2 WaitTickUtils.kt\nnet/ccbluex/avocado/utils/timing/WaitTickUtils\n*L\n1#1,43:1\n20#2,2:44\n*S KotlinDebug\n*F\n+ 1 NoRotateSet.kt\nnet/ccbluex/avocado/features/module/modules/misc/NoRotateSet\n*L\n39#1:44,2\n*E\n"})
public final class NoRotateSet
extends Module {
    @NotNull
    public static final NoRotateSet INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static Rotation savedRotation;
    @NotNull
    private static final BoolValue ignoreOnSpawn$delegate;
    @NotNull
    private static final BoolValue affectRotation$delegate;
    @NotNull
    private static final IntRangeValue ticksUntilStart;
    @NotNull
    private static final AlwaysRotationSettings options;

    private NoRotateSet() {
        super("NoRotateSet", Category.MISC, 0, false, null, null, false, false, false, false, 892, null);
    }

    @NotNull
    public final Rotation getSavedRotation() {
        return savedRotation;
    }

    public final void setSavedRotation(@NotNull Rotation rotation) {
        Intrinsics.checkNotNullParameter(rotation, "<set-?>");
        savedRotation = rotation;
    }

    private final boolean getIgnoreOnSpawn() {
        return (Boolean)ignoreOnSpawn$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getAffectRotation() {
        return (Boolean)affectRotation$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    public final boolean shouldModify(@NotNull EntityPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        return this.handleEvents() && (!this.getIgnoreOnSpawn() || player.ticksExisted != 0);
    }

    /*
     * WARNING - void declaration
     */
    public final void rotateBackToPlayerRotation() {
        void $this$iv;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        RotationUtils.INSTANCE.setCurrentRotation(PlayerExtensionKt.getRotation(player));
        WaitTickUtils waitTickUtils = WaitTickUtils.INSTANCE;
        int ticks$iv = ticksUntilStart.getRandom();
        boolean $i$f$schedule = false;
        $this$iv.conditionalSchedule(this, ticks$iv, false, (Function1<? super Integer, Boolean>)new Function1<Integer, Boolean>(){

            public final Boolean invoke(int it) {
                boolean bl = false;
                return null;
            }
        });
        RotationUtils.setTargetRotation$default(RotationUtils.INSTANCE, savedRotation, options, 0, 4, null);
    }

    private static final boolean ticksUntilStart$lambda$0() {
        return INSTANCE.getAffectRotation();
    }

    private static final boolean options$lambda$1() {
        return INSTANCE.getAffectRotation();
    }

    static {
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(NoRotateSet.class, "ignoreOnSpawn", "getIgnoreOnSpawn()Z", 0)), Reflection.property1(new PropertyReference1Impl(NoRotateSet.class, "affectRotation", "getAffectRotation()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new NoRotateSet();
        savedRotation = Rotation.Companion.getZERO();
        ignoreOnSpawn$delegate = Configurable.boolean$default(INSTANCE, "IgnoreOnSpawn", false, null, 4, null);
        affectRotation$delegate = Configurable.boolean$default(INSTANCE, "AffectRotation", true, null, 4, null);
        ticksUntilStart = Configurable.intRange$default(INSTANCE, "TicksUntilStart", new IntRange(0, 0), new IntRange(0, 20), null, NoRotateSet::ticksUntilStart$lambda$0, 8, null);
        Object $this$options_u24lambda_u242 = object = new AlwaysRotationSettings(INSTANCE, NoRotateSet::options$lambda$1);
        boolean bl = false;
        ((RotationSettings)$this$options_u24lambda_u242).withoutKeepRotation();
        ((RotationSettings)$this$options_u24lambda_u242).getApplyServerSideValue().hideWithState(true);
        ((RotationSettings)$this$options_u24lambda_u242).getResetTicksValue().excludeWithState(1);
        options = object;
    }
}

