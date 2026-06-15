/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.utils.render.GlowUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J)\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0082\bJ6\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\b\u00a8\u0006\u001f"}, d2={"Lnet/ccbluex/avocado/utils/render/GlowUtils;", "", "<init>", "()V", "MAX_CACHE", "", "cache", "net/ccbluex/avocado/utils/render/GlowUtils$cache$1", "Lnet/ccbluex/avocado/utils/render/GlowUtils$cache$1;", "createKernel", "", "radius", "blur", "Ljava/awt/image/BufferedImage;", "image", "pack", "a", "", "r", "g", "b", "drawGlow", "", "x", "y", "width", "height", "blurRadius", "color", "Ljava/awt/Color;", "clearCache", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGlowUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlowUtils.kt\nnet/ccbluex/avocado/utils/render/GlowUtils\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n95#1,4:169\n95#1,4:173\n381#2,7:177\n1863#3,2:184\n*S KotlinDebug\n*F\n+ 1 GlowUtils.kt\nnet/ccbluex/avocado/utils/render/GlowUtils\n*L\n69#1:169,4\n84#1:173,4\n115#1:177,7\n165#1:184,2\n*E\n"})
public final class GlowUtils {
    @NotNull
    public static final GlowUtils INSTANCE = new GlowUtils();
    private static final int MAX_CACHE = 40;
    @NotNull
    private static final cache.1 cache = new LinkedHashMap<String, Integer>(){

        protected boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
            boolean bl;
            Intrinsics.checkNotNullParameter(eldest, "eldest");
            if (this.size() > 40) {
                GL11.glDeleteTextures(((Number)eldest.getValue()).intValue());
                bl = true;
            } else {
                bl = false;
            }
            return bl;
        }
    };

    private GlowUtils() {
    }

    private final float[] createKernel(int radius) {
        int r = RangesKt.coerceAtLeast(radius, 2);
        int size = r * 2 + 1;
        float[] kernel = new float[size];
        float sigma = (float)r / 3.0f;
        float sigma22 = 2.0f * sigma * sigma;
        float total = 0.0f;
        int i2 = -r;
        if (i2 <= r) {
            while (true) {
                float v;
                kernel[i2 + r] = v = (float)Math.exp((float)(-(i2 * i2)) / sigma22);
                total += v;
                if (i2 == r) break;
                ++i2;
            }
        }
        i2 = 0;
        int n = kernel.length;
        while (i2 < n) {
            int n2 = i2++;
            kernel[n2] = kernel[n2] / total;
        }
        return kernel;
    }

    private final BufferedImage blur(BufferedImage image, int radius) {
        int w = image.getWidth();
        int h = image.getHeight();
        float[] kernel = this.createKernel(radius);
        int r = radius;
        int[] src = new int[w * h];
        image.getRGB(0, 0, w, h, src, 0, w);
        int[] tmp = new int[w * h];
        int[] dst = new int[w * h];
        for (int y = 0; y < h; ++y) {
            int rowOff = y * w;
            for (int x = 0; x < w; ++x) {
                float a2 = 0.0f;
                float rv = 0.0f;
                float gv = 0.0f;
                float bv = 0.0f;
                int k = -r;
                if (k <= r) {
                    while (true) {
                        int px = RangesKt.coerceIn(x + k, 0, w - 1);
                        int rgb = src[rowOff + px];
                        float wt = kernel[k + r];
                        a2 += (float)(rgb >>> 24 & 0xFF) * wt;
                        rv += (float)(rgb >>> 16 & 0xFF) * wt;
                        gv += (float)(rgb >>> 8 & 0xFF) * wt;
                        bv += (float)(rgb & 0xFF) * wt;
                        if (k == r) break;
                        ++k;
                    }
                }
                GlowUtils this_$iv = this;
                boolean $i$f$pack = false;
                tmp[rowOff + x] = RangesKt.coerceIn((int)a2, 0, 255) << 24 | RangesKt.coerceIn((int)rv, 0, 255) << 16 | RangesKt.coerceIn((int)gv, 0, 255) << 8 | RangesKt.coerceIn((int)bv, 0, 255);
            }
        }
        for (int x = 0; x < w; ++x) {
            for (int y = 0; y < h; ++y) {
                float a3 = 0.0f;
                float rv = 0.0f;
                float gv = 0.0f;
                float bv = 0.0f;
                int k = -r;
                if (k <= r) {
                    while (true) {
                        int py = RangesKt.coerceIn(y + k, 0, h - 1);
                        int rgb = tmp[py * w + x];
                        float wt = kernel[k + r];
                        a3 += (float)(rgb >>> 24 & 0xFF) * wt;
                        rv += (float)(rgb >>> 16 & 0xFF) * wt;
                        gv += (float)(rgb >>> 8 & 0xFF) * wt;
                        bv += (float)(rgb & 0xFF) * wt;
                        if (k == r) break;
                        ++k;
                    }
                }
                GlowUtils this_$iv = this;
                boolean $i$f$pack = false;
                dst[y * w + x] = RangesKt.coerceIn((int)a3, 0, 255) << 24 | RangesKt.coerceIn((int)rv, 0, 255) << 16 | RangesKt.coerceIn((int)gv, 0, 255) << 8 | RangesKt.coerceIn((int)bv, 0, 255);
            }
        }
        BufferedImage output = new BufferedImage(w, h, 2);
        output.setRGB(0, 0, w, h, dst, 0, w);
        return output;
    }

    private final int pack(float a2, float r, float g, float b2) {
        boolean $i$f$pack = false;
        return RangesKt.coerceIn((int)a2, 0, 255) << 24 | RangesKt.coerceIn((int)r, 0, 255) << 16 | RangesKt.coerceIn((int)g, 0, 255) << 8 | RangesKt.coerceIn((int)b2, 0, 255);
    }

    public final void drawGlow(float x, float y, float width, float height, int blurRadius, @NotNull Color color) {
        Object object;
        Intrinsics.checkNotNullParameter(color, "color");
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        int radius = RangesKt.coerceIn(blurRadius, 4, 40);
        int texW = RangesKt.coerceAtLeast((int)(width + (float)(radius * 2)), 1);
        int texH = RangesKt.coerceAtLeast((int)(height + (float)(radius * 2)), 1);
        String key = texW + "x" + texH + "_r" + radius + "_" + color.getRGB();
        Map $this$getOrPut$iv = cache;
        boolean $i$f$getOrPut = false;
        Object value$iv = $this$getOrPut$iv.get(key);
        if (value$iv == null) {
            boolean bl = false;
            BufferedImage image = new BufferedImage(texW, texH, 2);
            Graphics2D g = image.createGraphics();
            g.setColor(color);
            g.fillRect(radius, radius, (int)width, (int)height);
            g.dispose();
            BufferedImage blurred = INSTANCE.blur(image, radius);
            int id = TextureUtil.glGenTextures();
            TextureUtil.uploadTextureImageAllocate(id, blurred, false, false);
            GlStateManager.bindTexture(id);
            GL11.glTexParameteri(3553, 10241, 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
            GL11.glTexParameteri(3553, 10242, 33071);
            GL11.glTexParameteri(3553, 10243, 33071);
            Integer answer$iv = id;
            $this$getOrPut$iv.put(key, answer$iv);
            object = answer$iv;
        } else {
            object = value$iv;
        }
        int texture = ((Number)object).intValue();
        GlStateManager.pushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(2884);
        GL11.glDisable(3008);
        GL11.glEnable(3553);
        GlStateManager.bindTexture(texture);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        float drawX = x - (float)radius;
        float drawY = y - (float)radius;
        GL11.glBegin(7);
        GL11.glTexCoord2f(0.0f, 0.0f);
        GL11.glVertex2f(drawX, drawY);
        GL11.glTexCoord2f(0.0f, 1.0f);
        GL11.glVertex2f(drawX, drawY + (float)texH);
        GL11.glTexCoord2f(1.0f, 1.0f);
        GL11.glVertex2f(drawX + (float)texW, drawY + (float)texH);
        GL11.glTexCoord2f(1.0f, 0.0f);
        GL11.glVertex2f(drawX + (float)texW, drawY);
        GL11.glEnd();
        GlStateManager.resetColor();
        GL11.glEnable(3008);
        GL11.glEnable(2884);
        GL11.glBlendFunc(770, 771);
        GlStateManager.popMatrix();
        GlStateManager.bindTexture(0);
    }

    public final void clearCache() {
        Collection<Integer> collection = cache.values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        Iterable $this$forEach$iv = collection;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Integer it = (Integer)element$iv;
            boolean bl = false;
            Intrinsics.checkNotNull(it);
            GL11.glDeleteTextures(it);
        }
        cache.clear();
    }
}

