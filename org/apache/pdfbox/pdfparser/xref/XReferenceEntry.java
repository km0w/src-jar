/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdfparser.xref;

import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.pdfparser.xref.XReferenceType;

public interface XReferenceEntry
extends Comparable<XReferenceEntry> {
    public XReferenceType getType();

    public COSObjectKey getReferencedKey();

    public long getFirstColumnValue();

    public long getSecondColumnValue();

    public long getThirdColumnValue();
}

