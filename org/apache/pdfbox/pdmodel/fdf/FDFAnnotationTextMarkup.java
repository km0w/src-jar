/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotation;
import org.w3c.dom.Element;

public abstract class FDFAnnotationTextMarkup
extends FDFAnnotation {
    public FDFAnnotationTextMarkup() {
    }

    public FDFAnnotationTextMarkup(COSDictionary a2) {
        super(a2);
    }

    public FDFAnnotationTextMarkup(Element element) throws IOException {
        super(element);
        String coords = element.getAttribute("coords");
        if (coords == null || coords.isEmpty()) {
            throw new IOException("Error: missing attribute 'coords'");
        }
        String[] coordsValues = coords.split(",");
        if (coordsValues.length < 8) {
            throw new IOException("Error: too little numbers in attribute 'coords'");
        }
        float[] values2 = new float[coordsValues.length];
        for (int i2 = 0; i2 < coordsValues.length; ++i2) {
            values2[i2] = Float.parseFloat(coordsValues[i2]);
        }
        this.setCoords(values2);
    }

    public void setCoords(float[] coords) {
        COSArray newQuadPoints = new COSArray();
        newQuadPoints.setFloatArray(coords);
        this.annot.setItem(COSName.QUADPOINTS, (COSBase)newQuadPoints);
    }

    public float[] getCoords() {
        COSArray quadPoints = this.annot.getCOSArray(COSName.QUADPOINTS);
        if (quadPoints != null) {
            return quadPoints.toFloatArray();
        }
        return null;
    }
}

