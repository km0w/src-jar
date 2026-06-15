/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import javax.imageio.ImageIO;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.io.BufferExtensionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.Display;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002R%\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00078FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/utils/render/IconUtils;", "", "<init>", "()V", "initLwjglIcon", "", "favicon", "", "Ljava/nio/ByteBuffer;", "getFavicon", "()[Ljava/nio/ByteBuffer;", "favicon$delegate", "Lkotlin/Lazy;", "readImageToBuffer", "imageStream", "Ljava/io/InputStream;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nIconUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconUtils.kt\nnet/ccbluex/avocado/utils/render/IconUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
public final class IconUtils {
    @NotNull
    public static final IconUtils INSTANCE = new IconUtils();
    @NotNull
    private static final Lazy favicon$delegate = LazyKt.lazy(IconUtils::favicon_delegate$lambda$3);

    private IconUtils() {
    }

    @JvmStatic
    public static final boolean initLwjglIcon() {
        ByteBuffer[] byteBufferArray = INSTANCE.getFavicon();
        if (byteBufferArray != null) {
            ByteBuffer[] it = byteBufferArray;
            boolean bl = false;
            Display.setIcon(it);
            return true;
        }
        return false;
    }

    @Nullable
    public final ByteBuffer[] getFavicon() {
        Lazy lazy = favicon$delegate;
        return (ByteBuffer[])lazy.getValue();
    }

    private final ByteBuffer readImageToBuffer(InputStream imageStream) throws IOException {
        Object object;
        block4: {
            block3: {
                object = imageStream;
                if (object == null) break block3;
                InputStream p0 = object;
                boolean $i$f$readImageToBuffer$stub_for_inlining = false;
                boolean bl = false;
                BufferedImage bufferedImage = ImageIO.read(p0);
                object = bufferedImage;
                if (bufferedImage != null) break block4;
            }
            return null;
        }
        Object bufferedImage = object;
        int[] rgb = ((BufferedImage)bufferedImage).getRGB(0, 0, ((BufferedImage)bufferedImage).getWidth(), ((BufferedImage)bufferedImage).getHeight(), null, 0, ((BufferedImage)bufferedImage).getWidth());
        ByteBuffer byteBuffer = ByteBuffer.allocate(4 * rgb.length);
        for (int i2 : rgb) {
            byteBuffer.putInt(i2 << 8 | i2 >>> 24 & 0xFF);
        }
        Intrinsics.checkNotNull(byteBuffer);
        BufferExtensionsKt.flipSafely(byteBuffer);
        return byteBuffer;
    }

    private static final ByteBuffer[] favicon_delegate$lambda$3() {
        Object object;
        block2: {
            Object object2;
            object = IconUtils.class;
            try {
                Class<IconUtils> $this$favicon_delegate_u24lambda_u243_u24lambda_u241 = object;
                boolean bl = false;
                String string = "Avocado".toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                String name = string;
                ByteBuffer[] byteBufferArray = new ByteBuffer[]{INSTANCE.readImageToBuffer($this$favicon_delegate_u24lambda_u243_u24lambda_u241.getResourceAsStream("/assets/minecraft/" + name + "/icon_16x16.png")), INSTANCE.readImageToBuffer($this$favicon_delegate_u24lambda_u243_u24lambda_u241.getResourceAsStream("/assets/minecraft/" + name + "/icon_32x32.png")), INSTANCE.readImageToBuffer($this$favicon_delegate_u24lambda_u243_u24lambda_u241.getResourceAsStream("/assets/minecraft/" + name + "/icon_64x64.png"))};
                object2 = Result.constructor-impl(byteBufferArray);
            }
            catch (Throwable bl) {
                object2 = Result.constructor-impl(ResultKt.createFailure(bl));
            }
            object = object2;
            Throwable throwable = Result.exceptionOrNull-impl(object);
            if (throwable == null) break block2;
            Object it = object2 = throwable;
            boolean bl = false;
            ClientUtils.INSTANCE.getLOGGER().warn("Failed to load icons", (Throwable)it);
        }
        return (ByteBuffer[])(Result.isFailure-impl(object) ? null : object);
    }
}

