/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.ProjectileAimbot$getTarget$;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.RandomizationSettings;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010K\u001a\u00020LH\u0016J\u001a\u0010S\u001a\u0004\u0018\u00010J2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010T\u001a\u00020$H\u0002J\u0006\u0010U\u001a\u00020\u0005R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u0007R\u001b\u0010 \u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b!\u0010\u0019R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b*\u0010&R\u001b\u0010,\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b-\u0010\u0007R\u001b\u0010/\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b1\u0010\u001b\u001a\u0004\b0\u0010\u0019R\u000e\u00102\u001a\u000203X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020$07X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u00108\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\f\u001a\u0004\b;\u0010&*\u0004\b9\u0010:R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020$07X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010=\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\f\u001a\u0004\b?\u0010&*\u0004\b>\u0010:R!\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00170A8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bB\u0010CR\u001b\u0010F\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010\t\u001a\u0004\bG\u0010\u0007R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010M\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010P\u001a\u0004\bN\u0010OR\u0013\u0010Q\u001a\u00020L\u00a2\u0006\n\n\u0002\u0010P\u001a\u0004\bR\u0010O\u00a8\u0006V"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/ProjectileAimbot;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "bow", "", "getBow", "()Z", "bow$delegate", "Lnet/ccbluex/avocado/config/Value;", "egg", "getEgg", "egg$delegate", "snowball", "getSnowball", "snowball$delegate", "pearl", "getPearl", "pearl$delegate", "otherItems", "getOtherItems", "otherItems$delegate", "range", "", "getRange", "()F", "range$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "throughWalls", "getThroughWalls", "throughWalls$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "throughWallsRange", "getThroughWallsRange", "throughWallsRange$delegate", "priority", "", "getPriority", "()Ljava/lang/String;", "priority$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "gravityType", "getGravityType", "gravityType$delegate", "predict", "getPredict", "predict$delegate", "predictSize", "getPredictSize", "predictSize$delegate", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "randomization", "Lnet/ccbluex/avocado/utils/rotation/RandomizationSettings;", "highestBodyPointToTargetValue", "Lnet/ccbluex/avocado/config/Value;", "highestBodyPointToTarget", "getHighestBodyPointToTarget$delegate", "(Lnet/ccbluex/avocado/features/module/modules/combat/ProjectileAimbot;)Ljava/lang/Object;", "getHighestBodyPointToTarget", "lowestBodyPointToTargetValue", "lowestBodyPointToTarget", "getLowestBodyPointToTarget$delegate", "getLowestBodyPointToTarget", "horizontalBodySearchRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "getHorizontalBodySearchRange", "()Lkotlin/ranges/ClosedFloatingPointRange;", "horizontalBodySearchRange$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "mark", "getMark", "mark$delegate", "target", "Lnet/minecraft/entity/Entity;", "onDisable", "", "onRotationUpdate", "getOnRotationUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender3D", "getOnRender3D", "getTarget", "priorityMode", "hasTarget", "Avocado"})
@SourceDebugExtension(value={"SMAP\nProjectileAimbot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProjectileAimbot.kt\nnet/ccbluex/avocado/features/module/modules/combat/ProjectileAimbot\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,168:1\n477#2:169\n1843#2,14:170\n22#3,7:184\n22#3,7:191\n*S KotlinDebug\n*F\n+ 1 ProjectileAimbot.kt\nnet/ccbluex/avocado/features/module/modules/combat/ProjectileAimbot\n*L\n150#1:169\n156#1:170,14\n93#1:184,7\n139#1:191,7\n*E\n"})
public final class ProjectileAimbot
extends Module {
    @NotNull
    public static final ProjectileAimbot INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final Value bow$delegate;
    @NotNull
    private static final Value egg$delegate;
    @NotNull
    private static final Value snowball$delegate;
    @NotNull
    private static final Value pearl$delegate;
    @NotNull
    private static final Value otherItems$delegate;
    @NotNull
    private static final FloatValue range$delegate;
    @NotNull
    private static final BoolValue throughWalls$delegate;
    @NotNull
    private static final FloatValue throughWallsRange$delegate;
    @NotNull
    private static final ListValue priority$delegate;
    @NotNull
    private static final ListValue gravityType$delegate;
    @NotNull
    private static final BoolValue predict$delegate;
    @NotNull
    private static final FloatValue predictSize$delegate;
    @NotNull
    private static final RotationSettings options;
    @NotNull
    private static final RandomizationSettings randomization;
    @NotNull
    private static final Value<String> highestBodyPointToTargetValue;
    @NotNull
    private static final Value<String> lowestBodyPointToTargetValue;
    @NotNull
    private static final FloatRangeValue horizontalBodySearchRange$delegate;
    @NotNull
    private static final Value mark$delegate;
    @Nullable
    private static Entity target;
    @NotNull
    private static final Unit onRotationUpdate;
    @NotNull
    private static final Unit onRender3D;

    private ProjectileAimbot() {
        super("ProjectileAimbot", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getBow() {
        return (Boolean)bow$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final boolean getEgg() {
        return (Boolean)egg$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final boolean getSnowball() {
        return (Boolean)snowball$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final boolean getPearl() {
        return (Boolean)pearl$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final boolean getOtherItems() {
        return (Boolean)otherItems$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final boolean getThroughWalls() {
        return (Boolean)throughWalls$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final float getThroughWallsRange() {
        return ((Number)throughWallsRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).floatValue();
    }

    private final String getPriority() {
        return (String)priority$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8]);
    }

    private final String getGravityType() {
        return (String)gravityType$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9]);
    }

    private final boolean getPredict() {
        return (Boolean)predict$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final float getPredictSize() {
        return ((Number)predictSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    private final String getHighestBodyPointToTarget() {
        return highestBodyPointToTargetValue.getValue(this, $$delegatedProperties[12]);
    }

    private static Object getHighestBodyPointToTarget$delegate(ProjectileAimbot projectileAimbot) {
        return highestBodyPointToTargetValue;
    }

    private final String getLowestBodyPointToTarget() {
        return lowestBodyPointToTargetValue.getValue(this, $$delegatedProperties[13]);
    }

    private static Object getLowestBodyPointToTarget$delegate(ProjectileAimbot projectileAimbot) {
        return lowestBodyPointToTargetValue;
    }

    private final ClosedFloatingPointRange<Float> getHorizontalBodySearchRange() {
        return (ClosedFloatingPointRange)horizontalBodySearchRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14]);
    }

    private final boolean getMark() {
        return (Boolean)mark$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15]);
    }

    @Override
    public void onDisable() {
        target = null;
    }

    @NotNull
    public final Unit getOnRotationUpdate() {
        return onRotationUpdate;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    /*
     * WARNING - void declaration
     */
    private final Entity getTarget(boolean throughWalls, String priorityMode) {
        Object v3;
        block29: {
            double d2;
            Object minElem$iv;
            Iterator iterator$iv;
            EntityPlayerSP player;
            block30: {
                block28: {
                    void $this$minByOrNull$iv;
                    Sequence<EntityLivingBase> $this$filterIsInstance$iv;
                    EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                    if (entityPlayerSP == null) {
                        return null;
                    }
                    player = entityPlayerSP;
                    List list = this.getMc().theWorld.loadedEntityList;
                    Intrinsics.checkNotNullExpressionValue(list, "loadedEntityList");
                    Sequence sequence2 = CollectionsKt.asSequence(list);
                    boolean $i$f$filterIsInstance = false;
                    Sequence sequence3 = SequencesKt.filter($this$filterIsInstance$iv, getTarget$$inlined$filterIsInstance$1.INSTANCE);
                    Intrinsics.checkNotNull(sequence3, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
                    $this$filterIsInstance$iv = SequencesKt.filter(sequence3, arg_0 -> ProjectileAimbot.getTarget$lambda$12(player, throughWalls, arg_0));
                    boolean $i$f$minByOrNull = false;
                    iterator$iv = $this$minByOrNull$iv.iterator();
                    if (iterator$iv.hasNext()) break block28;
                    v3 = null;
                    break block29;
                }
                minElem$iv = iterator$iv.next();
                if (iterator$iv.hasNext()) break block30;
                v3 = minElem$iv;
                break block29;
            }
            EntityLivingBase entity = (EntityLivingBase)minElem$iv;
            boolean bl = false;
            String string = priorityMode.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toUpperCase(...)");
            switch (string) {
                case "DISTANCE": {
                    d2 = PlayerExtensionKt.getDistanceToEntityBox(player, entity);
                    break;
                }
                case "DIRECTION": {
                    d2 = RotationUtils.INSTANCE.rotationDifference(entity);
                    break;
                }
                case "HEALTH": {
                    d2 = entity.getHealth();
                    break;
                }
                default: {
                    d2 = 0.0;
                }
            }
            double minValue$iv = d2;
            do {
                double d3;
                String string2;
                Object e$iv = iterator$iv.next();
                EntityLivingBase entity2 = (EntityLivingBase)e$iv;
                $i$a$-minByOrNull-ProjectileAimbot$getTarget$2 = false;
                Intrinsics.checkNotNullExpressionValue(priorityMode.toUpperCase(Locale.ROOT), "toUpperCase(...)");
                int n = -1;
                switch (string2.hashCode()) {
                    case 1071086581: {
                        if (string2.equals("DISTANCE")) {
                            n = 1;
                        }
                        break;
                    }
                    case 1824003935: {
                        if (string2.equals("DIRECTION")) {
                            n = 2;
                        }
                        break;
                    }
                    case 2127033948: {
                        if (string2.equals("HEALTH")) {
                            n = 3;
                        }
                        break;
                    }
                }
                switch (n) {
                    case 1: {
                        d3 = PlayerExtensionKt.getDistanceToEntityBox(player, entity2);
                        break;
                    }
                    case 2: {
                        d3 = RotationUtils.INSTANCE.rotationDifference(entity2);
                        break;
                    }
                    case 3: {
                        d3 = entity2.getHealth();
                        break;
                    }
                    default: {
                        d3 = 0.0;
                    }
                }
                double v$iv = d3;
                if (Double.compare(minValue$iv, v$iv) <= 0) continue;
                minElem$iv = e$iv;
                minValue$iv = v$iv;
            } while (iterator$iv.hasNext());
            v3 = minElem$iv;
        }
        return v3;
    }

    public final boolean hasTarget() {
        return target != null && this.getMc().thePlayer.canEntityBeSeen(target);
    }

    private static final boolean throughWallsRange_delegate$lambda$0() {
        return INSTANCE.getThroughWalls();
    }

    private static final boolean predict_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getGravityType(), "Projectile");
    }

    private static final boolean predictSize_delegate$lambda$2() {
        return INSTANCE.getPredict() && Intrinsics.areEqual(INSTANCE.getGravityType(), "Projectile");
    }

    private static final boolean randomization$lambda$3() {
        return options.getRotationsActive();
    }

    private static final boolean highestBodyPointToTargetValue$lambda$4() {
        return options.getRotationsActive();
    }

    private static final String highestBodyPointToTargetValue$lambda$5(String string, String string2) {
        Intrinsics.checkNotNullParameter(string, "<unused var>");
        Intrinsics.checkNotNullParameter(string2, "new");
        RotationUtils.BodyPoint newPoint = RotationUtils.BodyPoint.Companion.fromString(string2);
        RotationUtils.BodyPoint lowestPoint = RotationUtils.BodyPoint.Companion.fromString(INSTANCE.getLowestBodyPointToTarget());
        RotationUtils.BodyPoint coercedPoint = RotationUtils.INSTANCE.coerceBodyPoint(newPoint, lowestPoint, RotationUtils.BodyPoint.HEAD);
        return coercedPoint.getDisplayName();
    }

    private static final boolean lowestBodyPointToTargetValue$lambda$6() {
        return options.getRotationsActive();
    }

    private static final String lowestBodyPointToTargetValue$lambda$7(String string, String string2) {
        Intrinsics.checkNotNullParameter(string, "<unused var>");
        Intrinsics.checkNotNullParameter(string2, "new");
        RotationUtils.BodyPoint newPoint = RotationUtils.BodyPoint.Companion.fromString(string2);
        RotationUtils.BodyPoint highestPoint = RotationUtils.BodyPoint.Companion.fromString(INSTANCE.getHighestBodyPointToTarget());
        RotationUtils.BodyPoint coercedPoint = RotationUtils.INSTANCE.coerceBodyPoint(newPoint, RotationUtils.BodyPoint.FEET, highestPoint);
        return coercedPoint.getDisplayName();
    }

    private static final boolean horizontalBodySearchRange_delegate$lambda$8() {
        return options.getRotationsActive();
    }

    private static final Unit onRotationUpdate$lambda$10(RotationUpdateEvent it) {
        Object object;
        Rotation targetRotation;
        block13: {
            block12: {
                Rotation rotation;
                Item item;
                Intrinsics.checkNotNullParameter(it, "it");
                EntityPlayerSP entityPlayerSP = ProjectileAimbot.INSTANCE.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return Unit.INSTANCE;
                }
                EntityPlayerSP player = entityPlayerSP;
                target = null;
                ItemStack itemStack = player.getHeldItem();
                Item item2 = item = itemStack != null ? itemStack.getItem() : null;
                if (item instanceof ItemBow) {
                    if (!INSTANCE.getBow() || !player.isUsingItem()) {
                        return Unit.INSTANCE;
                    }
                    Entity entity = target = INSTANCE.getTarget(INSTANCE.getThroughWalls(), INSTANCE.getPriority());
                    if (entity == null) {
                        return Unit.INSTANCE;
                    }
                    rotation = RotationUtils.faceTrajectory$default(RotationUtils.INSTANCE, entity, INSTANCE.getPredict(), INSTANCE.getPredictSize(), 0.0f, null, 24, null);
                } else if (item != null) {
                    if (!INSTANCE.getOtherItems() && !ItemUtilsKt.isEmpty(player.getHeldItem()) || !INSTANCE.getEgg() && item instanceof ItemEgg || !INSTANCE.getSnowball() && item instanceof ItemSnowball || !INSTANCE.getPearl() && item instanceof ItemEnderPearl) {
                        return Unit.INSTANCE;
                    }
                    Entity entity = target = INSTANCE.getTarget(INSTANCE.getThroughWalls(), INSTANCE.getPriority());
                    if (entity == null) {
                        return Unit.INSTANCE;
                    }
                    rotation = RotationUtils.INSTANCE.faceTrajectory(entity, INSTANCE.getPredict(), INSTANCE.getPredictSize(), 0.03f, Float.valueOf(0.5f));
                } else {
                    return Unit.INSTANCE;
                }
                targetRotation = rotation;
                object = target;
                if (object == null || (object = ((Entity)object).getEntityBoundingBox()) == null) break block12;
                Object it2 = object;
                boolean bl = false;
                String[] stringArray = new String[]{INSTANCE.getHighestBodyPointToTarget(), INSTANCE.getLowestBodyPointToTarget()};
                Rotation rotation2 = RotationUtils.searchCenter$default(RotationUtils.INSTANCE, (AxisAlignedBB)it2, false, false, randomization, true, INSTANCE.getRange(), INSTANCE.getRange(), INSTANCE.getThroughWallsRange(), CollectionsKt.listOf(stringArray), INSTANCE.getHorizontalBodySearchRange(), 2, null);
                object = rotation2;
                if (rotation2 != null) break block13;
            }
            return Unit.INSTANCE;
        }
        Object normalRotation = object;
        RotationUtils.setTargetRotation$default(RotationUtils.INSTANCE, (Rotation)(Intrinsics.areEqual(INSTANCE.getGravityType(), "Projectile") ? targetRotation : normalRotation), options, 0, 4, null);
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$11(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (target != null && !Intrinsics.areEqual(INSTANCE.getPriority(), "Multi") && INSTANCE.getMark()) {
            Entity entity = target;
            Intrinsics.checkNotNull(entity);
            RenderUtils.INSTANCE.drawPlatform(entity, new Color(37, 126, 255, 70));
        }
        return Unit.INSTANCE;
    }

    private static final boolean getTarget$lambda$12(EntityPlayerSP $player, boolean $throughWalls, EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        double distance = PlayerExtensionKt.getDistanceToEntityBox($player, it);
        return EntityUtils.INSTANCE.isSelected(it, true) && distance <= (double)INSTANCE.getRange() && ($throughWalls || $player.canEntityBeSeen(it) && distance <= (double)INSTANCE.getThroughWallsRange());
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "bow", "getBow()Z", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "egg", "getEgg()Z", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "snowball", "getSnowball()Z", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "pearl", "getPearl()Z", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "otherItems", "getOtherItems()Z", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "throughWalls", "getThroughWalls()Z", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "throughWallsRange", "getThroughWallsRange()F", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "priority", "getPriority()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "gravityType", "getGravityType()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "predict", "getPredict()Z", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "predictSize", "getPredictSize()F", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "highestBodyPointToTarget", "getHighestBodyPointToTarget()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "lowestBodyPointToTarget", "getLowestBodyPointToTarget()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "horizontalBodySearchRange", "getHorizontalBodySearchRange()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(ProjectileAimbot.class, "mark", "getMark()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new ProjectileAimbot();
        bow$delegate = Configurable.boolean$default(INSTANCE, "Bow", true, null, 4, null).subjective();
        egg$delegate = Configurable.boolean$default(INSTANCE, "Egg", true, null, 4, null).subjective();
        snowball$delegate = Configurable.boolean$default(INSTANCE, "Snowball", true, null, 4, null).subjective();
        pearl$delegate = Configurable.boolean$default(INSTANCE, "EnderPearl", false, null, 4, null).subjective();
        otherItems$delegate = Configurable.boolean$default(INSTANCE, "OtherItems", false, null, 4, null).subjective();
        range$delegate = Configurable.float$default(INSTANCE, "Range", 10.0f, RangesKt.rangeTo(0.0f, 30.0f), null, null, 24, null);
        throughWalls$delegate = Configurable.boolean$default(INSTANCE, "ThroughWalls", false, null, 4, null);
        throughWallsRange$delegate = Configurable.float$default(INSTANCE, "ThroughWallsRange", 10.0f, RangesKt.rangeTo(0.0f, 30.0f), null, ProjectileAimbot::throughWallsRange_delegate$lambda$0, 8, null);
        object = new String[]{"Health", "Distance", "Direction"};
        priority$delegate = Configurable.choices$default(INSTANCE, "Priority", (String[])object, "Direction", null, 8, null);
        object = new String[]{"None", "Projectile"};
        gravityType$delegate = Configurable.choices$default(INSTANCE, "GravityType", (String[])object, "Projectile", null, 8, null);
        predict$delegate = INSTANCE.boolean("Predict", true, ProjectileAimbot::predict_delegate$lambda$1);
        predictSize$delegate = Configurable.float$default(INSTANCE, "PredictSize", 2.0f, RangesKt.rangeTo(0.1f, 5.0f), null, ProjectileAimbot::predictSize_delegate$lambda$2, 8, null);
        options = new RotationSettings(INSTANCE, null, null, 6, null).withoutKeepRotation();
        randomization = new RandomizationSettings(INSTANCE, ProjectileAimbot::randomization$lambda$3);
        object = new String[]{"Head", "Body", "Feet"};
        highestBodyPointToTargetValue = INSTANCE.choices("HighestBodyPointToTarget", (String[])object, "Head", ProjectileAimbot::highestBodyPointToTargetValue$lambda$4).onChange(ProjectileAimbot::highestBodyPointToTargetValue$lambda$5);
        object = new String[]{"Head", "Body", "Feet"};
        lowestBodyPointToTargetValue = INSTANCE.choices("LowestBodyPointToTarget", (String[])object, "Feet", ProjectileAimbot::lowestBodyPointToTargetValue$lambda$6).onChange(ProjectileAimbot::lowestBodyPointToTargetValue$lambda$7);
        horizontalBodySearchRange$delegate = Configurable.floatRange$default(INSTANCE, "HorizontalBodySearchRange", RangesKt.rangeTo(0.0f, 1.0f), RangesKt.rangeTo(0.0f, 1.0f), null, ProjectileAimbot::horizontalBodySearchRange_delegate$lambda$8, 8, null);
        mark$delegate = Configurable.boolean$default(INSTANCE, "Mark", true, null, 4, null).subjective();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = ProjectileAimbot::onRotationUpdate$lambda$10;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationUpdateEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = ProjectileAimbot::onRender3D$lambda$11;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

