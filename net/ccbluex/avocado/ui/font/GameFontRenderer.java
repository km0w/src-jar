/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.font;

import java.awt.Color;
import java.awt.Font;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.features.module.modules.misc.NameProtect;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.shader.shaders.GradientFontShader;
import net.ccbluex.avocado.utils.render.shader.shaders.RainbowFontShader;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0006\u0018\u0000 32\u00020\u0001:\u00013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000eJ(\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001eJ*\u0010\u001f\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000eH\u0016J0\u0010 \u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"J(\u0010 \u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000eJ0\u0010#\u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'J2\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"H\u0016JF\u0010(\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\"2\b\b\u0002\u0010*\u001a\u00020\"2\b\b\u0002\u0010+\u001a\u00020\"H\u0002J\u0010\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020.H\u0016J\u0012\u0010/\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020.H\u0016J\u0010\u00102\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010\u00a8\u00064"}, d2={"Lnet/ccbluex/avocado/ui/font/GameFontRenderer;", "Lnet/minecraft/client/gui/FontRenderer;", "font", "Ljava/awt/Font;", "<init>", "(Ljava/awt/Font;)V", "defaultFont", "Lnet/ccbluex/avocado/ui/font/AWTFontRenderer;", "getDefaultFont", "()Lnet/ccbluex/avocado/ui/font/AWTFontRenderer;", "boldFont", "italicFont", "boldItalicFont", "fontHeight", "", "getFontHeight", "()I", "size", "getSize", "height", "getHeight", "drawString", "text", "", "x", "", "y", "color", "drawStringFade", "", "Ljava/awt/Color;", "drawStringWithShadow", "drawCenteredString", "shadow", "", "drawCenteredTextScaled", "givenX", "givenY", "givenScale", "", "drawText", "ignoreColor", "rainbow", "gradient", "getColorCode", "charCode", "", "getStringWidth", "getCharWidth", "character", "parseColoredWidth", "Companion", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGameFontRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GameFontRenderer.kt\nnet/ccbluex/avocado/ui/font/GameFontRenderer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,387:1\n1872#2,3:388\n1872#2,3:391\n*S KotlinDebug\n*F\n+ 1 GameFontRenderer.kt\nnet/ccbluex/avocado/ui/font/GameFontRenderer\n*L\n217#1:388,3\n339#1:391,3\n*E\n"})
public final class GameFontRenderer
extends FontRenderer {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AWTFontRenderer defaultFont;
    @NotNull
    private final AWTFontRenderer boldFont;
    @NotNull
    private final AWTFontRenderer italicFont;
    @NotNull
    private final AWTFontRenderer boldItalicFont;
    private final int fontHeight;

    public GameFontRenderer(@NotNull Font font) {
        Intrinsics.checkNotNullParameter(font, "font");
        super(MinecraftInstance.mc.gameSettings, new ResourceLocation("textures/font/ascii.png"), MinecraftInstance.mc.getTextureManager(), false);
        this.defaultFont = new AWTFontRenderer(font, 0, 0, false, 14, null);
        Font font2 = font.deriveFont(1);
        Intrinsics.checkNotNullExpressionValue(font2, "deriveFont(...)");
        this.boldFont = new AWTFontRenderer(font2, 0, 0, false, 14, null);
        Font font3 = font.deriveFont(2);
        Intrinsics.checkNotNullExpressionValue(font3, "deriveFont(...)");
        this.italicFont = new AWTFontRenderer(font3, 0, 0, false, 14, null);
        Font font4 = font.deriveFont(3);
        Intrinsics.checkNotNullExpressionValue(font4, "deriveFont(...)");
        this.boldItalicFont = new AWTFontRenderer(font4, 0, 0, false, 14, null);
        this.fontHeight = this.getHeight();
    }

    @NotNull
    public final AWTFontRenderer getDefaultFont() {
        return this.defaultFont;
    }

    public final int getFontHeight() {
        return this.fontHeight;
    }

    public final int getSize() {
        return this.defaultFont.getFont().getSize();
    }

    public final int getHeight() {
        return this.defaultFont.getHeight() / 2;
    }

    public final int drawString(@Nullable String text, float x, float y, int color) {
        return this.drawString(text, x, y, color, false);
    }

    public final void drawStringFade(@Nullable String text, float x, float y, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        int blackWithAlpha = new Color(0, 0, 0, color.getAlpha()).getRGB();
        this.drawString(text, x + 0.7f, y + 0.7f, blackWithAlpha, false);
        this.drawString(text, x, y, color.getRGB(), false);
    }

    @Override
    public int drawStringWithShadow(@Nullable String text, float x, float y, int color) {
        return this.drawString(text, x, y, color, true);
    }

    public final void drawCenteredString(@Nullable String text, float x, float y, int color, boolean shadow) {
        float drawX = x - (float)this.getStringWidth(text) / 2.0f;
        int n = shadow ? this.drawStringWithShadow(text, drawX, y, color) : this.drawString(text, drawX, y, color, false);
    }

    public final void drawCenteredString(@Nullable String text, float x, float y, int color) {
        float drawX = x - (float)this.getStringWidth(text) / 2.0f;
        this.drawString(text, drawX, y, color);
    }

    public final void drawCenteredTextScaled(@Nullable String text, int givenX, int givenY, int color, double givenScale) {
        CharSequence charSequence = text;
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        GL11.glPushMatrix();
        GL11.glTranslated(givenX, givenY, 0.0);
        GL11.glScaled(givenScale, givenScale, givenScale);
        this.drawCenteredString(text, 0.0f, 0.0f, color, true);
        GL11.glPopMatrix();
    }

    @Override
    public int drawString(@Nullable String text, float x, float y, int color, boolean shadow) {
        if (text == null) {
            return 0;
        }
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        String currentText = NameProtect.INSTANCE.handleTextMessage(text);
        float baseY = y - 3.0f;
        if (shadow) {
            GL20.glUseProgram(0);
            GameFontRenderer.drawText$default(this, currentText, x + 1.0f, baseY + 1.0f, new Color(0, 0, 0, Math.min(150, color >> 24 & 0xFF)).getRGB(), true, false, false, 96, null);
        }
        GL11.glDisable(3042);
        boolean rainbowActive = RainbowFontShader.INSTANCE.isInUse();
        boolean gradientActive = GradientFontShader.INSTANCE.isInUse();
        return this.drawText(currentText, x, baseY, color, false, rainbowActive, gradientActive);
    }

    /*
     * WARNING - void declaration
     */
    private final int drawText(String text, float x, float y, int color, boolean ignoreColor, boolean rainbow, boolean gradient) {
        CharSequence charSequence = text;
        if (charSequence == null || charSequence.length() == 0) {
            return (int)x;
        }
        if (rainbow) {
            GL20.glUseProgram(RainbowFontShader.INSTANCE.getProgramId());
        }
        if (gradient) {
            GL20.glUseProgram(GradientFontShader.INSTANCE.getProgramId());
        }
        GL11.glTranslated((double)x - 1.5, (double)y + 0.5, 0.0);
        this.enableAlpha();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.enableTexture2D();
        int drawColor = 0;
        drawColor = (color & 0xFC000000) == 0 ? color | 0xFF000000 : color;
        int alpha = drawColor >>> 24 & 0xFF;
        if (StringsKt.contains$default((CharSequence)text, '\u00a7', false, 2, null)) {
            char[] cArray = new char[]{'\u00a7'};
            List segments = StringsKt.split$default((CharSequence)text, cArray, false, 0, 6, null);
            AWTFontRenderer currFont = null;
            currFont = this.defaultFont;
            double widthSoFar = 0.0;
            boolean randomCase = false;
            boolean bold = false;
            boolean italic = false;
            boolean strikeThrough = false;
            boolean underline = false;
            Iterable $this$forEachIndexed$iv = segments;
            boolean $i$f$forEachIndexed = false;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                double lineY;
                String remainder;
                void segment;
                int n;
                if ((n = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String string = (String)item$iv;
                int index = n;
                boolean bl = false;
                if (((CharSequence)segment).length() == 0) continue;
                if (index == 0) {
                    currFont.drawString((String)segment, widthSoFar, 0.0, drawColor);
                    widthSoFar += (double)currFont.getStringWidth((String)segment);
                    continue;
                }
                char codeType = segment.charAt(0);
                Intrinsics.checkNotNullExpressionValue(segment.substring(1), "substring(...)");
                int colorIndex = Companion.getColorIndex(codeType);
                boolean bl2 = 0 <= colorIndex ? colorIndex < 16 : false;
                if (bl2) {
                    if (!ignoreColor) {
                        drawColor = ColorUtils.INSTANCE.getHexColors()[colorIndex] | alpha << 24;
                        if (rainbow) {
                            GL20.glUseProgram(0);
                        }
                        if (gradient) {
                            GL20.glUseProgram(0);
                        }
                    }
                    randomCase = false;
                    bold = false;
                    italic = false;
                    underline = false;
                    strikeThrough = false;
                } else if (colorIndex == 16) {
                    randomCase = true;
                } else if (colorIndex == 17) {
                    bold = true;
                } else if (colorIndex == 18) {
                    strikeThrough = true;
                } else if (colorIndex == 19) {
                    underline = true;
                } else if (colorIndex == 20) {
                    italic = true;
                } else if (colorIndex == 21) {
                    drawColor = color;
                    if ((drawColor & 0xFC000000) == 0) {
                        drawColor |= 0xFF000000;
                    }
                    if (rainbow) {
                        GL20.glUseProgram(RainbowFontShader.INSTANCE.getProgramId());
                    }
                    if (gradient) {
                        GL20.glUseProgram(GradientFontShader.INSTANCE.getProgramId());
                    }
                    randomCase = false;
                    bold = false;
                    italic = false;
                    underline = false;
                    strikeThrough = false;
                }
                currFont = bold && italic ? this.boldItalicFont : (bold ? this.boldFont : (italic ? this.italicFont : this.defaultFont));
                String strToDraw = randomCase ? ColorUtils.INSTANCE.randomMagicText(remainder) : remainder;
                currFont.drawString(strToDraw, widthSoFar, 0.0, drawColor);
                if (strikeThrough) {
                    lineY = (double)currFont.getHeight() / 3.0;
                    RenderUtils.INSTANCE.drawLine(widthSoFar / 2.0 + 1.0, lineY, (widthSoFar + (double)currFont.getStringWidth(strToDraw)) / 2.0 + 1.0, lineY, (float)this.fontHeight / 16.0f);
                }
                if (underline) {
                    lineY = (double)currFont.getHeight() / 2.0;
                    RenderUtils.INSTANCE.drawLine(widthSoFar / 2.0 + 1.0, lineY, (widthSoFar + (double)currFont.getStringWidth(strToDraw)) / 2.0 + 1.0, lineY, (float)this.fontHeight / 16.0f);
                }
                widthSoFar += (double)currFont.getStringWidth(strToDraw);
            }
        } else {
            this.defaultFont.drawString(text, 0.0, 0.0, drawColor);
        }
        GlStateManager.disableBlend();
        GL11.glTranslated(-((double)x - 1.5), -((double)y + 0.5), 0.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.resetColor();
        return (int)(x + (float)this.getStringWidth(text));
    }

    static /* synthetic */ int drawText$default(GameFontRenderer gameFontRenderer, String string, float f, float f2, int n, boolean bl, boolean bl2, boolean bl3, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            bl2 = false;
        }
        if ((n2 & 0x40) != 0) {
            bl3 = false;
        }
        return gameFontRenderer.drawText(string, f, f2, n, bl, bl2, bl3);
    }

    @Override
    public int getColorCode(char charCode) {
        return ColorUtils.INSTANCE.getHexColors()[Companion.getColorIndex(charCode)];
    }

    @Override
    public int getStringWidth(@Nullable String text) {
        if (text == null) {
            return 0;
        }
        String realText = NameProtect.INSTANCE.handleTextMessage(text);
        return StringsKt.contains$default((CharSequence)realText, '\u00a7', false, 2, null) ? this.parseColoredWidth(realText) : this.defaultFont.getStringWidth(realText) / 2;
    }

    @Override
    public int getCharWidth(char character) {
        return this.getStringWidth(String.valueOf(character));
    }

    /*
     * WARNING - void declaration
     */
    private final int parseColoredWidth(String text) {
        char[] cArray = new char[]{'\u00a7'};
        List segments = StringsKt.split$default((CharSequence)text, cArray, false, 0, 6, null);
        int widthPx = 0;
        AWTFontRenderer currentFont = null;
        currentFont = this.defaultFont;
        boolean bold = false;
        boolean italic = false;
        Iterable $this$forEachIndexed$iv = segments;
        boolean $i$f$forEachIndexed = false;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            String remainder;
            void seg;
            int n;
            if ((n = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String string = (String)item$iv;
            int idx = n;
            boolean bl = false;
            if (((CharSequence)seg).length() == 0) continue;
            if (idx == 0) {
                widthPx += currentFont.getStringWidth((String)seg);
                continue;
            }
            char codeType = seg.charAt(0);
            Intrinsics.checkNotNullExpressionValue(seg.substring(1), "substring(...)");
            int colorIndex = Companion.getColorIndex(codeType);
            if (colorIndex < 16) {
                bold = false;
                italic = false;
            } else if (colorIndex == 17) {
                bold = true;
            } else if (colorIndex == 20) {
                italic = true;
            } else if (colorIndex == 21) {
                bold = false;
                italic = false;
            }
            currentFont = bold && italic ? this.boldItalicFont : (bold ? this.boldFont : (italic ? this.italicFont : this.defaultFont));
            widthPx += currentFont.getStringWidth(remainder);
        }
        return widthPx / 2;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/ui/font/GameFontRenderer$Companion;", "", "<init>", "()V", "getColorIndex", "", "type", "", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        public final int getColorIndex(char type) {
            int n;
            block1: {
                char c2;
                block0: {
                    c2 = type;
                    boolean bl = '0' <= c2 ? c2 < ':' : false;
                    if (!bl) break block0;
                    n = type - 48;
                    break block1;
                }
                n = ('a' <= c2 ? c2 < 'g' : false) ? type - 97 + 10 : (('k' <= c2 ? c2 < 'p' : false) ? type - 107 + 16 : (c2 == 'r' ? 21 : -1));
            }
            return n;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

