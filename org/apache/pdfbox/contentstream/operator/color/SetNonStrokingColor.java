/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.color.SetColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;

public class SetNonStrokingColor
extends SetColor {
    public SetNonStrokingColor(PDFStreamEngine context) {
        super(context);
    }

    @Override
    protected PDColor getColor() {
        return this.getContext().getGraphicsState().getNonStrokingColor();
    }

    @Override
    protected void setColor(PDColor color) {
        this.getContext().getGraphicsState().setNonStrokingColor(color);
    }

    @Override
    protected PDColorSpace getColorSpace() {
        return this.getContext().getGraphicsState().getNonStrokingColorSpace();
    }

    @Override
    public String getName() {
        return "sc";
    }
}

