/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player.nofallmodes;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.StepEvent;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\tH\u0016J\b\u0010\u0019\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\tH\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016J\b\u0010\u001c\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u001d"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/nofallmodes/NoFallMode;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "modeName", "", "<init>", "(Ljava/lang/String;)V", "getModeName", "()Ljava/lang/String;", "onMove", "", "event", "Lnet/ccbluex/avocado/event/MoveEvent;", "onPacket", "Lnet/ccbluex/avocado/event/PacketEvent;", "onRender3D", "Lnet/ccbluex/avocado/event/Render3DEvent;", "onBB", "Lnet/ccbluex/avocado/event/BlockBBEvent;", "onJump", "Lnet/ccbluex/avocado/event/JumpEvent;", "onStep", "Lnet/ccbluex/avocado/event/StepEvent;", "onMotion", "Lnet/ccbluex/avocado/event/MotionEvent;", "onUpdate", "onTick", "onRotationUpdate", "onEnable", "onDisable", "Avocado"})
public class NoFallMode
implements MinecraftInstance {
    @NotNull
    private final String modeName;

    public NoFallMode(@NotNull String modeName) {
        Intrinsics.checkNotNullParameter(modeName, "modeName");
        this.modeName = modeName;
    }

    @NotNull
    public final String getModeName() {
        return this.modeName;
    }

    public void onMove(@NotNull MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
    }

    public void onPacket(@NotNull PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
    }

    public void onRender3D(@NotNull Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
    }

    public void onBB(@NotNull BlockBBEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
    }

    public void onJump(@NotNull JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
    }

    public void onStep(@NotNull StepEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
    }

    public void onMotion(@NotNull MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
    }

    public void onUpdate() {
    }

    public void onTick() {
    }

    public void onRotationUpdate() {
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }
}

