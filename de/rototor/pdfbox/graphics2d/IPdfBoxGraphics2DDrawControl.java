/*
 * Decompiled with CFR 0.152.
 */
package de.rototor.pdfbox.graphics2d;

import de.rototor.pdfbox.graphics2d.PdfBoxGraphics2D;
import java.awt.Paint;
import java.awt.Shape;

public interface IPdfBoxGraphics2DDrawControl {
    public Shape transformShapeBeforeFill(Shape var1, IDrawControlEnv var2);

    public Shape transformShapeBeforeDraw(Shape var1, IDrawControlEnv var2);

    public void afterShapeFill(Shape var1, IDrawControlEnv var2);

    public void afterShapeDraw(Shape var1, IDrawControlEnv var2);

    public static interface IDrawControlEnv {
        public Paint getPaint();

        public PdfBoxGraphics2D getGraphics();
    }
}

