/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import java.awt.Color;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.minecraft.entity.EntityLivingBase;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0014\n\u0002\b\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u001b\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dJ\n\u0010\u001e\u001a\u00020\u0018*\u00020\u0018J(\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\b\b\u0002\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u001dJ\u000e\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u000eJ\u000e\u0010'\u001a\u00020(2\u0006\u0010$\u001a\u00020\u001dJ\u000e\u0010)\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000eJ\u000e\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000eJ\u0016\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0018J\u001a\u00102\u001a\u00020\u00182\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u000206J\u001e\u00107\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00182\u0006\u0010:\u001a\u000206J\u001e\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u000206J>\u0010?\u001a\u00020\u00182\u0006\u0010@\u001a\u00020A2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\t2\u0006\u0010C\u001a\u00020\tJ\u0016\u0010D\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u00182\u0006\u0010E\u001a\u00020\u001dJ\u001e\u0010F\u001a\u00020\u00182\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020\u001dJ\u001e\u0010F\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u00182\u0006\u0010K\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020\u001dR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010,\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006L"}, d2={"Lnet/ccbluex/avocado/utils/render/ColorUtils;", "", "<init>", "()V", "allowedCharactersArray", "", "getAllowedCharactersArray", "()[C", "isAllowedCharacter", "", "character", "", "isValidColorInput", "input", "", "COLOR_PATTERN", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "hexColors", "", "getHexColors", "()[I", "minecraftRed", "Ljava/awt/Color;", "getMinecraftRed", "()Ljava/awt/Color;", "withAlpha", "a", "", "normalize", "packARGBValue", "r", "g", "b", "unpackARGBValue", "argb", "hexToColorInt", "str", "unpackARGBFloatValue", "", "stripColor", "translateAlternateColorCodes", "textToTranslate", "allowedCharArray", "randomMagicText", "text", "blendColors", "color", "color2", "rainbow", "offset", "", "alpha", "", "interpolateColor", "start", "end", "ratio", "interpolateHSB", "startColor", "endColor", "process", "interpolateHealthColor", "entity", "Lnet/minecraft/entity/EntityLivingBase;", "healthFromScoreboard", "absorption", "shiftHue", "shift", "fade", "colorSettings", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "speed", "count", "index", "Avocado"})
public final class ColorUtils {
    @NotNull
    public static final ColorUtils INSTANCE = new ColorUtils();
    @NotNull
    private static final char[] allowedCharactersArray;
    private static final Pattern COLOR_PATTERN;
    @NotNull
    private static final int[] hexColors;
    @NotNull
    private static final Color minecraftRed;
    @NotNull
    private static final char[] allowedCharArray;

    private ColorUtils() {
    }

    @NotNull
    public final char[] getAllowedCharactersArray() {
        return allowedCharactersArray;
    }

    public final boolean isAllowedCharacter(char character) {
        return character != '\u00a7' && character >= ' ' && character != '\u007f';
    }

    public final boolean isValidColorInput(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Regex regex = new Regex("^(0|[1-9][0-9]{0,2})$");
        return regex.matches(input);
    }

    @NotNull
    public final int[] getHexColors() {
        return hexColors;
    }

    @NotNull
    public final Color getMinecraftRed() {
        return minecraftRed;
    }

    @NotNull
    public final Color withAlpha(@NotNull Color $this$withAlpha, int a2) {
        Intrinsics.checkNotNullParameter($this$withAlpha, "<this>");
        return new Color($this$withAlpha.getRed(), $this$withAlpha.getGreen(), $this$withAlpha.getBlue(), a2);
    }

    @NotNull
    public final Color normalize(@NotNull Color $this$normalize) {
        Intrinsics.checkNotNullParameter($this$normalize, "<this>");
        return new Color((float)$this$normalize.getRed() / 255.0f, (float)$this$normalize.getGreen() / 255.0f, (float)$this$normalize.getBlue() / 255.0f, (float)$this$normalize.getAlpha() / 255.0f);
    }

    public final int packARGBValue(int r, int g, int b2, int a2) {
        return (a2 & 0xFF) << 24 | (r & 0xFF) << 16 | (g & 0xFF) << 8 | b2 & 0xFF;
    }

    public static /* synthetic */ int packARGBValue$default(ColorUtils colorUtils, int n, int n2, int n3, int n4, int n5, Object object) {
        if ((n5 & 8) != 0) {
            n4 = 255;
        }
        return colorUtils.packARGBValue(n, n2, n3, n4);
    }

    @NotNull
    public final int[] unpackARGBValue(int argb) {
        int[] nArray = new int[]{argb >>> 24 & 0xFF, argb >>> 16 & 0xFF, argb >>> 8 & 0xFF, argb & 0xFF};
        return nArray;
    }

    public final int hexToColorInt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String hex = StringsKt.removePrefix(str, (CharSequence)"#");
        if (((CharSequence)hex).length() == 0) {
            Color.WHITE.getRGB();
        }
        Object expandedHex = switch (hex.length()) {
            case 1 -> StringsKt.repeat(hex, 3) + "FF";
            case 2 -> StringsKt.repeat(hex, 3) + "FF";
            case 3 -> StringsKt.repeat(String.valueOf(hex.charAt(0)), 2) + StringsKt.repeat(String.valueOf(hex.charAt(1)), 2) + StringsKt.repeat(String.valueOf(hex.charAt(2)), 2) + "FF";
            case 6 -> hex + "FF";
            case 8 -> hex;
            default -> throw new IllegalArgumentException("Invalid hex color format");
        };
        return Color.decode("#" + (String)expandedHex).getRGB();
    }

    @NotNull
    public final float[] unpackARGBFloatValue(int argb) {
        float[] fArray = new float[]{(float)(argb >>> 24 & 0xFF) / 255.0f, (float)(argb >>> 16 & 0xFF) / 255.0f, (float)(argb >>> 8 & 0xFF) / 255.0f, (float)(argb & 0xFF) / 255.0f};
        return fArray;
    }

    @NotNull
    public final String stripColor(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String string = COLOR_PATTERN.matcher(input).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(string, "replaceAll(...)");
        return string;
    }

    @NotNull
    public final String translateAlternateColorCodes(@NotNull String textToTranslate) {
        Intrinsics.checkNotNullParameter(textToTranslate, "textToTranslate");
        char[] cArray = textToTranslate.toCharArray();
        Intrinsics.checkNotNullExpressionValue(cArray, "toCharArray(...)");
        char[] chars = cArray;
        int n = ArraysKt.getLastIndex(chars);
        for (int i2 = 0; i2 < n; ++i2) {
            if (chars[i2] != '&' || !StringsKt.contains$default((CharSequence)"0123456789AaBbCcDdEeFfKkLlMmNnOoRr", chars[i2 + 1], false, 2, null)) continue;
            chars[i2] = 167;
            chars[i2 + 1] = Character.toLowerCase(chars[i2 + 1]);
        }
        return new String(chars);
    }

    @NotNull
    public final String randomMagicText(@NotNull String text) {
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter(text, "text");
        int n = text.length();
        StringBuilder $this$randomMagicText_u24lambda_u240 = stringBuilder = new StringBuilder(n);
        boolean bl = false;
        int n2 = text.length();
        for (int j = 0; j < n2; ++j) {
            char c2 = text.charAt(j);
            if (!INSTANCE.isAllowedCharacter(c2)) continue;
            int index = RandomUtils.nextInt$default(RandomUtils.INSTANCE, 0, allowedCharArray.length, 1, null);
            $this$randomMagicText_u24lambda_u240.append(allowedCharArray[index]);
        }
        String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final Color blendColors(@NotNull Color color, @NotNull Color color2) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(color2, "color2");
        double alpha = (double)color2.getAlpha() / 255.0;
        int red = (int)((double)color2.getRed() * alpha + (double)color.getRed() * (1.0 - alpha));
        int green = (int)((double)color2.getGreen() * alpha + (double)color.getGreen() * (1.0 - alpha));
        int blue = (int)((double)color2.getBlue() * alpha + (double)color.getBlue() * (1.0 - alpha));
        return new Color(red, green, blue);
    }

    @NotNull
    public final Color rainbow(long offset, float alpha) {
        Color currentColor = new Color(Color.HSBtoRGB((float)(System.nanoTime() + offset) / 1.0E10f % 1.0f, 1.0f, 1.0f));
        return new Color((float)currentColor.getRed() / 255.0f, (float)currentColor.getGreen() / 255.0f, (float)currentColor.getBlue() / 255.0f, alpha);
    }

    public static /* synthetic */ Color rainbow$default(ColorUtils colorUtils, long l, float f, int n, Object object) {
        if ((n & 1) != 0) {
            l = 400000L;
        }
        if ((n & 2) != 0) {
            f = 1.0f;
        }
        return colorUtils.rainbow(l, f);
    }

    @NotNull
    public final Color interpolateColor(@NotNull Color start, @NotNull Color end, float ratio) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        float t = RangesKt.coerceIn(ratio, 0.0f, 1.0f);
        int r = (int)((float)start.getRed() + (float)(end.getRed() - start.getRed()) * t);
        int g = (int)((float)start.getGreen() + (float)(end.getGreen() - start.getGreen()) * t);
        int b2 = (int)((float)start.getBlue() + (float)(end.getBlue() - start.getBlue()) * t);
        int a2 = (int)((float)start.getAlpha() + (float)(end.getAlpha() - start.getAlpha()) * t);
        return new Color(r, g, b2, a2);
    }

    @NotNull
    public final Color interpolateHSB(@NotNull Color startColor, @NotNull Color endColor, float process) {
        Intrinsics.checkNotNullParameter(startColor, "startColor");
        Intrinsics.checkNotNullParameter(endColor, "endColor");
        float[] startHSB = Color.RGBtoHSB(startColor.getRed(), startColor.getGreen(), startColor.getBlue(), null);
        float[] endHSB = Color.RGBtoHSB(endColor.getRed(), endColor.getGreen(), endColor.getBlue(), null);
        float brightness = (startHSB[2] + endHSB[2]) / (float)2;
        float saturation = (startHSB[1] + endHSB[1]) / (float)2;
        float hueMax = startHSB[0] > endHSB[0] ? startHSB[0] : endHSB[0];
        float hueMin = startHSB[0] > endHSB[0] ? endHSB[0] : startHSB[0];
        float hue = (hueMax - hueMin) * process + hueMin;
        Color color = Color.getHSBColor(hue, saturation, brightness);
        Intrinsics.checkNotNullExpressionValue(color, "getHSBColor(...)");
        return color;
    }

    @NotNull
    public final Color interpolateHealthColor(@NotNull EntityLivingBase entity, int r, int g, int b2, int a2, boolean healthFromScoreboard, boolean absorption) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        float entityHealth = EntityUtils.INSTANCE.getHealth(entity, healthFromScoreboard, absorption);
        float healthRatio = RangesKt.coerceIn(entityHealth / entity.getMaxHealth(), 0.0f, 1.0f);
        int red = (int)((float)r * (1.0f - healthRatio));
        int green = (int)((float)g * healthRatio);
        return new Color(red, green, b2, a2);
    }

    @NotNull
    public final Color shiftHue(@NotNull Color color, int shift) {
        Intrinsics.checkNotNullParameter(color, "color");
        float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        Color shiftedColor = new Color(Color.HSBtoRGB((hsb[0] + (float)shift / (float)360) % 1.0f, hsb[1], hsb[2]));
        return new Color(shiftedColor.getRed(), shiftedColor.getGreen(), shiftedColor.getBlue(), color.getAlpha());
    }

    @NotNull
    public final Color fade(@NotNull ColorSettingsInteger colorSettings, int speed, int count2) {
        Intrinsics.checkNotNullParameter(colorSettings, "colorSettings");
        Color color = colorSettings.color();
        return this.fade(color, speed, count2);
    }

    @NotNull
    public final Color fade(@NotNull Color color, int index, int count2) {
        Intrinsics.checkNotNullParameter(color, "color");
        float[] hsb = new float[3];
        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), hsb);
        float brightness = Math.abs(((float)(System.currentTimeMillis() % 2000L) / 1000.0f + (float)index / (float)count2 * 2.0f) % 2.0f - 1.0f);
        brightness = 0.5f + 0.5f * brightness;
        hsb[2] = brightness % 2.0f;
        return new Color(Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]));
    }

    static {
        char[] cArray = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '\"', ':'};
        allowedCharactersArray = cArray;
        COLOR_PATTERN = Pattern.compile("(?i)\u00a7[0-9A-FK-OR]");
        int[] nArray = new int[16];
        for (int j = 0; j < 16; ++j) {
            int n = j;
            int baseColor = (n >> 3 & 1) * 85;
            int red = (n >> 2 & 1) * 170 + baseColor + (n == 6 ? 85 : 0);
            int green = (n >> 1 & 1) * 170 + baseColor;
            int blue = (n & 1) * 170 + baseColor;
            nArray[n] = (red & 0xFF) << 16 | (green & 0xFF) << 8 | blue & 0xFF;
        }
        hexColors = nArray;
        minecraftRed = new Color(255, 85, 85);
        char[] cArray2 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".toCharArray();
        Intrinsics.checkNotNullExpressionValue(cArray2, "toCharArray(...)");
        allowedCharArray = cArray2;
    }
}

