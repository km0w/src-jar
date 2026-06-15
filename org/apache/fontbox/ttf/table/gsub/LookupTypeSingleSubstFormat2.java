/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.table.gsub;

import java.util.Arrays;
import org.apache.fontbox.ttf.table.common.CoverageTable;
import org.apache.fontbox.ttf.table.common.LookupSubTable;

public class LookupTypeSingleSubstFormat2
extends LookupSubTable {
    private final int[] substituteGlyphIDs;

    public LookupTypeSingleSubstFormat2(int substFormat, CoverageTable coverageTable, int[] substituteGlyphIDs) {
        super(substFormat, coverageTable);
        this.substituteGlyphIDs = substituteGlyphIDs;
    }

    @Override
    public int doSubstitution(int gid, int coverageIndex) {
        return coverageIndex < 0 ? gid : this.substituteGlyphIDs[coverageIndex];
    }

    public int[] getSubstituteGlyphIDs() {
        return this.substituteGlyphIDs;
    }

    public String toString() {
        return String.format("LookupTypeSingleSubstFormat2[substFormat=%d,substituteGlyphIDs=%s]", this.getSubstFormat(), Arrays.toString(this.substituteGlyphIDs));
    }
}

