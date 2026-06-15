/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderEffectDictionary;

public abstract class PDAnnotationSquareCircle
extends PDAnnotationMarkup {
    protected PDAnnotationSquareCircle(String subType) {
        this.setSubtype(subType);
    }

    protected PDAnnotationSquareCircle(COSDictionary dict) {
        super(dict);
    }

    @Override
    public abstract void constructAppearances();

    public void setInteriorColor(PDColor ic) {
        this.getCOSObject().setItem(COSName.IC, (COSBase)ic.toCOSArray());
    }

    public PDColor getInteriorColor() {
        return this.getColor(COSName.IC);
    }

    public void setBorderEffect(PDBorderEffectDictionary be) {
        this.getCOSObject().setItem(COSName.BE, (COSObjectable)be);
    }

    public PDBorderEffectDictionary getBorderEffect() {
        COSDictionary borderEffect = this.getCOSObject().getCOSDictionary(COSName.BE);
        return borderEffect != null ? new PDBorderEffectDictionary(borderEffect) : null;
    }

    public void setRectDifference(PDRectangle rd) {
        this.getCOSObject().setItem(COSName.RD, (COSObjectable)rd);
    }

    public PDRectangle getRectDifference() {
        COSArray difference = this.getCOSObject().getCOSArray(COSName.RD);
        return difference != null ? new PDRectangle(difference) : null;
    }

    public void setRectDifferences(float difference) {
        this.setRectDifferences(difference, difference, difference, difference);
    }

    public void setRectDifferences(float differenceLeft, float differenceTop, float differenceRight, float differenceBottom) {
        COSArray margins = new COSArray();
        margins.add(new COSFloat(differenceLeft));
        margins.add(new COSFloat(differenceTop));
        margins.add(new COSFloat(differenceRight));
        margins.add(new COSFloat(differenceBottom));
        this.getCOSObject().setItem(COSName.RD, (COSBase)margins);
    }

    public float[] getRectDifferences() {
        COSArray margin = this.getCOSObject().getCOSArray(COSName.RD);
        return margin != null ? margin.toFloatArray() : new float[]{};
    }
}

