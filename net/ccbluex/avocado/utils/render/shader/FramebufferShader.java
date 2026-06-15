/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render.shader;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.ccbluex.avocado.utils.render.shader.Shader;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 12\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007J&\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0007J\u0018\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\u001e\u001a\u00020\u0007J\u000e\u0010/\u001a\u00020'2\u0006\u00100\u001a\u00020-R\u001a\u0010\u0006\u001a\u00020\u0007X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0007X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\u00020\u0016X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u0007X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000bR\u001a\u0010!\u001a\u00020\u0007X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR\u000e\u0010$\u001a\u00020%X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2={"Lnet/ccbluex/avocado/utils/render/shader/FramebufferShader;", "Lnet/ccbluex/avocado/utils/render/shader/Shader;", "fragmentShader", "", "<init>", "(Ljava/lang/String;)V", "red", "", "getRed", "()F", "setRed", "(F)V", "green", "getGreen", "setGreen", "blue", "getBlue", "setBlue", "alpha", "getAlpha", "setAlpha", "radius", "", "getRadius", "()I", "setRadius", "(I)V", "fade", "getFade", "setFade", "renderScale", "getRenderScale", "setRenderScale", "targetAlpha", "getTargetAlpha", "setTargetAlpha", "entityShadows", "", "startDraw", "", "partialTicks", "stopDraw", "color", "Ljava/awt/Color;", "setupFrameBuffer", "Lnet/minecraft/client/shader/Framebuffer;", "frameBuffer", "drawFramebuffer", "framebuffer", "Companion", "Avocado"})
public abstract class FramebufferShader
extends Shader {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private float red;
    private float green;
    private float blue;
    private float alpha;
    private int radius;
    private int fade;
    private float renderScale;
    private float targetAlpha;
    private boolean entityShadows;
    @Nullable
    private static Framebuffer framebuffer;

    public FramebufferShader(@NotNull String fragmentShader) {
        Intrinsics.checkNotNullParameter(fragmentShader, "fragmentShader");
        super(fragmentShader);
        this.red = 1.0f;
        this.green = 1.0f;
        this.blue = 1.0f;
        this.alpha = 1.0f;
        this.radius = 5;
        this.fade = 10;
        this.renderScale = 1.0f;
    }

    protected final float getRed() {
        return this.red;
    }

    protected final void setRed(float f) {
        this.red = f;
    }

    protected final float getGreen() {
        return this.green;
    }

    protected final void setGreen(float f) {
        this.green = f;
    }

    protected final float getBlue() {
        return this.blue;
    }

    protected final void setBlue(float f) {
        this.blue = f;
    }

    protected final float getAlpha() {
        return this.alpha;
    }

    protected final void setAlpha(float f) {
        this.alpha = f;
    }

    protected final int getRadius() {
        return this.radius;
    }

    protected final void setRadius(int n) {
        this.radius = n;
    }

    protected final int getFade() {
        return this.fade;
    }

    protected final void setFade(int n) {
        this.fade = n;
    }

    protected final float getRenderScale() {
        return this.renderScale;
    }

    protected final void setRenderScale(float f) {
        this.renderScale = f;
    }

    protected final float getTargetAlpha() {
        return this.targetAlpha;
    }

    protected final void setTargetAlpha(float f) {
        this.targetAlpha = f;
    }

    public final void startDraw(float partialTicks, float renderScale) {
        this.renderScale = renderScale;
        GlStateManager.pushMatrix();
        GlStateManager.enableAlpha();
        GlStateManager.pushAttrib();
        Framebuffer framebuffer = FramebufferShader.framebuffer = this.setupFrameBuffer(FramebufferShader.framebuffer, renderScale);
        Intrinsics.checkNotNull(framebuffer);
        framebuffer.framebufferClear();
        Framebuffer framebuffer2 = FramebufferShader.framebuffer;
        Intrinsics.checkNotNull(framebuffer2);
        framebuffer2.bindFramebuffer(true);
        this.entityShadows = this.getMc().gameSettings.entityShadows;
        this.getMc().gameSettings.entityShadows = false;
        this.getMc().entityRenderer.setupCameraTransform(partialTicks, 0);
    }

    public final void stopDraw(@NotNull Color color, int radius, int fade, float targetAlpha) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.getMc().gameSettings.entityShadows = this.entityShadows;
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        this.getMc().getFramebuffer().bindFramebuffer(true);
        this.red = (float)color.getRed() / 255.0f;
        this.green = (float)color.getGreen() / 255.0f;
        this.blue = (float)color.getBlue() / 255.0f;
        this.alpha = (float)color.getAlpha() / 255.0f;
        this.radius = radius;
        this.fade = fade;
        this.targetAlpha = targetAlpha;
        this.getMc().entityRenderer.disableLightmap();
        RenderHelper.disableStandardItemLighting();
        this.startShader();
        this.getMc().entityRenderer.setupOverlayRendering();
        Framebuffer framebuffer = FramebufferShader.framebuffer;
        Intrinsics.checkNotNull(framebuffer);
        this.drawFramebuffer(framebuffer);
        this.stopShader();
        this.getMc().entityRenderer.disableLightmap();
        GlStateManager.popMatrix();
        GlStateManager.popAttrib();
    }

    @NotNull
    public final Framebuffer setupFrameBuffer(@Nullable Framebuffer frameBuffer, float renderScale) {
        block0: {
            Framebuffer framebuffer = frameBuffer;
            if (framebuffer == null) break block0;
            framebuffer.deleteFramebuffer();
        }
        return new Framebuffer(MathKt.roundToInt((float)this.getMc().displayWidth * renderScale), MathKt.roundToInt((float)this.getMc().displayHeight * renderScale), true);
    }

    public final void drawFramebuffer(@NotNull Framebuffer framebuffer) {
        Intrinsics.checkNotNullParameter(framebuffer, "framebuffer");
        ScaledResolution scaledResolution = new ScaledResolution(this.getMc());
        double scaledWidth = scaledResolution.getScaledWidth_double();
        double scaledHeight = scaledResolution.getScaledHeight_double();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer buffer = tessellator.getWorldRenderer();
        GL11.glBindTexture(3553, framebuffer.framebufferTexture);
        buffer.begin(7, DefaultVertexFormats.POSITION_TEX);
        buffer.pos(0.0, 0.0, 1.0).tex(0.0, 1.0).endVertex();
        buffer.pos(0.0, scaledHeight, 1.0).tex(0.0, 0.0).endVertex();
        buffer.pos(scaledWidth, scaledHeight, 1.0).tex(1.0, 0.0).endVertex();
        buffer.pos(scaledWidth, 0.0, 0.0).tex(1.0, 1.0).endVertex();
        tessellator.draw();
        GL20.glUseProgram(0);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/utils/render/shader/FramebufferShader$Companion;", "", "<init>", "()V", "framebuffer", "Lnet/minecraft/client/shader/Framebuffer;", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

