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
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/OldPushdownAnimation;", "Lnet/ccbluex/avocado/features/module/modules/render/Animation;", "<init>", "()V", "transform", "", "f1", "", "f", "clientPlayer", "Lnet/minecraft/client/entity/AbstractClientPlayer;", "Avocado"})
public final class OldPushdownAnimation
extends Animation {
    public OldPushdownAnimation() {
        super("OldPushdown");
    }

    @Override
    public void transform(float f1, float f, @NotNull AbstractClientPlayer clientPlayer) {
        Intrinsics.checkNotNullParameter(clientPlayer, "clientPlayer");
        GlStateManager.translate(0.56, -0.52, -0.5);
        GlStateManager.translate(0.0, -((double)f) * 0.3, 0.0);
        GlStateManager.rotate(45.5f, 0.0f, 1.0f, 0.0f);
        float var3 = MathHelper.sin(0.0f);
        float var4 = MathHelper.sin(0.0f);
        GlStateManager.rotate(var3 * -20.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(var4 * -20.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.rotate(var4 * -80.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.scale(0.32, 0.32, 0.32);
        float var15 = MathHelper.sin(MathHelper.sqrt_float(f1) * (float)Math.PI);
        GlStateManager.rotate(-var15 * (float)125 / 1.75f, 3.95f, 0.35f, 8.0f);
        GlStateManager.rotate(-var15 * (float)35, 0.0f, var15 / 100.0f, -10.0f);
        GlStateManager.translate(-1.0, 0.6, -0.0);
        GlStateManager.rotate(30.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.rotate(-80.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.rotate(60.0f, 0.0f, 1.0f, 0.0f);
        GL11.glTranslated(1.05, 0.35, 0.4);
        GL11.glTranslatef(-1.0f, 0.0f, 0.0f);
    }
}

