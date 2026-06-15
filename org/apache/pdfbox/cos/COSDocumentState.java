/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.cos;

public class COSDocumentState {
    private boolean parsing = true;

    public void setParsing(boolean parsing) {
        this.parsing = parsing;
    }

    public boolean isAcceptingUpdates() {
        return !this.parsing;
    }
}

