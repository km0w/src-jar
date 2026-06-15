/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.block.BlockStairs;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0007\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/FastStairs;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "longJump", "", "getLongJump", "()Z", "longJump$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "canJump", "walkingDown", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFastStairs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastStairs.kt\nnet/ccbluex/avocado/features/module/modules/movement/FastStairs\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,91:1\n22#2,7:92\n*S KotlinDebug\n*F\n+ 1 FastStairs.kt\nnet/ccbluex/avocado/features/module/modules/movement/FastStairs\n*L\n27#1:92,7\n*E\n"})
public final class FastStairs
extends Module {
    @NotNull
    public static final FastStairs INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static final BoolValue longJump$delegate;
    private static boolean canJump;
    private static boolean walkingDown;
    @NotNull
    private static final Unit onUpdate;

    private FastStairs() {
        super("FastStairs", Category.MOVEMENT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final boolean getLongJump() {
        return (Boolean)longJump$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private static final boolean longJump_delegate$lambda$0() {
        return StringsKt.startsWith$default(INSTANCE.getMode(), "AAC", false, 2, null);
    }

    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        double motion2;
        BlockPos blockPos;
        String mode;
        EntityPlayerSP thePlayer;
        block27: {
            Intrinsics.checkNotNullParameter(it, "it");
            EntityPlayerSP entityPlayerSP = FastStairs.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return Unit.INSTANCE;
            }
            thePlayer = entityPlayerSP;
            if (!PlayerExtensionKt.isMoving(thePlayer) || Speed.INSTANCE.handleEvents()) {
                return Unit.INSTANCE;
            }
            if (thePlayer.fallDistance > 0.0f && !walkingDown) {
                walkingDown = true;
            } else if (thePlayer.posY > thePlayer.prevChasingPosY) {
                walkingDown = false;
            }
            mode = INSTANCE.getMode();
            if (!thePlayer.onGround) {
                return Unit.INSTANCE;
            }
            blockPos = new BlockPos(thePlayer);
            if (!(BlockExtensionKt.getBlock(blockPos) instanceof BlockStairs) || walkingDown) break block27;
            thePlayer.setPosition(thePlayer.posX, thePlayer.posY + 0.5, thePlayer.posZ);
            motion2 = switch (mode) {
                case "NCP" -> 1.4;
                case "AAC3.1.0" -> 1.5;
                case "AAC3.3.13" -> 1.2;
                default -> 1.0;
            };
            thePlayer.motionX *= motion2;
            thePlayer.motionZ *= motion2;
        }
        BlockPos blockPos2 = blockPos.down();
        Intrinsics.checkNotNullExpressionValue(blockPos2, "down(...)");
        if (BlockExtensionKt.getBlock(blockPos2) instanceof BlockStairs) {
            if (walkingDown) {
                String motion2 = mode;
                if (Intrinsics.areEqual(motion2, "NCP")) {
                    thePlayer.motionY = -1.0;
                } else if (Intrinsics.areEqual(motion2, "AAC3.3.13")) {
                    thePlayer.motionY -= 0.014;
                }
                return Unit.INSTANCE;
            }
            String string = mode;
            motion2 = Intrinsics.areEqual(string, "AAC3.3.6") ? 1.48 : (Intrinsics.areEqual(string, "AAC3.3.13") ? 1.52 : 1.3);
            thePlayer.motionX *= motion2;
            thePlayer.motionZ *= motion2;
            canJump = true;
        } else if (StringsKt.startsWith$default(mode, "AAC", false, 2, null) && canJump) {
            if (INSTANCE.getLongJump()) {
                PlayerExtensionKt.tryJump(thePlayer);
                thePlayer.motionX *= 1.35;
                thePlayer.motionZ *= 1.35;
            }
            canJump = false;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(FastStairs.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(FastStairs.class, "longJump", "getLongJump()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new FastStairs();
        object = new String[]{"Step", "NCP", "AAC3.1.0", "AAC3.3.6", "AAC3.3.13"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "NCP", null, 8, null);
        longJump$delegate = INSTANCE.boolean("LongJump", false, FastStairs::longJump_delegate$lambda$0);
        object = INSTANCE;
        Function1<UpdateEvent, Unit> action$iv = FastStairs::onUpdate$lambda$1;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

