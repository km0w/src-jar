/*
 * Decompiled with CFR 0.152.
 */
package de.rototor.pdfbox.graphics2d;

import de.rototor.pdfbox.graphics2d.IPdfBoxGraphics2DDrawControl;
import java.awt.Shape;

public class PdfBoxGraphics2DDrawControlDefault
implements IPdfBoxGraphics2DDrawControl {
    public static final PdfBoxGraphics2DDrawControlDefault INSTANCE = new PdfBoxGraphics2DDrawControlDefault();

    protected PdfBoxGraphics2DDrawControlDefault() {
    }

    @Override
    public Shape transformShapeBeforeFill(Shape shape, IPdfBoxGraphics2DDrawControl.IDrawControlEnv env) {
        return shape;
    }

    @Override
    public Shape transformShapeBeforeDraw(Shape shape, IPdfBoxGraphics2DDrawControl.IDrawControlEnv env) {
        return shape;
    }

    @Override
    public void afterShapeFill(Shape shape, IPdfBoxGraphics2DDrawControl.IDrawControlEnv env) {
    }

    @Override
    public void afterShapeDraw(Shape shape, IPdfBoxGraphics2DDrawControl.IDrawControlEnv env) {
    }
}

