/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdfparser.xref;

import org.apache.pdfbox.pdfparser.xref.XReferenceEntry;
import org.apache.pdfbox.pdfparser.xref.XReferenceType;

public abstract class AbstractXReference
implements XReferenceEntry {
    private final XReferenceType type;

    protected AbstractXReference(XReferenceType type) {
        this.type = type;
    }

    @Override
    public XReferenceType getType() {
        return this.type;
    }

    @Override
    public long getFirstColumnValue() {
        return this.getType().getNumericValue();
    }

    @Override
    public int compareTo(XReferenceEntry xReferenceEntry) {
        if (this.getReferencedKey() == null) {
            return -1;
        }
        if (xReferenceEntry == null || xReferenceEntry.getReferencedKey() == null) {
            return 1;
        }
        return this.getReferencedKey().compareTo(xReferenceEntry.getReferencedKey());
    }
}

