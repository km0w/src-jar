/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.event.player.PlayerInventorySlotChangeEvent
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 */
package com.viaversion.viaversion.bukkit.listeners.v1_20_5to1_21;

import com.viaversion.viaversion.ViaVersionPlugin;
import com.viaversion.viaversion.bukkit.listeners.v1_20_5to1_21.PlayerChangeItemListener;
import io.papermc.paper.event.player.PlayerInventorySlotChangeEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

public final class PaperPlayerChangeItemListener
extends PlayerChangeItemListener {
    public PaperPlayerChangeItemListener(ViaVersionPlugin plugin) {
        super(plugin);
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onPlayerInventorySlotChangedEvent(PlayerInventorySlotChangeEvent event2) {
        Player player = event2.getPlayer();
        ItemStack item = event2.getNewItemStack();
        PlayerInventory inventory = player.getInventory();
        int slot = event2.getSlot();
        if (slot == inventory.getHeldItemSlot()) {
            this.sendAttributeUpdate(player, item, PlayerChangeItemListener.Slot.HAND);
        } else if (slot == 36) {
            this.sendAttributeUpdate(player, item, PlayerChangeItemListener.Slot.BOOTS);
        } else if (slot == 37) {
            this.sendAttributeUpdate(player, item, PlayerChangeItemListener.Slot.LEGGINGS);
        } else if (slot == 39) {
            this.sendAttributeUpdate(player, item, PlayerChangeItemListener.Slot.HELMET);
        }
    }
}

