/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render.shader;

import java.io.File;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.render.shader.Background;
import net.ccbluex.avocado.utils.render.shader.Shader;
import net.ccbluex.avocado.utils.render.shader.shaders.BackgroundShader;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/avocado/utils/render/shader/ShaderBackground;", "Lnet/ccbluex/avocado/utils/render/shader/Background;", "backgroundFile", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "shaderInitialized", "", "shader", "Lnet/ccbluex/avocado/utils/render/shader/Shader;", "initializationLatch", "Ljava/util/concurrent/CountDownLatch;", "initBackground", "", "drawBackground", "width", "", "height", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Background.kt\nnet/ccbluex/avocado/utils/render/shader/ShaderBackground\n+ 2 RenderExtensions.kt\nnet/ccbluex/avocado/utils/render/RenderExtensionsKt\n*L\n1#1,103:1\n8#2,9:104\n*S KotlinDebug\n*F\n+ 1 Background.kt\nnet/ccbluex/avocado/utils/render/shader/ShaderBackground\n*L\n91#1:104,9\n*E\n"})
final class ShaderBackground
extends Background {
    private boolean shaderInitialized;
    private Shader shader;
    @NotNull
    private final CountDownLatch initializationLatch;

    public ShaderBackground(@NotNull File backgroundFile) {
        Intrinsics.checkNotNullParameter(backgroundFile, "backgroundFile");
        super(backgroundFile, null);
        this.initializationLatch = new CountDownLatch(1);
    }

    @Override
    protected void initBackground() {
        Object $this$initBackground_u24lambda_u240;
        Object object = this;
        try {
            $this$initBackground_u24lambda_u240 = object;
            boolean bl = false;
            ((ShaderBackground)$this$initBackground_u24lambda_u240).shader = new BackgroundShader(((Background)$this$initBackground_u24lambda_u240).getBackgroundFile());
            $this$initBackground_u24lambda_u240 = Result.constructor-impl(Unit.INSTANCE);
        }
        catch (Throwable bl) {
            $this$initBackground_u24lambda_u240 = Result.constructor-impl(ResultKt.createFailure(bl));
        }
        object = $this$initBackground_u24lambda_u240;
        Throwable throwable = Result.exceptionOrNull-impl(object);
        if (throwable != null) {
            Object it = $this$initBackground_u24lambda_u240 = throwable;
            boolean bl = false;
            ClientUtils.INSTANCE.getLOGGER().error("Failed to load background.", (Throwable)it);
        }
        if (Result.isSuccess-impl(object)) {
            Unit it = (Unit)object;
            boolean bl = false;
            this.initializationLatch.countDown();
            this.shaderInitialized = true;
            ClientUtils.INSTANCE.getLOGGER().info("Successfully loaded background.");
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void drawBackground(int width, int height) {
        if (!this.shaderInitialized) {
            try {
                this.initializationLatch.await();
            }
            catch (Exception e2) {
                ClientUtils.INSTANCE.getLOGGER().error(e2.getMessage());
                return;
            }
        }
        if (this.shaderInitialized) {
            Shader shader = this.shader;
            if (shader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shader");
                shader = null;
            }
            shader.startShader();
            boolean $i$f$drawWithTessellatorWorldRenderer = false;
            Tessellator instance$iv = Tessellator.getInstance();
            try {
                WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
                Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
                WorldRenderer $this$drawBackground_u24lambda_u243 = worldRenderer;
                boolean bl = false;
                $this$drawBackground_u24lambda_u243.begin(7, DefaultVertexFormats.POSITION);
                $this$drawBackground_u24lambda_u243.pos(0.0, height, 0.0).endVertex();
                $this$drawBackground_u24lambda_u243.pos(width, height, 0.0).endVertex();
                $this$drawBackground_u24lambda_u243.pos(width, 0.0, 0.0).endVertex();
                $this$drawBackground_u24lambda_u243.pos(0.0, 0.0, 0.0).endVertex();
            }
            finally {
                instance$iv.draw();
                GlStateManager.resetColor();
            }
            Shader shader2 = this.shader;
            if (shader2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shader");
                shader2 = null;
            }
            shader2.stopShader();
        }
    }
}

