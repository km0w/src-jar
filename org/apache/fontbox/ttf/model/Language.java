/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.ttf.model;

public enum Language {
    BENGALI(new String[]{"bng2", "beng"}),
    LATIN(new String[]{"latn"}),
    UNSPECIFIED(new String[0]);

    private final String[] scriptNames;

    private Language(String[] scriptNames) {
        this.scriptNames = scriptNames;
    }

    public String[] getScriptNames() {
        return this.scriptNames;
    }
}

