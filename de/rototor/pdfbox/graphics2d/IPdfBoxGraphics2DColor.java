/*
 * Decompiled with CFR 0.152.
 */
package de.rototor.pdfbox.graphics2d;

import org.apache.pdfbox.pdmodel.graphics.color.PDColor;

public interface IPdfBoxGraphics2DColor {
    public PDColor toPDColor();

    public boolean isOverprint();
}

