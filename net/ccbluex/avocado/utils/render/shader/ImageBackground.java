/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render.shader;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.util.Locale;
import javax.imageio.ImageIO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.render.shader.Background;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0014J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/avocado/utils/render/shader/ImageBackground;", "Lnet/ccbluex/avocado/utils/render/shader/Background;", "backgroundFile", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "resourceLocation", "Lnet/minecraft/util/ResourceLocation;", "initBackground", "", "drawBackground", "width", "", "height", "Avocado"})
final class ImageBackground
extends Background {
    @NotNull
    private final ResourceLocation resourceLocation;

    public ImageBackground(@NotNull File backgroundFile) {
        Intrinsics.checkNotNullParameter(backgroundFile, "backgroundFile");
        super(backgroundFile, null);
        String string = "Avocado".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        this.resourceLocation = new ResourceLocation(string + "/background.png");
    }

    @Override
    protected void initBackground() {
        try {
            BufferedImage image = ImageIO.read(new FileInputStream(this.getBackgroundFile()));
            MinecraftInstance.mc.getTextureManager().loadTexture(this.resourceLocation, new DynamicTexture(image));
        }
        catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override
    public void drawBackground(int width, int height) {
        MinecraftInstance.mc.getTextureManager().bindTexture(this.resourceLocation);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        Gui.drawScaledCustomSizeModalRect(0, 0, 0.0f, 0.0f, width, height, width, height, width, height);
    }
}

