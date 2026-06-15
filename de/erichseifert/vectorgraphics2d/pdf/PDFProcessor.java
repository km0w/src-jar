/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.pdf;

import de.erichseifert.vectorgraphics2d.Document;
import de.erichseifert.vectorgraphics2d.Processor;
import de.erichseifert.vectorgraphics2d.intermediate.CommandSequence;
import de.erichseifert.vectorgraphics2d.intermediate.filters.AbsoluteToRelativeTransformsFilter;
import de.erichseifert.vectorgraphics2d.intermediate.filters.FillPaintedShapeAsImageFilter;
import de.erichseifert.vectorgraphics2d.intermediate.filters.StateChangeGroupingFilter;
import de.erichseifert.vectorgraphics2d.pdf.b;
import de.erichseifert.vectorgraphics2d.util.PageSize;

public class PDFProcessor
implements Processor {
    private final boolean a;

    public PDFProcessor() {
        this(true);
    }

    public PDFProcessor(boolean bl) {
        this.a = bl;
    }

    public boolean isCompressed() {
        return this.a;
    }

    @Override
    public Document getDocument(CommandSequence commandSequence, PageSize pageSize) {
        commandSequence = new AbsoluteToRelativeTransformsFilter(commandSequence);
        commandSequence = new FillPaintedShapeAsImageFilter(commandSequence);
        commandSequence = new StateChangeGroupingFilter(commandSequence);
        return new b(commandSequence, pageSize, this.isCompressed());
    }
}

