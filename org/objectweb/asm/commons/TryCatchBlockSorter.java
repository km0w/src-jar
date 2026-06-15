/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.commons;

import java.util.Collections;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.commons.TryCatchBlockSorter$1;
import org.objectweb.asm.tree.MethodNode;

public class TryCatchBlockSorter
extends MethodNode {
    private final MethodVisitor mv;

    public TryCatchBlockSorter(MethodVisitor methodVisitor, int n, String string, String string2, String string3, String[] stringArray) {
        super(n, string, string2, string3, stringArray);
        this.mv = methodVisitor;
    }

    public void visitEnd() {
        TryCatchBlockSorter$1 tryCatchBlockSorter$1 = new TryCatchBlockSorter$1(this);
        Collections.sort(this.tryCatchBlocks, tryCatchBlockSorter$1);
        if (this.mv != null) {
            this.accept(this.mv);
        }
    }
}

