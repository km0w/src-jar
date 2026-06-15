/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.movement;

import kotlin.Metadata;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\n\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/utils/movement/BPSUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "lastPosX", "", "lastPosZ", "lastTimestamp", "", "getBPS", "Avocado"})
public final class BPSUtils
implements MinecraftInstance,
Listenable {
    @NotNull
    public static final BPSUtils INSTANCE = new BPSUtils();
    private static double lastPosX;
    private static double lastPosZ;
    private static long lastTimestamp;

    private BPSUtils() {
    }

    public final double getBPS() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return 0.0;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.ticksExisted < 1 || this.getMc().theWorld == null) {
            return 0.0;
        }
        long currentTime = System.currentTimeMillis();
        long deltaTime = currentTime - lastTimestamp;
        double deltaX = player.posX - lastPosX;
        double deltaZ = player.posZ - lastPosZ;
        double distance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
        if (deltaTime <= 0L || distance <= 0.0) {
            return 0.0;
        }
        double bps = distance * ((double)1000 / (double)deltaTime);
        lastPosX = player.posX;
        lastPosZ = player.posZ;
        lastTimestamp = currentTime;
        return bps;
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Override
    public boolean handleEvents() {
        return Listenable.DefaultImpls.handleEvents(this);
    }

    @Override
    @NotNull
    public Listenable[] getSubListeners() {
        return Listenable.DefaultImpls.getSubListeners(this);
    }

    @Override
    @Nullable
    public Listenable getParent() {
        return Listenable.DefaultImpls.getParent(this);
    }
}

