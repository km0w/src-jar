/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render.shader.shaders;

import kotlin.Metadata;
import net.ccbluex.avocado.utils.render.shader.FramebufferShader;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL20;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016\u00a8\u0006\u0007"}, d2={"Lnet/ccbluex/avocado/utils/render/shader/shaders/GlowShader;", "Lnet/ccbluex/avocado/utils/render/shader/FramebufferShader;", "<init>", "()V", "setupUniforms", "", "updateUniforms", "Avocado"})
public final class GlowShader
extends FramebufferShader {
    @NotNull
    public static final GlowShader INSTANCE = new GlowShader();

    private GlowShader() {
        super("glow.frag");
    }

    @Override
    public void setupUniforms() {
        this.setupUniform("texture");
        this.setupUniform("texelSize");
        this.setupUniform("color");
        this.setupUniform("fade");
        this.setupUniform("radius");
        this.setupUniform("targetAlpha");
    }

    @Override
    public void updateUniforms() {
        GL20.glUniform1i(this.getUniform("texture"), 0);
        GL20.glUniform2f(this.getUniform("texelSize"), 1.0f / (float)this.getMc().displayWidth * this.getRenderScale(), 1.0f / (float)this.getMc().displayHeight * this.getRenderScale());
        GL20.glUniform3f(this.getUniform("color"), this.getRed(), this.getGreen(), this.getBlue());
        GL20.glUniform1f(this.getUniform("fade"), this.getFade());
        GL20.glUniform1i(this.getUniform("radius"), this.getRadius());
        GL20.glUniform1f(this.getUniform("targetAlpha"), this.getTargetAlpha());
    }
}

