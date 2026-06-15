/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.eps;

import de.erichseifert.vectorgraphics2d.Document;
import de.erichseifert.vectorgraphics2d.Processor;
import de.erichseifert.vectorgraphics2d.eps.a;
import de.erichseifert.vectorgraphics2d.intermediate.CommandSequence;
import de.erichseifert.vectorgraphics2d.intermediate.filters.FillPaintedShapeAsImageFilter;
import de.erichseifert.vectorgraphics2d.util.PageSize;

public class EPSProcessor
implements Processor {
    @Override
    public Document getDocument(CommandSequence commandSequence, PageSize pageSize) {
        commandSequence = new FillPaintedShapeAsImageFilter(commandSequence);
        return new a(commandSequence, pageSize);
    }
}

