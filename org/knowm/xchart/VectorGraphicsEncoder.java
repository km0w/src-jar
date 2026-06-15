/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import de.erichseifert.vectorgraphics2d.Document;
import de.erichseifert.vectorgraphics2d.Processor;
import de.erichseifert.vectorgraphics2d.VectorGraphics2D;
import de.erichseifert.vectorgraphics2d.eps.EPSProcessor;
import de.erichseifert.vectorgraphics2d.intermediate.CommandSequence;
import de.erichseifert.vectorgraphics2d.svg.SVGProcessor;
import de.erichseifert.vectorgraphics2d.util.PageSize;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.knowm.xchart.PdfboxGraphicsEncoder;
import org.knowm.xchart.internal.chartpart.Chart;

public final class VectorGraphicsEncoder {
    private VectorGraphicsEncoder() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void saveVectorGraphic(Chart chart, String fileName, VectorGraphicsFormat vectorGraphicsFormat) throws IOException {
        try (FileOutputStream file = new FileOutputStream(VectorGraphicsEncoder.addFileExtension(fileName, vectorGraphicsFormat));){
            VectorGraphicsEncoder.saveVectorGraphic(chart, file, vectorGraphicsFormat);
        }
    }

    public static void saveVectorGraphic(Chart chart, OutputStream os, VectorGraphicsFormat vectorGraphicsFormat) throws IOException {
        Processor p;
        switch (vectorGraphicsFormat) {
            case EPS: {
                p = new EPSProcessor();
                break;
            }
            case PDF: {
                p = new PDFBoxProcessor();
                break;
            }
            case SVG: {
                p = new SVGProcessor();
                break;
            }
            default: {
                throw new UnsupportedOperationException("Unsupported vector graphics format: " + (Object)((Object)vectorGraphicsFormat));
            }
        }
        if (VectorGraphicsFormat.PDF != vectorGraphicsFormat) {
            VectorGraphics2D vg2d = new VectorGraphics2D();
            CommandSequence commands = vg2d.getCommands();
            chart.paint(vg2d, chart.getWidth(), chart.getHeight());
            PageSize pageSize = new PageSize(0.0, 0.0, chart.getWidth(), chart.getHeight());
            Document doc = p.getDocument(commands, pageSize);
            doc.writeTo(os);
        } else {
            ((PDFBoxProcessor)p).savePdf(chart, os);
        }
    }

    public static String addFileExtension(String fileName, VectorGraphicsFormat vectorGraphicsFormat) {
        String fileNameWithFileExtension = fileName;
        String newFileExtension = "." + vectorGraphicsFormat.toString().toLowerCase();
        if (fileName.length() <= newFileExtension.length() || !fileName.substring(fileName.length() - newFileExtension.length(), fileName.length()).equalsIgnoreCase(newFileExtension)) {
            fileNameWithFileExtension = fileName + newFileExtension;
        }
        return fileNameWithFileExtension;
    }

    public static enum VectorGraphicsFormat {
        EPS,
        PDF,
        SVG;

    }

    private static class PDFBoxProcessor
    implements Processor {
        private PDFBoxProcessor() {
        }

        @Override
        public Document getDocument(CommandSequence arg0, PageSize arg1) {
            return null;
        }

        public void savePdf(Chart chart, OutputStream os) throws IOException {
            PdfboxGraphicsEncoder.savePdfboxGraphics(chart, os);
        }
    }
}

