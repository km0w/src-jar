/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J6\u0010/\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010\u0004\u001a\u0002002\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u000eH\u0002J\b\u00109\u001a\u000203H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0014\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0017\u0010\u0010R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001cR\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0-X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010.R\u0013\u00102\u001a\u000203\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0013\u00107\u001a\u000203\u00a2\u0006\n\n\u0002\u00106\u001a\u0004\b8\u00105R\u0014\u0010:\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b;\u0010\u0007\u00a8\u0006<"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/BedProtectionESP;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "targetBlock", "", "getTargetBlock", "()Ljava/lang/String;", "targetBlock$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "renderMode", "getRenderMode", "renderMode$delegate", "radius", "", "getRadius", "()I", "radius$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "maxLayers", "getMaxLayers", "maxLayers$delegate", "blockLimit", "getBlockLimit", "blockLimit$delegate", "down", "", "getDown", "()Z", "down$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "renderTargetBlocks", "getRenderTargetBlocks", "renderTargetBlocks$delegate", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "targetBlocks", "", "Lnet/minecraft/util/BlockPos;", "blocksToRender", "breakableBlockIDs", "", "[Ljava/lang/Integer;", "getBlocksToRender", "Lnet/minecraft/block/Block;", "allLayers", "onSearch", "", "getOnSearch", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender3D", "getOnRender3D", "onDisable", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBedProtectionESP.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BedProtectionESP.kt\nnet/ccbluex/avocado/features/module/modules/render/BedProtectionESP\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,151:1\n865#2,2:152\n865#2,2:154\n22#3,7:156\n*S KotlinDebug\n*F\n+ 1 BedProtectionESP.kt\nnet/ccbluex/avocado/features/module/modules/render/BedProtectionESP\n*L\n82#1:152,2\n84#1:154,2\n132#1:156,7\n*E\n"})
public final class BedProtectionESP
extends Module {
    @NotNull
    public static final BedProtectionESP INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue targetBlock$delegate;
    @NotNull
    private static final ListValue renderMode$delegate;
    @NotNull
    private static final IntValue radius$delegate;
    @NotNull
    private static final IntValue maxLayers$delegate;
    @NotNull
    private static final IntValue blockLimit$delegate;
    @NotNull
    private static final BoolValue down$delegate;
    @NotNull
    private static final BoolValue renderTargetBlocks$delegate;
    @NotNull
    private static final ColorValue color$delegate;
    @NotNull
    private static volatile Set<? extends BlockPos> targetBlocks;
    @NotNull
    private static volatile Set<? extends BlockPos> blocksToRender;
    @NotNull
    private static final Integer[] breakableBlockIDs;
    @NotNull
    private static final Unit onSearch;
    @NotNull
    private static final Unit onRender3D;

    private BedProtectionESP() {
        super("BedProtectionESP", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getTargetBlock() {
        return (String)targetBlock$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final String getRenderMode() {
        return (String)renderMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final int getRadius() {
        return ((Number)radius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final int getMaxLayers() {
        return ((Number)maxLayers$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final int getBlockLimit() {
        return ((Number)blockLimit$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).intValue();
    }

    private final boolean getDown() {
        return (Boolean)down$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getRenderTargetBlocks() {
        return (Boolean)renderTargetBlocks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final Color getColor() {
        return color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    private final Set<BlockPos> getBlocksToRender(Block targetBlock, int maxLayers, boolean down, boolean allLayers, int blockLimit) {
        result = new HashSet<E>();
        targetBlockID = BlockExtensionKt.getId(targetBlock);
        nextLayerAirBlocks = new LinkedHashSet<E>();
        nextLayerBlocks = new LinkedHashSet<E>();
        cachedBlocks = new LinkedHashSet<E>();
        currentLayerBlocks = new ArrayDeque<BlockPos>();
        currentLayer = 1;
        for (BlockPos block : BedProtectionESP.targetBlocks) {
            currentLayerBlocks.add(block);
            while (((Collection)currentLayerBlocks).isEmpty() == false) {
                block9: {
                    currBlock = (BlockPos)currentLayerBlocks.removeFirst();
                    v0 = BlockExtensionKt.getBlock(currBlock);
                    v1 = currBlockID = v0 != null ? BlockExtensionKt.getId(v0) : 0;
                    if (!ArraysKt.contains(BedProtectionESP.breakableBlockIDs, Integer.valueOf(currBlockID)) && currBlockID != targetBlockID && (!allLayers || currBlockID != 0)) break block9;
                    var18_19 = new BlockPos[]{currBlock.north(), currBlock.east(), currBlock.south(), currBlock.west(), currBlock.up()};
                    blocksAround = CollectionsKt.mutableListOf(var18_19);
                    if (down) {
                        blocksAround.add(currBlock.down());
                    }
                    $this$filterTo$iv = blocksAround;
                    $i$f$filterTo = false;
                    for (T element$iv : $this$filterTo$iv) {
                        blockPos = (BlockPos)element$iv;
                        $i$a$-filterTo-BedProtectionESP$getBlocksToRender$1 = false;
                        Intrinsics.checkNotNull(blockPos);
                        if (!Intrinsics.areEqual(BlockExtensionKt.getBlock(blockPos), Blocks.air)) continue;
                        ((Collection)nextLayerAirBlocks).add(element$iv);
                    }
                    (Collection)nextLayerAirBlocks;
                    $this$filterTo$iv = blocksAround;
                    $i$f$filterTo = false;
                    for (T element$iv : $this$filterTo$iv) {
                        block10: {
                            blockPos = (BlockPos)element$iv;
                            $i$a$-filterTo-BedProtectionESP$getBlocksToRender$2 = false;
                            if (allLayers) break block10;
                            Intrinsics.checkNotNull(blockPos);
                            if (Intrinsics.areEqual(BlockExtensionKt.getBlock(blockPos), Blocks.air)) ** GOTO lbl-1000
                        }
                        if (!cachedBlocks.contains(blockPos)) {
                            v2 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v2 = false;
                        }
                        if (!v2) continue;
                        ((Collection)nextLayerBlocks).add(element$iv);
                    }
                    (Collection)nextLayerBlocks;
                }
                if (!currentLayerBlocks.isEmpty() || !allLayers && !nextLayerAirBlocks.isEmpty() || currentLayer >= maxLayers) continue;
                CollectionsKt.addAll((Collection)currentLayerBlocks, nextLayerBlocks);
                CollectionsKt.addAll((Collection)cachedBlocks, nextLayerBlocks);
                nextLayerBlocks.clear();
                ++currentLayer;
            }
            nextLayerBlocks.clear();
            cachedBlocks.clear();
            currentLayer = 1;
            for (E v3 : nextLayerAirBlocks) {
                Intrinsics.checkNotNullExpressionValue(v3, "next(...)");
                newBlock = (BlockPos)v3;
                if (result.size() >= blockLimit) {
                    return result;
                }
                ((Collection)result).add(newBlock);
            }
            nextLayerAirBlocks.clear();
        }
        return result;
    }

    @NotNull
    public final Unit getOnSearch() {
        return onSearch;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @Override
    public void onDisable() {
        targetBlocks = SetsKt.emptySet();
        blocksToRender = SetsKt.emptySet();
    }

    @Override
    @NotNull
    public String getTag() {
        return String.valueOf(blocksToRender.size());
    }

    private static final Unit onRender3D$lambda$2(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (INSTANCE.getRenderTargetBlocks()) {
            for (BlockPos blockPos : targetBlocks) {
                Color color = Color.RED;
                Intrinsics.checkNotNullExpressionValue(color, "RED");
                RenderUtils.INSTANCE.drawBlockBox(blockPos, color, true);
            }
        }
        for (BlockPos blockPos : blocksToRender) {
            RenderUtils.INSTANCE.drawBlockBox(blockPos, INSTANCE.getColor(), true);
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ int access$getRadius(BedProtectionESP $this) {
        return $this.getRadius();
    }

    public static final /* synthetic */ String access$getTargetBlock(BedProtectionESP $this) {
        return $this.getTargetBlock();
    }

    public static final /* synthetic */ int access$getMaxLayers(BedProtectionESP $this) {
        return $this.getMaxLayers();
    }

    public static final /* synthetic */ boolean access$getDown(BedProtectionESP $this) {
        return $this.getDown();
    }

    public static final /* synthetic */ String access$getRenderMode(BedProtectionESP $this) {
        return $this.getRenderMode();
    }

    public static final /* synthetic */ int access$getBlockLimit(BedProtectionESP $this) {
        return $this.getBlockLimit();
    }

    public static final /* synthetic */ void access$setTargetBlocks$p(Set set) {
        targetBlocks = set;
    }

    public static final /* synthetic */ void access$setBlocksToRender$p(Set set) {
        blocksToRender = set;
    }

    public static final /* synthetic */ Set access$getBlocksToRender(BedProtectionESP $this, Block targetBlock, int maxLayers, boolean down, boolean allLayers, int blockLimit) {
        return $this.getBlocksToRender(targetBlock, maxLayers, down, allLayers, blockLimit);
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(BedProtectionESP.class, "targetBlock", "getTargetBlock()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BedProtectionESP.class, "renderMode", "getRenderMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BedProtectionESP.class, "radius", "getRadius()I", 0)), Reflection.property1(new PropertyReference1Impl(BedProtectionESP.class, "maxLayers", "getMaxLayers()I", 0)), Reflection.property1(new PropertyReference1Impl(BedProtectionESP.class, "blockLimit", "getBlockLimit()I", 0)), Reflection.property1(new PropertyReference1Impl(BedProtectionESP.class, "down", "getDown()Z", 0)), Reflection.property1(new PropertyReference1Impl(BedProtectionESP.class, "renderTargetBlocks", "getRenderTargetBlocks()Z", 0)), Reflection.property1(new PropertyReference1Impl(BedProtectionESP.class, "color", "getColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new BedProtectionESP();
        object = new String[]{"Bed", "DragonEgg"};
        targetBlock$delegate = Configurable.choices$default(INSTANCE, "TargetBlock", (String[])object, "Bed", null, 8, null);
        object = new String[]{"Current", "All"};
        renderMode$delegate = Configurable.choices$default(INSTANCE, "LayerRenderMode", (String[])object, "Current", null, 8, null);
        radius$delegate = Configurable.int$default(INSTANCE, "Radius", 8, new IntRange(0, 32), null, null, 24, null);
        maxLayers$delegate = Configurable.int$default(INSTANCE, "MaxProtectionLayers", 2, new IntRange(1, 6), null, null, 24, null);
        blockLimit$delegate = Configurable.int$default(INSTANCE, "BlockLimit", 256, new IntRange(0, 1024), null, null, 24, null);
        down$delegate = Configurable.boolean$default(INSTANCE, "BlocksUnderTarget", false, null, 4, null);
        renderTargetBlocks$delegate = Configurable.boolean$default(INSTANCE, "RenderTargetBlocks", true, null, 4, null);
        color$delegate = Configurable.color$default((Configurable)INSTANCE, "Color", new Color(96, 96, 96), false, null, 12, null);
        targetBlocks = SetsKt.emptySet();
        blocksToRender = SetsKt.emptySet();
        object = new Integer[]{35, 24, 159, 121, 20, 5, 49};
        breakableBlockIDs = object;
        ExtensionsKt.loopSequence$default(INSTANCE, Dispatchers.getDefault(), false, (byte)0, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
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
                        int radius = BedProtectionESP.access$getRadius(BedProtectionESP.INSTANCE);
                        Block targetBlock = Intrinsics.areEqual(BedProtectionESP.access$getTargetBlock(BedProtectionESP.INSTANCE), "Bed") ? Blocks.bed : Blocks.dragon_egg;
                        int maxLayers = BedProtectionESP.access$getMaxLayers(BedProtectionESP.INSTANCE);
                        boolean down = BedProtectionESP.access$getDown(BedProtectionESP.INSTANCE);
                        boolean allLayers = Intrinsics.areEqual(BedProtectionESP.access$getRenderMode(BedProtectionESP.INSTANCE), "All");
                        int blockLimit = BedProtectionESP.access$getBlockLimit(BedProtectionESP.INSTANCE);
                        BedProtectionESP.access$setTargetBlocks$p(BlockUtils.searchBlocks$default(BlockUtils.INSTANCE, radius, SetsKt.setOf(targetBlock), Boxing.boxInt(32), null, 8, null).keySet());
                        Intrinsics.checkNotNull(targetBlock);
                        BedProtectionESP.access$setBlocksToRender$p(BedProtectionESP.access$getBlocksToRender(BedProtectionESP.INSTANCE, targetBlock, maxLayers, down, allLayers, blockLimit));
                        this.label = 1;
                        Object object3 = DelayKt.delay(1000L, this);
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
        }, 6, null);
        onSearch = Unit.INSTANCE;
        object = INSTANCE;
        Function1<Render3DEvent, Unit> action$iv = BedProtectionESP::onRender3D$lambda$2;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

