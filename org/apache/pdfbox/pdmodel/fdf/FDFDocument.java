/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.fdf;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdfwriter.COSWriter;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.fdf.FDFCatalog;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class FDFDocument
implements Closeable {
    private final COSDocument document;

    public FDFDocument() {
        this.document = new COSDocument();
        this.document.getDocumentState().setParsing(false);
        this.document.setVersion(1.2f);
        this.document.setTrailer(new COSDictionary());
        FDFCatalog catalog = new FDFCatalog();
        this.setCatalog(catalog);
    }

    public FDFDocument(COSDocument doc) {
        this.document = doc;
        this.document.getDocumentState().setParsing(false);
    }

    public FDFDocument(Document doc) throws IOException {
        this();
        Element xfdf = doc.getDocumentElement();
        if (!xfdf.getNodeName().equals("xfdf")) {
            throw new IOException("Error while importing xfdf document, root should be 'xfdf' and not '" + xfdf.getNodeName() + "'");
        }
        FDFCatalog cat = new FDFCatalog(xfdf);
        this.setCatalog(cat);
    }

    public void writeXML(Writer output) throws IOException {
        output.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        output.write("<xfdf xmlns=\"http://ns.adobe.com/xfdf/\" xml:space=\"preserve\">\n");
        this.getCatalog().writeXML(output);
        output.write("</xfdf>\n");
    }

    public COSDocument getDocument() {
        return this.document;
    }

    public FDFCatalog getCatalog() {
        FDFCatalog retval = null;
        COSDictionary trailer = this.document.getTrailer();
        COSDictionary root = trailer.getCOSDictionary(COSName.ROOT);
        if (root == null) {
            retval = new FDFCatalog();
            this.setCatalog(retval);
        } else {
            retval = new FDFCatalog(root);
        }
        return retval;
    }

    public final void setCatalog(FDFCatalog cat) {
        COSDictionary trailer = this.document.getTrailer();
        trailer.setItem(COSName.ROOT, (COSObjectable)cat);
    }

    public void save(File fileName) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(fileName);){
            this.save(fos);
        }
    }

    public void save(String fileName) throws IOException {
        this.save(new File(fileName));
    }

    public void save(OutputStream output) throws IOException {
        COSWriter writer = new COSWriter(output);
        writer.write(this);
    }

    public void saveXFDF(File fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter((OutputStream)new FileOutputStream(fileName), StandardCharsets.UTF_8));){
            this.saveXFDF(writer);
        }
    }

    public void saveXFDF(String fileName) throws IOException {
        this.saveXFDF(new File(fileName));
    }

    public void saveXFDF(Writer output) throws IOException {
        try {
            this.writeXML(output);
        }
        finally {
            if (output != null) {
                output.close();
            }
        }
    }

    @Override
    public void close() throws IOException {
        this.document.close();
    }
}

