/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.material.Material;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/Jump;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onUpdate", "", "onBB", "event", "Lnet/ccbluex/avocado/event/BlockBBEvent;", "Avocado"})
public final class Jump
extends FlyMode {
    @NotNull
    public static final Jump INSTANCE = new Jump();

    private Jump() {
        super("Jump");
    }

    @Override
    public void onUpdate() {
        if (this.getMc().thePlayer == null) {
            return;
        }
        if (this.getMc().thePlayer.onGround && !this.getMc().thePlayer.isJumping) {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            PlayerExtensionKt.tryJump(entityPlayerSP);
        }
        if (this.getMc().gameSettings.keyBindJump.isKeyDown() && !this.getMc().gameSettings.keyBindSneak.isKeyDown() || this.getMc().thePlayer.onGround) {
            Fly.INSTANCE.setJumpY(this.getMc().thePlayer.posY);
        }
    }

    @Override
    public void onBB(@NotNull BlockBBEvent event2) {
        boolean jumpYCondition;
        Intrinsics.checkNotNullParameter(event2, "event");
        boolean bl = !this.getMc().gameSettings.keyBindJump.isKeyDown() && this.getMc().gameSettings.keyBindSneak.isKeyDown() ? (double)event2.getY() < Fly.INSTANCE.getJumpY() : (jumpYCondition = (double)event2.getY() <= Fly.INSTANCE.getJumpY());
        if (!(event2.getBlock().getMaterial().blocksMovement() || Intrinsics.areEqual(event2.getBlock().getMaterial(), Material.carpet) || Intrinsics.areEqual(event2.getBlock().getMaterial(), Material.vine) || Intrinsics.areEqual(event2.getBlock().getMaterial(), Material.snow) || event2.getBlock() instanceof BlockLadder || !jumpYCondition)) {
            event2.setBoundingBox(AxisAlignedBB.fromBounds(event2.getX(), event2.getY(), event2.getZ(), (double)event2.getX() + 1.0, 1.0, (double)event2.getZ() + 1.0));
        }
    }
}

