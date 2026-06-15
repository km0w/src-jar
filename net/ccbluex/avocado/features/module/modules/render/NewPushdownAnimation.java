/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.render.Animation;
import net.ccbluex.avocado.features.module.modules.render.Animations;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.MathHelper;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/NewPushdownAnimation;", "Lnet/ccbluex/avocado/features/module/modules/render/Animation;", "<init>", "()V", "transform", "", "f1", "", "f", "clientPlayer", "Lnet/minecraft/client/entity/AbstractClientPlayer;", "Avocado"})
public final class NewPushdownAnimation
extends Animation {
    public NewPushdownAnimation() {
        super("NewPushdown");
    }

    @Override
    public void transform(float f1, float f, @NotNull AbstractClientPlayer clientPlayer) {
        Intrinsics.checkNotNullParameter(clientPlayer, "clientPlayer");
        double x = (double)Animations.INSTANCE.getHandPosX() - 0.08;
        double y = (double)Animations.INSTANCE.getHandPosY() + 0.12;
        double z = Animations.INSTANCE.getHandPosZ();
        GlStateManager.translate(x, y, z);
        float var9 = MathHelper.sin(MathHelper.sqrt_float(f1) * (float)Math.PI);
        GlStateManager.translate(0.0, 0.0, 0.0);
        this.transformFirstPersonItem(f / 1.4f, 0.0f);
        GlStateManager.rotate(-var9 * 65.0f / 2.0f, var9 / 2.0f, 1.0f, 4.0f);
        GlStateManager.rotate(-var9 * 60.0f, 1.0f, var9 / 3.0f, -0.0f);
        this.doBlockTransformations();
        GlStateManager.scale(1.0, 1.0, 1.0);
    }
}

