/*
 * Decompiled with CFR 0.152.
 */
package de.rototor.pdfbox.graphics2d;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.io.IOException;
import java.text.AttributedCharacterIterator;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public interface IPdfBoxGraphics2DFontTextDrawer {
    public boolean canDrawText(AttributedCharacterIterator var1, IFontTextDrawerEnv var2) throws IOException, FontFormatException;

    public void drawText(AttributedCharacterIterator var1, IFontTextDrawerEnv var2) throws IOException, FontFormatException;

    public FontMetrics getFontMetrics(Font var1, IFontTextDrawerEnv var2) throws IOException, FontFormatException;

    public static interface IFontTextDrawerEnv {
        public PDDocument getDocument();

        public PDPageContentStream getContentStream();

        public Font getFont();

        public Paint getPaint();

        public void applyPaint(Paint var1, Shape var2) throws IOException;

        public FontRenderContext getFontRenderContext();

        public PDRectangle getGraphicsBBox();

        public PDResources getResources();

        public Graphics2D getCalculationGraphics();

        public void applyStroke(Stroke var1) throws IOException;

        public AffineTransform getCurrentEffectiveTransform();
    }
}

