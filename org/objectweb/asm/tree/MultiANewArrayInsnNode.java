/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.tree.AbstractInsnNode;

public class MultiANewArrayInsnNode
extends AbstractInsnNode {
    public String desc;
    public int dims;

    public MultiANewArrayInsnNode(String string, int n) {
        super(197);
        this.desc = string;
        this.dims = n;
    }

    public int getType() {
        return 12;
    }

    public void accept(MethodVisitor methodVisitor) {
        methodVisitor.visitMultiANewArrayInsn(this.desc, this.dims);
    }

    public AbstractInsnNode clone(Map map2) {
        return new MultiANewArrayInsnNode(this.desc, this.dims);
    }
}

