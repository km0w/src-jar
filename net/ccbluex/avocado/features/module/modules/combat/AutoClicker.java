/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.AttackEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.ccbluex.avocado.utils.extensions.MovingObjectExtensionKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.timing.TimeUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MovingObjectPosition;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010?\u001a\u00020@H\u0016J\n\u0010O\u001a\u0004\u0018\u00010PH\u0002J\b\u0010Q\u001a\u00020\u0005H\u0002J\u0018\u0010R\u001a\u00020@2\u0006\u0010S\u001a\u0002062\u0006\u0010T\u001a\u00020\u0011H\u0002J\u0018\u0010U\u001a\u00020@2\u0006\u0010S\u001a\u0002062\u0006\u0010T\u001a\u00020\u0011H\u0002J\u0010\u0010V\u001a\u00020@2\u0006\u0010S\u001a\u000206H\u0002J\u0006\u0010W\u001a\u00020\u0011R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001d\u0010\u0007R\u001b\u0010\u001f\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b#\u0010\u0013R\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b/\u0010+R\u001b\u00101\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b2\u0010\u0007R\u000e\u00104\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000206X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000206X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010:\u001a\u00020\u00058BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b;\u0010\u0007R\u000e\u0010<\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010A\u001a\u00020@\u00a2\u0006\n\n\u0002\u0010D\u001a\u0004\bB\u0010CR\u0013\u0010E\u001a\u00020@\u00a2\u0006\n\n\u0002\u0010D\u001a\u0004\bF\u0010CR\u0013\u0010G\u001a\u00020@\u00a2\u0006\n\n\u0002\u0010D\u001a\u0004\bH\u0010CR!\u0010I\u001a\b\u0012\u0004\u0012\u00020>0J8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bK\u0010L\u00a8\u0006X"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/AutoClicker;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "simulateDoubleClicking", "", "getSimulateDoubleClicking", "()Z", "simulateDoubleClicking$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "cps", "Lkotlin/ranges/IntRange;", "getCps", "()Lkotlin/ranges/IntRange;", "cps$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "hurtTime", "", "getHurtTime", "()I", "hurtTime$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "right", "getRight", "right$delegate", "left", "getLeft", "left$delegate", "jitter", "getJitter", "jitter$delegate", "block", "getBlock", "block$delegate", "blockDelay", "getBlockDelay", "blockDelay$delegate", "requiresNoInput", "getRequiresNoInput", "requiresNoInput$delegate", "maxAngleDifference", "", "getMaxAngleDifference", "()F", "maxAngleDifference$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "range", "getRange", "range$delegate", "onlyBlocks", "getOnlyBlocks", "onlyBlocks$delegate", "rightDelay", "rightLastSwing", "", "leftDelay", "leftLastSwing", "lastBlocking", "shouldAutoClick", "getShouldAutoClick", "shouldJitter", "target", "Lnet/minecraft/entity/EntityLivingBase;", "onDisable", "", "onAttack", "getOnAttack", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender3D", "getOnRender3D", "onTick", "getOnTick", "entities", "", "getEntities", "()Ljava/util/Collection;", "entities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "getNearestEntityInRange", "Lnet/minecraft/entity/Entity;", "shouldAutoRightClick", "handleLeftClick", "time", "doubleClick", "handleRightClick", "handleBlock", "generateNewClickTime", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoClicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoClicker.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoClicker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n+ 4 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n*L\n1#1,171:1\n2341#2,14:172\n22#3,7:186\n22#3,7:193\n22#3,7:200\n69#4,2:207\n*S KotlinDebug\n*F\n+ 1 AutoClicker.kt\nnet/ccbluex/avocado/features/module/modules/combat/AutoClicker\n*L\n136#1:172,14\n71#1:186,7\n78#1:193,7\n112#1:200,7\n129#1:207,2\n*E\n"})
public final class AutoClicker
extends Module {
    @NotNull
    public static final AutoClicker INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue simulateDoubleClicking$delegate;
    @NotNull
    private static final IntRangeValue cps$delegate;
    @NotNull
    private static final IntValue hurtTime$delegate;
    @NotNull
    private static final BoolValue right$delegate;
    @NotNull
    private static final BoolValue left$delegate;
    @NotNull
    private static final BoolValue jitter$delegate;
    @NotNull
    private static final BoolValue block$delegate;
    @NotNull
    private static final IntValue blockDelay$delegate;
    @NotNull
    private static final BoolValue requiresNoInput$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    @NotNull
    private static final FloatValue range$delegate;
    @NotNull
    private static final BoolValue onlyBlocks$delegate;
    private static int rightDelay;
    private static long rightLastSwing;
    private static int leftDelay;
    private static long leftLastSwing;
    private static long lastBlocking;
    private static boolean shouldJitter;
    @Nullable
    private static EntityLivingBase target;
    @NotNull
    private static final Unit onAttack;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final EntityLookup entities$delegate;

    private AutoClicker() {
        super("AutoClicker", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getSimulateDoubleClicking() {
        return (Boolean)simulateDoubleClicking$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final IntRange getCps() {
        return (IntRange)cps$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final int getHurtTime() {
        return ((Number)hurtTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final boolean getRight() {
        return (Boolean)right$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getLeft() {
        return (Boolean)left$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getJitter() {
        return (Boolean)jitter$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getBlock() {
        return (Boolean)block$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final int getBlockDelay() {
        return ((Number)blockDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final boolean getRequiresNoInput() {
        return (Boolean)requiresNoInput$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).floatValue();
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    private final boolean getOnlyBlocks() {
        return (Boolean)onlyBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean getShouldAutoClick() {
        if (this.getMc().thePlayer.capabilities.isCreativeMode) return true;
        MovingObjectPosition.MovingObjectType movingObjectType = this.getMc().objectMouseOver.typeOfHit;
        Intrinsics.checkNotNullExpressionValue((Object)movingObjectType, "typeOfHit");
        if (MovingObjectExtensionKt.isBlock(movingObjectType)) return false;
        return true;
    }

    @Override
    public void onDisable() {
        rightLastSwing = 0L;
        leftLastSwing = 0L;
        lastBlocking = 0L;
        target = null;
    }

    @NotNull
    public final Unit getOnAttack() {
        return onAttack;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    private final Collection<EntityLivingBase> getEntities() {
        return entities$delegate.getValue(this, $$delegatedProperties[12]);
    }

    private final Entity getNearestEntityInRange() {
        Object v1;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return null;
        }
        EntityPlayerSP player = entityPlayerSP;
        Iterable $this$minByOrNull$iv = this.getEntities();
        boolean $i$f$minByOrNull = false;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            v1 = null;
        } else {
            Object minElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v1 = minElem$iv;
            } else {
                EntityLivingBase it = (EntityLivingBase)minElem$iv;
                boolean bl = false;
                double minValue$iv = PlayerExtensionKt.getDistanceToEntityBox(player, it);
                do {
                    Object e$iv = iterator$iv.next();
                    EntityLivingBase it2 = (EntityLivingBase)e$iv;
                    $i$a$-minByOrNull-AutoClicker$getNearestEntityInRange$1 = false;
                    double v$iv = PlayerExtensionKt.getDistanceToEntityBox(player, it2);
                    if (Double.compare(minValue$iv, v$iv) <= 0) continue;
                    minElem$iv = e$iv;
                    minValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v1 = minElem$iv;
            }
        }
        return v1;
    }

    private final boolean shouldAutoRightClick() {
        EnumAction[] enumActionArray = new EnumAction[]{EnumAction.BLOCK};
        ItemStack itemStack = this.getMc().thePlayer.getHeldItem();
        return ArraysKt.contains(enumActionArray, itemStack != null ? itemStack.getItemUseAction() : null);
    }

    private final void handleLeftClick(long time, int doubleClick) {
        if (target != null) {
            EntityLivingBase entityLivingBase = target;
            Intrinsics.checkNotNull(entityLivingBase);
            if (entityLivingBase.hurtTime > this.getHurtTime()) {
                return;
            }
        }
        int n = 1 + doubleClick;
        int n2 = 0;
        while (n2 < n) {
            int it = n2++;
            boolean bl = false;
            KeyBinding.onTick(AutoClicker.INSTANCE.getMc().gameSettings.keyBindAttack.getKeyCode());
            leftLastSwing = time;
            leftDelay = INSTANCE.generateNewClickTime();
        }
    }

    private final void handleRightClick(long time, int doubleClick) {
        int n = 1 + doubleClick;
        int n2 = 0;
        while (n2 < n) {
            int it = n2++;
            boolean bl = false;
            KeyBinding.onTick(AutoClicker.INSTANCE.getMc().gameSettings.keyBindUseItem.getKeyCode());
            rightLastSwing = time;
            rightDelay = INSTANCE.generateNewClickTime();
        }
    }

    private final void handleBlock(long time) {
        if (time - lastBlocking >= (long)this.getBlockDelay()) {
            KeyBinding.onTick(this.getMc().gameSettings.keyBindUseItem.getKeyCode());
            lastBlocking = time;
        }
    }

    public final int generateNewClickTime() {
        return TimeUtils.INSTANCE.randomClickDelay(this.getCps().getFirst(), this.getCps().getLast());
    }

    private static final boolean hurtTime_delegate$lambda$0() {
        return INSTANCE.getLeft();
    }

    private static final boolean block_delegate$lambda$1() {
        return INSTANCE.getLeft();
    }

    private static final boolean blockDelay_delegate$lambda$2() {
        return INSTANCE.getBlock();
    }

    private static final boolean requiresNoInput_delegate$lambda$3() {
        return INSTANCE.getLeft();
    }

    private static final boolean maxAngleDifference_delegate$lambda$4() {
        return INSTANCE.getLeft() && INSTANCE.getRequiresNoInput();
    }

    private static final boolean range_delegate$lambda$5() {
        return INSTANCE.getLeft() && INSTANCE.getRequiresNoInput();
    }

    private static final boolean onlyBlocks_delegate$lambda$6() {
        return INSTANCE.getRight();
    }

    private static final Unit onAttack$lambda$7(AttackEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!INSTANCE.getLeft()) {
            return Unit.INSTANCE;
        }
        Entity entity = event2.getTargetEntity();
        Intrinsics.checkNotNull(entity, "null cannot be cast to non-null type net.minecraft.entity.EntityLivingBase");
        EntityLivingBase targetEntity = (EntityLivingBase)entity;
        target = targetEntity;
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$9(Render3DEvent it) {
        block7: {
            long time;
            block12: {
                int doubleClick;
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                Intrinsics.checkNotNullParameter(it, "it");
                                EntityPlayerSP entityPlayerSP = AutoClicker.INSTANCE.getMc().thePlayer;
                                if (entityPlayerSP == null) break block7;
                                EntityPlayerSP thePlayer = entityPlayerSP;
                                boolean bl = false;
                                time = System.currentTimeMillis();
                                int n = doubleClick = INSTANCE.getSimulateDoubleClicking() ? RandomUtils.INSTANCE.nextInt(-1, 1) : 0;
                                if (INSTANCE.getBlock() && thePlayer.swingProgress > 0.0f && !AutoClicker.INSTANCE.getMc().gameSettings.keyBindUseItem.isKeyDown()) {
                                    AutoClicker.INSTANCE.getMc().gameSettings.keyBindUseItem.pressTime = 0;
                                }
                                if (!INSTANCE.getRight() || !AutoClicker.INSTANCE.getMc().gameSettings.keyBindUseItem.isKeyDown() || time - rightLastSwing < (long)rightDelay) break block8;
                                if (!INSTANCE.getOnlyBlocks()) break block9;
                                ItemStack itemStack = thePlayer.getHeldItem();
                                if (!((itemStack != null ? itemStack.getItem() : null) instanceof ItemBlock)) break block8;
                            }
                            INSTANCE.handleRightClick(time, doubleClick);
                        }
                        if (!INSTANCE.getRequiresNoInput()) break block10;
                        Entity entity = INSTANCE.getNearestEntityInRange();
                        if (entity == null) {
                            return Unit.INSTANCE;
                        }
                        Entity nearbyEntity = entity;
                        if (!EntityUtils.INSTANCE.isLookingOnEntities(nearbyEntity, INSTANCE.getMaxAngleDifference())) {
                            return Unit.INSTANCE;
                        }
                        if (!INSTANCE.getLeft() || !INSTANCE.getShouldAutoClick() || time - leftLastSwing < (long)leftDelay) break block11;
                        INSTANCE.handleLeftClick(time, doubleClick);
                        break block7;
                    }
                    if (!INSTANCE.getBlock() || AutoClicker.INSTANCE.getMc().gameSettings.keyBindUseItem.isKeyDown() || !INSTANCE.getShouldAutoClick() || !INSTANCE.shouldAutoRightClick() || AutoClicker.INSTANCE.getMc().gameSettings.keyBindAttack.pressTime == 0) break block7;
                    INSTANCE.handleBlock(time);
                    break block7;
                }
                if (!INSTANCE.getLeft() || !AutoClicker.INSTANCE.getMc().gameSettings.keyBindAttack.isKeyDown() || AutoClicker.INSTANCE.getMc().gameSettings.keyBindUseItem.isKeyDown() || !INSTANCE.getShouldAutoClick() || time - leftLastSwing < (long)leftDelay) break block12;
                INSTANCE.handleLeftClick(time, doubleClick);
                break block7;
            }
            if (!INSTANCE.getBlock() || !AutoClicker.INSTANCE.getMc().gameSettings.keyBindAttack.isKeyDown() || AutoClicker.INSTANCE.getMc().gameSettings.keyBindUseItem.isKeyDown() || !INSTANCE.getShouldAutoClick() || !INSTANCE.shouldAutoRightClick() || AutoClicker.INSTANCE.getMc().gameSettings.keyBindAttack.pressTime == 0) break block7;
            INSTANCE.handleBlock(time);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$11(UpdateEvent it) {
        block3: {
            Intrinsics.checkNotNullParameter(it, "it");
            EntityPlayerSP entityPlayerSP = AutoClicker.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) break block3;
            EntityPlayerSP thePlayer = entityPlayerSP;
            boolean bl = false;
            MovingObjectPosition.MovingObjectType movingObjectType = AutoClicker.INSTANCE.getMc().objectMouseOver.typeOfHit;
            Intrinsics.checkNotNullExpressionValue((Object)movingObjectType, "typeOfHit");
            boolean bl2 = shouldJitter = !MovingObjectExtensionKt.isBlock(movingObjectType) && (thePlayer.isSwingInProgress || AutoClicker.INSTANCE.getMc().gameSettings.keyBindAttack.pressTime != 0);
            if (INSTANCE.getJitter() && (INSTANCE.getLeft() && INSTANCE.getShouldAutoClick() && shouldJitter || INSTANCE.getRight() && !thePlayer.isUsingItem() && AutoClicker.INSTANCE.getMc().gameSettings.keyBindUseItem.isKeyDown() && (INSTANCE.getOnlyBlocks() && thePlayer.getHeldItem().getItem() instanceof ItemBlock || !INSTANCE.getOnlyBlocks()))) {
                if (Random.Default.nextBoolean()) {
                    PlayerExtensionKt.setFixedSensitivityYaw(thePlayer, PlayerExtensionKt.getFixedSensitivityYaw(thePlayer) + RandomUtils.INSTANCE.nextFloat(-1.0f, 1.0f));
                }
                if (Random.Default.nextBoolean()) {
                    PlayerExtensionKt.setFixedSensitivityPitch(thePlayer, PlayerExtensionKt.getFixedSensitivityPitch(thePlayer) + RandomUtils.INSTANCE.nextFloat(-1.0f, 1.0f));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean entities_delegate$lambda$12(EntityLivingBase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!EntityUtils.INSTANCE.isSelected(it, true)) return false;
        EntityPlayerSP entityPlayerSP = AutoClicker.INSTANCE.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        if (!(PlayerExtensionKt.getDistanceToEntityBox(entityPlayerSP, it) <= (double)INSTANCE.getRange())) return false;
        return true;
    }

    private static final boolean entities_delegate$lambda$13(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$EntityLookup_u24default$iv;
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "simulateDoubleClicking", "getSimulateDoubleClicking()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "cps", "getCps()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "hurtTime", "getHurtTime()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "right", "getRight()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "left", "getLeft()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "jitter", "getJitter()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "block", "getBlock()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "blockDelay", "getBlockDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "requiresNoInput", "getRequiresNoInput()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "onlyBlocks", "getOnlyBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoClicker.class, "entities", "getEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoClicker();
        simulateDoubleClicking$delegate = Configurable.boolean$default(INSTANCE, "SimulateDoubleClicking", false, null, 4, null);
        cps$delegate = Configurable.intRange$default(INSTANCE, "CPS", new IntRange(5, 8), new IntRange(1, 50), null, null, 24, null);
        hurtTime$delegate = Configurable.int$default(INSTANCE, "HurtTime", 10, new IntRange(0, 10), null, AutoClicker::hurtTime_delegate$lambda$0, 8, null);
        right$delegate = Configurable.boolean$default(INSTANCE, "Right", true, null, 4, null);
        left$delegate = Configurable.boolean$default(INSTANCE, "Left", true, null, 4, null);
        jitter$delegate = Configurable.boolean$default(INSTANCE, "Jitter", false, null, 4, null);
        block$delegate = INSTANCE.boolean("AutoBlock", false, AutoClicker::block_delegate$lambda$1);
        blockDelay$delegate = Configurable.int$default(INSTANCE, "BlockDelay", 50, new IntRange(0, 100), null, AutoClicker::blockDelay_delegate$lambda$2, 8, null);
        requiresNoInput$delegate = INSTANCE.boolean("RequiresNoInput", false, AutoClicker::requiresNoInput_delegate$lambda$3);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 30.0f, RangesKt.rangeTo(10.0f, 180.0f), null, AutoClicker::maxAngleDifference_delegate$lambda$4, 8, null);
        range$delegate = Configurable.float$default(INSTANCE, "Range", 3.0f, RangesKt.rangeTo(0.1f, 5.0f), null, AutoClicker::range_delegate$lambda$5, 8, null);
        onlyBlocks$delegate = INSTANCE.boolean("OnlyBlocks", true, AutoClicker::onlyBlocks_delegate$lambda$6);
        rightDelay = INSTANCE.generateNewClickTime();
        leftDelay = INSTANCE.generateNewClickTime();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = AutoClicker::onAttack$lambda$7;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(AttackEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onAttack = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AutoClicker::onRender3D$lambda$9;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AutoClicker::onTick$lambda$11;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<AttackEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        Predicate<Object> predicate$iv = arg_0 -> AutoClicker.entities_delegate$lambda$13(AutoClicker::entities_delegate$lambda$12, arg_0);
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        Predicate[] predicateArray = new Predicate[]{predicate$iv};
        entities$delegate = new EntityLookup<EntityLivingBase>((Listenable)$this$EntityLookup_u24default$iv, EntityLivingBase.class, updateCycle$iv, predicateArray);
    }
}

