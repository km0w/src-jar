/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d;

import de.erichseifert.vectorgraphics2d.Processor;
import de.erichseifert.vectorgraphics2d.eps.EPSProcessor;
import de.erichseifert.vectorgraphics2d.pdf.PDFProcessor;
import de.erichseifert.vectorgraphics2d.svg.SVGProcessor;

public abstract class Processors {
    Processors() {
        throw new UnsupportedOperationException();
    }

    public static Processor get(String string) {
        if (string == null) {
            throw new NullPointerException("Format cannot be null.");
        }
        switch (string) {
            case "eps": {
                return new EPSProcessor();
            }
            case "pdf": {
                return new PDFProcessor(true);
            }
            case "svg": {
                return new SVGProcessor();
            }
        }
        throw new IllegalArgumentException("Unknown format \"" + string + "\"");
    }
}

