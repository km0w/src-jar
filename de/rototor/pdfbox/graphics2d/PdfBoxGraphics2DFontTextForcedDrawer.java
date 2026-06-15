/*
 * Decompiled with CFR 0.152.
 */
package de.rototor.pdfbox.graphics2d;

import de.rototor.pdfbox.graphics2d.IPdfBoxGraphics2DFontTextDrawer;
import de.rototor.pdfbox.graphics2d.PdfBoxGraphics2DFontTextDrawerDefaultFonts;
import java.text.AttributedCharacterIterator;

public class PdfBoxGraphics2DFontTextForcedDrawer
extends PdfBoxGraphics2DFontTextDrawerDefaultFonts {
    @Override
    public boolean canDrawText(AttributedCharacterIterator iterator2, IPdfBoxGraphics2DFontTextDrawer.IFontTextDrawerEnv env) {
        return true;
    }
}

