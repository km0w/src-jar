/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.table.common;

import java.util.Arrays;
import org.apache.fontbox.ttf.table.common.CoverageTable;

public class CoverageTableFormat1
extends CoverageTable {
    private final int[] glyphArray;

    public CoverageTableFormat1(int coverageFormat, int[] glyphArray) {
        super(coverageFormat);
        this.glyphArray = glyphArray;
    }

    @Override
    public int getCoverageIndex(int gid) {
        return Arrays.binarySearch(this.glyphArray, gid);
    }

    @Override
    public int getGlyphId(int index) {
        return this.glyphArray[index];
    }

    @Override
    public int getSize() {
        return this.glyphArray.length;
    }

    public int[] getGlyphArray() {
        return this.glyphArray;
    }

    public String toString() {
        return String.format("CoverageTableFormat1[coverageFormat=%d,glyphArray=%s]", this.getCoverageFormat(), Arrays.toString(this.glyphArray));
    }
}

