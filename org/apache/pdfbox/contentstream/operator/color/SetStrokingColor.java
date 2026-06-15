/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.color.SetColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;

public class SetStrokingColor
extends SetColor {
    public SetStrokingColor(PDFStreamEngine context) {
        super(context);
    }

    @Override
    protected PDColor getColor() {
        return this.getContext().getGraphicsState().getStrokingColor();
    }

    @Override
    protected void setColor(PDColor color) {
        this.getContext().getGraphicsState().setStrokingColor(color);
    }

    @Override
    protected PDColorSpace getColorSpace() {
        return this.getContext().getGraphicsState().getStrokingColorSpace();
    }

    @Override
    public String getName() {
        return "SC";
    }
}

