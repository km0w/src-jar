/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\u0002\b\u0005H\u0086\b\u00f8\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0006"}, d2={"drawWithTessellatorWorldRenderer", "", "drawAction", "Lkotlin/Function1;", "Lnet/minecraft/client/renderer/WorldRenderer;", "Lkotlin/ExtensionFunctionType;", "Avocado"})
public final class RenderExtensionsKt {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final void drawWithTessellatorWorldRenderer(@NotNull Function1<? super WorldRenderer, Unit> drawAction) {
        Intrinsics.checkNotNullParameter(drawAction, "drawAction");
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            drawAction.invoke(worldRenderer);
        }
        finally {
            InlineMarker.finallyStart(1);
            instance.draw();
            GlStateManager.resetColor();
            InlineMarker.finallyEnd(1);
        }
    }
}

