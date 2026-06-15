/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.style.colors;

import java.awt.Color;

public class FontColorDetector {
    private static final int BRIGHTNESS_THRESHOLD = 130;
    private static final double RED_FACTOR = 0.241;
    private static final double GREEN_FACTOR = 0.587;
    private static final double BLUE_FACTOR = 0.114;

    public static Color getAutomaticFontColor(Color backgroundColor, Color darkForegroundColor, Color lightForegroundColor) {
        double backgroundColorPerceivedBrightness = Math.sqrt(Math.pow(backgroundColor.getRed(), 2.0) * 0.241 + Math.pow(backgroundColor.getGreen(), 2.0) * 0.587 + Math.pow(backgroundColor.getBlue(), 2.0) * 0.114);
        return backgroundColorPerceivedBrightness < 130.0 ? lightForegroundColor : darkForegroundColor;
    }
}

