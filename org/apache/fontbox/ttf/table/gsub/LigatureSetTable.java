/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.table.gsub;

import org.apache.fontbox.ttf.table.gsub.LigatureTable;

public class LigatureSetTable {
    private final int ligatureCount;
    private final LigatureTable[] ligatureTables;

    public LigatureSetTable(int ligatureCount, LigatureTable[] ligatureTables) {
        this.ligatureCount = ligatureCount;
        this.ligatureTables = ligatureTables;
    }

    public int getLigatureCount() {
        return this.ligatureCount;
    }

    public LigatureTable[] getLigatureTables() {
        return this.ligatureTables;
    }

    public String toString() {
        return String.format("%s[ligatureCount=%d]", LigatureSetTable.class.getSimpleName(), this.ligatureCount);
    }
}

