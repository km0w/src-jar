/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.dispenser;

import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BehaviorDefaultDispenseItem
implements IBehaviorDispenseItem {
    @Override
    public final ItemStack dispense(IBlockSource source2, ItemStack stack) {
        ItemStack itemstack = this.dispenseStack(source2, stack);
        this.playDispenseSound(source2);
        this.spawnDispenseParticles(source2, BlockDispenser.getFacing(source2.getBlockMetadata()));
        return itemstack;
    }

    protected ItemStack dispenseStack(IBlockSource source2, ItemStack stack) {
        EnumFacing enumfacing = BlockDispenser.getFacing(source2.getBlockMetadata());
        IPosition iposition = BlockDispenser.getDispensePosition(source2);
        ItemStack itemstack = stack.splitStack(1);
        BehaviorDefaultDispenseItem.doDispense(source2.getWorld(), itemstack, 6, enumfacing, iposition);
        return stack;
    }

    public static void doDispense(World worldIn, ItemStack stack, int speed, EnumFacing facing, IPosition position) {
        double d0 = position.getX();
        double d1 = position.getY();
        double d2 = position.getZ();
        d1 = facing.getAxis() == EnumFacing.Axis.Y ? (d1 -= 0.125) : (d1 -= 0.15625);
        EntityItem entityitem = new EntityItem(worldIn, d0, d1, d2, stack);
        double d3 = worldIn.rand.nextDouble() * 0.1 + 0.2;
        entityitem.motionX = (double)facing.getFrontOffsetX() * d3;
        entityitem.motionY = 0.2f;
        entityitem.motionZ = (double)facing.getFrontOffsetZ() * d3;
        entityitem.motionX += worldIn.rand.nextGaussian() * (double)0.0075f * (double)speed;
        entityitem.motionY += worldIn.rand.nextGaussian() * (double)0.0075f * (double)speed;
        entityitem.motionZ += worldIn.rand.nextGaussian() * (double)0.0075f * (double)speed;
        worldIn.spawnEntityInWorld(entityitem);
    }

    protected void playDispenseSound(IBlockSource source2) {
        source2.getWorld().playAuxSFX(1000, source2.getBlockPos(), 0);
    }

    protected void spawnDispenseParticles(IBlockSource source2, EnumFacing facingIn) {
        source2.getWorld().playAuxSFX(2000, source2.getBlockPos(), this.func_82488_a(facingIn));
    }

    private int func_82488_a(EnumFacing facingIn) {
        return facingIn.getFrontOffsetX() + 1 + (facingIn.getFrontOffsetZ() + 1) * 3;
    }
}

