/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.table.common;

import org.apache.fontbox.ttf.table.common.CoverageTable;

public abstract class LookupSubTable {
    private final int substFormat;
    private final CoverageTable coverageTable;

    public LookupSubTable(int substFormat, CoverageTable coverageTable) {
        this.substFormat = substFormat;
        this.coverageTable = coverageTable;
    }

    public abstract int doSubstitution(int var1, int var2);

    public int getSubstFormat() {
        return this.substFormat;
    }

    public CoverageTable getCoverageTable() {
        return this.coverageTable;
    }
}

