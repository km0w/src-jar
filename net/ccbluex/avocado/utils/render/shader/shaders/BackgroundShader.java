/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render.shader.shaders;

import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.shader.Shader;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL20;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\t\b\u0016\u00a2\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/utils/render/shader/shaders/BackgroundShader;", "Lnet/ccbluex/avocado/utils/render/shader/Shader;", "<init>", "()V", "fragmentShader", "Ljava/io/File;", "(Ljava/io/File;)V", "time", "", "setupUniforms", "", "updateUniforms", "Companion", "Avocado"})
public final class BackgroundShader
extends Shader {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private float time;
    @NotNull
    private static final BackgroundShader BACKGROUND_SHADER = new BackgroundShader();

    public BackgroundShader() {
        super("background.frag");
    }

    public BackgroundShader(@NotNull File fragmentShader) throws IOException {
        Intrinsics.checkNotNullParameter(fragmentShader, "fragmentShader");
        super(fragmentShader);
    }

    @Override
    public void setupUniforms() {
        this.setupUniform("iResolution");
        this.setupUniform("iTime");
    }

    @Override
    public void updateUniforms() {
        int timeID;
        int resolutionID = this.getUniform("iResolution");
        if (resolutionID > -1) {
            GL20.glUniform2f(resolutionID, Display.getWidth(), Display.getHeight());
        }
        if ((timeID = this.getUniform("iTime")) > -1) {
            GL20.glUniform1f(timeID, this.time);
        }
        this.time += 0.002f * (float)RenderUtils.INSTANCE.getDeltaTime();
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/utils/render/shader/shaders/BackgroundShader$Companion;", "", "<init>", "()V", "BACKGROUND_SHADER", "Lnet/ccbluex/avocado/utils/render/shader/shaders/BackgroundShader;", "getBACKGROUND_SHADER", "()Lnet/ccbluex/avocado/utils/render/shader/shaders/BackgroundShader;", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final BackgroundShader getBACKGROUND_SHADER() {
            return BACKGROUND_SHADER;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

