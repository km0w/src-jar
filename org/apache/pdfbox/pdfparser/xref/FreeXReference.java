/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdfparser.xref;

import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.pdfparser.xref.AbstractXReference;
import org.apache.pdfbox.pdfparser.xref.XReferenceType;

public class FreeXReference
extends AbstractXReference {
    public static final FreeXReference NULL_ENTRY = new FreeXReference(new COSObjectKey(0L, 65535), 0L);
    private final COSObjectKey key;
    private final long nextFreeObject;

    public FreeXReference(COSObjectKey key, long nextFreeObject) {
        super(XReferenceType.FREE);
        this.key = key;
        this.nextFreeObject = nextFreeObject;
    }

    @Override
    public COSObjectKey getReferencedKey() {
        return this.key;
    }

    @Override
    public long getSecondColumnValue() {
        return this.nextFreeObject;
    }

    @Override
    public long getThirdColumnValue() {
        return this.getReferencedKey().getGeneration();
    }

    public String toString() {
        return "FreeReference{key=" + this.key + ", nextFreeObject=" + this.nextFreeObject + ", type=" + this.getType().getNumericValue() + " }";
    }
}

