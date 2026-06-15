/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.font;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.kotlin.LruCache;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u0000 02\u00020\u0001:\u0003012B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ&\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0013J\u0006\u0010%\u001a\u00020\u001eJ\b\u0010&\u001a\u00020\u001eH\u0004J \u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020)2\u0006\u0010\"\u001a\u00020)H\u0002J\u0018\u0010*\u001a\u00020\u001e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020\u001eH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0010R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\u00a8\u00063"}, d2={"Lnet/ccbluex/avocado/ui/font/AWTFontRenderer;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "font", "Ljava/awt/Font;", "startChar", "", "stopChar", "loadingScreen", "", "<init>", "(Ljava/awt/Font;IIZ)V", "getFont", "()Ljava/awt/Font;", "charLocations", "", "Lnet/ccbluex/avocado/ui/font/AWTFontRenderer$CharLocation;", "[Lnet/ccbluex/avocado/ui/font/AWTFontRenderer$CharLocation;", "cachedStringFonts", "Lnet/ccbluex/avocado/utils/kotlin/LruCache;", "", "Lnet/ccbluex/avocado/ui/font/AWTFontRenderer$CachedFont;", "cachedStringWidths", "textureID", "textureWidth", "textureHeight", "fontHeight", "height", "getHeight", "()I", "drawString", "", "text", "x", "", "y", "color", "getStringWidth", "dispose", "finalize", "drawChar", "loc", "", "renderBitmap", "drawCharToImage", "Ljava/awt/image/BufferedImage;", "c", "", "collectGarbage", "Companion", "CharLocation", "CachedFont", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAWTFontRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,380:1\n381#2,7:381\n1863#3,2:388\n22#4,7:390\n*S KotlinDebug\n*F\n+ 1 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer\n*L\n220#1:381,7\n68#1:388,2\n66#1:390,7\n*E\n"})
public final class AWTFontRenderer
implements MinecraftInstance {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Font font;
    private final boolean loadingScreen;
    @NotNull
    private final CharLocation[] charLocations;
    @NotNull
    private final LruCache<String, CachedFont> cachedStringFonts;
    @NotNull
    private final LruCache<String, Integer> cachedStringWidths;
    private int textureID;
    private int textureWidth;
    private int textureHeight;
    private int fontHeight;
    private static boolean assumeNonVolatile;
    @NotNull
    private static final List<AWTFontRenderer> activeFontRenderers;
    private static final int GC_TICKS = 600;
    private static final long CACHED_FONT_REMOVAL_TIME = 30000L;
    private static final int MAX_CACHED_STRINGS = 255;
    private static int gcTicks;
    @NotNull
    private static final Unit onRender2D;

    public AWTFontRenderer(@NotNull Font font, int startChar, int stopChar, boolean loadingScreen) {
        Intrinsics.checkNotNullParameter(font, "font");
        this.font = font;
        this.loadingScreen = loadingScreen;
        this.charLocations = new CharLocation[stopChar];
        this.cachedStringFonts = new LruCache(255);
        this.cachedStringWidths = new LruCache(255);
        this.textureID = -1;
        this.fontHeight = -1;
        this.renderBitmap(startChar, stopChar);
        ((Collection)activeFontRenderers).add(this);
    }

    public /* synthetic */ AWTFontRenderer(Font font, int n, int n2, boolean bl, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n3 & 2) != 0) {
            n = 0;
        }
        if ((n3 & 4) != 0) {
            n2 = 255;
        }
        if ((n3 & 8) != 0) {
            bl = false;
        }
        this(font, n, n2, bl);
    }

    @NotNull
    public final Font getFont() {
        return this.font;
    }

    public final int getHeight() {
        return (this.fontHeight - 8) / 2;
    }

    public final void drawString(@NotNull String text, double x, double y, int color) {
        Intrinsics.checkNotNullParameter(text, "text");
        GL11.glPushMatrix();
        GL11.glScaled(0.25, 0.25, 0.25);
        GL11.glTranslated(x * 2.0, y * 2.0 - 2.0, 0.0);
        if (this.loadingScreen) {
            GL11.glBindTexture(3553, this.textureID);
        } else {
            GlStateManager.bindTexture(this.textureID);
        }
        float[] fArray = ColorUtils.INSTANCE.unpackARGBFloatValue(color);
        float alpha = fArray[0];
        float red = fArray[1];
        float green = fArray[2];
        float blue = fArray[3];
        GL11.glColor4f(red, green, blue, alpha);
        CachedFont cached = (CachedFont)this.cachedStringFonts.get(text);
        if (cached != null) {
            GL11.glCallList(cached.getDisplayList());
            cached.setLastUsage(System.currentTimeMillis());
            GL11.glPopMatrix();
            return;
        }
        int listID = -1;
        if (assumeNonVolatile) {
            listID = GL11.glGenLists(1);
            GL11.glNewList(listID, 4865);
        }
        GL11.glBegin(7);
        float currX = 0.0f;
        float fallbackWidth = 0.0f;
        int n = text.length();
        for (int j = 0; j < n; ++j) {
            char c2 = text.charAt(j);
            CharLocation loc = ArraysKt.getOrNull(this.charLocations, (int)c2);
            if (loc == null) {
                GL11.glEnd();
                GlStateManager.resetColor();
                GL11.glPushMatrix();
                float rev = 4.0f;
                GL11.glScalef(rev, rev, rev);
                float scale = (float)this.font.getSize() / 32.0f;
                GL11.glScalef(scale, scale, 1.0f);
                this.getMc().fontRendererObj.posY = 1.0f;
                this.getMc().fontRendererObj.posX = currX / rev + fallbackWidth;
                float fallbackW = RangesKt.coerceAtLeast(this.getMc().fontRendererObj.renderUnicodeChar(c2, false), 0.0f);
                fallbackWidth += fallbackW;
                if (this.loadingScreen) {
                    GL11.glBindTexture(3553, this.textureID);
                } else {
                    GlStateManager.bindTexture(this.textureID);
                }
                GL11.glPopMatrix();
                GL11.glBegin(7);
                continue;
            }
            this.drawChar(loc, currX + fallbackWidth * 4.0f, 0.0f);
            currX += (float)loc.getWidth() - 8.0f;
        }
        GL11.glEnd();
        if (assumeNonVolatile && listID >= 0) {
            ((Map)this.cachedStringFonts).put(text, new CachedFont(listID, System.currentTimeMillis(), false, 4, null));
            GL11.glEndList();
        }
        GL11.glPopMatrix();
    }

    public final int getStringWidth(@NotNull String text) {
        Object object;
        Intrinsics.checkNotNullParameter(text, "text");
        Map $this$getOrPut$iv = this.cachedStringWidths;
        boolean $i$f$getOrPut = false;
        Object value$iv = $this$getOrPut$iv.get(text);
        if (value$iv == null) {
            boolean bl = false;
            int myWidth = 0;
            float fallbackWidth = 0.0f;
            float fallbackScale = (float)this.font.getSize() / 32.0f;
            int n = text.length();
            for (int j = 0; j < n; ++j) {
                char c2 = text.charAt(j);
                CharLocation loc = ArraysKt.getOrNull(this.charLocations, (int)c2);
                if (loc == null) {
                    int w = this.getMc().fontRendererObj.getCharWidth(c2);
                    fallbackWidth += RangesKt.coerceAtLeast((float)(w + 8) * fallbackScale, 0.0f);
                    continue;
                }
                myWidth += loc.getWidth() - 8;
            }
            Integer answer$iv = myWidth / 2 + MathKt.roundToInt(fallbackWidth);
            $this$getOrPut$iv.put(text, answer$iv);
            object = answer$iv;
        } else {
            object = value$iv;
        }
        return ((Number)object).intValue();
    }

    public final void dispose() {
        if (this.textureID != -1) {
            GL11.glDeleteTextures(this.textureID);
            this.textureID = -1;
        }
        activeFontRenderers.remove(this);
    }

    protected final void finalize() {
        this.dispose();
    }

    private final void drawChar(CharLocation loc, float x, float y) {
        float w = loc.getWidth();
        float h = loc.getHeight();
        float u = (float)loc.getX() / (float)this.textureWidth;
        float v = (float)loc.getY() / (float)this.textureHeight;
        float uw = w / (float)this.textureWidth;
        float vh = h / (float)this.textureHeight;
        GL11.glTexCoord2f(u, v);
        GL11.glVertex2f(x, y);
        GL11.glTexCoord2f(u, v + vh);
        GL11.glVertex2f(x, y + h);
        GL11.glTexCoord2f(u + uw, v + vh);
        GL11.glVertex2f(x + w, y + h);
        GL11.glTexCoord2f(u + uw, v);
        GL11.glVertex2f(x + w, y);
    }

    private final void renderBitmap(int startChar, int stopChar) {
        CharLocation loc;
        BufferedImage[] fontImages = new BufferedImage[stopChar];
        int rowHeight = 0;
        int charX = 0;
        int charY = 0;
        for (int charCode = startChar; charCode < stopChar; ++charCode) {
            BufferedImage charImg = this.drawCharToImage((char)charCode);
            int cw = charImg.getWidth();
            int ch = charImg.getHeight();
            if (ch > this.fontHeight) {
                this.fontHeight = ch;
            }
            this.charLocations[charCode] = loc = new CharLocation(charX, charY, cw, ch);
            fontImages[charCode] = charImg;
            charX += cw;
            if (cw > 0 && ch > rowHeight) {
                rowHeight = ch;
            }
            if (charX <= 2048) continue;
            if (charX > this.textureWidth) {
                this.textureWidth = charX;
            }
            charX = 0;
            charY += rowHeight;
            rowHeight = 0;
        }
        this.textureWidth = Math.max(this.textureWidth, charX);
        this.textureHeight = charY + rowHeight;
        BufferedImage bigImage = new BufferedImage(this.textureWidth, this.textureHeight, 2);
        Graphics2D g = bigImage.createGraphics();
        g.setFont(this.font);
        g.setColor(new Color(255, 255, 255, 0));
        g.fillRect(0, 0, this.textureWidth, this.textureHeight);
        g.setColor(Color.WHITE);
        for (int charCode = startChar; charCode < stopChar; ++charCode) {
            BufferedImage subImg;
            if (fontImages[charCode] == null || this.charLocations[charCode] == null) continue;
            g.drawImage((Image)subImg, loc.getX(), loc.getY(), null);
        }
        this.textureID = TextureUtil.uploadTextureImageAllocate(TextureUtil.glGenTextures(), bigImage, true, true);
    }

    private final BufferedImage drawCharToImage(char c2) {
        int h;
        BufferedImage measureImg = new BufferedImage(1, 1, 2);
        Graphics2D measureG = measureImg.createGraphics();
        measureG.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        measureG.setFont(this.font);
        FontMetrics fm = measureG.getFontMetrics();
        int w = fm.charWidth(c2) + 8;
        if (w <= 0) {
            w = 7;
        }
        if ((h = fm.getHeight() + 3) <= 0) {
            h = this.font.getSize();
        }
        BufferedImage charImg = new BufferedImage(w, h, 2);
        Graphics2D g2d = charImg.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2d.setFont(this.font);
        g2d.setColor(Color.WHITE);
        g2d.drawString(String.valueOf(c2), 3, 1 + fm.getAscent());
        return charImg;
    }

    private final void collectGarbage() {
        long now = System.currentTimeMillis();
        Iterator<Map.Entry<String, CachedFont>> $this$collectGarbage_u24lambda_u241 = this.cachedStringFonts.entrySet().iterator();
        boolean bl = false;
        while ($this$collectGarbage_u24lambda_u241.hasNext()) {
            CachedFont cached;
            Intrinsics.checkNotNullExpressionValue($this$collectGarbage_u24lambda_u241.next().getValue(), "<get-value>(...)");
            if (cached.getDeleted() || now - cached.getLastUsage() <= 30000L) continue;
            GL11.glDeleteLists(cached.getDisplayList(), 1);
            cached.setDeleted(true);
            $this$collectGarbage_u24lambda_u241.remove();
        }
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final Unit onRender2D$lambda$3(Render2DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (++gcTicks > 600) {
            Iterable $this$forEach$iv = activeFontRenderers;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                AWTFontRenderer it2 = (AWTFontRenderer)element$iv;
                boolean bl = false;
                it2.collectGarbage();
            }
            gcTicks = 0;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void priority$iv;
        void $this$handler_u24default$iv;
        Companion = new Companion(null);
        activeFontRenderers = new ArrayList();
        Listenable listenable = Companion;
        int n = -128;
        Function1<Render2DEvent, Unit> action$iv = AWTFontRenderer::onRender2D$lambda$3;
        boolean always$iv = false;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render2DEvent>((Listenable)$this$handler_u24default$iv, always$iv, (byte)priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001d"}, d2={"Lnet/ccbluex/avocado/ui/font/AWTFontRenderer$CachedFont;", "", "displayList", "", "lastUsage", "", "deleted", "", "<init>", "(IJZ)V", "getDisplayList", "()I", "getLastUsage", "()J", "setLastUsage", "(J)V", "getDeleted", "()Z", "setDeleted", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "Avocado"})
    private static final class CachedFont {
        private final int displayList;
        private long lastUsage;
        private boolean deleted;

        public CachedFont(int displayList, long lastUsage, boolean deleted) {
            this.displayList = displayList;
            this.lastUsage = lastUsage;
            this.deleted = deleted;
        }

        public /* synthetic */ CachedFont(int n, long l, boolean bl, int n2, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n2 & 4) != 0) {
                bl = false;
            }
            this(n, l, bl);
        }

        public final int getDisplayList() {
            return this.displayList;
        }

        public final long getLastUsage() {
            return this.lastUsage;
        }

        public final void setLastUsage(long l) {
            this.lastUsage = l;
        }

        public final boolean getDeleted() {
            return this.deleted;
        }

        public final void setDeleted(boolean bl) {
            this.deleted = bl;
        }

        public final int component1() {
            return this.displayList;
        }

        public final long component2() {
            return this.lastUsage;
        }

        public final boolean component3() {
            return this.deleted;
        }

        @NotNull
        public final CachedFont copy(int displayList, long lastUsage, boolean deleted) {
            return new CachedFont(displayList, lastUsage, deleted);
        }

        public static /* synthetic */ CachedFont copy$default(CachedFont cachedFont, int n, long l, boolean bl, int n2, Object object) {
            if ((n2 & 1) != 0) {
                n = cachedFont.displayList;
            }
            if ((n2 & 2) != 0) {
                l = cachedFont.lastUsage;
            }
            if ((n2 & 4) != 0) {
                bl = cachedFont.deleted;
            }
            return cachedFont.copy(n, l, bl);
        }

        @NotNull
        public String toString() {
            return "CachedFont(displayList=" + this.displayList + ", lastUsage=" + this.lastUsage + ", deleted=" + this.deleted + ")";
        }

        public int hashCode() {
            int result2 = Integer.hashCode(this.displayList);
            result2 = result2 * 31 + Long.hashCode(this.lastUsage);
            result2 = result2 * 31 + Boolean.hashCode(this.deleted);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedFont)) {
                return false;
            }
            CachedFont cachedFont = (CachedFont)other;
            if (this.displayList != cachedFont.displayList) {
                return false;
            }
            if (this.lastUsage != cachedFont.lastUsage) {
                return false;
            }
            return this.deleted == cachedFont.deleted;
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/ui/font/AWTFontRenderer$CharLocation;", "", "x", "", "y", "width", "height", "<init>", "(IIII)V", "getX", "()I", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "Avocado"})
    private static final class CharLocation {
        private final int x;
        private final int y;
        private final int width;
        private final int height;

        public CharLocation(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int component1() {
            return this.x;
        }

        public final int component2() {
            return this.y;
        }

        public final int component3() {
            return this.width;
        }

        public final int component4() {
            return this.height;
        }

        @NotNull
        public final CharLocation copy(int x, int y, int width, int height) {
            return new CharLocation(x, y, width, height);
        }

        public static /* synthetic */ CharLocation copy$default(CharLocation charLocation, int n, int n2, int n3, int n4, int n5, Object object) {
            if ((n5 & 1) != 0) {
                n = charLocation.x;
            }
            if ((n5 & 2) != 0) {
                n2 = charLocation.y;
            }
            if ((n5 & 4) != 0) {
                n3 = charLocation.width;
            }
            if ((n5 & 8) != 0) {
                n4 = charLocation.height;
            }
            return charLocation.copy(n, n2, n3, n4);
        }

        @NotNull
        public String toString() {
            return "CharLocation(x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public int hashCode() {
            int result2 = Integer.hashCode(this.x);
            result2 = result2 * 31 + Integer.hashCode(this.y);
            result2 = result2 * 31 + Integer.hashCode(this.width);
            result2 = result2 * 31 + Integer.hashCode(this.height);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharLocation)) {
                return false;
            }
            CharLocation charLocation = (CharLocation)other;
            if (this.x != charLocation.x) {
                return false;
            }
            if (this.y != charLocation.y) {
                return false;
            }
            if (this.width != charLocation.width) {
                return false;
            }
            return this.height == charLocation.height;
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0086\b\u00f8\u0001\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0017\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "assumeNonVolatile", "", "getAssumeNonVolatile", "()Z", "setAssumeNonVolatile", "(Z)V", "activeFontRenderers", "", "Lnet/ccbluex/avocado/ui/font/AWTFontRenderer;", "", "block", "Lkotlin/Function0;", "GC_TICKS", "", "CACHED_FONT_REMOVAL_TIME", "", "MAX_CACHED_STRINGS", "gcTicks", "onRender2D", "Lkotlin/Unit;", "Avocado"})
    public static final class Companion
    implements Listenable {
        private Companion() {
        }

        public final boolean getAssumeNonVolatile() {
            return assumeNonVolatile;
        }

        public final void setAssumeNonVolatile(boolean bl) {
            assumeNonVolatile = bl;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public final void assumeNonVolatile(@NotNull Function0<Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            boolean $i$f$assumeNonVolatile = false;
            this.setAssumeNonVolatile(true);
            try {
                block.invoke();
            }
            finally {
                InlineMarker.finallyStart(1);
                this.setAssumeNonVolatile(false);
                InlineMarker.finallyEnd(1);
            }
        }

        @Override
        public boolean handleEvents() {
            return Listenable.DefaultImpls.handleEvents(this);
        }

        @Override
        @NotNull
        public Listenable[] getSubListeners() {
            return Listenable.DefaultImpls.getSubListeners(this);
        }

        @Override
        @Nullable
        public Listenable getParent() {
            return Listenable.DefaultImpls.getParent(this);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

