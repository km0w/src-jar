/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.awt.Color;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import net.ccbluex.avocado.config.BlockValue;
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
import net.ccbluex.avocado.features.module.modules.render.BlockESP;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010#\u001a\u00020$H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0014\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aRP\u0010\u001d\u001aB\u0012\f\u0012\n  *\u0004\u0018\u00010\u001f0\u001f\u0012\f\u0012\n  *\u0004\u0018\u00010!0!  * \u0012\f\u0012\n  *\u0004\u0018\u00010\u001f0\u001f\u0012\f\u0012\n  *\u0004\u0018\u00010!0!\u0018\u00010\u001e0\u001eX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\"R\u0013\u0010%\u001a\u00020$\u00a2\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0013\u0010)\u001a\u00020$\u00a2\u0006\n\n\u0002\u0010(\u001a\u0004\b*\u0010'R\u0014\u0010+\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b,\u0010\u0007\u00a8\u0006-"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/BlockESP;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "block", "", "getBlock", "()I", "block$delegate", "Lnet/ccbluex/avocado/config/BlockValue;", "radius", "getRadius", "radius$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "blockLimit", "getBlockLimit", "blockLimit$delegate", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "color$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "posList", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "Lnet/minecraft/util/BlockPos;", "kotlin.jvm.PlatformType", "", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "onDisable", "", "onSearch", "getOnSearch", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRender3D", "getOnRender3D", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBlockESP.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockESP.kt\nnet/ccbluex/avocado/features/module/modules/render/BlockESP\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,77:1\n1863#2,2:78\n1863#2,2:80\n22#3,7:82\n*S KotlinDebug\n*F\n+ 1 BlockESP.kt\nnet/ccbluex/avocado/features/module/modules/render/BlockESP\n*L\n70#1:78,2\n71#1:80,2\n68#1:82,7\n*E\n"})
public final class BlockESP
extends Module {
    @NotNull
    public static final BlockESP INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final BlockValue block$delegate;
    @NotNull
    private static final IntValue radius$delegate;
    @NotNull
    private static final IntValue blockLimit$delegate;
    @NotNull
    private static final ColorValue color$delegate;
    private static final ConcurrentHashMap.KeySetView<BlockPos, Boolean> posList;
    @NotNull
    private static final Unit onSearch;
    @NotNull
    private static final Unit onRender3D;

    private BlockESP() {
        super("BlockESP", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getBlock() {
        return ((Number)block$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final int getRadius() {
        return ((Number)radius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).intValue();
    }

    private final int getBlockLimit() {
        return ((Number)blockLimit$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final Color getColor() {
        return color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    @Override
    public void onDisable() {
        posList.clear();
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
    @NotNull
    public String getTag() {
        return BlockUtils.INSTANCE.getBlockName(this.getBlock());
    }

    private static final Unit onRender3D$lambda$2(Render3DEvent it) {
        block3: {
            String string;
            block2: {
                Intrinsics.checkNotNullParameter(it, "it");
                string = INSTANCE.getMode();
                if (!Intrinsics.areEqual(string, "Box")) break block2;
                ConcurrentHashMap.KeySetView<BlockPos, Boolean> keySetView = posList;
                Intrinsics.checkNotNullExpressionValue(keySetView, "posList");
                Iterable $this$forEach$iv = keySetView;
                boolean $i$f$forEach = false;
                for (Object element$iv : $this$forEach$iv) {
                    BlockPos it2 = (BlockPos)element$iv;
                    boolean bl = false;
                    Intrinsics.checkNotNull(it2);
                    RenderUtils.INSTANCE.drawBlockBox(it2, INSTANCE.getColor(), true);
                }
                break block3;
            }
            if (!Intrinsics.areEqual(string, "2D")) break block3;
            ConcurrentHashMap.KeySetView<BlockPos, Boolean> keySetView = posList;
            Intrinsics.checkNotNullExpressionValue(keySetView, "posList");
            Iterable $this$forEach$iv = keySetView;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                BlockPos it3 = (BlockPos)element$iv;
                boolean bl = false;
                Intrinsics.checkNotNull(it3);
                RenderUtils.INSTANCE.draw2D(it3, INSTANCE.getColor().getRGB(), Color.BLACK.getRGB());
            }
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ int access$getBlock(BlockESP $this) {
        return $this.getBlock();
    }

    public static final /* synthetic */ int access$getRadius(BlockESP $this) {
        return $this.getRadius();
    }

    public static final /* synthetic */ ConcurrentHashMap.KeySetView access$getPosList$p() {
        return posList;
    }

    public static final /* synthetic */ int access$getBlockLimit(BlockESP $this) {
        return $this.getBlockLimit();
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(BlockESP.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BlockESP.class, "block", "getBlock()I", 0)), Reflection.property1(new PropertyReference1Impl(BlockESP.class, "radius", "getRadius()I", 0)), Reflection.property1(new PropertyReference1Impl(BlockESP.class, "blockLimit", "getBlockLimit()I", 0)), Reflection.property1(new PropertyReference1Impl(BlockESP.class, "color", "getColor()Ljava/awt/Color;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new BlockESP();
        object = new String[]{"Box", "2D"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Box", null, 8, null);
        block$delegate = Configurable.block$default(INSTANCE, "Block", 168, null, 4, null);
        radius$delegate = Configurable.int$default(INSTANCE, "Radius", 40, new IntRange(5, 120), null, null, 24, null);
        blockLimit$delegate = Configurable.int$default(INSTANCE, "BlockLimit", 256, new IntRange(0, 2056), null, null, 24, null);
        color$delegate = Configurable.color$default((Configurable)INSTANCE, "Color", new Color(255, 179, 72), false, null, 12, null);
        posList = ConcurrentHashMap.newKeySet();
        ExtensionsKt.loopSequence$default(INSTANCE, Dispatchers.getDefault(), false, (byte)0, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                void $result;
                Block selectedBlock;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        selectedBlock = Block.getBlockById(BlockESP.access$getBlock(BlockESP.INSTANCE));
                        if (selectedBlock != null && !Intrinsics.areEqual(selectedBlock, Blocks.air)) break;
                        this.label = 1;
                        Object object3 = DelayKt.delay(1000L, this);
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        ResultKt.throwOnFailure($result);
                        Object object3 = $result;
                        return Unit.INSTANCE;
                    }
                }
                Object object4 = BlockESP.INSTANCE.getMc().thePlayer;
                if (object4 == null || (object4 = PlayerExtensionKt.getEyes((Entity)object4)) == null) {
                    return Unit.INSTANCE;
                }
                Object object5 = object4;
                double x = MathExtensionsKt.component1((Vec3)object5);
                double y = MathExtensionsKt.component2((Vec3)object5);
                double z = MathExtensionsKt.component3((Vec3)object5);
                int radiusSq = BlockESP.access$getRadius(BlockESP.INSTANCE) * BlockESP.access$getRadius(BlockESP.INSTANCE);
                BlockESP.access$getPosList$p().removeIf(arg_0 -> onSearch.1.invokeSuspend$lambda$1(arg_0 -> onSearch.1.invokeSuspend$lambda$0(x, y, z, radiusSq, selectedBlock, arg_0), arg_0));
                int listSpace = BlockESP.access$getBlockLimit(BlockESP.INSTANCE) - BlockESP.access$getPosList$p().size();
                if (listSpace > 0) {
                    ConcurrentHashMap.KeySetView keySetView = BlockESP.access$getPosList$p();
                    Intrinsics.checkNotNullExpressionValue(keySetView, "access$getPosList$p(...)");
                    Collection collection = keySetView;
                    Iterable iterable = BlockUtils.searchBlocks$default(BlockUtils.INSTANCE, BlockESP.access$getRadius(BlockESP.INSTANCE), SetsKt.setOf(selectedBlock), Boxing.boxInt(listSpace), null, 8, null).keySet();
                    CollectionsKt.addAll(collection, iterable);
                }
                this.label = 2;
                Object object6 = DelayKt.delay(1000L, this);
                if (object6 != object2) return Unit.INSTANCE;
                return object2;
                {
                    case 2: {
                        ResultKt.throwOnFailure($result);
                        object6 = $result;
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

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            private static final boolean invokeSuspend$lambda$0(double $x, double $y, double $z, int $radiusSq, Block $selectedBlock, BlockPos it) {
                if (it.distanceSqToCenter($x, $y, $z) >= (double)$radiusSq) return true;
                Intrinsics.checkNotNull(it);
                if (Intrinsics.areEqual(BlockExtensionKt.getBlock(it), $selectedBlock)) return false;
                return true;
            }

            private static final boolean invokeSuspend$lambda$1(Function1 $tmp0, Object p0) {
                return (Boolean)$tmp0.invoke(p0);
            }
        }, 6, null);
        onSearch = Unit.INSTANCE;
        object = INSTANCE;
        Function1<Render3DEvent, Unit> action$iv = BlockESP::onRender3D$lambda$2;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<Render3DEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

