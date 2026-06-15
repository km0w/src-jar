/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.player;

import java.util.concurrent.Callable;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.minecraft.block.Block;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ReportedException;

public class InventoryPlayer
implements IInventory {
    public ItemStack[] mainInventory = new ItemStack[36];
    public ItemStack[] armorInventory = new ItemStack[4];
    public int currentItem;
    public EntityPlayer player;
    private ItemStack itemStack;
    public boolean inventoryChanged;

    public InventoryPlayer(EntityPlayer playerIn) {
        this.player = playerIn;
    }

    public ItemStack getCurrentItem() {
        int slot = this == null || this.player == null || MinecraftInstance.mc.thePlayer == null ? (this != null ? this.currentItem : 0) : (this.player.getGameProfile().equals(MinecraftInstance.mc.thePlayer.getGameProfile()) ? SilentHotbar.INSTANCE.getCurrentSlot() : this.currentItem);
        return slot < 9 && slot >= 0 ? this.mainInventory[slot] : null;
    }

    public static int getHotbarSize() {
        return 9;
    }

    private int getInventorySlotContainItem(Item itemIn) {
        for (int i2 = 0; i2 < this.mainInventory.length; ++i2) {
            if (this.mainInventory[i2] == null || this.mainInventory[i2].getItem() != itemIn) continue;
            return i2;
        }
        return -1;
    }

    private int getInventorySlotContainItemAndDamage(Item itemIn, int metadataIn) {
        for (int i2 = 0; i2 < this.mainInventory.length; ++i2) {
            if (this.mainInventory[i2] == null || this.mainInventory[i2].getItem() != itemIn || this.mainInventory[i2].getMetadata() != metadataIn) continue;
            return i2;
        }
        return -1;
    }

    private int storeItemStack(ItemStack itemStackIn) {
        for (int i2 = 0; i2 < this.mainInventory.length; ++i2) {
            if (this.mainInventory[i2] == null || this.mainInventory[i2].getItem() != itemStackIn.getItem() || !this.mainInventory[i2].isStackable() || this.mainInventory[i2].stackSize >= this.mainInventory[i2].getMaxStackSize() || this.mainInventory[i2].stackSize >= this.getInventoryStackLimit() || this.mainInventory[i2].getHasSubtypes() && this.mainInventory[i2].getMetadata() != itemStackIn.getMetadata() || !ItemStack.areItemStackTagsEqual(this.mainInventory[i2], itemStackIn)) continue;
            return i2;
        }
        return -1;
    }

    public int getFirstEmptyStack() {
        for (int i2 = 0; i2 < this.mainInventory.length; ++i2) {
            if (this.mainInventory[i2] != null) continue;
            return i2;
        }
        return -1;
    }

    public void setCurrentItem(Item itemIn, int metadataIn, boolean isMetaSpecific, boolean p_146030_4_) {
        int i2;
        ItemStack itemstack = this.getCurrentItem();
        int n = i2 = isMetaSpecific ? this.getInventorySlotContainItemAndDamage(itemIn, metadataIn) : this.getInventorySlotContainItem(itemIn);
        if (i2 >= 0 && i2 < 9) {
            this.currentItem = i2;
        } else if (p_146030_4_ && itemIn != null) {
            int j = this.getFirstEmptyStack();
            if (j >= 0 && j < 9) {
                this.currentItem = j;
            }
            if (itemstack == null || !itemstack.isItemEnchantable() || this.getInventorySlotContainItemAndDamage(itemstack.getItem(), itemstack.getItemDamage()) != this.currentItem) {
                int l;
                int k = this.getInventorySlotContainItemAndDamage(itemIn, metadataIn);
                if (k >= 0) {
                    l = this.mainInventory[k].stackSize;
                    this.mainInventory[k] = this.mainInventory[this.currentItem];
                } else {
                    l = 1;
                }
                this.mainInventory[this.currentItem] = new ItemStack(itemIn, l, metadataIn);
            }
        }
    }

    public void changeCurrentItem(int direction) {
        if (direction > 0) {
            direction = 1;
        }
        if (direction < 0) {
            direction = -1;
        }
        this.currentItem -= direction;
        while (this.currentItem < 0) {
            this.currentItem += 9;
        }
        while (this.currentItem >= 9) {
            this.currentItem -= 9;
        }
    }

    public int clearMatchingItems(Item itemIn, int metadataIn, int removeCount, NBTTagCompound itemNBT) {
        int i2 = 0;
        for (int j = 0; j < this.mainInventory.length; ++j) {
            ItemStack itemstack = this.mainInventory[j];
            if (itemstack == null || itemIn != null && itemstack.getItem() != itemIn || metadataIn > -1 && itemstack.getMetadata() != metadataIn || itemNBT != null && !NBTUtil.func_181123_a(itemNBT, itemstack.getTagCompound(), true)) continue;
            int k = removeCount <= 0 ? itemstack.stackSize : Math.min(removeCount - i2, itemstack.stackSize);
            i2 += k;
            if (removeCount == 0) continue;
            this.mainInventory[j].stackSize -= k;
            if (this.mainInventory[j].stackSize == 0) {
                this.mainInventory[j] = null;
            }
            if (removeCount <= 0 || i2 < removeCount) continue;
            return i2;
        }
        for (int l = 0; l < this.armorInventory.length; ++l) {
            ItemStack itemstack1 = this.armorInventory[l];
            if (itemstack1 == null || itemIn != null && itemstack1.getItem() != itemIn || metadataIn > -1 && itemstack1.getMetadata() != metadataIn || itemNBT != null && !NBTUtil.func_181123_a(itemNBT, itemstack1.getTagCompound(), false)) continue;
            int j1 = removeCount <= 0 ? itemstack1.stackSize : Math.min(removeCount - i2, itemstack1.stackSize);
            i2 += j1;
            if (removeCount == 0) continue;
            this.armorInventory[l].stackSize -= j1;
            if (this.armorInventory[l].stackSize == 0) {
                this.armorInventory[l] = null;
            }
            if (removeCount <= 0 || i2 < removeCount) continue;
            return i2;
        }
        if (this.itemStack != null) {
            if (itemIn != null && this.itemStack.getItem() != itemIn) {
                return i2;
            }
            if (metadataIn > -1 && this.itemStack.getMetadata() != metadataIn) {
                return i2;
            }
            if (itemNBT != null && !NBTUtil.func_181123_a(itemNBT, this.itemStack.getTagCompound(), false)) {
                return i2;
            }
            int i1 = removeCount <= 0 ? this.itemStack.stackSize : Math.min(removeCount - i2, this.itemStack.stackSize);
            i2 += i1;
            if (removeCount != 0) {
                this.itemStack.stackSize -= i1;
                if (this.itemStack.stackSize == 0) {
                    this.itemStack = null;
                }
                if (removeCount > 0 && i2 >= removeCount) {
                    return i2;
                }
            }
        }
        return i2;
    }

    private int storePartialItemStack(ItemStack itemStackIn) {
        Item item = itemStackIn.getItem();
        int i2 = itemStackIn.stackSize;
        int j = this.storeItemStack(itemStackIn);
        if (j < 0) {
            j = this.getFirstEmptyStack();
        }
        if (j < 0) {
            return i2;
        }
        if (this.mainInventory[j] == null) {
            this.mainInventory[j] = new ItemStack(item, 0, itemStackIn.getMetadata());
            if (itemStackIn.hasTagCompound()) {
                this.mainInventory[j].setTagCompound((NBTTagCompound)itemStackIn.getTagCompound().copy());
            }
        }
        int k = i2;
        if (i2 > this.mainInventory[j].getMaxStackSize() - this.mainInventory[j].stackSize) {
            k = this.mainInventory[j].getMaxStackSize() - this.mainInventory[j].stackSize;
        }
        if (k > this.getInventoryStackLimit() - this.mainInventory[j].stackSize) {
            k = this.getInventoryStackLimit() - this.mainInventory[j].stackSize;
        }
        if (k == 0) {
            return i2;
        }
        this.mainInventory[j].stackSize += k;
        this.mainInventory[j].animationsToGo = 5;
        return i2 -= k;
    }

    public void decrementAnimations() {
        int slot = this == null || this.player == null || MinecraftInstance.mc.thePlayer == null ? (this != null ? this.currentItem : 0) : (this.player.getGameProfile().equals(MinecraftInstance.mc.thePlayer.getGameProfile()) ? SilentHotbar.INSTANCE.getCurrentSlot() : this.currentItem);
        for (int i2 = 0; i2 < this.mainInventory.length; ++i2) {
            if (this.mainInventory[i2] == null) continue;
            this.mainInventory[i2].updateAnimation(this.player.worldObj, this.player, i2, slot == i2);
        }
    }

    public boolean consumeInventoryItem(Item itemIn) {
        int i2 = this.getInventorySlotContainItem(itemIn);
        if (i2 < 0) {
            return false;
        }
        if (--this.mainInventory[i2].stackSize <= 0) {
            this.mainInventory[i2] = null;
        }
        return true;
    }

    public boolean hasItem(Item itemIn) {
        int i2 = this.getInventorySlotContainItem(itemIn);
        return i2 >= 0;
    }

    public boolean addItemStackToInventory(final ItemStack itemStackIn) {
        if (itemStackIn != null && itemStackIn.stackSize != 0 && itemStackIn.getItem() != null) {
            try {
                int i2;
                if (itemStackIn.isItemDamaged()) {
                    int j = this.getFirstEmptyStack();
                    if (j >= 0) {
                        this.mainInventory[j] = ItemStack.copyItemStack(itemStackIn);
                        this.mainInventory[j].animationsToGo = 5;
                        itemStackIn.stackSize = 0;
                        return true;
                    }
                    if (this.player.capabilities.isCreativeMode) {
                        itemStackIn.stackSize = 0;
                        return true;
                    }
                    return false;
                }
                do {
                    i2 = itemStackIn.stackSize;
                    itemStackIn.stackSize = this.storePartialItemStack(itemStackIn);
                } while (itemStackIn.stackSize > 0 && itemStackIn.stackSize < i2);
                if (itemStackIn.stackSize == i2 && this.player.capabilities.isCreativeMode) {
                    itemStackIn.stackSize = 0;
                    return true;
                }
                return itemStackIn.stackSize < i2;
            }
            catch (Throwable throwable) {
                CrashReport crashreport = CrashReport.makeCrashReport(throwable, "Adding item to inventory");
                CrashReportCategory crashreportcategory = crashreport.makeCategory("Item being added");
                crashreportcategory.addCrashSection("Item ID", Item.getIdFromItem(itemStackIn.getItem()));
                crashreportcategory.addCrashSection("Item data", itemStackIn.getMetadata());
                crashreportcategory.addCrashSectionCallable("Item name", new Callable<String>(){

                    @Override
                    public String call() throws Exception {
                        return itemStackIn.getDisplayName();
                    }
                });
                throw new ReportedException(crashreport);
            }
        }
        return false;
    }

    @Override
    public ItemStack decrStackSize(int index, int count2) {
        ItemStack[] aitemstack = this.mainInventory;
        if (index >= this.mainInventory.length) {
            aitemstack = this.armorInventory;
            index -= this.mainInventory.length;
        }
        if (aitemstack[index] != null) {
            if (aitemstack[index].stackSize <= count2) {
                ItemStack itemstack1 = aitemstack[index];
                aitemstack[index] = null;
                return itemstack1;
            }
            ItemStack itemstack = aitemstack[index].splitStack(count2);
            if (aitemstack[index].stackSize == 0) {
                aitemstack[index] = null;
            }
            return itemstack;
        }
        return null;
    }

    @Override
    public ItemStack removeStackFromSlot(int index) {
        ItemStack[] aitemstack = this.mainInventory;
        if (index >= this.mainInventory.length) {
            aitemstack = this.armorInventory;
            index -= this.mainInventory.length;
        }
        if (aitemstack[index] != null) {
            ItemStack itemstack = aitemstack[index];
            aitemstack[index] = null;
            return itemstack;
        }
        return null;
    }

    @Override
    public void setInventorySlotContents(int index, ItemStack stack) {
        ItemStack[] aitemstack = this.mainInventory;
        if (index >= aitemstack.length) {
            index -= aitemstack.length;
            aitemstack = this.armorInventory;
        }
        aitemstack[index] = stack;
    }

    public float getStrVsBlock(Block blockIn) {
        int slot = this == null || this.player == null || MinecraftInstance.mc.thePlayer == null ? (this != null ? this.currentItem : 0) : (this.player.getGameProfile().equals(MinecraftInstance.mc.thePlayer.getGameProfile()) ? SilentHotbar.INSTANCE.getCurrentSlot() : this.currentItem);
        float f = 1.0f;
        if (this.mainInventory[slot] != null) {
            f *= this.mainInventory[slot].getStrVsBlock(blockIn);
        }
        return f;
    }

    public NBTTagList writeToNBT(NBTTagList nbtTagListIn) {
        for (int i2 = 0; i2 < this.mainInventory.length; ++i2) {
            if (this.mainInventory[i2] == null) continue;
            NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.setByte("Slot", (byte)i2);
            this.mainInventory[i2].writeToNBT(nbttagcompound);
            nbtTagListIn.appendTag(nbttagcompound);
        }
        for (int j = 0; j < this.armorInventory.length; ++j) {
            if (this.armorInventory[j] == null) continue;
            NBTTagCompound nbttagcompound1 = new NBTTagCompound();
            nbttagcompound1.setByte("Slot", (byte)(j + 100));
            this.armorInventory[j].writeToNBT(nbttagcompound1);
            nbtTagListIn.appendTag(nbttagcompound1);
        }
        return nbtTagListIn;
    }

    public void readFromNBT(NBTTagList nbtTagListIn) {
        this.mainInventory = new ItemStack[36];
        this.armorInventory = new ItemStack[4];
        for (int i2 = 0; i2 < nbtTagListIn.tagCount(); ++i2) {
            NBTTagCompound nbttagcompound = nbtTagListIn.getCompoundTagAt(i2);
            int j = nbttagcompound.getByte("Slot") & 0xFF;
            ItemStack itemstack = ItemStack.loadItemStackFromNBT(nbttagcompound);
            if (itemstack == null) continue;
            if (j >= 0 && j < this.mainInventory.length) {
                this.mainInventory[j] = itemstack;
            }
            if (j < 100 || j >= this.armorInventory.length + 100) continue;
            this.armorInventory[j - 100] = itemstack;
        }
    }

    @Override
    public int getSizeInventory() {
        return this.mainInventory.length + 4;
    }

    @Override
    public ItemStack getStackInSlot(int index) {
        ItemStack[] aitemstack = this.mainInventory;
        if (index >= aitemstack.length) {
            index -= aitemstack.length;
            aitemstack = this.armorInventory;
        }
        return aitemstack[index];
    }

    @Override
    public String getName() {
        return "container.inventory";
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    @Override
    public IChatComponent getDisplayName() {
        return this.hasCustomName() ? new ChatComponentText(this.getName()) : new ChatComponentTranslation(this.getName(), new Object[0]);
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    public boolean canHeldItemHarvest(Block blockIn) {
        if (blockIn.getMaterial().isToolNotRequired()) {
            return true;
        }
        int slot = this == null || this.player == null || MinecraftInstance.mc.thePlayer == null ? (this != null ? this.currentItem : 0) : (this.player.getGameProfile().equals(MinecraftInstance.mc.thePlayer.getGameProfile()) ? SilentHotbar.INSTANCE.getCurrentSlot() : this.currentItem);
        ItemStack itemstack = this.getStackInSlot(slot);
        return itemstack != null ? itemstack.canHarvestBlock(blockIn) : false;
    }

    public ItemStack armorItemInSlot(int slotIn) {
        return this.armorInventory[slotIn];
    }

    public int getTotalArmorValue() {
        int i2 = 0;
        for (int j = 0; j < this.armorInventory.length; ++j) {
            if (this.armorInventory[j] == null || !(this.armorInventory[j].getItem() instanceof ItemArmor)) continue;
            int k = ((ItemArmor)this.armorInventory[j].getItem()).damageReduceAmount;
            i2 += k;
        }
        return i2;
    }

    public void damageArmor(float damage) {
        if ((damage /= 4.0f) < 1.0f) {
            damage = 1.0f;
        }
        for (int i2 = 0; i2 < this.armorInventory.length; ++i2) {
            if (this.armorInventory[i2] == null || !(this.armorInventory[i2].getItem() instanceof ItemArmor)) continue;
            this.armorInventory[i2].damageItem((int)damage, this.player);
            if (this.armorInventory[i2].stackSize != 0) continue;
            this.armorInventory[i2] = null;
        }
    }

    public void dropAllItems() {
        for (int i2 = 0; i2 < this.mainInventory.length; ++i2) {
            if (this.mainInventory[i2] == null) continue;
            this.player.dropItem(this.mainInventory[i2], true, false);
            this.mainInventory[i2] = null;
        }
        for (int j = 0; j < this.armorInventory.length; ++j) {
            if (this.armorInventory[j] == null) continue;
            this.player.dropItem(this.armorInventory[j], true, false);
            this.armorInventory[j] = null;
        }
    }

    @Override
    public void markDirty() {
        this.inventoryChanged = true;
    }

    public void setItemStack(ItemStack itemStackIn) {
        this.itemStack = itemStackIn;
    }

    public ItemStack getItemStack() {
        return this.itemStack;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer player) {
        return this.player.isDead ? false : player.getDistanceSqToEntity(this.player) <= 64.0;
    }

    public boolean hasItemStack(ItemStack itemStackIn) {
        for (int i2 = 0; i2 < this.armorInventory.length; ++i2) {
            if (this.armorInventory[i2] == null || !this.armorInventory[i2].isItemEqual(itemStackIn)) continue;
            return true;
        }
        for (int j = 0; j < this.mainInventory.length; ++j) {
            if (this.mainInventory[j] == null || !this.mainInventory[j].isItemEqual(itemStackIn)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void openInventory(EntityPlayer player) {
    }

    @Override
    public void closeInventory(EntityPlayer player) {
    }

    @Override
    public boolean isItemValidForSlot(int index, ItemStack stack) {
        return true;
    }

    public void copyInventory(InventoryPlayer playerInventory) {
        for (int i2 = 0; i2 < this.mainInventory.length; ++i2) {
            this.mainInventory[i2] = ItemStack.copyItemStack(playerInventory.mainInventory[i2]);
        }
        for (int j = 0; j < this.armorInventory.length; ++j) {
            this.armorInventory[j] = ItemStack.copyItemStack(playerInventory.armorInventory[j]);
        }
        this.currentItem = playerInventory.currentItem;
    }

    @Override
    public int getField(int id) {
        return 0;
    }

    @Override
    public void setField(int id, int value) {
    }

    @Override
    public int getFieldCount() {
        return 0;
    }

    @Override
    public void clear() {
        for (int i2 = 0; i2 < this.mainInventory.length; ++i2) {
            this.mainInventory[i2] = null;
        }
        for (int j = 0; j < this.armorInventory.length; ++j) {
            this.armorInventory[j] = null;
        }
    }
}

