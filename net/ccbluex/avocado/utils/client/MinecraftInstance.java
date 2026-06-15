/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2={"Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "", "mc", "Lnet/minecraft/client/Minecraft;", "getMc", "()Lnet/minecraft/client/Minecraft;", "Companion", "Avocado"})
public interface MinecraftInstance {
    @NotNull
    public static final Companion Companion = net.ccbluex.avocado.utils.client.MinecraftInstance$Companion.$$INSTANCE;
    @JvmField
    @NotNull
    public static final Minecraft mc;

    @NotNull
    public Minecraft getMc();

    static {
        Minecraft minecraft = Minecraft.getMinecraft();
        Intrinsics.checkNotNullExpressionValue(minecraft, "getMinecraft(...)");
        mc = minecraft;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0001\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/utils/client/MinecraftInstance$Companion;", "", "<init>", "()V", "mc", "Lnet/minecraft/client/Minecraft;", "Avocado"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;

        private Companion() {
        }

        static {
            $$INSTANCE = new Companion();
        }
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @NotNull
        public static Minecraft getMc(@NotNull MinecraftInstance $this) {
            return mc;
        }
    }
}

