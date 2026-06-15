/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType2;
import org.apache.pdfbox.pdmodel.graphics.shading.ShadingContext;
import org.apache.pdfbox.util.Matrix;

public class AxialShadingContext
extends ShadingContext {
    private static final Log LOG = LogFactory.getLog(AxialShadingContext.class);
    private PDShadingType2 axialShadingType;
    private final float[] coords;
    private final float[] domain;
    private final boolean[] extend;
    private final double x1x0;
    private final double y1y0;
    private final float d1d0;
    private final double denom;
    private final int factor;
    private final int[] colorTable;
    private AffineTransform rat;

    public AxialShadingContext(PDShadingType2 shading, ColorModel colorModel, AffineTransform xform, Matrix matrix, Rectangle deviceBounds) throws IOException {
        super(shading, colorModel, xform, matrix);
        this.axialShadingType = shading;
        this.coords = shading.getCoords().toFloatArray();
        this.domain = shading.getDomain() != null ? shading.getDomain().toFloatArray() : new float[]{0.0f, 1.0f};
        COSArray extendValues = shading.getExtend();
        if (extendValues != null) {
            this.extend = new boolean[2];
            this.extend[0] = ((COSBoolean)extendValues.getObject(0)).getValue();
            this.extend[1] = ((COSBoolean)extendValues.getObject(1)).getValue();
        } else {
            this.extend = new boolean[]{false, false};
        }
        this.x1x0 = this.coords[2] - this.coords[0];
        this.y1y0 = this.coords[3] - this.coords[1];
        this.d1d0 = this.domain[1] - this.domain[0];
        this.denom = Math.pow(this.x1x0, 2.0) + Math.pow(this.y1y0, 2.0);
        try {
            this.rat = matrix.createAffineTransform().createInverse();
            this.rat.concatenate(xform.createInverse());
        }
        catch (NoninvertibleTransformException ex) {
            LOG.error(ex.getMessage() + ", matrix: " + matrix, ex);
            this.rat = new AffineTransform();
        }
        AffineTransform shadingToDevice = (AffineTransform)xform.clone();
        shadingToDevice.concatenate(matrix.createAffineTransform());
        double dist = Math.sqrt(Math.pow(deviceBounds.getMaxX() - deviceBounds.getMinX(), 2.0) + Math.pow(deviceBounds.getMaxY() - deviceBounds.getMinY(), 2.0));
        this.factor = (int)Math.ceil(dist);
        this.colorTable = this.calcColorTable();
    }

    private int[] calcColorTable() throws IOException {
        int[] map2 = new int[this.factor + 1];
        if (this.factor == 0 || Float.compare(this.d1d0, 0.0f) == 0) {
            float[] values2 = this.axialShadingType.evalFunction(this.domain[0]);
            map2[0] = this.convertToRGB(values2);
        } else {
            for (int i2 = 0; i2 <= this.factor; ++i2) {
                float t = this.domain[0] + this.d1d0 * (float)i2 / (float)this.factor;
                float[] values3 = this.axialShadingType.evalFunction(t);
                map2[i2] = this.convertToRGB(values3);
            }
        }
        return map2;
    }

    @Override
    public void dispose() {
        super.dispose();
        this.axialShadingType = null;
    }

    @Override
    public Raster getRaster(int x, int y, int w, int h) {
        WritableRaster raster = this.getColorModel().createCompatibleWritableRaster(w, h);
        int[] data = new int[w * h * 4];
        float[] values2 = new float[2];
        for (int j = 0; j < h; ++j) {
            for (int i2 = 0; i2 < w; ++i2) {
                int value;
                boolean useBackground = false;
                values2[0] = x + i2;
                values2[1] = y + j;
                this.rat.transform(values2, 0, values2, 0, 1);
                double inputValue = this.x1x0 * (double)(values2[0] - this.coords[0]) + this.y1y0 * (double)(values2[1] - this.coords[1]);
                if (Double.compare(this.denom, 0.0) == 0) {
                    if (this.getBackground() == null) continue;
                    useBackground = true;
                } else {
                    inputValue /= this.denom;
                }
                if (inputValue < 0.0) {
                    if (this.extend[0]) {
                        inputValue = this.domain[0];
                    } else {
                        if (this.getBackground() == null) continue;
                        useBackground = true;
                    }
                } else if (inputValue > 1.0) {
                    if (this.extend[1]) {
                        inputValue = this.domain[1];
                    } else {
                        if (this.getBackground() == null) continue;
                        useBackground = true;
                    }
                }
                if (useBackground) {
                    value = this.getRgbBackground();
                } else {
                    int key = (int)(inputValue * (double)this.factor);
                    value = this.colorTable[key];
                }
                int index = (j * w + i2) * 4;
                data[index] = value & 0xFF;
                data[index + 1] = (value >>= 8) & 0xFF;
                data[index + 2] = (value >>= 8) & 0xFF;
                data[index + 3] = 255;
            }
        }
        raster.setPixels(0, 0, w, h, data);
        return raster;
    }

    public float[] getCoords() {
        return this.coords;
    }

    public float[] getDomain() {
        return this.domain;
    }

    public boolean[] getExtend() {
        return this.extend;
    }

    public PDFunction getFunction() throws IOException {
        return this.axialShadingType.getFunction();
    }
}

