/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.table.common;

public class RangeRecord {
    private final int startGlyphID;
    private final int endGlyphID;
    private final int startCoverageIndex;

    public RangeRecord(int startGlyphID, int endGlyphID, int startCoverageIndex) {
        this.startGlyphID = startGlyphID;
        this.endGlyphID = endGlyphID;
        this.startCoverageIndex = startCoverageIndex;
    }

    public int getStartGlyphID() {
        return this.startGlyphID;
    }

    public int getEndGlyphID() {
        return this.endGlyphID;
    }

    public int getStartCoverageIndex() {
        return this.startCoverageIndex;
    }

    public String toString() {
        return String.format("RangeRecord[startGlyphID=%d,endGlyphID=%d,startCoverageIndex=%d]", this.startGlyphID, this.endGlyphID, this.startCoverageIndex);
    }
}

