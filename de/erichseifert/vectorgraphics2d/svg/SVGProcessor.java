/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.svg;

import de.erichseifert.vectorgraphics2d.Document;
import de.erichseifert.vectorgraphics2d.Processor;
import de.erichseifert.vectorgraphics2d.intermediate.CommandSequence;
import de.erichseifert.vectorgraphics2d.intermediate.filters.FillPaintedShapeAsImageFilter;
import de.erichseifert.vectorgraphics2d.intermediate.filters.StateChangeGroupingFilter;
import de.erichseifert.vectorgraphics2d.svg.a;
import de.erichseifert.vectorgraphics2d.util.PageSize;

public class SVGProcessor
implements Processor {
    @Override
    public Document getDocument(CommandSequence commandSequence, PageSize pageSize) {
        commandSequence = new FillPaintedShapeAsImageFilter(commandSequence);
        commandSequence = new StateChangeGroupingFilter(commandSequence);
        return new a(commandSequence, pageSize);
    }
}

