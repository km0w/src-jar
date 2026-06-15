/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render.shader;

import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.render.shader.ImageBackground;
import net.ccbluex.avocado.utils.render.shader.ShaderBackground;
import org.jetbrains.annotations.NotNull;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 */
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH$J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000f\u0010\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/avocado/utils/render/shader/Background;", "", "backgroundFile", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getBackgroundFile", "()Ljava/io/File;", "initBackground", "", "drawBackground", "width", "", "height", "Companion", "Lnet/ccbluex/avocado/utils/render/shader/ImageBackground;", "Lnet/ccbluex/avocado/utils/render/shader/ShaderBackground;", "Avocado"})
public abstract class Background {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final File backgroundFile;

    private Background(File backgroundFile) {
        this.backgroundFile = backgroundFile;
    }

    @NotNull
    public final File getBackgroundFile() {
        return this.backgroundFile;
    }

    protected abstract void initBackground();

    public abstract void drawBackground(int var1, int var2);

    public /* synthetic */ Background(File backgroundFile, DefaultConstructorMarker $constructor_marker) {
        this(backgroundFile);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/utils/render/shader/Background$Companion;", "", "<init>", "()V", "fromFile", "Lnet/ccbluex/avocado/utils/render/shader/Background;", "backgroundFile", "Ljava/io/File;", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Background fromFile(@NotNull File backgroundFile) {
            Object object;
            Intrinsics.checkNotNullParameter(backgroundFile, "backgroundFile");
            Object it = object = (switch (FilesKt.getExtension(backgroundFile)) {
                case "png" -> new ImageBackground(backgroundFile);
                case "shader", "frag", "glsl" -> new ShaderBackground(backgroundFile);
                default -> throw new IllegalArgumentException("Invalid background file extension");
            });
            boolean bl = false;
            ((Background)it).initBackground();
            return object;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

