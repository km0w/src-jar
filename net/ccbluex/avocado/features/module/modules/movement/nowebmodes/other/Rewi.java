/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement.nowebmodes.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.movement.nowebmodes.NoWebMode;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/other/Rewi;", "Lnet/ccbluex/avocado/features/module/modules/movement/nowebmodes/NoWebMode;", "<init>", "()V", "onUpdate", "", "Avocado"})
public final class Rewi
extends NoWebMode {
    @NotNull
    public static final Rewi INSTANCE = new Rewi();

    private Rewi() {
        super("Rewi");
    }

    @Override
    public void onUpdate() {
        if (!this.getMc().thePlayer.isInWeb) {
            return;
        }
        this.getMc().thePlayer.jumpMovementFactor = 0.42f;
        if (this.getMc().thePlayer.onGround) {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            PlayerExtensionKt.tryJump(entityPlayerSP);
        }
    }
}

