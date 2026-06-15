/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.nowebmodes.other;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.NoWebMode;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/other/OldGrim;", "Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/NoWebMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class OldGrim
extends NoWebMode {
    @NotNull
    public static final OldGrim INSTANCE = new OldGrim();

    private OldGrim() {
        super("OldGrim");
    }

    @Override
    public void onUpdate() {
        Map searchBlocks = BlockUtils.searchBlocks$default(BlockUtils.INSTANCE, 2, SetsKt.setOf(Blocks.web), null, null, 12, null);
        this.getMc().thePlayer.isInWeb = false;
        for (Map.Entry block : searchBlocks.entrySet()) {
            BlockPos blockpos = (BlockPos)block.getKey();
            PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, blockpos, EnumFacing.DOWN), false, 2, null);
        }
    }
}

