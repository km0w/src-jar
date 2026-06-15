/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.simulation;

import net.ccbluex.avocado.utils.simulation.SimulatedPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.world.World;
import org.apache.commons.lang3.tuple.Pair;

public class SimulatedPlayerJavaExtensions {
    public Pair<Double, Double> checkForCollision(SimulatedPlayer simPlayer, double velocityX, double velocityZ) {
        EntityPlayerSP player = Minecraft.getMinecraft().thePlayer;
        World worldObj = player.worldObj;
        double d3 = velocityX;
        double d5 = velocityZ;
        double d6 = 0.05;
        while (velocityX != 0.0 && worldObj.getCollidingBoundingBoxes(player, simPlayer.getBox().offset(velocityX, -1.0, 0.0)).isEmpty()) {
            velocityX = velocityX < d6 && velocityX >= -d6 ? 0.0 : (velocityX > 0.0 ? (velocityX -= d6) : (velocityX += d6));
            d3 = velocityX;
        }
        while (velocityZ != 0.0 && worldObj.getCollidingBoundingBoxes(player, simPlayer.getBox().offset(0.0, -1.0, velocityZ)).isEmpty()) {
            velocityZ = velocityZ < d6 && velocityZ >= -d6 ? 0.0 : (velocityZ > 0.0 ? (velocityZ -= d6) : (velocityZ += d6));
            d5 = velocityZ;
        }
        while (velocityX != 0.0 && velocityZ != 0.0 && worldObj.getCollidingBoundingBoxes(player, simPlayer.getBox().offset(velocityX, -1.0, velocityZ)).isEmpty()) {
            velocityX = velocityX < d6 && velocityX >= -d6 ? 0.0 : (velocityX > 0.0 ? (velocityX -= d6) : (velocityX += d6));
            d3 = velocityX;
            velocityZ = velocityZ < d6 && velocityZ >= -d6 ? 0.0 : (velocityZ > 0.0 ? (velocityZ -= d6) : (velocityZ += d6));
            d5 = velocityZ;
        }
        return Pair.of(d3, d5);
    }
}

