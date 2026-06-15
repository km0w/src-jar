/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.flymodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.utils.client.PacketUtilsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.material.Material;
import net.minecraft.util.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/other/Collide;", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "<init>", "()V", "onBB", "", "event", "Lnet/ccbluex/avocado/event/BlockBBEvent;", "Avocado"})
public final class Collide
extends FlyMode {
    @NotNull
    public static final Collide INSTANCE = new Collide();

    private Collide() {
        super("Collide");
    }

    @Override
    public void onBB(@NotNull BlockBBEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!this.getMc().gameSettings.keyBindJump.isKeyDown() && this.getMc().gameSettings.keyBindSneak.isKeyDown()) {
            return;
        }
        if (!(event2.getBlock().getMaterial().blocksMovement() || Intrinsics.areEqual(event2.getBlock().getMaterial(), Material.carpet) || Intrinsics.areEqual(event2.getBlock().getMaterial(), Material.vine) || Intrinsics.areEqual(event2.getBlock().getMaterial(), Material.snow) || event2.getBlock() instanceof BlockLadder)) {
            event2.setBoundingBox(MathExtensionsKt.offset(new AxisAlignedBB(-2.0, -1.0, -2.0, 2.0, 1.0, 2.0), PacketUtilsKt.getPos(event2)));
        }
    }
}

