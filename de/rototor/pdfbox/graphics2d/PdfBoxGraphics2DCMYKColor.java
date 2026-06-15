/*
 * Decompiled with CFR 0.152.
 */
package de.rototor.pdfbox.graphics2d;

import de.rototor.pdfbox.graphics2d.PdfBoxGraphics2DColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;

public class PdfBoxGraphics2DCMYKColor
extends PdfBoxGraphics2DColor {
    private final float c;
    private final float m;
    private final float y;
    private final float k;

    public PdfBoxGraphics2DCMYKColor(int c2, int m, int y, int k, int alpha) {
        this((float)c2 / 255.0f, (float)m / 255.0f, (float)y / 255.0f, (float)k / 255.0f, alpha);
    }

    public PdfBoxGraphics2DCMYKColor(int c2, int m, int y, int k) {
        this((float)c2 / 255.0f, (float)m / 255.0f, (float)y / 255.0f, (float)k / 255.0f);
    }

    public PdfBoxGraphics2DCMYKColor(float c2, float m, float y, float k) {
        this(c2, m, y, k, 255);
    }

    public PdfBoxGraphics2DCMYKColor(float c2, float m, float y, float k, int alpha) {
        this(c2, m, y, k, alpha, PDDeviceCMYK.INSTANCE);
    }

    public PdfBoxGraphics2DCMYKColor(float c2, float m, float y, float k, int alpha, PDColorSpace colorSpace) {
        this(c2, m, y, k, alpha, colorSpace, false);
    }

    public PdfBoxGraphics2DCMYKColor(float c2, float m, float y, float k, int alpha, PDColorSpace colorSpace, boolean overprint) {
        super(new PDColor(new float[]{c2, m, y, k}, colorSpace), alpha, overprint);
        this.c = c2;
        this.m = m;
        this.y = y;
        this.k = k;
    }

    public float getC() {
        return this.c;
    }

    public float getM() {
        return this.m;
    }

    public float getY() {
        return this.y;
    }

    public float getK() {
        return this.k;
    }
}

