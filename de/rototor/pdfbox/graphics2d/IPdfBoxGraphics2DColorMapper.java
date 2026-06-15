/*
 * Decompiled with CFR 0.152.
 */
package de.rototor.pdfbox.graphics2d;

import java.awt.Color;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;

public interface IPdfBoxGraphics2DColorMapper {
    public PDColor mapColor(Color var1, IColorMapperEnv var2);

    public static interface IColorMapperEnv {
        public PDPageContentStream getContentStream();

        public PDResources getResources();
    }
}

