/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.afm;

public class CompositePart {
    private final String name;
    private final int xDisplacement;
    private final int yDisplacement;

    public CompositePart(String name, int xDisplacement, int yDisplacement) {
        this.name = name;
        this.xDisplacement = xDisplacement;
        this.yDisplacement = yDisplacement;
    }

    public String getName() {
        return this.name;
    }

    public int getXDisplacement() {
        return this.xDisplacement;
    }

    public int getYDisplacement() {
        return this.yDisplacement;
    }
}

