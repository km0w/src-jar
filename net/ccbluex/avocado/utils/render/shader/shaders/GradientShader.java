/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render.shader.shaders;

import java.io.Closeable;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.render.shader.Shader;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL20;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020'H\u0016J\b\u0010*\u001a\u00020'H\u0016J\b\u0010+\u001a\u00020'H\u0016J>\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2\f\u00100\u001a\b\u0012\u0004\u0012\u00020 012\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0007R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$\u00a8\u00062"}, d2={"Lnet/ccbluex/avocado/utils/render/shader/shaders/GradientShader;", "Lnet/ccbluex/avocado/utils/render/shader/Shader;", "Ljava/io/Closeable;", "<init>", "()V", "value", "", "isInUse", "()Z", "strengthX", "", "getStrengthX", "()F", "setStrengthX", "(F)V", "strengthY", "getStrengthY", "setStrengthY", "offset", "getOffset", "setOffset", "speed", "getSpeed", "setSpeed", "maxColors", "", "getMaxColors", "()I", "setMaxColors", "(I)V", "colors", "", "", "getColors", "()[[F", "setColors", "([[F)V", "[[F", "setupUniforms", "", "updateUniforms", "startShader", "stopShader", "close", "begin", "enable", "x", "y", "gradient", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGradientShader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GradientShader.kt\nnet/ccbluex/avocado/utils/render/shader/shaders/GradientShader\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,86:1\n37#2,2:87\n*S KotlinDebug\n*F\n+ 1 GradientShader.kt\nnet/ccbluex/avocado/utils/render/shader/shaders/GradientShader\n*L\n77#1:87,2\n*E\n"})
public final class GradientShader
extends Shader
implements Closeable {
    @NotNull
    public static final GradientShader INSTANCE = new GradientShader();
    private static boolean isInUse;
    private static float strengthX;
    private static float strengthY;
    private static float offset;
    private static float speed;
    private static int maxColors;
    @NotNull
    private static float[][] colors;

    private GradientShader() {
        super("gradient_shader.frag");
    }

    public final boolean isInUse() {
        return isInUse;
    }

    public final float getStrengthX() {
        return strengthX;
    }

    public final void setStrengthX(float f) {
        strengthX = f;
    }

    public final float getStrengthY() {
        return strengthY;
    }

    public final void setStrengthY(float f) {
        strengthY = f;
    }

    public final float getOffset() {
        return offset;
    }

    public final void setOffset(float f) {
        offset = f;
    }

    public final float getSpeed() {
        return speed;
    }

    public final void setSpeed(float f) {
        speed = f;
    }

    public final int getMaxColors() {
        return maxColors;
    }

    public final void setMaxColors(int n) {
        maxColors = n;
    }

    @NotNull
    public final float[][] getColors() {
        return colors;
    }

    public final void setColors(@NotNull float[][] fArray) {
        Intrinsics.checkNotNullParameter(fArray, "<set-?>");
        colors = fArray;
    }

    @Override
    public void setupUniforms() {
        this.setupUniform("offset");
        this.setupUniform("strength");
        this.setupUniform("speed");
        this.setupUniform("maxColors");
        for (int i2 = 0; i2 < 9; ++i2) {
            try {
                this.setupUniform("colors[" + i2 + "]");
                continue;
            }
            catch (Exception e2) {
                ClientUtils.INSTANCE.getLOGGER().error(this.getClass().getName() + " setup uniforms error.", (Throwable)e2);
            }
        }
    }

    @Override
    public void updateUniforms() {
        GL20.glUniform2f(this.getUniform("strength"), strengthX, strengthY);
        GL20.glUniform1f(this.getUniform("offset"), offset);
        GL20.glUniform1f(this.getUniform("speed"), speed);
        GL20.glUniform1i(this.getUniform("maxColors"), maxColors);
        int n = maxColors;
        for (int i2 = 0; i2 < n; ++i2) {
            try {
                GL20.glUniform4f(this.getUniform("colors[" + i2 + "]"), colors[i2][0], colors[i2][1], colors[i2][2], colors[i2][3]);
                continue;
            }
            catch (Exception e2) {
                ClientUtils.INSTANCE.getLOGGER().error(this.getClass().getName() + " update uniforms error.", (Throwable)e2);
            }
        }
    }

    @Override
    public void startShader() {
        super.startShader();
        isInUse = true;
    }

    @Override
    public void stopShader() {
        super.stopShader();
        isInUse = false;
    }

    @Override
    public void close() {
        if (isInUse) {
            this.stopShader();
        }
    }

    @JvmStatic
    @NotNull
    public static final GradientShader begin(boolean enable, float x, float y, @NotNull List<float[]> gradient, float speed, float offset) {
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        if (enable) {
            strengthX = x;
            strengthY = y;
            maxColors = gradient.size();
            Collection $this$toTypedArray$iv = gradient;
            boolean $i$f$toTypedArray = false;
            Collection thisCollection$iv = $this$toTypedArray$iv;
            colors = (float[][])thisCollection$iv.toArray((T[])new float[0][]);
            GradientShader.speed = speed;
            GradientShader.offset = offset;
            INSTANCE.startShader();
        }
        return INSTANCE;
    }

    static {
        speed = 1.0f;
        maxColors = 4;
        int n = 0;
        int n2 = maxColors;
        float[][] fArrayArray = new float[n2][];
        while (n < n2) {
            int n3 = n++;
            float[] fArray = new float[]{0.0f, 0.0f, 0.0f, 1.0f};
            fArrayArray[n3] = fArray;
        }
        colors = fArrayArray;
    }
}

