/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 *  org.bukkit.plugin.Plugin
 */
package com.viaversion.viaversion.bukkit.listeners.v1_19_3to1_19_4;

import com.viaversion.viaversion.ViaVersionPlugin;
import com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.Protocol1_19_3To1_19_4;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.Plugin;

public final class ArmorToggleListener
extends ViaBukkitListener {
    public ArmorToggleListener(ViaVersionPlugin plugin) {
        super((Plugin)plugin, Protocol1_19_3To1_19_4.class);
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void itemUse(PlayerInteractEvent event2) {
        PlayerInventory inventory;
        ItemStack armor;
        Player player = event2.getPlayer();
        ItemStack item = event2.getItem();
        if (item == null || event2.getHand() == null) {
            return;
        }
        EquipmentSlot armorItemSlot = item.getType().getEquipmentSlot();
        if (armorItemSlot == EquipmentSlot.HAND || armorItemSlot == EquipmentSlot.OFF_HAND || item.getType().isBlock()) {
            return;
        }
        if (this.isOnPipe(player) && (armor = (inventory = player.getInventory()).getItem(armorItemSlot)) != null && armor.getType() != Material.AIR && !armor.equals((Object)item)) {
            inventory.setItem(event2.getHand(), inventory.getItem(event2.getHand()));
            inventory.setItem(armorItemSlot, armor);
        }
    }
}

