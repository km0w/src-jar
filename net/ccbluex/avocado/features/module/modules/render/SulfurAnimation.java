/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.module.modules.render.Animation;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.MathHelper;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/SulfurAnimation;", "Lnet/ccbluex/avocado/features/module/modules/render/Animation;", "<init>", "()V", "transform", "", "f1", "", "f", "clientPlayer", "Lnet/minecraft/client/entity/AbstractClientPlayer;", "Avocado"})
public final class SulfurAnimation
extends Animation {
    public SulfurAnimation() {
        super("Sulfur");
    }

    @Override
    public void transform(float f1, float f, @NotNull AbstractClientPlayer clientPlayer) {
        Intrinsics.checkNotNullParameter(clientPlayer, "clientPlayer");
        float c5 = MathHelper.sin(MathHelper.sqrt_float(f1) * (float)Math.PI);
        float c6 = MathHelper.cos(MathHelper.sqrt_float(f1) * (float)Math.PI);
        this.transformFirstPersonItem(f, 0.0f);
        GlStateManager.rotate(-c5 * 30.0f, c5 / 10.0f, c6 / 10.0f, 0.0f);
        GlStateManager.translate((double)c5 / 1.5, 0.2, 0.0);
        this.doBlockTransformations();
    }
}

