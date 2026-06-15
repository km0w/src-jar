/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.pdmodel.common.PDRectangle;

public final class PDImmutableRectangle
extends PDRectangle {
    public PDImmutableRectangle(float width, float height) {
        super(width, height);
    }

    @Override
    public void setUpperRightY(float value) {
        throw new UnsupportedOperationException("Immutable class");
    }

    @Override
    public void setUpperRightX(float value) {
        throw new UnsupportedOperationException("Immutable class");
    }

    @Override
    public void setLowerLeftY(float value) {
        throw new UnsupportedOperationException("Immutable class");
    }

    @Override
    public void setLowerLeftX(float value) {
        throw new UnsupportedOperationException("Immutable class");
    }
}

