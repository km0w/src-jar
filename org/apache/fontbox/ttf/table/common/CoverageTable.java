/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.table.common;

public abstract class CoverageTable {
    private final int coverageFormat;

    public CoverageTable(int coverageFormat) {
        this.coverageFormat = coverageFormat;
    }

    public abstract int getCoverageIndex(int var1);

    public abstract int getGlyphId(int var1);

    public abstract int getSize();

    public int getCoverageFormat() {
        return this.coverageFormat;
    }
}

