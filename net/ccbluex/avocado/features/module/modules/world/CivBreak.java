/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.ClickBlockEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.rotation.VecRotation;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001b\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u001d\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\u001f\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b \u0010\u0019\u00a8\u0006!"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/CivBreak;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "range", "", "getRange", "()F", "range$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "visualSwing", "", "getVisualSwing", "()Z", "visualSwing$delegate", "Lnet/ccbluex/avocado/config/Value;", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "blockPos", "Lnet/minecraft/util/BlockPos;", "enumFacing", "Lnet/minecraft/util/EnumFacing;", "onBlockClick", "", "getOnBlockClick", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onRotationUpdate", "getOnRotationUpdate", "onTick", "getOnTick", "onRender3D", "getOnRender3D", "Avocado"})
@SourceDebugExtension(value={"SMAP\nCivBreak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CivBreak.kt\nnet/ccbluex/avocado/features/module/modules/world/CivBreak\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,88:1\n1#2:89\n22#3,7:90\n22#3,7:97\n22#3,7:104\n22#3,7:111\n*S KotlinDebug\n*F\n+ 1 CivBreak.kt\nnet/ccbluex/avocado/features/module/modules/world/CivBreak\n*L\n39#1:90,7\n50#1:97,7\n66#1:104,7\n85#1:111,7\n*E\n"})
public final class CivBreak
extends Module {
    @NotNull
    public static final CivBreak INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FloatValue range$delegate;
    @NotNull
    private static final Value visualSwing$delegate;
    @NotNull
    private static final RotationSettings options;
    @Nullable
    private static BlockPos blockPos;
    @Nullable
    private static EnumFacing enumFacing;
    @NotNull
    private static final Unit onBlockClick;
    @NotNull
    private static final Unit onRotationUpdate;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onRender3D;

    private CivBreak() {
        super("CivBreak", Category.WORLD, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final boolean getVisualSwing() {
        return (Boolean)visualSwing$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    @NotNull
    public final Unit getOnBlockClick() {
        return onBlockClick;
    }

    @NotNull
    public final Unit getOnRotationUpdate() {
        return onRotationUpdate;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private static final Unit onBlockClick$lambda$1(ClickBlockEvent event2) {
        BlockPos blockPos;
        block5: {
            block4: {
                BlockPos blockPos2;
                Intrinsics.checkNotNullParameter(event2, "event");
                blockPos = event2.getClickedBlock();
                if (blockPos == null) break block4;
                BlockPos it = blockPos2 = blockPos;
                boolean bl = false;
                blockPos = !Intrinsics.areEqual(BlockExtensionKt.getBlock(it), Blocks.bedrock) ? blockPos2 : null;
                if (blockPos != null) break block5;
            }
            return Unit.INSTANCE;
        }
        CivBreak.blockPos = blockPos;
        EnumFacing enumFacing = event2.getEnumFacing();
        if (enumFacing == null) {
            return Unit.INSTANCE;
        }
        CivBreak.enumFacing = enumFacing;
        Packet[] packetArray = new Packet[]{new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, CivBreak.blockPos, CivBreak.enumFacing), new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, CivBreak.blockPos, CivBreak.enumFacing)};
        PacketUtils.sendPackets$default(packetArray, false, 2, null);
        return Unit.INSTANCE;
    }

    private static final Unit onRotationUpdate$lambda$2(RotationUpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BlockPos blockPos = CivBreak.blockPos;
        if (blockPos == null) {
            return Unit.INSTANCE;
        }
        BlockPos pos = blockPos;
        boolean isAirBlock = Intrinsics.areEqual(BlockExtensionKt.getBlock(pos), Blocks.air);
        if (isAirBlock || BlockUtils.INSTANCE.getCenterDistance(pos) > (double)INSTANCE.getRange()) {
            CivBreak.blockPos = null;
            return Unit.INSTANCE;
        }
        if (options.getRotationsActive()) {
            VecRotation vecRotation = RotationUtils.faceBlock$default(RotationUtils.INSTANCE, pos, false, false, null, 14, null);
            if (vecRotation == null) {
                return Unit.INSTANCE;
            }
            VecRotation spot = vecRotation;
            RotationUtils.setTargetRotation$default(RotationUtils.INSTANCE, spot.getRotation(), options, 0, 4, null);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$3(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (blockPos == null) {
            return Unit.INSTANCE;
        }
        if (enumFacing == null) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getVisualSwing()) {
            CivBreak.INSTANCE.getMc().thePlayer.swingItem();
        } else {
            PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
        }
        Packet[] packetArray = new Packet[]{new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, blockPos, enumFacing), new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, blockPos, enumFacing)};
        PacketUtils.sendPackets$default(packetArray, false, 2, null);
        CivBreak.INSTANCE.getMc().playerController.clickBlock(blockPos, enumFacing);
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$4(Render3DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BlockPos blockPos = CivBreak.blockPos;
        if (blockPos == null) {
            return Unit.INSTANCE;
        }
        Color color = Color.RED;
        Intrinsics.checkNotNullExpressionValue(color, "RED");
        RenderUtils.INSTANCE.drawBlockBox(blockPos, color, true);
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(CivBreak.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(CivBreak.class, "visualSwing", "getVisualSwing()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new CivBreak();
        range$delegate = Configurable.float$default(INSTANCE, "Range", 5.0f, RangesKt.rangeTo(1.0f, 6.0f), null, null, 24, null);
        visualSwing$delegate = Configurable.boolean$default(INSTANCE, "VisualSwing", true, null, 4, null).subjective();
        options = new RotationSettings(INSTANCE, null, null, 6, null).withoutKeepRotation();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = CivBreak::onBlockClick$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(ClickBlockEvent.class, new EventHook<ClickBlockEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onBlockClick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = CivBreak::onRotationUpdate$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationUpdateEvent.class, new EventHook<ClickBlockEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = CivBreak::onTick$lambda$3;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<ClickBlockEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = CivBreak::onRender3D$lambda$4;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<ClickBlockEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }
}

