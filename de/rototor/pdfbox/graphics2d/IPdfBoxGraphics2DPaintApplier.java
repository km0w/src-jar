/*
 * Decompiled with CFR 0.152.
 */
package de.rototor.pdfbox.graphics2d;

import de.rototor.pdfbox.graphics2d.IPdfBoxGraphics2DColorMapper;
import de.rototor.pdfbox.graphics2d.IPdfBoxGraphics2DImageEncoder;
import de.rototor.pdfbox.graphics2d.PdfBoxGraphics2D;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Paint;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;

public interface IPdfBoxGraphics2DPaintApplier {
    public PDShading applyPaint(Paint var1, PDPageContentStream var2, AffineTransform var3, IPaintEnv var4) throws IOException;

    public static interface IPaintEnv {
        public IPdfBoxGraphics2DColorMapper getColorMapper();

        public IPdfBoxGraphics2DImageEncoder getImageEncoder();

        public PDDocument getDocument();

        public PDResources getResources();

        public Composite getComposite();

        public PdfBoxGraphics2D getGraphics2D();

        public Color getXORMode();

        public Shape getShapeToDraw();

        public void ensureShapeIsWalked() throws IOException;
    }
}

