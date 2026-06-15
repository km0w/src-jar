/*
 * Decompiled with CFR 0.152.
 */
package de.rototor.pdfbox.graphics2d;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.multipdf.PDFCloneUtility;
import org.apache.pdfbox.pdmodel.PDDocument;

class InternalCOSCloner
extends PDFCloneUtility {
    public InternalCOSCloner(PDDocument dest) {
        super(dest);
    }

    @Override
    public <TCOSBase extends COSBase> TCOSBase cloneForNewDocument(TCOSBase base) throws IOException {
        return super.cloneForNewDocument(base);
    }
}

