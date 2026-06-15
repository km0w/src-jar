/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.afm;

public class Ligature {
    private final String successor;
    private final String liga;

    public Ligature(String successor, String ligature) {
        this.successor = successor;
        this.liga = ligature;
    }

    public String getLigature() {
        return this.liga;
    }

    public String getSuccessor() {
        return this.successor;
    }
}

