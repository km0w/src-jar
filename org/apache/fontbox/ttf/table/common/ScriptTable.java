/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.table.common;

import java.util.Map;
import org.apache.fontbox.ttf.table.common.LangSysTable;

public class ScriptTable {
    private final LangSysTable defaultLangSysTable;
    private final Map<String, LangSysTable> langSysTables;

    public ScriptTable(LangSysTable defaultLangSysTable, Map<String, LangSysTable> langSysTables) {
        this.defaultLangSysTable = defaultLangSysTable;
        this.langSysTables = langSysTables;
    }

    public LangSysTable getDefaultLangSysTable() {
        return this.defaultLangSysTable;
    }

    public Map<String, LangSysTable> getLangSysTables() {
        return this.langSysTables;
    }

    public String toString() {
        return String.format("ScriptTable[hasDefault=%s,langSysRecordsCount=%d]", this.defaultLangSysTable != null, this.langSysTables.size());
    }
}

