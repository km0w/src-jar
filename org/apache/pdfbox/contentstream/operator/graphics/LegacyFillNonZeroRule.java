/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.contentstream.operator.graphics;

import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.graphics.FillNonZeroRule;

public final class LegacyFillNonZeroRule
extends FillNonZeroRule {
    public LegacyFillNonZeroRule(PDFGraphicsStreamEngine context) {
        super(context);
    }

    @Override
    public String getName() {
        return "F";
    }
}

