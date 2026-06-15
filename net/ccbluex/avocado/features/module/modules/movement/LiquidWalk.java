/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.lang.invoke.LambdaMetafactory;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0017\u001a\u00020\u0018\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001c\u001a\u00020\u0018\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u001e\u001a\u00020\u0018\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010 \u001a\u00020\u0018\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b!\u0010\u001aR\u0013\u0010\"\u001a\u00020\u0018\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b#\u0010\u001aR\u0014\u0010$\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u0007\u00a8\u0006&"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/LiquidWalk;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "aacFly", "", "getAacFly", "()F", "aacFly$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "noJump", "", "getNoJump", "()Z", "noJump$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "nextTick", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onMove", "getOnMove", "onBlockBB", "getOnBlockBB", "onPacket", "getOnPacket", "onJump", "getOnJump", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nLiquidWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiquidWalk.kt\nnet/ccbluex/avocado/features/module/modules/movement/LiquidWalk\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,156:1\n22#2,7:157\n22#2,7:164\n22#2,7:171\n22#2,7:178\n22#2,7:185\n*S KotlinDebug\n*F\n+ 1 LiquidWalk.kt\nnet/ccbluex/avocado/features/module/modules/movement/LiquidWalk\n*L\n30#1:157,7\n94#1:164,7\n101#1:171,7\n119#1:178,7\n145#1:185,7\n*E\n"})
public final class LiquidWalk
extends Module {
    @NotNull
    public static final LiquidWalk INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final FloatValue aacFly$delegate;
    @NotNull
    private static final BoolValue noJump$delegate;
    private static boolean nextTick;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit onBlockBB;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onJump;

    private LiquidWalk() {
        super("LiquidWalk", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final float getAacFly() {
        return ((Number)aacFly$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final boolean getNoJump() {
        return (Boolean)noJump$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @NotNull
    public final Unit getOnBlockBB() {
        return onBlockBB;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private static final boolean aacFly_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "AACFly");
    }

    private static final boolean onUpdate$lambda$2$lambda$1(Block it) {
        return it instanceof BlockLiquid;
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onUpdate$lambda$2(UpdateEvent it) {
        block28: {
            block30: {
                block29: {
                    block33: {
                        block32: {
                            block31: {
                                Intrinsics.checkNotNullParameter(it, "it");
                                thePlayer = LiquidWalk.INSTANCE.getMc().thePlayer;
                                if (thePlayer == null || thePlayer.isSneaking()) {
                                    return Unit.INSTANCE;
                                }
                                v0 = LiquidWalk.INSTANCE.getMode().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(v0, "toLowerCase(...)");
                                var2_2 = v0;
                                switch (var2_2.hashCode()) {
                                    case 1837070814: {
                                        if (!var2_2.equals("dolphin")) {
                                            ** break;
                                        }
                                        break block28;
                                    }
                                    case 96323: {
                                        if (var2_2.equals("aac")) break;
                                        ** break;
                                    }
                                    case -2011701869: {
                                        if (!var2_2.equals("spartan")) {
                                            ** break;
                                        }
                                        break block29;
                                    }
                                    case 1492139161: {
                                        if (!var2_2.equals("aac3.3.11")) {
                                            ** break;
                                        }
                                        break block30;
                                    }
                                    case 108891: {
                                        if (!var2_2.equals("ncp")) {
                                            ** break;
                                        }
                                        ** GOTO lbl30
                                    }
                                    case 233102203: {
                                        if (!var2_2.equals("vanilla")) ** break;
lbl30:
                                        // 2 sources

                                        v1 = thePlayer.getEntityBoundingBox();
                                        Intrinsics.checkNotNullExpressionValue(v1, "getEntityBoundingBox(...)");
                                        if (!BlockUtils.INSTANCE.collideBlock(v1, (Function1<Block, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, onUpdate$lambda$2$lambda$1(net.minecraft.block.Block ), (Lnet/minecraft/block/Block;)Ljava/lang/Boolean;)()) || !thePlayer.isInsideOfMaterial(Material.air) || thePlayer.isSneaking()) ** break;
                                        thePlayer.motionY = 0.08;
                                        ** break;
                                    }
                                }
                                blockPos = thePlayer.getPosition().down();
                                if (thePlayer.onGround) break block31;
                                Intrinsics.checkNotNull(blockPos);
                                if (Intrinsics.areEqual(BlockExtensionKt.getBlock(blockPos), Blocks.water)) break block32;
                            }
                            if (!thePlayer.isInWater()) break block33;
                        }
                        if (!thePlayer.isSprinting()) {
                            thePlayer.motionX *= 0.99999;
                            thePlayer.motionY *= 0.0;
                            thePlayer.motionZ *= 0.99999;
                            if (thePlayer.isCollidedHorizontally) {
                                thePlayer.motionY = (float)((int)(thePlayer.posY - (double)((int)(thePlayer.posY - (double)true)))) / 8.0f;
                            }
                        } else {
                            thePlayer.motionX *= 0.99999;
                            thePlayer.motionY *= 0.0;
                            thePlayer.motionZ *= 0.99999;
                            if (thePlayer.isCollidedHorizontally) {
                                thePlayer.motionY = (float)((int)(thePlayer.posY - (double)((int)(thePlayer.posY - (double)true)))) / 8.0f;
                            }
                        }
                        if (thePlayer.fallDistance >= 4.0f) {
                            thePlayer.motionY = -0.004;
                        } else if (thePlayer.isInWater()) {
                            thePlayer.motionY = 0.09;
                        }
                    }
                    if (thePlayer.hurtTime == 0) ** break;
                    thePlayer.onGround = false;
                    ** break;
                }
                if (!thePlayer.isInWater()) ** break;
                if (thePlayer.isCollidedHorizontally) {
                    thePlayer.motionY += 0.15;
                    return Unit.INSTANCE;
                }
                v2 = new BlockPos(thePlayer).up();
                Intrinsics.checkNotNullExpressionValue(v2, "up(...)");
                block = BlockExtensionKt.getBlock(v2);
                blockUp = BlockExtensionKt.getBlock(new BlockPos(thePlayer.posX, thePlayer.posY + 1.1, thePlayer.posZ));
                if (blockUp instanceof BlockLiquid) {
                    thePlayer.motionY = 0.1;
                } else if (block instanceof BlockLiquid) {
                    thePlayer.motionY = 0.0;
                }
                thePlayer.onGround = true;
                thePlayer.motionX *= 1.085;
                thePlayer.motionZ *= 1.085;
                ** break;
            }
            if (!thePlayer.isInWater()) ** break;
            thePlayer.motionX *= 1.17;
            thePlayer.motionZ *= 1.17;
            if (thePlayer.isCollidedHorizontally) {
                thePlayer.motionY = 0.24;
                ** break;
            }
            v3 = new BlockPos(thePlayer).up();
            Intrinsics.checkNotNullExpressionValue(v3, "up(...)");
            if (Intrinsics.areEqual(BlockExtensionKt.getBlock(v3), Blocks.air)) ** break;
            thePlayer.motionY += 0.04;
            ** break;
        }
        if (!thePlayer.isInWater()) ** break;
        thePlayer.motionY += 0.03999999910593033;
lbl96:
        // 19 sources

        return Unit.INSTANCE;
    }

    private static final Unit onMove$lambda$3(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        if (Intrinsics.areEqual("aacfly", string) && LiquidWalk.INSTANCE.getMc().thePlayer.isInWater()) {
            event2.setY(INSTANCE.getAacFly());
            LiquidWalk.INSTANCE.getMc().thePlayer.motionY = INSTANCE.getAacFly();
        }
        return Unit.INSTANCE;
    }

    private static final boolean onBlockBB$lambda$5$lambda$4(Block it) {
        return it instanceof BlockLiquid;
    }

    private static final Unit onBlockBB$lambda$5(BlockBBEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (LiquidWalk.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        if (event2.getBlock() instanceof BlockLiquid) {
            AxisAlignedBB axisAlignedBB = LiquidWalk.INSTANCE.getMc().thePlayer.getEntityBoundingBox();
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
            if (!BlockUtils.INSTANCE.collideBlock(axisAlignedBB, LiquidWalk::onBlockBB$lambda$5$lambda$4) && !LiquidWalk.INSTANCE.getMc().thePlayer.isSneaking()) {
                String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                String string2 = string;
                if (Intrinsics.areEqual(string2, "ncp") || Intrinsics.areEqual(string2, "vanilla")) {
                    event2.setBoundingBox(AxisAlignedBB.fromBounds(event2.getX(), event2.getY(), event2.getZ(), (double)event2.getX() + 1.0, (double)event2.getY() + 1.0, (double)event2.getZ() + 1.0));
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean onPacket$lambda$7$lambda$6(Block it) {
        return it instanceof BlockLiquid;
    }

    private static final Unit onPacket$lambda$7(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP thePlayer = LiquidWalk.INSTANCE.getMc().thePlayer;
        if (thePlayer == null || !Intrinsics.areEqual(INSTANCE.getMode(), "NCP")) {
            return Unit.INSTANCE;
        }
        if (event2.getPacket() instanceof C03PacketPlayer) {
            Packet<?> packetPlayer = event2.getPacket();
            AxisAlignedBB axisAlignedBB = AxisAlignedBB.fromBounds(thePlayer.getEntityBoundingBox().maxX, thePlayer.getEntityBoundingBox().maxY, thePlayer.getEntityBoundingBox().maxZ, thePlayer.getEntityBoundingBox().minX, thePlayer.getEntityBoundingBox().minY - 0.01, thePlayer.getEntityBoundingBox().minZ);
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "fromBounds(...)");
            if (BlockUtils.INSTANCE.collideBlock(axisAlignedBB, LiquidWalk::onPacket$lambda$7$lambda$6)) {
                boolean bl = nextTick = !nextTick;
                if (nextTick) {
                    C03PacketPlayer c03PacketPlayer = (C03PacketPlayer)packetPlayer;
                    c03PacketPlayer.y -= 0.001;
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onJump$lambda$8(JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = LiquidWalk.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        Block block = BlockExtensionKt.getBlock(new BlockPos(thePlayer.posX, thePlayer.posY - 0.01, thePlayer.posZ));
        if (INSTANCE.getNoJump() && block instanceof BlockLiquid) {
            event2.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(LiquidWalk.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(LiquidWalk.class, "aacFly", "getAacFly()F", 0)), Reflection.property1(new PropertyReference1Impl(LiquidWalk.class, "noJump", "getNoJump()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new LiquidWalk();
        object = new String[]{"Vanilla", "NCP", "AAC", "AAC3.3.11", "AACFly", "Spartan", "Dolphin"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "NCP", null, 8, null);
        aacFly$delegate = Configurable.float$default(INSTANCE, "AACFlyMotion", 0.5f, RangesKt.rangeTo(0.1f, 1.0f), null, LiquidWalk::aacFly_delegate$lambda$0, 8, null);
        noJump$delegate = Configurable.boolean$default(INSTANCE, "NoJump", false, null, 4, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = LiquidWalk::onUpdate$lambda$2;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = LiquidWalk::onMove$lambda$3;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = LiquidWalk::onBlockBB$lambda$5;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(BlockBBEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onBlockBB = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = LiquidWalk::onPacket$lambda$7;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = LiquidWalk::onJump$lambda$8;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
    }
}

