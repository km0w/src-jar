/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world;

import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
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
import kotlinx.coroutines.DelayKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.AutoArmor;
import net.ccbluex.avocado.features.module.modules.player.InventoryCleaner;
import net.ccbluex.avocado.features.module.modules.world.ChestStealer;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notification;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.inventory.InventoryManager;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.ccbluex.avocado.utils.timing.TimeUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.EntityLiving;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S30PacketWindowItems;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001mB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010Y\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010ZJ\u000e\u0010[\u001a\u00020\\H\u0086@\u00a2\u0006\u0002\u0010ZJ\u0018\u0010]\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020\u000bH\u0002J\u000e\u0010`\u001a\b\u0012\u0004\u0012\u00020a0WH\u0002J\u0016\u0010b\u001a\u00020\\2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020a0dH\u0002J\u0010\u0010k\u001a\u00020\\2\u0006\u0010l\u001a\u00020FH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001d\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b \u0010\u0019R\u001b\u0010\"\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0007R\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001b\u0010(\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u0007R\u001b\u0010+\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R\u001b\u0010.\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b/\u0010\u0007R\u001b\u00101\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u00104\u001a\u0004\b2\u0010\u0007R\u001b\u00105\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b7\u00104\u001a\u0004\b6\u0010\u0007R\u001b\u00108\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b:\u00104\u001a\u0004\b9\u0010\u0007R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u001b\u0010@\u001a\u00020\u000b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u00104\u001a\u0004\bA\u0010\rR\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020=0<\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010?R\u001b\u0010E\u001a\u00020F8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bI\u00104\u001a\u0004\bG\u0010HR\u001b\u0010J\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bL\u00104\u001a\u0004\bK\u0010\u0007R$\u0010O\u001a\u0004\u0018\u00010N2\b\u0010M\u001a\u0004\u0018\u00010N@BX\u0082\u000e\u00a2\u0006\n\n\u0002\u0010R\"\u0004\bP\u0010QR\u000e\u0010S\u001a\u00020NX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010T\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010UR\u0016\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0WX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010e\u001a\u00020\\\u00a2\u0006\n\n\u0002\u0010h\u001a\u0004\bf\u0010gR\u0013\u0010i\u001a\u00020\\\u00a2\u0006\n\n\u0002\u0010h\u001a\u0004\bj\u0010g\u00a8\u0006n"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/ChestStealer;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "smartDelay", "", "getSmartDelay", "()Z", "smartDelay$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "multiplier", "", "getMultiplier", "()I", "multiplier$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "smartOrder", "getSmartOrder", "smartOrder$delegate", "simulateShortStop", "getSimulateShortStop", "simulateShortStop$delegate", "delay", "Lkotlin/ranges/IntRange;", "getDelay", "()Lkotlin/ranges/IntRange;", "delay$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "startDelay", "getStartDelay", "startDelay$delegate", "closeDelay", "getCloseDelay", "closeDelay$delegate", "noMove", "getNoMove", "noMove$delegate", "noMoveAir", "getNoMoveAir", "noMoveAir$delegate", "noMoveGround", "getNoMoveGround", "noMoveGround$delegate", "chestTitle", "getChestTitle", "chestTitle$delegate", "randomSlot", "getRandomSlot", "randomSlot$delegate", "progressBar", "getProgressBar", "progressBar$delegate", "Lnet/ccbluex/avocado/config/Value;", "silentGUI", "getSilentGUI", "silentGUI$delegate", "highlightSlot", "getHighlightSlot", "highlightSlot$delegate", "backgroundColor", "Lnet/ccbluex/avocado/config/Value;", "Ljava/awt/Color;", "getBackgroundColor", "()Lnet/ccbluex/avocado/config/Value;", "borderStrength", "getBorderStrength", "borderStrength$delegate", "borderColor", "getBorderColor", "chestDebug", "", "getChestDebug", "()Ljava/lang/String;", "chestDebug$delegate", "itemStolenDebug", "getItemStolenDebug", "itemStolenDebug$delegate", "value", "", "progress", "setProgress", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "easingProgress", "receivedId", "Ljava/lang/Integer;", "stacks", "", "Lnet/minecraft/item/ItemStack;", "shouldOperate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stealFromChest", "", "squaredDistanceOfSlots", "from", "to", "getItemsToSteal", "Lnet/ccbluex/avocado/features/module/modules/world/ChestStealer$ItemTakeRecord;", "sortBasedOnOptimumPath", "itemsToSteal", "", "onRender2D", "getOnRender2D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "debug", "message", "ItemTakeRecord", "Avocado"})
@SourceDebugExtension(value={"SMAP\nChestStealer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChestStealer.kt\nnet/ccbluex/avocado/features/module/modules/world/ChestStealer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 TickedActions.kt\nnet/ccbluex/avocado/utils/timing/TickedActions\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,436:1\n1872#2,2:437\n1874#2:447\n1587#2:448\n1872#2,2:449\n1874#2:452\n1588#2:453\n1019#2,2:454\n1019#2,2:456\n1019#2,2:458\n61#3,8:439\n1#4:451\n22#5,7:460\n22#5,7:467\n*S KotlinDebug\n*F\n+ 1 ChestStealer.kt\nnet/ccbluex/avocado/features/module/modules/world/ChestStealer\n*L\n157#1:437,2\n157#1:447\n277#1:448\n277#1:449,2\n277#1:452\n277#1:453\n338#1:454,2\n341#1:456,2\n345#1:458,2\n188#1:439,8\n277#1:451\n376#1:460,7\n402#1:467,7\n*E\n"})
public final class ChestStealer
extends Module {
    @NotNull
    public static final ChestStealer INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue smartDelay$delegate;
    @NotNull
    private static final IntValue multiplier$delegate;
    @NotNull
    private static final BoolValue smartOrder$delegate;
    @NotNull
    private static final BoolValue simulateShortStop$delegate;
    @NotNull
    private static final IntRangeValue delay$delegate;
    @NotNull
    private static final IntRangeValue startDelay$delegate;
    @NotNull
    private static final IntRangeValue closeDelay$delegate;
    @NotNull
    private static final BoolValue noMove$delegate;
    @NotNull
    private static final BoolValue noMoveAir$delegate;
    @NotNull
    private static final BoolValue noMoveGround$delegate;
    @NotNull
    private static final BoolValue chestTitle$delegate;
    @NotNull
    private static final BoolValue randomSlot$delegate;
    @NotNull
    private static final Value progressBar$delegate;
    @NotNull
    private static final Value silentGUI$delegate;
    @NotNull
    private static final Value highlightSlot$delegate;
    @NotNull
    private static final Value<Color> backgroundColor;
    @NotNull
    private static final Value borderStrength$delegate;
    @NotNull
    private static final Value<Color> borderColor;
    @NotNull
    private static final Value chestDebug$delegate;
    @NotNull
    private static final Value itemStolenDebug$delegate;
    @Nullable
    private static Float progress;
    private static float easingProgress;
    @Nullable
    private static Integer receivedId;
    @NotNull
    private static List<ItemStack> stacks;
    @NotNull
    private static final Unit onRender2D;
    @NotNull
    private static final Unit onPacket;

    private ChestStealer() {
        super("ChestStealer", Category.WORLD, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getSmartDelay() {
        return (Boolean)smartDelay$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final int getMultiplier() {
        return ((Number)multiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final boolean getSmartOrder() {
        return (Boolean)smartOrder$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getSimulateShortStop() {
        return (Boolean)simulateShortStop$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final IntRange getDelay() {
        return (IntRange)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final IntRange getStartDelay() {
        return (IntRange)startDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5]);
    }

    private final IntRange getCloseDelay() {
        return (IntRange)closeDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6]);
    }

    private final boolean getNoMove() {
        return (Boolean)noMove$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final boolean getNoMoveAir() {
        return (Boolean)noMoveAir$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final boolean getNoMoveGround() {
        return (Boolean)noMoveGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final boolean getChestTitle() {
        return (Boolean)chestTitle$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final boolean getRandomSlot() {
        return (Boolean)randomSlot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final boolean getProgressBar() {
        return (Boolean)progressBar$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12]);
    }

    public final boolean getSilentGUI() {
        return (Boolean)silentGUI$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13]);
    }

    public final boolean getHighlightSlot() {
        return (Boolean)highlightSlot$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14]);
    }

    @NotNull
    public final Value<Color> getBackgroundColor() {
        return backgroundColor;
    }

    public final int getBorderStrength() {
        return ((Number)borderStrength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15])).intValue();
    }

    @NotNull
    public final Value<Color> getBorderColor() {
        return borderColor;
    }

    private final String getChestDebug() {
        return (String)chestDebug$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16]);
    }

    private final boolean getItemStolenDebug() {
        return (Boolean)itemStolenDebug$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17]);
    }

    private final void setProgress(Float value) {
        Float f = value;
        Float f2 = progress = f != null ? Float.valueOf(RangesKt.coerceIn(f.floatValue(), 0.0f, 1.0f)) : null;
        if (progress == null) {
            easingProgress = 0.0f;
        }
    }

    /*
     * Unable to fully structure code
     */
    private final Object shouldOperate(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof shouldOperate.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ChestStealer this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ChestStealer.access$shouldOperate(this.this$0, this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
lbl13:
                // 2 sources

                while (true) {
                    if (!this.handleEvents()) {
                        return Boxing.boxBoolean(false);
                    }
                    v0 = this.getMc().playerController;
                    if (!(v0 != null && (v0 = v0.getCurrentGameType()) != null ? v0.isSurvivalOrAdventure() : false)) {
                        return Boxing.boxBoolean(false);
                    }
                    if (!(this.getMc().currentScreen instanceof GuiChest)) {
                        return Boxing.boxBoolean(false);
                    }
                    v1 = this.getMc().thePlayer;
                    if (!Intrinsics.areEqual(v1 != null && (v1 = v1.openContainer) != null ? Boxing.boxInt(v1.windowId) : null, ChestStealer.receivedId)) {
                        return Boxing.boxBoolean(false);
                    }
                    if (InventoryManager.canClickInventory$default(InventoryManager.INSTANCE, false, 1, null)) {
                        return Boxing.boxBoolean(true);
                    }
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v2 = DelayKt.delay(50L, $continuation);
                    if (v2 != var4_4) continue;
                    return var4_4;
                }
            }
            case 1: {
                this = (ChestStealer)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v2 = $result;
                ** continue;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object stealFromChest(@NotNull Continuation<? super Unit> $completion) {
        block42: {
            if (!($completion instanceof stealFromChest.1)) ** GOTO lbl-1000
            var32_2 = $completion;
            if ((var32_2.label & -2147483648) != 0) {
                var32_2.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    int I$0;
                    int I$1;
                    int I$2;
                    /* synthetic */ Object result;
                    final /* synthetic */ ChestStealer this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.stealFromChest(this);
                    }
                };
            }
            $result = $continuation.result;
            var33_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure($result);
                    if (!this.handleEvents()) {
                        return Unit.INSTANCE;
                    }
                    v0 = this.getMc().thePlayer;
                    if (v0 == null) {
                        return Unit.INSTANCE;
                    }
                    thePlayer = v0;
                    v1 = this.getMc().currentScreen;
                    if (v1 == null) {
                        return Unit.INSTANCE;
                    }
                    screen = v1;
                    if (!(screen instanceof GuiChest)) ** GOTO lbl38
                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.L$2 = screen;
                    $continuation.label = 1;
                    v2 = this.shouldOperate($continuation);
                    if (v2 == var33_4) {
                        return var33_4;
                    }
                    ** GOTO lbl37
                }
                case 1: {
                    screen = (GuiScreen)$continuation.L$2;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (ChestStealer)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v2 = $result;
lbl37:
                    // 2 sources

                    if (((Boolean)v2).booleanValue()) ** GOTO lbl39
lbl38:
                    // 2 sources

                    return Unit.INSTANCE;
lbl39:
                    // 1 sources

                    if (this.getChestTitle()) {
                        v3 = ((GuiChest)screen).lowerChestInventory;
                        if (v3 == null) {
                            return Unit.INSTANCE;
                        }
                        v4 = v3.getName();
                        Intrinsics.checkNotNullExpressionValue(v4, "getName(...)");
                        v5 = v4;
                        v6 = Blocks.chest.getLocalizedName();
                        Intrinsics.checkNotNullExpressionValue(v6, "getLocalizedName(...)");
                        if (!StringsKt.contains$default(v5, v6, false, 2, null)) {
                            return Unit.INSTANCE;
                        }
                    }
                    this.setProgress(Boxing.boxFloat(0.0f));
                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.L$2 = null;
                    $continuation.label = 2;
                    v7 = DelayKt.delay(RangesKt.random(this.getStartDelay(), (Random)Random.Default), $continuation);
                    if (v7 == var33_4) {
                        return var33_4;
                    }
                    ** GOTO lbl64
                }
                case 2: {
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (ChestStealer)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v7 = $result;
lbl64:
                    // 2 sources

                    this.debug("Stealing items..");
lbl66:
                    // 2 sources

                    while (true) {
                        $continuation.L$0 = this;
                        $continuation.L$1 = thePlayer;
                        $continuation.label = 3;
                        v8 = this.shouldOperate($continuation);
                        if (v8 == var33_4) {
                            return var33_4;
                        }
                        ** GOTO lbl79
                        break;
                    }
                }
                case 3: {
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (ChestStealer)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v8 = $result;
lbl79:
                    // 2 sources

                    if (!((Boolean)v8).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    if (!InventoryUtils.INSTANCE.hasSpaceInInventory()) {
                        return Unit.INSTANCE;
                    }
                    hasTaken = new Ref.BooleanRef();
                    itemsToSteal = this.getItemsToSteal();
                    $this$stealFromChest_u24lambda_u2411 = this;
                    $i$a$-run-ChestStealer$stealFromChest$2 = false;
                    $this$forEachIndexed$iv = itemsToSteal;
                    $i$f$forEachIndexed = false;
                    index$iv = 0;
                    var11_14 = $this$forEachIndexed$iv.iterator();
lbl91:
                    // 4 sources

                    while (var11_14.hasNext()) {
                        item$iv = var11_14.next();
                        if ((var13_16 = index$iv++) < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        var14_17 = (ItemTakeRecord)item$iv;
                        index = var13_16;
                        $i$a$-forEachIndexed-ChestStealer$stealFromChest$2$1 = false;
                        slot = var14_17.component1();
                        stack = var14_17.component2();
                        sortableTo = var14_17.component3();
                        $continuation.L$0 = this;
                        $continuation.L$1 = thePlayer;
                        $continuation.L$2 = hasTaken;
                        $continuation.L$3 = itemsToSteal;
                        $continuation.L$4 = $this$stealFromChest_u24lambda_u2411;
                        $continuation.L$5 = var11_14;
                        $continuation.L$6 = stack;
                        $continuation.L$7 = sortableTo;
                        $continuation.I$0 = index$iv;
                        $continuation.I$1 = index;
                        $continuation.I$2 = slot;
                        $continuation.label = 4;
                        v9 = $this$stealFromChest_u24lambda_u2411.shouldOperate($continuation);
                        if (v9 == var33_4) {
                            return var33_4;
                        }
                        ** GOTO lbl135
                    }
                    break;
                }
                case 4: {
                    $i$a$-run-ChestStealer$stealFromChest$2 = false;
                    $i$f$forEachIndexed = false;
                    $i$a$-forEachIndexed-ChestStealer$stealFromChest$2$1 = false;
                    slot = $continuation.I$2;
                    index = $continuation.I$1;
                    index$iv = $continuation.I$0;
                    sortableTo = (Integer)$continuation.L$7;
                    stack = (ItemStack)$continuation.L$6;
                    var11_14 = (Iterator)$continuation.L$5;
                    $this$stealFromChest_u24lambda_u2411 = (ChestStealer)$continuation.L$4;
                    itemsToSteal = (List)$continuation.L$3;
                    hasTaken = (Ref.BooleanRef)$continuation.L$2;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (ChestStealer)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v9 = $result;
lbl135:
                    // 2 sources

                    if (!((Boolean)v9).booleanValue()) {
                        TickedActions.nextTick$default(TickedActions.INSTANCE, $this$stealFromChest_u24lambda_u2411, 0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, stealFromChest$lambda$11$lambda$10$lambda$8(), ()V)(), 3, null);
                        InventoryManager.INSTANCE.setChestStealerCurrentSlot(-1);
                        InventoryManager.INSTANCE.setChestStealerLastSlot(-1);
                        return Unit.INSTANCE;
                    }
                    if (!InventoryUtils.INSTANCE.hasSpaceInInventory()) {
                        InventoryManager.INSTANCE.setChestStealerCurrentSlot(-1);
                        InventoryManager.INSTANCE.setChestStealerLastSlot(-1);
                        break;
                    }
                    hasTaken.element = true;
                    InventoryManager.INSTANCE.setChestStealerCurrentSlot(slot);
                    if ($this$stealFromChest_u24lambda_u2411.getSmartDelay() && index + 1 < itemsToSteal.size()) {
                        dist = $this$stealFromChest_u24lambda_u2411.squaredDistanceOfSlots(slot, ((ItemTakeRecord)itemsToSteal.get(index + 1)).getIndex());
                        trueDelay = Math.sqrt(dist) * (double)$this$stealFromChest_u24lambda_u2411.getMultiplier();
                        v10 = TimeUtils.INSTANCE.randomDelay((int)trueDelay, (int)trueDelay + 20);
                    } else {
                        v10 = stealingDelay = RangesKt.random($this$stealFromChest_u24lambda_u2411.getDelay(), (Random)Random.Default);
                    }
                    if ($this$stealFromChest_u24lambda_u2411.getItemStolenDebug()) {
                        v11 = stack.getDisplayName();
                        Intrinsics.checkNotNullExpressionValue(v11, "getDisplayName(...)");
                        v12 = v11.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(v12, "toLowerCase(...)");
                        $this$stealFromChest_u24lambda_u2411.debug("item: " + v12 + " | slot: " + slot + " | delay: " + stealingDelay + "ms");
                    }
                    dist = TickedActions.INSTANCE;
                    v13 = sortableTo;
                    var24_28 = v13 != null ? v13 : 0;
                    mode$iv = sortableTo != null ? 2 : 1;
                    allowDuplicates$iv = false;
                    windowId$iv = ((Module)$this$stealFromChest_u24lambda_u2411).getMc().thePlayer.openContainer.windowId;
                    $i$f$clickNextTick = false;
                    $this$iv.nextTick($this$stealFromChest_u24lambda_u2411, slot, false, new Runnable($this$stealFromChest_u24lambda_u2411, windowId$iv, slot, (int)button$iv, mode$iv, $this$stealFromChest_u24lambda_u2411, index, itemsToSteal, stack, thePlayer){
                        final /* synthetic */ Module $this_clickNextTick;
                        final /* synthetic */ int $windowId;
                        final /* synthetic */ int $slot;
                        final /* synthetic */ int $button;
                        final /* synthetic */ int $mode;
                        final /* synthetic */ ChestStealer $this_scheduler$inlined;
                        final /* synthetic */ int $index$inlined;
                        final /* synthetic */ List $itemsToSteal$inlined;
                        final /* synthetic */ ItemStack $stack$inlined;
                        final /* synthetic */ EntityPlayerSP $thePlayer$inlined;
                        {
                            this.$this_clickNextTick = $receiver;
                            this.$windowId = $windowId;
                            this.$slot = $slot;
                            this.$button = $button;
                            this.$mode = $mode;
                            this.$this_scheduler$inlined = chestStealer;
                            this.$index$inlined = n;
                            this.$itemsToSteal$inlined = list;
                            this.$stack$inlined = itemStack;
                            this.$thePlayer$inlined = entityPlayerSP;
                        }

                        public final void run() {
                            Item item;
                            ItemStack newStack;
                            PlayerControllerMP playerControllerMP = this.$this_clickNextTick.getMc().playerController;
                            ItemStack it = newStack = playerControllerMP != null ? playerControllerMP.windowClick(this.$windowId, this.$slot, this.$button, this.$mode, this.$this_clickNextTick.getMc().thePlayer) : null;
                            boolean bl = false;
                            ChestStealer.access$setProgress(this.$this_scheduler$inlined, Float.valueOf((float)(this.$index$inlined + 1) / (float)this.$itemsToSteal$inlined.size()));
                            if (AutoArmor.INSTANCE.canEquipFromChest() && (item = this.$stack$inlined.getItem()) instanceof ItemArmor && this.$thePlayer$inlined.inventory.armorInventory[EntityLiving.getArmorPosition(this.$stack$inlined) - 1] == null) {
                                TickedActions.nextTick$default(TickedActions.INSTANCE, this.$this_scheduler$inlined, 0, false, new Runnable(this.$thePlayer$inlined, this.$stack$inlined){
                                    final /* synthetic */ EntityPlayerSP $thePlayer;
                                    final /* synthetic */ ItemStack $stack;
                                    {
                                        this.$thePlayer = $thePlayer;
                                        this.$stack = $stack;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final void run() {
                                        int newIndex;
                                        block3: {
                                            int n;
                                            void $this$indexOfFirst$iv;
                                            List<Object> hotbarStacks;
                                            Intrinsics.checkNotNullExpressionValue(this.$thePlayer.inventory.mainInventory, "mainInventory");
                                            List<Object> list = hotbarStacks = ArraysKt.take((Object[])this.$thePlayer.inventory.mainInventory, 9);
                                            ItemStack itemStack = this.$stack;
                                            boolean $i$f$indexOfFirst = false;
                                            int index$iv = 0;
                                            for (E item$iv : $this$indexOfFirst$iv) {
                                                ItemStack it = (ItemStack)item$iv;
                                                boolean bl = false;
                                                ItemStack itemStack2 = it;
                                                boolean bl2 = itemStack2 != null ? itemStack2.getIsItemStackEqual(itemStack) : false;
                                                if (bl2) {
                                                    n = index$iv;
                                                    break block3;
                                                }
                                                ++index$iv;
                                            }
                                            n = newIndex = -1;
                                        }
                                        if (newIndex != -1) {
                                            AutoArmor.INSTANCE.equipFromHotbarInChest(newIndex, this.$stack);
                                        }
                                    }
                                }, 3, null);
                            }
                        }
                    });
                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.L$2 = hasTaken;
                    $continuation.L$3 = itemsToSteal;
                    $continuation.L$4 = $this$stealFromChest_u24lambda_u2411;
                    $continuation.L$5 = var11_14;
                    $continuation.L$6 = null;
                    $continuation.L$7 = null;
                    $continuation.I$0 = index$iv;
                    $continuation.label = 5;
                    v14 = DelayKt.delay(stealingDelay, $continuation);
                    if (v14 == var33_4) {
                        return var33_4;
                    }
                    ** GOTO lbl196
                }
                case 5: {
                    $i$a$-run-ChestStealer$stealFromChest$2 = false;
                    $i$f$forEachIndexed = false;
                    $i$a$-forEachIndexed-ChestStealer$stealFromChest$2$1 = false;
                    index$iv = $continuation.I$0;
                    var11_14 = (Iterator<T>)$continuation.L$5;
                    $this$stealFromChest_u24lambda_u2411 = (ChestStealer)$continuation.L$4;
                    itemsToSteal = (List)$continuation.L$3;
                    hasTaken = (Ref.BooleanRef)$continuation.L$2;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (ChestStealer)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v14 = $result;
lbl196:
                    // 2 sources

                    if (!$this$stealFromChest_u24lambda_u2411.getSimulateShortStop() || !(Math.random() > 0.75)) ** GOTO lbl91
                    minDelays = TimeUtils.INSTANCE.randomDelay(150, 300);
                    maxDelays = TimeUtils.INSTANCE.randomDelay(minDelays, 500);
                    randomDelay = TimeUtils.INSTANCE.randomDelay(minDelays, maxDelays);
                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.L$2 = hasTaken;
                    $continuation.L$3 = itemsToSteal;
                    $continuation.L$4 = $this$stealFromChest_u24lambda_u2411;
                    $continuation.L$5 = var11_14;
                    $continuation.I$0 = index$iv;
                    $continuation.label = 6;
                    v15 = DelayKt.delay(randomDelay, $continuation);
                    if (v15 != var33_4) ** GOTO lbl91
                    return var33_4;
                }
                case 6: {
                    $i$a$-run-ChestStealer$stealFromChest$2 = false;
                    $i$f$forEachIndexed = false;
                    $i$a$-forEachIndexed-ChestStealer$stealFromChest$2$1 = false;
                    index$iv = $continuation.I$0;
                    var11_14 = (Iterator)$continuation.L$5;
                    $this$stealFromChest_u24lambda_u2411 = (ChestStealer)$continuation.L$4;
                    itemsToSteal = (List)$continuation.L$3;
                    hasTaken = (Ref.BooleanRef)$continuation.L$2;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (ChestStealer)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v15 = $result;
                    ** GOTO lbl91
                }
            }
            if (hasTaken.element) break block42;
            this.setProgress(Boxing.boxFloat(1.0f));
            $continuation.L$0 = this;
            $continuation.L$1 = thePlayer;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.L$5 = null;
            $continuation.L$6 = null;
            $continuation.L$7 = null;
            $continuation.label = 7;
            v16 = DelayKt.delay(RangesKt.random(this.getCloseDelay(), (Random)Random.Default), $continuation);
            if (v16 == var33_4) {
                return var33_4;
            }
            ** GOTO lbl245
            {
                case 7: {
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (ChestStealer)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v16 = $result;
lbl245:
                    // 2 sources

                    TickedActions.nextTick$default(TickedActions.INSTANCE, this, 0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, stealFromChest$lambda$12(), ()V)(), 3, null);
                    break;
                }
            }
        }
        $continuation.L$0 = this;
        $continuation.L$1 = thePlayer;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.L$7 = null;
        $continuation.label = 8;
        v17 = TickedActions.INSTANCE.awaitTicked(this, $continuation);
        if (v17 == var33_4) {
            return var33_4;
        }
        ** GOTO lbl267
        {
            case 8: {
                thePlayer = (EntityPlayerSP)$continuation.L$1;
                this = (ChestStealer)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v17 = $result;
lbl267:
                // 2 sources

                ChestStealer.stacks = thePlayer.openContainer.getInventory();
                ** continue;
            }
        }
        TickedActions.nextTick$default(TickedActions.INSTANCE, this, 0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, stealFromChest$lambda$13(net.minecraft.client.entity.EntityPlayerSP ), ()V)((EntityPlayerSP)thePlayer), 3, null);
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.label = 9;
        v18 = TickedActions.INSTANCE.awaitTicked(this, $continuation);
        if (v18 == var33_4) {
            return var33_4;
        }
        ** GOTO lbl281
        {
            case 9: {
                ResultKt.throwOnFailure($result);
                v18 = $result;
lbl281:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final int squaredDistanceOfSlots(int from, int to) {
        int[] nArray = ChestStealer.squaredDistanceOfSlots$getCoords(from);
        int x1 = nArray[0];
        int y1 = nArray[1];
        int[] nArray2 = ChestStealer.squaredDistanceOfSlots$getCoords(to);
        int x2 = nArray2[0];
        int y2 = nArray2[1];
        return (x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2);
    }

    /*
     * WARNING - void declaration
     */
    private final List<ItemTakeRecord> getItemsToSteal() {
        void $this$mapIndexedNotNullTo$iv;
        boolean[] sortBlacklist = new boolean[9];
        int spaceInInventory = 0;
        spaceInInventory = InventoryUtils.INSTANCE.countSpaceInInventory();
        Iterable iterable = CollectionsKt.dropLast(stacks, 36);
        Collection destination$iv = new ArrayList(32);
        boolean $i$f$mapIndexedNotNullTo = false;
        void $this$forEachIndexed$iv$iv = $this$mapIndexedNotNullTo$iv;
        boolean $i$f$forEachIndexed = false;
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$forEachIndexed$iv$iv) {
            ItemTakeRecord itemTakeRecord;
            void stack;
            void element$iv;
            int n;
            if ((n = index$iv$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Object t = item$iv$iv;
            int index$iv = n;
            boolean bl = false;
            ItemStack itemStack = (ItemStack)element$iv;
            int index = index$iv;
            boolean bl2 = false;
            if (stack == null) {
                itemTakeRecord = null;
            } else if (TickedActions.INSTANCE.isTicked(INSTANCE, index)) {
                itemTakeRecord = null;
            } else {
                boolean canFullyMerge;
                Intrinsics.checkNotNullExpressionValue(ChestStealer.INSTANCE.getMc().thePlayer.inventory.mainInventory, "mainInventory");
                Object[] objectArray = ChestStealer.INSTANCE.getMc().thePlayer.inventory.mainInventory;
                int n2 = 0;
                for (Object object : objectArray) {
                    void otherStack;
                    ItemStack itemStack2 = (ItemStack)object;
                    int n3 = n2;
                    boolean bl3 = false;
                    int n4 = otherStack == null ? 0 : (otherStack.isItemEqual((ItemStack)stack) && ItemStack.areItemStackTagsEqual((ItemStack)stack, (ItemStack)otherStack) ? otherStack.getMaxStackSize() - otherStack.stackSize : 0);
                    n2 = n3 + n4;
                }
                int mergeableCount = n2;
                boolean canMerge = mergeableCount > 0;
                boolean bl4 = canFullyMerge = mergeableCount >= stack.stackSize;
                if (!canMerge && spaceInInventory <= 0) {
                    itemTakeRecord = null;
                } else if (InventoryCleaner.INSTANCE.handleEvents() && !InventoryCleaner.isStackUseful$default(InventoryCleaner.INSTANCE, (ItemStack)stack, stacks, null, canFullyMerge, false, 20, null)) {
                    itemTakeRecord = null;
                } else {
                    Integer sortableTo = null;
                    if (!canMerge && InventoryCleaner.INSTANCE.handleEvents() && InventoryCleaner.INSTANCE.getSort()) {
                        for (int hotbarIndex = 0; hotbarIndex < 9; ++hotbarIndex) {
                            ItemStack hotbarStack;
                            if (sortBlacklist[hotbarIndex] || !InventoryCleaner.canBeSortedTo$default(InventoryCleaner.INSTANCE, hotbarIndex, stack.getItem(), null, 4, null)) continue;
                            ItemStack itemStack3 = hotbarStack = CollectionsKt.getOrNull(stacks, stacks.size() - 9 + hotbarIndex);
                            if (InventoryCleaner.canBeSortedTo$default(InventoryCleaner.INSTANCE, hotbarIndex, itemStack3 != null ? itemStack3.getItem() : null, null, 4, null) && InventoryCleaner.isStackUseful$default(InventoryCleaner.INSTANCE, hotbarStack, stacks, null, false, true, 12, null)) continue;
                            sortableTo = hotbarIndex;
                            sortBlacklist[hotbarIndex] = true;
                            break;
                        }
                    }
                    if (!canFullyMerge) {
                        spaceInInventory += -1;
                    }
                    itemTakeRecord = new ItemTakeRecord(index, (ItemStack)stack, sortableTo);
                }
            }
            if (itemTakeRecord == null) continue;
            ItemTakeRecord it$iv = itemTakeRecord;
            boolean bl5 = false;
            destination$iv.add(it$iv);
        }
        iterable = destination$iv;
        ArrayList it = (ArrayList)iterable;
        boolean bl = false;
        if (INSTANCE.getRandomSlot()) {
            Collections.shuffle(it);
        }
        List $this$sortByDescending$iv = it;
        boolean $i$f$sortByDescending = false;
        if ($this$sortByDescending$iv.size() > 1) {
            CollectionsKt.sortWith($this$sortByDescending$iv, new Comparator(){

                public final int compare(T a2, T b2) {
                    ItemTakeRecord it = (ItemTakeRecord)b2;
                    boolean bl = false;
                    Comparable comparable = Boolean.valueOf(it.getStack().getItem() instanceof ItemArmor);
                    it = (ItemTakeRecord)a2;
                    Comparable comparable2 = comparable;
                    bl = false;
                    return ComparisonsKt.compareValues(comparable2, it.getStack().getItem() instanceof ItemArmor);
                }
            });
        }
        $this$sortByDescending$iv = it;
        $i$f$sortByDescending = false;
        if ($this$sortByDescending$iv.size() > 1) {
            CollectionsKt.sortWith($this$sortByDescending$iv, new Comparator(){

                public final int compare(T a2, T b2) {
                    ItemTakeRecord it = (ItemTakeRecord)b2;
                    boolean bl = false;
                    boolean bl2 = it.getSortableToSlot() != null;
                    it = (ItemTakeRecord)a2;
                    Comparable comparable = Boolean.valueOf(bl2);
                    bl = false;
                    return ComparisonsKt.compareValues(comparable, it.getSortableToSlot() != null);
                }
            });
        }
        if (AutoArmor.INSTANCE.canEquipFromChest()) {
            $this$sortByDescending$iv = it;
            $i$f$sortByDescending = false;
            if ($this$sortByDescending$iv.size() > 1) {
                CollectionsKt.sortWith($this$sortByDescending$iv, new Comparator(){

                    public final int compare(T a2, T b2) {
                        ItemTakeRecord it = (ItemTakeRecord)b2;
                        boolean bl = false;
                        Comparable comparable = Boolean.valueOf(it.getStack().getItem() instanceof ItemArmor);
                        it = (ItemTakeRecord)a2;
                        Comparable comparable2 = comparable;
                        bl = false;
                        return ComparisonsKt.compareValues(comparable2, it.getStack().getItem() instanceof ItemArmor);
                    }
                });
            }
        }
        if (INSTANCE.getSmartOrder()) {
            INSTANCE.sortBasedOnOptimumPath(it);
        }
        ArrayList itemsToSteal = (ArrayList)iterable;
        return itemsToSteal;
    }

    private final void sortBasedOnOptimumPath(List<ItemTakeRecord> itemsToSteal) {
        int n = ((Collection)itemsToSteal).size();
        for (int i2 = 0; i2 < n; ++i2) {
            int nextIndex = i2;
            int minDistance = Integer.MAX_VALUE;
            ItemTakeRecord next = null;
            int n2 = itemsToSteal.size();
            for (int j = i2 + 1; j < n2; ++j) {
                int distance = this.squaredDistanceOfSlots(itemsToSteal.get(i2).getIndex(), itemsToSteal.get(j).getIndex());
                if (distance >= minDistance) continue;
                minDistance = distance;
                next = itemsToSteal.get(j);
                nextIndex = j;
            }
            if (next == null) continue;
            itemsToSteal.set(nextIndex, itemsToSteal.get(i2 + 1));
            itemsToSteal.set(i2 + 1, next);
        }
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private final void debug(String message) {
        if (Intrinsics.areEqual(this.getChestDebug(), "Off")) {
            return;
        }
        String string = this.getChestDebug().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = string;
        if (Intrinsics.areEqual(string2, "text")) {
            ClientUtilsKt.chat(message);
        } else if (Intrinsics.areEqual(string2, "notification")) {
            Avocado.INSTANCE.getHud().addNotification(Notification.Companion.informative(this, message, 500L));
        }
    }

    private static final boolean multiplier_delegate$lambda$0() {
        return INSTANCE.getSmartDelay();
    }

    private static final boolean smartOrder_delegate$lambda$1() {
        return INSTANCE.getSmartDelay();
    }

    private static final boolean delay_delegate$lambda$2() {
        return !INSTANCE.getSmartDelay();
    }

    private static final boolean highlightSlot_delegate$lambda$3() {
        return !INSTANCE.getSilentGUI();
    }

    private static final boolean backgroundColor$lambda$4() {
        return INSTANCE.getHighlightSlot() && !INSTANCE.getSilentGUI();
    }

    private static final boolean borderStrength_delegate$lambda$5() {
        return INSTANCE.getHighlightSlot() && !INSTANCE.getSilentGUI();
    }

    private static final boolean borderColor$lambda$6() {
        return INSTANCE.getHighlightSlot() && !INSTANCE.getSilentGUI();
    }

    private static final boolean itemStolenDebug_delegate$lambda$7() {
        return !Intrinsics.areEqual(INSTANCE.getChestDebug(), "Off");
    }

    private static final void stealFromChest$lambda$11$lambda$10$lambda$8() {
        SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, null, false, 3, null);
    }

    private static final void stealFromChest$lambda$12() {
        SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, null, false, 3, null);
    }

    private static final void stealFromChest$lambda$13(EntityPlayerSP $thePlayer) {
        InventoryManager.INSTANCE.setChestStealerCurrentSlot(-1);
        InventoryManager.INSTANCE.setChestStealerLastSlot(-1);
        $thePlayer.closeScreen();
        INSTANCE.setProgress(null);
        INSTANCE.debug("Chest closed");
    }

    private static final int[] squaredDistanceOfSlots$getCoords(int slot) {
        int x = slot % 9;
        int y = slot / 9;
        int[] nArray = new int[]{x, y};
        return nArray;
    }

    private static final Unit onRender2D$lambda$20(Render2DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!INSTANCE.getProgressBar() || !(ChestStealer.INSTANCE.getMc().currentScreen instanceof GuiChest)) {
            return Unit.INSTANCE;
        }
        Float f = progress;
        if (f == null) {
            return Unit.INSTANCE;
        }
        float progress = f.floatValue();
        ScaledResolution scaledResolution = new ScaledResolution(INSTANCE.getMc());
        int scaledWidth = MathExtensionsKt.component1(scaledResolution);
        int scaledHeight = MathExtensionsKt.component2(scaledResolution);
        float minX = (float)scaledWidth * 0.3f;
        float maxX = (float)scaledWidth * 0.7f;
        float minY = (float)scaledHeight * 0.75f;
        float maxY = minY + 10.0f;
        easingProgress += (progress - easingProgress) / 6.0f * event2.getPartialTicks();
        RenderUtils.INSTANCE.drawRect(minX - (float)2, minY - (float)2, maxX + (float)2, maxY + (float)2, new Color(200, 200, 200).getRGB());
        RenderUtils.INSTANCE.drawRect(minX, minY, maxX, maxY, new Color(50, 50, 50).getRGB());
        RenderUtils.INSTANCE.drawRect(minX, minY, minX + (maxX - minX) * easingProgress, maxY, Color.HSBtoRGB(easingProgress / (float)5, 1.0f, 1.0f) | 0xFF0000);
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$21(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof C0DPacketCloseWindow || packet instanceof S2DPacketOpenWindow || packet instanceof S2EPacketCloseWindow) {
            receivedId = null;
            INSTANCE.setProgress(null);
        } else if (packet instanceof S30PacketWindowItems) {
            int packetWindowId = ((S30PacketWindowItems)packet).func_148911_c();
            if (packetWindowId == 0) {
                return Unit.INSTANCE;
            }
            Integer n = receivedId;
            int n2 = packetWindowId;
            if (n == null || n != n2) {
                INSTANCE.debug("Chest opened with " + stacks.size() + " items");
            }
            receivedId = packetWindowId;
            ItemStack[] itemStackArray = ((S30PacketWindowItems)packet).getItemStacks();
            Intrinsics.checkNotNullExpressionValue(itemStackArray, "getItemStacks(...)");
            stacks = ArraysKt.toList((Object[])itemStackArray);
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object access$shouldOperate(ChestStealer $this, Continuation $completion) {
        return $this.shouldOperate($completion);
    }

    public static final /* synthetic */ void access$setProgress(ChestStealer $this, Float value) {
        $this.setProgress(value);
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "smartDelay", "getSmartDelay()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "multiplier", "getMultiplier()I", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "smartOrder", "getSmartOrder()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "simulateShortStop", "getSimulateShortStop()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "delay", "getDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "startDelay", "getStartDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "closeDelay", "getCloseDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "noMove", "getNoMove()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "noMoveAir", "getNoMoveAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "noMoveGround", "getNoMoveGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "chestTitle", "getChestTitle()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "randomSlot", "getRandomSlot()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "progressBar", "getProgressBar()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "silentGUI", "getSilentGUI()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "highlightSlot", "getHighlightSlot()Z", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "borderStrength", "getBorderStrength()I", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "chestDebug", "getChestDebug()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "itemStolenDebug", "getItemStolenDebug()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new ChestStealer();
        smartDelay$delegate = Configurable.boolean$default(INSTANCE, "SmartDelay", false, null, 4, null);
        multiplier$delegate = Configurable.int$default(INSTANCE, "DelayMultiplier", 120, new IntRange(0, 500), null, ChestStealer::multiplier_delegate$lambda$0, 8, null);
        smartOrder$delegate = INSTANCE.boolean("SmartOrder", true, ChestStealer::smartOrder_delegate$lambda$1);
        simulateShortStop$delegate = Configurable.boolean$default(INSTANCE, "SimulateShortStop", false, null, 4, null);
        delay$delegate = Configurable.intRange$default(INSTANCE, "Delay", new IntRange(50, 50), new IntRange(0, 500), null, ChestStealer::delay_delegate$lambda$2, 8, null);
        startDelay$delegate = Configurable.intRange$default(INSTANCE, "StartDelay", new IntRange(50, 100), new IntRange(0, 500), null, null, 24, null);
        closeDelay$delegate = Configurable.intRange$default(INSTANCE, "CloseDelay", new IntRange(50, 100), new IntRange(0, 500), null, null, 24, null);
        noMove$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveValue());
        noMoveAir$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveAirValue());
        noMoveGround$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveGroundValue());
        chestTitle$delegate = Configurable.boolean$default(INSTANCE, "ChestTitle", true, null, 4, null);
        randomSlot$delegate = Configurable.boolean$default(INSTANCE, "RandomSlot", true, null, 4, null);
        progressBar$delegate = Configurable.boolean$default(INSTANCE, "ProgressBar", true, null, 4, null).subjective();
        silentGUI$delegate = Configurable.boolean$default(INSTANCE, "SilentGUI", false, null, 4, null).subjective();
        highlightSlot$delegate = INSTANCE.boolean("Highlight-Slot", false, ChestStealer::highlightSlot_delegate$lambda$3).subjective();
        backgroundColor = Configurable.color$default((Configurable)INSTANCE, "BackgroundColor", new Color(128, 128, 128), false, ChestStealer::backgroundColor$lambda$4, 4, null).subjective();
        borderStrength$delegate = Configurable.int$default(INSTANCE, "Border-Strength", 3, new IntRange(1, 5), null, ChestStealer::borderStrength_delegate$lambda$5, 8, null).subjective();
        borderColor = Configurable.color$default((Configurable)INSTANCE, "BorderColor", new Color(128, 128, 128), false, ChestStealer::borderColor$lambda$6, 4, null).subjective();
        object = new String[]{"Off", "Text", "Notification"};
        chestDebug$delegate = Configurable.choices$default(INSTANCE, "Chest-Debug", (String[])object, "Off", null, 8, null).subjective();
        itemStolenDebug$delegate = INSTANCE.boolean("ItemStolen-Debug", false, ChestStealer::itemStolenDebug_delegate$lambda$7).subjective();
        stacks = CollectionsKt.emptyList();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = ChestStealer::onRender2D$lambda$20;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render2DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = ChestStealer::onPacket$lambda$21;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<Render2DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/ChestStealer$ItemTakeRecord;", "", "index", "", "stack", "Lnet/minecraft/item/ItemStack;", "sortableToSlot", "<init>", "(ILnet/minecraft/item/ItemStack;Ljava/lang/Integer;)V", "getIndex", "()I", "getStack", "()Lnet/minecraft/item/ItemStack;", "getSortableToSlot", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(ILnet/minecraft/item/ItemStack;Ljava/lang/Integer;)Lnet/ccbluex/avocado/features/module/modules/world/ChestStealer$ItemTakeRecord;", "equals", "", "other", "hashCode", "toString", "", "Avocado"})
    private static final class ItemTakeRecord {
        private final int index;
        @NotNull
        private final ItemStack stack;
        @Nullable
        private final Integer sortableToSlot;

        public ItemTakeRecord(int index, @NotNull ItemStack stack, @Nullable Integer sortableToSlot) {
            Intrinsics.checkNotNullParameter(stack, "stack");
            this.index = index;
            this.stack = stack;
            this.sortableToSlot = sortableToSlot;
        }

        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final ItemStack getStack() {
            return this.stack;
        }

        @Nullable
        public final Integer getSortableToSlot() {
            return this.sortableToSlot;
        }

        public final int component1() {
            return this.index;
        }

        @NotNull
        public final ItemStack component2() {
            return this.stack;
        }

        @Nullable
        public final Integer component3() {
            return this.sortableToSlot;
        }

        @NotNull
        public final ItemTakeRecord copy(int index, @NotNull ItemStack stack, @Nullable Integer sortableToSlot) {
            Intrinsics.checkNotNullParameter(stack, "stack");
            return new ItemTakeRecord(index, stack, sortableToSlot);
        }

        public static /* synthetic */ ItemTakeRecord copy$default(ItemTakeRecord itemTakeRecord, int n, ItemStack itemStack, Integer n2, int n3, Object object) {
            if ((n3 & 1) != 0) {
                n = itemTakeRecord.index;
            }
            if ((n3 & 2) != 0) {
                itemStack = itemTakeRecord.stack;
            }
            if ((n3 & 4) != 0) {
                n2 = itemTakeRecord.sortableToSlot;
            }
            return itemTakeRecord.copy(n, itemStack, n2);
        }

        @NotNull
        public String toString() {
            return "ItemTakeRecord(index=" + this.index + ", stack=" + this.stack + ", sortableToSlot=" + this.sortableToSlot + ")";
        }

        public int hashCode() {
            int result2 = Integer.hashCode(this.index);
            result2 = result2 * 31 + this.stack.hashCode();
            result2 = result2 * 31 + (this.sortableToSlot == null ? 0 : ((Object)this.sortableToSlot).hashCode());
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemTakeRecord)) {
                return false;
            }
            ItemTakeRecord itemTakeRecord = (ItemTakeRecord)other;
            if (this.index != itemTakeRecord.index) {
                return false;
            }
            if (!Intrinsics.areEqual(this.stack, itemTakeRecord.stack)) {
                return false;
            }
            return Intrinsics.areEqual(this.sortableToSlot, itemTakeRecord.sortableToSlot);
        }
    }
}

