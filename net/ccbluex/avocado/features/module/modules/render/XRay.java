/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016R\u001f\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/XRay;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "xrayBlocks", "", "Lnet/minecraft/block/Block;", "kotlin.jvm.PlatformType", "getXrayBlocks", "()Ljava/util/Set;", "prevGammaLevel", "", "onEnable", "", "onToggle", "state", "", "onDisable", "Avocado"})
public final class XRay
extends Module {
    @NotNull
    public static final XRay INSTANCE = new XRay();
    @NotNull
    private static final Set<Block> xrayBlocks;
    private static float prevGammaLevel;

    private XRay() {
        super("XRay", Category.RENDER, 0, false, null, null, false, false, false, false, 892, null);
    }

    @NotNull
    public final Set<Block> getXrayBlocks() {
        return xrayBlocks;
    }

    @Override
    public void onEnable() {
        prevGammaLevel = this.getMc().gameSettings.gammaSetting;
    }

    @Override
    public void onToggle(boolean state) {
        this.getMc().renderGlobal.loadRenderers();
    }

    @Override
    public void onDisable() {
        this.getMc().gameSettings.gammaSetting = prevGammaLevel;
    }

    static {
        Block[] blockArray = new Block[]{Blocks.coal_ore, Blocks.iron_ore, Blocks.gold_ore, Blocks.redstone_ore, Blocks.lapis_ore, Blocks.diamond_ore, Blocks.emerald_ore, Blocks.quartz_ore, Blocks.clay, Blocks.glowstone, Blocks.crafting_table, Blocks.torch, Blocks.ladder, Blocks.tnt, Blocks.coal_block, Blocks.iron_block, Blocks.gold_block, Blocks.diamond_block, Blocks.emerald_block, Blocks.lapis_block, Blocks.fire, Blocks.mossy_cobblestone, Blocks.mob_spawner, Blocks.end_portal_frame, Blocks.enchanting_table, Blocks.bookshelf, Blocks.command_block, Blocks.lava, Blocks.flowing_lava, Blocks.water, Blocks.flowing_water, Blocks.furnace, Blocks.lit_furnace};
        xrayBlocks = SetsKt.mutableSetOf(blockArray);
    }
}

