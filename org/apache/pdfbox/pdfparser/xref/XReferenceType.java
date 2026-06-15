/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdfparser.xref;

public enum XReferenceType {
    FREE(0),
    NORMAL(1),
    OBJECT_STREAM_ENTRY(2);

    private final int numericValue;

    private XReferenceType(int numericValue) {
        this.numericValue = numericValue;
    }

    public int getNumericValue() {
        return this.numericValue;
    }
}

