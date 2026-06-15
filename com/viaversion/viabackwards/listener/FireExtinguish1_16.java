/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.plugin.Plugin
 */
package com.viaversion.viabackwards.listener;

import com.viaversion.viabackwards.BukkitPlugin;
import com.viaversion.viabackwards.protocol.v1_16to1_15_2.Protocol1_16To1_15_2;
import com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.plugin.Plugin;

public class FireExtinguish1_16
extends ViaBukkitListener {
    public FireExtinguish1_16(BukkitPlugin plugin) {
        super((Plugin)plugin, Protocol1_16To1_15_2.class);
    }

    @EventHandler(priority=EventPriority.HIGHEST, ignoreCancelled=true)
    public void onFireExtinguish(PlayerInteractEvent event2) {
        if (event2.getAction() != Action.LEFT_CLICK_BLOCK) {
            return;
        }
        Block block = event2.getClickedBlock();
        if (block == null) {
            return;
        }
        Player player = event2.getPlayer();
        if (!this.isOnPipe(player)) {
            return;
        }
        Block relative = block.getRelative(event2.getBlockFace());
        if (relative.getType() == Material.FIRE) {
            event2.setCancelled(true);
            relative.setType(Material.AIR);
        }
    }
}

