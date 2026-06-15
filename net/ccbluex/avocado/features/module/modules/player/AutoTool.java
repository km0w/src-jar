/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.event.ClickBlockEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\r\u001a\u00020\u000e\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0012\u001a\u00020\u000e\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/AutoTool;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "switchBack", "", "getSwitchBack", "()Z", "switchBack$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "onlySneaking", "getOnlySneaking", "onlySneaking$delegate", "onGameTick", "", "getOnGameTick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onClick", "getOnClick", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoTool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoTool.kt\nnet/ccbluex/avocado/features/module/modules/player/AutoTool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,49:1\n1971#2,5:50\n1977#2,8:56\n1#3:55\n22#4,7:64\n22#4,7:71\n*S KotlinDebug\n*F\n+ 1 AutoTool.kt\nnet/ccbluex/avocado/features/module/modules/player/AutoTool\n*L\n37#1:50,5\n37#1:56,8\n20#1:64,7\n27#1:71,7\n*E\n"})
public final class AutoTool
extends Module {
    @NotNull
    public static final AutoTool INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue switchBack$delegate;
    @NotNull
    private static final BoolValue onlySneaking$delegate;
    @NotNull
    private static final Unit onGameTick;
    @NotNull
    private static final Unit onClick;

    private AutoTool() {
        super("AutoTool", Category.PLAYER, 0, false, null, null, true, false, false, false, 828, null);
    }

    private final boolean getSwitchBack() {
        return (Boolean)switchBack$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getOnlySneaking() {
        return (Boolean)onlySneaking$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    @NotNull
    public final Unit getOnGameTick() {
        return onGameTick;
    }

    @NotNull
    public final Unit getOnClick() {
        return onClick;
    }

    private static final Unit onGameTick$lambda$0(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!INSTANCE.getSwitchBack() || AutoTool.INSTANCE.getMc().gameSettings.keyBindAttack.isKeyDown()) {
            return Unit.INSTANCE;
        }
        SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, INSTANCE, false, 2, null);
        return Unit.INSTANCE;
    }

    private static final Unit onClick$lambda$3(ClickBlockEvent event2) {
        Object v2;
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = AutoTool.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        BlockPos blockPos = event2.getClickedBlock();
        if (blockPos == null) {
            return Unit.INSTANCE;
        }
        Block block = AutoTool.INSTANCE.getMc().theWorld.getBlockState(blockPos).getBlock();
        if (INSTANCE.getOnlySneaking() && !player.isSneaking() || block.getBlockHardness(AutoTool.INSTANCE.getMc().theWorld, event2.getClickedBlock()) == 0.0f) {
            return Unit.INSTANCE;
        }
        float fastest = 0.0f;
        fastest = 1.0f;
        Iterable $this$maxByOrNull$iv = new IntRange(0, 8);
        boolean $i$f$maxByOrNull = false;
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            v2 = null;
        } else {
            Object maxElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v2 = maxElem$iv;
            } else {
                float f;
                int it = ((Number)maxElem$iv).intValue();
                boolean bl = false;
                ItemStack itemStack = player.inventory.getStackInSlot(it);
                if (itemStack == null) {
                    f = 1.0f;
                } else {
                    float f2;
                    ItemStack item = itemStack;
                    float speed = f2 = item.getStrVsBlock(block);
                    boolean bl2 = false;
                    fastest = RangesKt.coerceAtLeast(fastest, speed);
                    f = f2;
                }
                float maxValue$iv = f;
                do {
                    float f3;
                    Object e$iv = iterator$iv.next();
                    int it2 = ((Number)e$iv).intValue();
                    $i$a$-maxByOrNull-AutoTool$onClick$1$slot$1 = false;
                    if (player.inventory.getStackInSlot(it2) == null) {
                        f3 = 1.0f;
                    } else {
                        ItemStack item;
                        float f4;
                        float speed = f4 = item.getStrVsBlock(block);
                        boolean bl3 = false;
                        fastest = RangesKt.coerceAtLeast(fastest, speed);
                        f3 = f4;
                    }
                    float v$iv = f3;
                    if (Float.compare(maxValue$iv, v$iv) >= 0) continue;
                    maxElem$iv = e$iv;
                    maxValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v2 = maxElem$iv;
            }
        }
        Integer n = v2;
        if (n == null) {
            return Unit.INSTANCE;
        }
        int slot = n;
        ItemStack itemStack = player.getCurrentEquippedItem();
        if (Intrinsics.areEqual((Object)Float.valueOf(fastest), (Object)(itemStack != null ? Float.valueOf(itemStack.getStrVsBlock(block)) : Float.valueOf(1.0f)))) {
            return Unit.INSTANCE;
        }
        SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, slot, null, false, false, true, 12, null);
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoTool.class, "switchBack", "getSwitchBack()Z", 0)), Reflection.property1(new PropertyReference1Impl(AutoTool.class, "onlySneaking", "getOnlySneaking()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AutoTool();
        switchBack$delegate = Configurable.boolean$default(INSTANCE, "SwitchBack", false, null, 4, null);
        onlySneaking$delegate = Configurable.boolean$default(INSTANCE, "OnlySneaking", false, null, 4, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = AutoTool::onGameTick$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onGameTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = AutoTool::onClick$lambda$3;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(ClickBlockEvent.class, new EventHook<GameTickEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onClick = Unit.INSTANCE;
    }
}

