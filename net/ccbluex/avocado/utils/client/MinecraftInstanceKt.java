/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a\n\u0010\u0007\u001a\u00020\u0004*\u00020\b\u00a8\u0006\t"}, d2={"playSound", "", "Lnet/minecraft/client/Minecraft;", "resourceLocation", "Lnet/minecraft/util/ResourceLocation;", "pitch", "", "asResourceLocation", "", "Avocado"})
public final class MinecraftInstanceKt {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final void playSound(@NotNull Minecraft $this$playSound, @NotNull ResourceLocation resourceLocation, float pitch) {
        Intrinsics.checkNotNullParameter($this$playSound, "<this>");
        Intrinsics.checkNotNullParameter(resourceLocation, "resourceLocation");
        SoundHandler soundHandler = $this$playSound.getSoundHandler();
        Intrinsics.checkNotNullExpressionValue(soundHandler, "getSoundHandler(...)");
        SoundHandler soundHandler2 = soundHandler;
        synchronized (soundHandler2) {
            boolean bl = false;
            $this$playSound.getSoundHandler().playSound(PositionedSoundRecord.create(resourceLocation, pitch));
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void playSound$default(Minecraft minecraft, ResourceLocation resourceLocation, float f, int n, Object object) {
        if ((n & 2) != 0) {
            f = 1.0f;
        }
        MinecraftInstanceKt.playSound(minecraft, resourceLocation, f);
    }

    @NotNull
    public static final ResourceLocation asResourceLocation(@NotNull String $this$asResourceLocation) {
        Intrinsics.checkNotNullParameter($this$asResourceLocation, "<this>");
        return new ResourceLocation($this$asResourceLocation);
    }
}

