/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.util;

import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.util.Vector;

public final class Matrix
implements Cloneable {
    public static final int SIZE = 9;
    private float[] single;

    public Matrix() {
        this.single = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    private Matrix(float[] src) {
        this.single = src;
    }

    private Matrix(COSArray array) {
        this.single = new float[9];
        this.single[0] = ((COSNumber)array.getObject(0)).floatValue();
        this.single[1] = ((COSNumber)array.getObject(1)).floatValue();
        this.single[3] = ((COSNumber)array.getObject(2)).floatValue();
        this.single[4] = ((COSNumber)array.getObject(3)).floatValue();
        this.single[6] = ((COSNumber)array.getObject(4)).floatValue();
        this.single[7] = ((COSNumber)array.getObject(5)).floatValue();
        this.single[8] = 1.0f;
    }

    public Matrix(float a2, float b2, float c2, float d2, float e2, float f) {
        this.single = new float[9];
        this.single[0] = a2;
        this.single[1] = b2;
        this.single[3] = c2;
        this.single[4] = d2;
        this.single[6] = e2;
        this.single[7] = f;
        this.single[8] = 1.0f;
    }

    public Matrix(AffineTransform at) {
        this.single = new float[9];
        this.single[0] = (float)at.getScaleX();
        this.single[1] = (float)at.getShearY();
        this.single[3] = (float)at.getShearX();
        this.single[4] = (float)at.getScaleY();
        this.single[6] = (float)at.getTranslateX();
        this.single[7] = (float)at.getTranslateY();
        this.single[8] = 1.0f;
    }

    public static Matrix createMatrix(COSBase base) {
        if (!(base instanceof COSArray)) {
            return new Matrix();
        }
        COSArray array = (COSArray)base;
        if (array.size() < 6) {
            return new Matrix();
        }
        for (int i2 = 0; i2 < 6; ++i2) {
            if (array.getObject(i2) instanceof COSNumber) continue;
            return new Matrix();
        }
        return new Matrix(array);
    }

    public AffineTransform createAffineTransform() {
        return new AffineTransform(this.single[0], this.single[1], this.single[3], this.single[4], this.single[6], this.single[7]);
    }

    public float getValue(int row, int column) {
        return this.single[row * 3 + column];
    }

    public void setValue(int row, int column, float value) {
        this.single[row * 3 + column] = value;
    }

    public float[][] getValues() {
        float[][] retval = new float[3][3];
        retval[0][0] = this.single[0];
        retval[0][1] = this.single[1];
        retval[0][2] = this.single[2];
        retval[1][0] = this.single[3];
        retval[1][1] = this.single[4];
        retval[1][2] = this.single[5];
        retval[2][0] = this.single[6];
        retval[2][1] = this.single[7];
        retval[2][2] = this.single[8];
        return retval;
    }

    public void concatenate(Matrix matrix) {
        this.single = this.checkFloatValues(this.multiplyArrays(matrix.single, this.single));
    }

    public void translate(Vector vector) {
        this.translate(vector.getX(), vector.getY());
    }

    public void translate(float tx, float ty) {
        this.single[6] = this.single[6] + (tx * this.single[0] + ty * this.single[3]);
        this.single[7] = this.single[7] + (tx * this.single[1] + ty * this.single[4]);
        this.single[8] = this.single[8] + (tx * this.single[2] + ty * this.single[5]);
        this.checkFloatValues(this.single);
    }

    public void scale(float sx, float sy) {
        this.single[0] = this.single[0] * sx;
        this.single[1] = this.single[1] * sx;
        this.single[2] = this.single[2] * sx;
        this.single[3] = this.single[3] * sy;
        this.single[4] = this.single[4] * sy;
        this.single[5] = this.single[5] * sy;
        this.checkFloatValues(this.single);
    }

    public void rotate(double theta) {
        this.concatenate(Matrix.getRotateInstance(theta, 0.0f, 0.0f));
    }

    public Matrix multiply(Matrix other) {
        return new Matrix(this.checkFloatValues(this.multiplyArrays(this.single, other.single)));
    }

    private float[] checkFloatValues(float[] values2) {
        if (!(Float.isFinite(values2[0]) && Float.isFinite(values2[1]) && Float.isFinite(values2[2]) && Float.isFinite(values2[3]) && Float.isFinite(values2[4]) && Float.isFinite(values2[5]) && Float.isFinite(values2[6]) && Float.isFinite(values2[7]) && Float.isFinite(values2[8]))) {
            throw new IllegalArgumentException("Multiplying two matrices produces illegal values");
        }
        return values2;
    }

    private float[] multiplyArrays(float[] a2, float[] b2) {
        float[] c2 = new float[]{a2[0] * b2[0] + a2[1] * b2[3] + a2[2] * b2[6], a2[0] * b2[1] + a2[1] * b2[4] + a2[2] * b2[7], a2[0] * b2[2] + a2[1] * b2[5] + a2[2] * b2[8], a2[3] * b2[0] + a2[4] * b2[3] + a2[5] * b2[6], a2[3] * b2[1] + a2[4] * b2[4] + a2[5] * b2[7], a2[3] * b2[2] + a2[4] * b2[5] + a2[5] * b2[8], a2[6] * b2[0] + a2[7] * b2[3] + a2[8] * b2[6], a2[6] * b2[1] + a2[7] * b2[4] + a2[8] * b2[7], a2[6] * b2[2] + a2[7] * b2[5] + a2[8] * b2[8]};
        return c2;
    }

    public void transform(Point2D point) {
        float x = (float)point.getX();
        float y = (float)point.getY();
        float a2 = this.single[0];
        float b2 = this.single[1];
        float c2 = this.single[3];
        float d2 = this.single[4];
        float e2 = this.single[6];
        float f = this.single[7];
        point.setLocation(x * a2 + y * c2 + e2, x * b2 + y * d2 + f);
    }

    public Point2D.Float transformPoint(float x, float y) {
        float a2 = this.single[0];
        float b2 = this.single[1];
        float c2 = this.single[3];
        float d2 = this.single[4];
        float e2 = this.single[6];
        float f = this.single[7];
        return new Point2D.Float(x * a2 + y * c2 + e2, x * b2 + y * d2 + f);
    }

    public Vector transform(Vector vector) {
        float a2 = this.single[0];
        float b2 = this.single[1];
        float c2 = this.single[3];
        float d2 = this.single[4];
        float e2 = this.single[6];
        float f = this.single[7];
        float x = vector.getX();
        float y = vector.getY();
        return new Vector(x * a2 + y * c2 + e2, x * b2 + y * d2 + f);
    }

    public static Matrix getScaleInstance(float x, float y) {
        return new Matrix(x, 0.0f, 0.0f, y, 0.0f, 0.0f);
    }

    public static Matrix getTranslateInstance(float x, float y) {
        return new Matrix(1.0f, 0.0f, 0.0f, 1.0f, x, y);
    }

    public static Matrix getRotateInstance(double theta, float tx, float ty) {
        float cosTheta = (float)Math.cos(theta);
        float sinTheta = (float)Math.sin(theta);
        return new Matrix(cosTheta, sinTheta, -sinTheta, cosTheta, tx, ty);
    }

    public static Matrix concatenate(Matrix a2, Matrix b2) {
        return b2.multiply(a2);
    }

    public Matrix clone() {
        return new Matrix((float[])this.single.clone());
    }

    public float getScalingFactorX() {
        if (Float.compare(this.single[1], 0.0f) != 0) {
            return (float)Math.sqrt(Math.pow(this.single[0], 2.0) + Math.pow(this.single[1], 2.0));
        }
        return this.single[0];
    }

    public float getScalingFactorY() {
        if (Float.compare(this.single[3], 0.0f) != 0) {
            return (float)Math.sqrt(Math.pow(this.single[3], 2.0) + Math.pow(this.single[4], 2.0));
        }
        return this.single[4];
    }

    public float getScaleX() {
        return this.single[0];
    }

    public float getShearY() {
        return this.single[1];
    }

    public float getShearX() {
        return this.single[3];
    }

    public float getScaleY() {
        return this.single[4];
    }

    public float getTranslateX() {
        return this.single[6];
    }

    public float getTranslateY() {
        return this.single[7];
    }

    public COSArray toCOSArray() {
        COSArray array = new COSArray();
        array.add(new COSFloat(this.single[0]));
        array.add(new COSFloat(this.single[1]));
        array.add(new COSFloat(this.single[3]));
        array.add(new COSFloat(this.single[4]));
        array.add(new COSFloat(this.single[6]));
        array.add(new COSFloat(this.single[7]));
        return array;
    }

    public String toString() {
        return "[" + this.single[0] + "," + this.single[1] + "," + this.single[3] + "," + this.single[4] + "," + this.single[6] + "," + this.single[7] + "]";
    }

    public int hashCode() {
        return Arrays.hashCode(this.single);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.single, ((Matrix)obj).single);
    }
}

