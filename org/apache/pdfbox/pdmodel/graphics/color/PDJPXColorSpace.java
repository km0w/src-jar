/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;

public final class PDJPXColorSpace
extends PDColorSpace {
    private final ColorSpace awtColorSpace;

    public PDJPXColorSpace(ColorSpace colorSpace) {
        this.awtColorSpace = colorSpace;
    }

    @Override
    public String getName() {
        return "JPX";
    }

    @Override
    public int getNumberOfComponents() {
        return this.awtColorSpace.getNumComponents();
    }

    @Override
    public float[] getDefaultDecode(int bitsPerComponent) {
        int n = this.getNumberOfComponents();
        float[] decode2 = new float[n * 2];
        for (int i2 = 0; i2 < n; ++i2) {
            decode2[i2 * 2] = this.awtColorSpace.getMinValue(i2);
            decode2[i2 * 2 + 1] = this.awtColorSpace.getMaxValue(i2);
        }
        return decode2;
    }

    @Override
    public PDColor getInitialColor() {
        throw new UnsupportedOperationException("JPX color spaces don't support drawing");
    }

    @Override
    public float[] toRGB(float[] value) {
        throw new UnsupportedOperationException("JPX color spaces don't support drawing");
    }

    @Override
    public BufferedImage toRGBImage(WritableRaster raster) throws IOException {
        return this.toRGBImageAWT(raster, this.awtColorSpace);
    }

    @Override
    public BufferedImage toRawImage(WritableRaster raster) {
        return this.toRawImage(raster, this.awtColorSpace);
    }

    @Override
    public COSBase getCOSObject() {
        throw new UnsupportedOperationException("JPX color spaces don't have COS objects");
    }
}

