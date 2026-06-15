/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
package com.viaversion.viaversion.libs.mcstructs.text.stringformat.matcher;

import com.viaversion.viaversion.libs.mcstructs.text.TextFormatting;
import com.viaversion.viaversion.libs.mcstructs.text.stringformat.StringFormat;
import com.viaversion.viaversion.libs.mcstructs.text.stringformat.TextStringReader;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

public class AnsiStringFormat
extends StringFormat {
    private static final String PREFIX = "\u001b[";
    private static final String TRUE_COLOR_PREFIX = "38;2;";
    private static final String SUFFIX = "m";
    private static final Map<TextFormatting, String> FORMATTING_TO_ANSI = AnsiStringFormat.init(new HashMap(), map2 -> {
        map2.put(TextFormatting.BLACK, "30");
        map2.put(TextFormatting.DARK_BLUE, "34");
        map2.put(TextFormatting.DARK_GREEN, "32");
        map2.put(TextFormatting.DARK_AQUA, "36");
        map2.put(TextFormatting.DARK_RED, "31");
        map2.put(TextFormatting.DARK_PURPLE, "35");
        map2.put(TextFormatting.GOLD, "33");
        map2.put(TextFormatting.GRAY, "37");
        map2.put(TextFormatting.DARK_GRAY, "90");
        map2.put(TextFormatting.BLUE, "94");
        map2.put(TextFormatting.GREEN, "92");
        map2.put(TextFormatting.AQUA, "96");
        map2.put(TextFormatting.RED, "91");
        map2.put(TextFormatting.LIGHT_PURPLE, "95");
        map2.put(TextFormatting.YELLOW, "93");
        map2.put(TextFormatting.WHITE, "97");
        map2.put(TextFormatting.BOLD, "1");
        map2.put(TextFormatting.STRIKETHROUGH, "9");
        map2.put(TextFormatting.UNDERLINE, "4");
        map2.put(TextFormatting.ITALIC, "3");
        map2.put(TextFormatting.RESET, "0");
    });
    private static final Map<String, TextFormatting> ANSI_TO_FORMATTING = AnsiStringFormat.init(new HashMap(), map2 -> {
        map2.put("30", TextFormatting.BLACK);
        map2.put("34", TextFormatting.DARK_BLUE);
        map2.put("32", TextFormatting.DARK_GREEN);
        map2.put("36", TextFormatting.DARK_AQUA);
        map2.put("31", TextFormatting.DARK_RED);
        map2.put("35", TextFormatting.DARK_PURPLE);
        map2.put("33", TextFormatting.GOLD);
        map2.put("37", TextFormatting.GRAY);
        map2.put("90", TextFormatting.DARK_GRAY);
        map2.put("94", TextFormatting.BLUE);
        map2.put("92", TextFormatting.GREEN);
        map2.put("96", TextFormatting.AQUA);
        map2.put("91", TextFormatting.RED);
        map2.put("95", TextFormatting.LIGHT_PURPLE);
        map2.put("93", TextFormatting.YELLOW);
        map2.put("97", TextFormatting.WHITE);
        map2.put("1", TextFormatting.BOLD);
        map2.put("9", TextFormatting.STRIKETHROUGH);
        map2.put("4", TextFormatting.UNDERLINE);
        map2.put("3", TextFormatting.ITALIC);
        map2.put("0", TextFormatting.RESET);
    });
    private final boolean trueColor;

    public AnsiStringFormat(boolean trueColor) {
        super('\u001b');
        this.trueColor = trueColor;
    }

    @Override
    public boolean matches(TextStringReader reader) {
        if (reader.canRead(PREFIX.length()) && reader.read(PREFIX.length()).equals(PREFIX)) {
            if (reader.canRead(2) && ANSI_TO_FORMATTING.containsKey(reader.peek(1)) && reader.peekAt(1) == 'm') {
                return true;
            }
            if (reader.canRead(3) && ANSI_TO_FORMATTING.containsKey(reader.peek(2)) && reader.peekAt(2) == 'm') {
                return true;
            }
            if (this.trueColor && reader.canRead(TRUE_COLOR_PREFIX.length()) && reader.peek(TRUE_COLOR_PREFIX.length()).equals(TRUE_COLOR_PREFIX)) {
                return reader.readUntil('m').length() <= 11 && reader.canRead() && reader.peek() == 'm';
            }
        }
        return false;
    }

    @Override
    @Nullable
    public TextFormatting read(TextStringReader reader) {
        reader.skip(PREFIX.length());
        if (this.trueColor && reader.canRead(TRUE_COLOR_PREFIX.length()) && reader.peek(TRUE_COLOR_PREFIX.length()).equals(TRUE_COLOR_PREFIX)) {
            reader.skip(TRUE_COLOR_PREFIX.length());
            String rgb = reader.read(reader.peekAt(1) == ';' ? 1 : 2);
            reader.skip();
            String[] split = rgb.split(";");
            if (split.length != 3) {
                return null;
            }
            try {
                int red = Integer.parseInt(split[0]);
                int green = Integer.parseInt(split[1]);
                int blue = Integer.parseInt(split[2]);
                return new TextFormatting(red << 16 | green << 8 | blue);
            }
            catch (Throwable t) {
                return null;
            }
        }
        String code = reader.read(reader.peekAt(1) == 'm' ? 1 : 2);
        reader.skip();
        return ANSI_TO_FORMATTING.get(code);
    }

    @Override
    public boolean canWrite(TextFormatting formatting) {
        return this.trueColor || FORMATTING_TO_ANSI.containsKey(formatting);
    }

    @Override
    public void write(StringBuilder builder, TextFormatting formatting) {
        if (formatting.isRGBColor()) {
            int red = formatting.getRgbValue() >> 16 & 0xFF;
            int green = formatting.getRgbValue() >> 8 & 0xFF;
            int blue = formatting.getRgbValue() & 0xFF;
            builder.append(PREFIX).append(TRUE_COLOR_PREFIX).append(red).append(';').append(green).append(';').append(blue).append(SUFFIX);
        } else {
            builder.append(PREFIX).append(FORMATTING_TO_ANSI.get(formatting)).append(SUFFIX);
        }
    }

    @Override
    public boolean shouldResetAtEnd() {
        return true;
    }
}

