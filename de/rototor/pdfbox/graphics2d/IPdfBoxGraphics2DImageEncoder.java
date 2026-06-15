/*
 * Decompiled with CFR 0.152.
 */
package de.rototor.pdfbox.graphics2d;

import java.awt.Image;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

public interface IPdfBoxGraphics2DImageEncoder {
    public PDImageXObject encodeImage(PDDocument var1, PDPageContentStream var2, Image var3, IPdfBoxGraphics2DImageEncoderEnv var4);

    public static interface IPdfBoxGraphics2DImageEncoderEnv {
        public ImageInterpolation getImageInterpolation();

        public static enum ImageInterpolation {
            NearestNeigbor,
            Interpolate;

        }
    }
}

