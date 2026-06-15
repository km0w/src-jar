/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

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
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlime;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b8\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010]\u001a\u00020WH\u0016J\b\u0010^\u001a\u00020WH\u0016J\b\u0010_\u001a\u00020WH\u0002J\u0010\u0010`\u001a\u00020W2\u0006\u0010`\u001a\u00020\u000bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001d\u0010\rR\u001b\u0010\u001f\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b#\u0010\u0019R\u001b\u0010%\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u000f\u001a\u0004\b&\u0010\rR\u001b\u0010(\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u0007R\u001b\u0010+\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u000f\u001a\u0004\b,\u0010\rR\u001b\u0010.\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b/\u0010\u0007R\u001b\u00101\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\u000f\u001a\u0004\b2\u0010\rR\u001b\u00104\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\t\u001a\u0004\b5\u0010\u0007R\u001b\u00107\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\t\u001a\u0004\b8\u0010\u0007R\u001b\u0010:\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\u001b\u001a\u0004\b;\u0010\u0019R\u001b\u0010=\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010\u000f\u001a\u0004\b>\u0010\rR\u001b\u0010@\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010\t\u001a\u0004\bA\u0010\u0007R\u001b\u0010C\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\u000f\u001a\u0004\bD\u0010\rR\u001b\u0010F\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010\t\u001a\u0004\bG\u0010\u0007R\u001b\u0010I\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010\t\u001a\u0004\bJ\u0010\u0007R\u001b\u0010L\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bN\u0010\t\u001a\u0004\bM\u0010\u0007R\u000e\u0010O\u001a\u00020PX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010V\u001a\u00020W\u00a2\u0006\n\n\u0002\u0010Z\u001a\u0004\bX\u0010YR\u0013\u0010[\u001a\u00020W\u00a2\u0006\n\n\u0002\u0010Z\u001a\u0004\b\\\u0010YR\u0014\u0010a\u001a\u00020\u00058BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\ba\u0010\u0007\u00a8\u0006b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/BufferSpeed;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "speedLimit", "", "getSpeedLimit", "()Z", "speedLimit$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "maxSpeed", "", "getMaxSpeed", "()F", "maxSpeed$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "buffer", "getBuffer", "buffer$delegate", "stairs", "getStairs", "stairs$delegate", "stairsMode", "", "getStairsMode", "()Ljava/lang/String;", "stairsMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "stairsBoost", "getStairsBoost", "stairsBoost$delegate", "slabs", "getSlabs", "slabs$delegate", "slabsMode", "getSlabsMode", "slabsMode$delegate", "slabsBoost", "getSlabsBoost", "slabsBoost$delegate", "ice", "getIce", "ice$delegate", "iceBoost", "getIceBoost", "iceBoost$delegate", "snow", "getSnow", "snow$delegate", "snowBoost", "getSnowBoost", "snowBoost$delegate", "snowPort", "getSnowPort", "snowPort$delegate", "wall", "getWall", "wall$delegate", "wallMode", "getWallMode", "wallMode$delegate", "wallBoost", "getWallBoost", "wallBoost$delegate", "headBlock", "getHeadBlock", "headBlock$delegate", "headBlockBoost", "getHeadBlockBoost", "headBlockBoost$delegate", "slime", "getSlime", "slime$delegate", "airStrafe", "getAirStrafe", "airStrafe$delegate", "noHurt", "getNoHurt", "noHurt$delegate", "speed", "", "down", "forceDown", "fastHop", "hadFastHop", "legitHop", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "onEnable", "onDisable", "reset", "boost", "isNearBlock", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBufferSpeed.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferSpeed.kt\nnet/ccbluex/avocado/features/module/modules/movement/BufferSpeed\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,270:1\n1#2:271\n22#3,7:272\n22#3,7:279\n*S KotlinDebug\n*F\n+ 1 BufferSpeed.kt\nnet/ccbluex/avocado/features/module/modules/movement/BufferSpeed\n*L\n64#1:272,7\n213#1:279,7\n*E\n"})
public final class BufferSpeed
extends Module {
    @NotNull
    public static final BufferSpeed INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue speedLimit$delegate;
    @NotNull
    private static final FloatValue maxSpeed$delegate;
    @NotNull
    private static final BoolValue buffer$delegate;
    @NotNull
    private static final BoolValue stairs$delegate;
    @NotNull
    private static final ListValue stairsMode$delegate;
    @NotNull
    private static final FloatValue stairsBoost$delegate;
    @NotNull
    private static final BoolValue slabs$delegate;
    @NotNull
    private static final ListValue slabsMode$delegate;
    @NotNull
    private static final FloatValue slabsBoost$delegate;
    @NotNull
    private static final BoolValue ice$delegate;
    @NotNull
    private static final FloatValue iceBoost$delegate;
    @NotNull
    private static final BoolValue snow$delegate;
    @NotNull
    private static final FloatValue snowBoost$delegate;
    @NotNull
    private static final BoolValue snowPort$delegate;
    @NotNull
    private static final BoolValue wall$delegate;
    @NotNull
    private static final ListValue wallMode$delegate;
    @NotNull
    private static final FloatValue wallBoost$delegate;
    @NotNull
    private static final BoolValue headBlock$delegate;
    @NotNull
    private static final FloatValue headBlockBoost$delegate;
    @NotNull
    private static final BoolValue slime$delegate;
    @NotNull
    private static final BoolValue airStrafe$delegate;
    @NotNull
    private static final BoolValue noHurt$delegate;
    private static double speed;
    private static boolean down;
    private static boolean forceDown;
    private static boolean fastHop;
    private static boolean hadFastHop;
    private static boolean legitHop;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onPacket;

    private BufferSpeed() {
        super("BufferSpeed", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getSpeedLimit() {
        return (Boolean)speedLimit$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final float getMaxSpeed() {
        return ((Number)maxSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final boolean getBuffer() {
        return (Boolean)buffer$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getStairs() {
        return (Boolean)stairs$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final String getStairsMode() {
        return (String)stairsMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final float getStairsBoost() {
        return ((Number)stairsBoost$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final boolean getSlabs() {
        return (Boolean)slabs$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final String getSlabsMode() {
        return (String)slabsMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7]);
    }

    private final float getSlabsBoost() {
        return ((Number)slabsBoost$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    private final boolean getIce() {
        return (Boolean)ice$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final float getIceBoost() {
        return ((Number)iceBoost$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    private final boolean getSnow() {
        return (Boolean)snow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final float getSnowBoost() {
        return ((Number)snowBoost$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).floatValue();
    }

    private final boolean getSnowPort() {
        return (Boolean)snowPort$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    private final boolean getWall() {
        return (Boolean)wall$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final String getWallMode() {
        return (String)wallMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15]);
    }

    private final float getWallBoost() {
        return ((Number)wallBoost$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16])).floatValue();
    }

    private final boolean getHeadBlock() {
        return (Boolean)headBlock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[17]);
    }

    private final float getHeadBlockBoost() {
        return ((Number)headBlockBoost$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[18])).floatValue();
    }

    private final boolean getSlime() {
        return (Boolean)slime$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[19]);
    }

    private final boolean getAirStrafe() {
        return (Boolean)airStrafe$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[20]);
    }

    private final boolean getNoHurt() {
        return (Boolean)noHurt$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[21]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @Override
    public void onEnable() {
        this.reset();
    }

    @Override
    public void onDisable() {
        this.reset();
    }

    private final void reset() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        legitHop = true;
        speed = 0.0;
        if (hadFastHop) {
            thePlayer.speedInAir = 0.02f;
            hadFastHop = false;
        }
    }

    private final void boost(float boost) {
        EntityPlayerSP thePlayer = this.getMc().thePlayer;
        thePlayer.motionX *= (double)boost;
        thePlayer.motionZ *= (double)boost;
        speed = MovementUtils.INSTANCE.getSpeed();
        if (this.getSpeedLimit() && speed > (double)this.getMaxSpeed()) {
            speed = this.getMaxSpeed();
        }
    }

    private final boolean isNearBlock() {
        EntityPlayerSP thePlayer = this.getMc().thePlayer;
        WorldClient theWorld = this.getMc().theWorld;
        BlockPos[] blockPosArray = new BlockPos[]{new BlockPos(thePlayer.posX, thePlayer.posY + 1.0, thePlayer.posZ - 0.7), new BlockPos(thePlayer.posX + 0.7, thePlayer.posY + 1.0, thePlayer.posZ), new BlockPos(thePlayer.posX, thePlayer.posY + 1.0, thePlayer.posZ + 0.7), new BlockPos(thePlayer.posX - 0.7, thePlayer.posY + 1.0, thePlayer.posZ)};
        for (BlockPos blockPos : blockPosArray) {
            IBlockState blockState = theWorld.getBlockState(blockPos);
            AxisAlignedBB collisionBoundingBox = blockState.getBlock().getCollisionBoundingBox(theWorld, blockPos, blockState);
            if ((collisionBoundingBox != null && !(collisionBoundingBox.maxX == collisionBoundingBox.minY + 1.0) || blockState.getBlock().isTranslucent() || !Intrinsics.areEqual(blockState.getBlock(), Blocks.water) || blockState.getBlock() instanceof BlockSlab) && !Intrinsics.areEqual(blockState.getBlock(), Blocks.barrier)) continue;
            return true;
        }
        return false;
    }

    private static final boolean maxSpeed_delegate$lambda$0() {
        return INSTANCE.getSpeedLimit();
    }

    private static final boolean stairsMode_delegate$lambda$1() {
        return INSTANCE.getStairs();
    }

    private static final boolean stairsBoost_delegate$lambda$2() {
        return INSTANCE.getStairs() && Intrinsics.areEqual(INSTANCE.getStairsMode(), "Old");
    }

    private static final boolean slabsMode_delegate$lambda$3() {
        return INSTANCE.getSlabs();
    }

    private static final boolean slabsBoost_delegate$lambda$4() {
        return INSTANCE.getSlabs() && Intrinsics.areEqual(INSTANCE.getSlabsMode(), "Old");
    }

    private static final boolean iceBoost_delegate$lambda$5() {
        return INSTANCE.getIce();
    }

    private static final boolean snowBoost_delegate$lambda$6() {
        return INSTANCE.getSnow();
    }

    private static final boolean snowPort_delegate$lambda$7() {
        return INSTANCE.getSnow();
    }

    private static final boolean wallMode_delegate$lambda$8() {
        return INSTANCE.getWall();
    }

    private static final boolean wallBoost_delegate$lambda$9() {
        return INSTANCE.getWall() && Intrinsics.areEqual(INSTANCE.getWallMode(), "Old");
    }

    private static final boolean headBlockBoost_delegate$lambda$10() {
        return INSTANCE.getHeadBlock();
    }

    private static final Unit onUpdate$lambda$12(UpdateEvent it) {
        block36: {
            block32: {
                double currentSpeed;
                block33: {
                    String string;
                    EntityPlayerSP thePlayer;
                    block34: {
                        block35: {
                            Intrinsics.checkNotNullParameter(it, "it");
                            EntityPlayerSP entityPlayerSP = BufferSpeed.INSTANCE.getMc().thePlayer;
                            if (entityPlayerSP == null) {
                                return Unit.INSTANCE;
                            }
                            thePlayer = entityPlayerSP;
                            if (Speed.INSTANCE.handleEvents() || INSTANCE.getNoHurt() && thePlayer.hurtTime > 0) {
                                INSTANCE.reset();
                                return Unit.INSTANCE;
                            }
                            BlockPos blockPos = new BlockPos(thePlayer);
                            if (forceDown || down && thePlayer.motionY == 0.0) {
                                thePlayer.motionY = -1.0;
                                down = false;
                                forceDown = false;
                            }
                            if (fastHop) {
                                thePlayer.speedInAir = 0.0211f;
                                hadFastHop = true;
                            } else if (hadFastHop) {
                                thePlayer.speedInAir = 0.02f;
                                hadFastHop = false;
                            }
                            if (!PlayerExtensionKt.isMoving(thePlayer) || thePlayer.isSneaking() || thePlayer.isInWater() || BufferSpeed.INSTANCE.getMc().gameSettings.keyBindJump.isKeyDown()) {
                                INSTANCE.reset();
                                return Unit.INSTANCE;
                            }
                            if (!thePlayer.onGround) break block32;
                            fastHop = false;
                            if (INSTANCE.getSlime()) {
                                BlockPos blockPos2 = blockPos.down();
                                Intrinsics.checkNotNullExpressionValue(blockPos2, "down(...)");
                                if (BlockExtensionKt.getBlock(blockPos2) instanceof BlockSlime || BlockExtensionKt.getBlock(blockPos) instanceof BlockSlime) {
                                    PlayerExtensionKt.tryJump(thePlayer);
                                    thePlayer.motionX = thePlayer.motionY * 1.132;
                                    thePlayer.motionY = 0.08;
                                    thePlayer.motionZ = thePlayer.motionY * 1.132;
                                    down = true;
                                    return Unit.INSTANCE;
                                }
                            }
                            if (INSTANCE.getSlabs() && BlockExtensionKt.getBlock(blockPos) instanceof BlockSlab) {
                                String string2 = INSTANCE.getSlabsMode().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                                string = string2;
                                if (Intrinsics.areEqual(string, "old")) {
                                    INSTANCE.boost(INSTANCE.getSlabsBoost());
                                    return Unit.INSTANCE;
                                }
                                if (Intrinsics.areEqual(string, "new")) {
                                    fastHop = true;
                                    if (legitHop) {
                                        PlayerExtensionKt.tryJump(thePlayer);
                                        thePlayer.onGround = false;
                                        legitHop = false;
                                        return Unit.INSTANCE;
                                    }
                                    thePlayer.onGround = false;
                                    MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.375f, false, null, 0.0, 14, null);
                                    PlayerExtensionKt.tryJump(thePlayer);
                                    thePlayer.motionY = 0.41;
                                    return Unit.INSTANCE;
                                }
                            }
                            if (INSTANCE.getStairs()) {
                                BlockPos blockPos3 = blockPos.down();
                                Intrinsics.checkNotNullExpressionValue(blockPos3, "down(...)");
                                if (BlockExtensionKt.getBlock(blockPos3) instanceof BlockStairs || BlockExtensionKt.getBlock(blockPos) instanceof BlockStairs) {
                                    String string3 = INSTANCE.getStairsMode().toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
                                    string = string3;
                                    if (Intrinsics.areEqual(string, "old")) {
                                        INSTANCE.boost(INSTANCE.getStairsBoost());
                                        return Unit.INSTANCE;
                                    }
                                    if (Intrinsics.areEqual(string, "new")) {
                                        fastHop = true;
                                        if (legitHop) {
                                            PlayerExtensionKt.tryJump(thePlayer);
                                            thePlayer.onGround = false;
                                            legitHop = false;
                                            return Unit.INSTANCE;
                                        }
                                        thePlayer.onGround = false;
                                        MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.375f, false, null, 0.0, 14, null);
                                        PlayerExtensionKt.tryJump(thePlayer);
                                        thePlayer.motionY = 0.41;
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                            legitHop = true;
                            if (INSTANCE.getHeadBlock()) {
                                BlockPos blockPos4 = blockPos.up(2);
                                Intrinsics.checkNotNullExpressionValue(blockPos4, "up(...)");
                                if (!Intrinsics.areEqual(BlockExtensionKt.getBlock(blockPos4), Blocks.air)) {
                                    INSTANCE.boost(INSTANCE.getHeadBlockBoost());
                                    return Unit.INSTANCE;
                                }
                            }
                            if (INSTANCE.getIce()) {
                                BlockPos blockPos5 = blockPos.down();
                                Intrinsics.checkNotNullExpressionValue(blockPos5, "down(...)");
                                Block it2 = BlockExtensionKt.getBlock(blockPos5);
                                boolean bl = false;
                                boolean bl2 = Intrinsics.areEqual(it2, Blocks.ice) || Intrinsics.areEqual(it2, Blocks.packed_ice);
                                if (bl2) {
                                    INSTANCE.boost(INSTANCE.getIceBoost());
                                    return Unit.INSTANCE;
                                }
                            }
                            if (INSTANCE.getSnow() && Intrinsics.areEqual(BlockExtensionKt.getBlock(blockPos), Blocks.snow_layer) && (INSTANCE.getSnowPort() || thePlayer.posY - (double)((int)thePlayer.posY) >= 0.125)) {
                                if (thePlayer.posY - (double)((int)thePlayer.posY) >= 0.125) {
                                    INSTANCE.boost(INSTANCE.getSnowBoost());
                                } else {
                                    PlayerExtensionKt.tryJump(thePlayer);
                                    forceDown = true;
                                }
                                return Unit.INSTANCE;
                            }
                            if (!INSTANCE.getWall()) break block33;
                            String string4 = INSTANCE.getWallMode().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(string4, "toLowerCase(...)");
                            string = string4;
                            if (!Intrinsics.areEqual(string, "old")) break block34;
                            if (thePlayer.isCollidedVertically && INSTANCE.isNearBlock()) break block35;
                            BlockPos blockPos6 = new BlockPos(thePlayer).up(2);
                            Intrinsics.checkNotNullExpressionValue(blockPos6, "up(...)");
                            if (Intrinsics.areEqual(BlockExtensionKt.getBlock(blockPos6), Blocks.air)) break block33;
                        }
                        INSTANCE.boost(INSTANCE.getWallBoost());
                        return Unit.INSTANCE;
                    }
                    if (Intrinsics.areEqual(string, "new") && INSTANCE.isNearBlock() && !thePlayer.movementInput.jump) {
                        PlayerExtensionKt.tryJump(thePlayer);
                        thePlayer.motionY = 0.08;
                        thePlayer.motionX *= 0.99;
                        thePlayer.motionZ *= 0.99;
                        down = true;
                        return Unit.INSTANCE;
                    }
                }
                if (speed < (currentSpeed = speed)) {
                    speed = currentSpeed;
                }
                if (INSTANCE.getBuffer() && speed > 0.2) {
                    speed /= (double)1.02f;
                    MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
                }
                break block36;
            }
            speed = 0.0;
            if (INSTANCE.getAirStrafe()) {
                MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.0f, false, null, 0.0, 15, null);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$13(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S08PacketPlayerPosLook) {
            speed = 0.0;
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "speedLimit", "getSpeedLimit()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "maxSpeed", "getMaxSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "buffer", "getBuffer()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "stairs", "getStairs()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "stairsMode", "getStairsMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "stairsBoost", "getStairsBoost()F", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "slabs", "getSlabs()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "slabsMode", "getSlabsMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "slabsBoost", "getSlabsBoost()F", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "ice", "getIce()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "iceBoost", "getIceBoost()F", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "snow", "getSnow()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "snowBoost", "getSnowBoost()F", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "snowPort", "getSnowPort()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "wall", "getWall()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "wallMode", "getWallMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "wallBoost", "getWallBoost()F", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "headBlock", "getHeadBlock()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "headBlockBoost", "getHeadBlockBoost()F", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "slime", "getSlime()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "airStrafe", "getAirStrafe()Z", 0)), Reflection.property1(new PropertyReference1Impl(BufferSpeed.class, "noHurt", "getNoHurt()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new BufferSpeed();
        speedLimit$delegate = Configurable.boolean$default(INSTANCE, "SpeedLimit", true, null, 4, null);
        maxSpeed$delegate = Configurable.float$default(INSTANCE, "MaxSpeed", 2.0f, RangesKt.rangeTo(1.0f, 5.0f), null, BufferSpeed::maxSpeed_delegate$lambda$0, 8, null);
        buffer$delegate = Configurable.boolean$default(INSTANCE, "Buffer", true, null, 4, null);
        stairs$delegate = Configurable.boolean$default(INSTANCE, "Stairs", true, null, 4, null);
        object = new String[]{"Old", "New"};
        stairsMode$delegate = INSTANCE.choices("StairsMode", (String[])object, "New", BufferSpeed::stairsMode_delegate$lambda$1);
        stairsBoost$delegate = Configurable.float$default(INSTANCE, "StairsBoost", 1.87f, RangesKt.rangeTo(1.0f, 2.0f), null, BufferSpeed::stairsBoost_delegate$lambda$2, 8, null);
        slabs$delegate = Configurable.boolean$default(INSTANCE, "Slabs", true, null, 4, null);
        object = new String[]{"Old", "New"};
        slabsMode$delegate = INSTANCE.choices("SlabsMode", (String[])object, "New", BufferSpeed::slabsMode_delegate$lambda$3);
        slabsBoost$delegate = Configurable.float$default(INSTANCE, "SlabsBoost", 1.87f, RangesKt.rangeTo(1.0f, 2.0f), null, BufferSpeed::slabsBoost_delegate$lambda$4, 8, null);
        ice$delegate = Configurable.boolean$default(INSTANCE, "Ice", false, null, 4, null);
        iceBoost$delegate = Configurable.float$default(INSTANCE, "IceBoost", 1.342f, RangesKt.rangeTo(1.0f, 2.0f), null, BufferSpeed::iceBoost_delegate$lambda$5, 8, null);
        snow$delegate = Configurable.boolean$default(INSTANCE, "Snow", true, null, 4, null);
        snowBoost$delegate = Configurable.float$default(INSTANCE, "SnowBoost", 1.87f, RangesKt.rangeTo(1.0f, 2.0f), null, BufferSpeed::snowBoost_delegate$lambda$6, 8, null);
        snowPort$delegate = INSTANCE.boolean("SnowPort", true, BufferSpeed::snowPort_delegate$lambda$7);
        wall$delegate = Configurable.boolean$default(INSTANCE, "Wall", true, null, 4, null);
        object = new String[]{"Old", "New"};
        wallMode$delegate = INSTANCE.choices("WallMode", (String[])object, "New", BufferSpeed::wallMode_delegate$lambda$8);
        wallBoost$delegate = Configurable.float$default(INSTANCE, "WallBoost", 1.87f, RangesKt.rangeTo(1.0f, 2.0f), null, BufferSpeed::wallBoost_delegate$lambda$9, 8, null);
        headBlock$delegate = Configurable.boolean$default(INSTANCE, "HeadBlock", true, null, 4, null);
        headBlockBoost$delegate = Configurable.float$default(INSTANCE, "HeadBlockBoost", 1.87f, RangesKt.rangeTo(1.0f, 2.0f), null, BufferSpeed::headBlockBoost_delegate$lambda$10, 8, null);
        slime$delegate = Configurable.boolean$default(INSTANCE, "Slime", true, null, 4, null);
        airStrafe$delegate = Configurable.boolean$default(INSTANCE, "AirStrafe", false, null, 4, null);
        noHurt$delegate = Configurable.boolean$default(INSTANCE, "NoHurt", true, null, 4, null);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = BufferSpeed::onUpdate$lambda$12;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = BufferSpeed::onPacket$lambda$13;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

