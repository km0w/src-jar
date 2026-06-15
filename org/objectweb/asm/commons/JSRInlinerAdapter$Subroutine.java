/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.commons;

import java.util.BitSet;

public class JSRInlinerAdapter$Subroutine {
    public final BitSet instructions = new BitSet();

    protected JSRInlinerAdapter$Subroutine() {
    }

    public void addInstruction(int n) {
        this.instructions.set(n);
    }

    public boolean ownsInstruction(int n) {
        return this.instructions.get(n);
    }

    public String toString() {
        return "Subroutine: " + this.instructions;
    }
}

