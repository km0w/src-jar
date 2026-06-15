/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.util;

import java.awt.geom.Rectangle2D;

public class PageSize {
    public static final PageSize A3 = new PageSize(297.0, 420.0);
    public static final PageSize A4 = new PageSize(210.0, 297.0);
    public static final PageSize A5 = new PageSize(148.0, 210.0);
    public static final PageSize LETTER = new PageSize(21.59, 27.94);
    public static final PageSize LEGAL = new PageSize(21.59, 35.56);
    public static final PageSize TABLOID = new PageSize(27.94, 43.18);
    public static final PageSize LEDGER = TABLOID.getLandscape();
    private final double a;
    private final double b;
    private final double c;
    private final double d;

    public PageSize(double d2, double d3, double d4, double d5) {
        this.a = d2;
        this.b = d3;
        this.c = d4;
        this.d = d5;
    }

    public PageSize(double d2, double d3) {
        this(0.0, 0.0, d2, d3);
    }

    public PageSize(Rectangle2D rectangle2D) {
        this(rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight());
    }

    public PageSize getPortrait() {
        if (this.c <= this.d) {
            return this;
        }
        return new PageSize(this.a, this.b, this.d, this.c);
    }

    public PageSize getLandscape() {
        if (this.c >= this.d) {
            return this;
        }
        return new PageSize(this.a, this.b, this.d, this.c);
    }

    public double getX() {
        return this.a;
    }

    public double getY() {
        return this.b;
    }

    public double getWidth() {
        return this.c;
    }

    public double getHeight() {
        return this.d;
    }
}

