/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/Fireball;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onMotion", "", "event", "Lnet/ccbluex/avocado/event/MotionEvent;", "onTick", "onDisable", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFireball.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Fireball.kt\nnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/Fireball\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
public final class Fireball
extends FlyMode {
    @NotNull
    public static final Fireball INSTANCE = new Fireball();

    private Fireball() {
        super("Fireball");
    }

    @Override
    public void onMotion(@NotNull MotionEvent event2) {
        Rotation rotation;
        Rotation rotation2;
        Object object;
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        Item item = Items.fire_charge;
        Intrinsics.checkNotNullExpressionValue(item, "fire_charge");
        Integer n = InventoryUtils.INSTANCE.findItem(36, 44, item);
        if (n == null) {
            return;
        }
        int fireballSlot = n;
        if (!Intrinsics.areEqual(Fly.INSTANCE.getAutoFireball(), "Off")) {
            SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, this, fireballSlot, null, true, Intrinsics.areEqual(Fly.INSTANCE.getAutoFireball(), "Pick"), true, 4, null);
        }
        if (event2.getEventState() != EventState.POST) {
            return;
        }
        Rotation customRotation = new Rotation(Fly.INSTANCE.getInvertYaw() ? RotationUtils.INSTANCE.invertYaw(player.rotationYaw) : player.rotationYaw, Fly.INSTANCE.getRotationPitch());
        if (player.onGround && !this.getMc().theWorld.isAirBlock(new BlockPos(player.posX, player.posY - 1.0, player.posZ))) {
            Fly.INSTANCE.setFirePosition(new BlockPos(player.posX, player.posY - 1.0, player.posZ));
        }
        if ((object = Fly.INSTANCE.getFirePosition()) != null && (object = BlockExtensionKt.getCenter((BlockPos)object)) != null) {
            Object it = object;
            boolean bl = false;
            rotation2 = RotationUtils.INSTANCE.toRotation((Vec3)it, false, player);
        } else {
            rotation2 = null;
        }
        Rotation smartRotation = rotation2;
        Rotation rotation3 = rotation = Intrinsics.areEqual(Fly.INSTANCE.getPitchMode(), "Custom") ? customRotation : smartRotation;
        if (Fly.INSTANCE.getOptions().getRotationsActive() && rotation != null) {
            RotationUtils.INSTANCE.setTargetRotation(rotation, Fly.INSTANCE.getOptions(), Fly.INSTANCE.getOptions().getKeepRotation() ? Fly.INSTANCE.getOptions().getResetTicks() : 1);
        }
        if (Intrinsics.areEqual(Fly.INSTANCE.getFireBallThrowMode(), "Edge") && !PlayerExtensionKt.isNearEdge(player, Fly.INSTANCE.getEdgeThreshold())) {
            return;
        }
        if (Fly.INSTANCE.getAutoJump() && player.onGround && !Fly.INSTANCE.getWasFired()) {
            PlayerExtensionKt.tryJump(player);
        }
    }

    @Override
    public void onTick() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        Item item = Items.fire_charge;
        Intrinsics.checkNotNullExpressionValue(item, "fire_charge");
        Integer n = InventoryUtils.INSTANCE.findItem(36, 44, item);
        if (n == null) {
            return;
        }
        int fireballSlot = n;
        ItemStack fireBall = ItemUtilsKt.hotBarSlot(player, fireballSlot).getStack();
        if (Intrinsics.areEqual(Fly.INSTANCE.getFireBallThrowMode(), "Edge") && !PlayerExtensionKt.isNearEdge(player, Fly.INSTANCE.getEdgeThreshold())) {
            return;
        }
        if (Fly.INSTANCE.getWasFired()) {
            return;
        }
        if (PlayerExtensionKt.isMoving(player)) {
            TickedActions.nextTick$default(TickedActions.INSTANCE, Fly.INSTANCE, 0, false, () -> Fireball.onTick$lambda$3(player, fireBall, fireballSlot), 3, null);
        }
    }

    @Override
    public void onDisable() {
        SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, this, false, 2, null);
    }

    private static final void onTick$lambda$3$lambda$2(int $fireballSlot) {
        if (!Intrinsics.areEqual(Fly.INSTANCE.getAutoFireball(), "Off")) {
            SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, INSTANCE, $fireballSlot, null, true, Intrinsics.areEqual(Fly.INSTANCE.getAutoFireball(), "Pick"), true, 4, null);
        }
        Fly.INSTANCE.setWasFired(true);
    }

    private static final void onTick$lambda$3(EntityPlayerSP $player, ItemStack $fireBall, int $fireballSlot) {
        if (Fly.INSTANCE.getSwing()) {
            $player.swingItem();
        } else {
            PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
        }
        int n = Fly.INSTANCE.getFireballTry();
        int n2 = 0;
        while (n2 < n) {
            int it = n2++;
            boolean bl = false;
            Intrinsics.checkNotNull($fireBall);
            PlayerExtensionKt.sendUseItem($player, $fireBall);
        }
        TickedActions.nextTick$default(TickedActions.INSTANCE, Fly.INSTANCE, 0, false, () -> Fireball.onTick$lambda$3$lambda$2($fireballSlot), 3, null);
    }
}

