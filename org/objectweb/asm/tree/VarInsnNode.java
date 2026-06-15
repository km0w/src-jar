/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.tree.AbstractInsnNode;

public class VarInsnNode
extends AbstractInsnNode {
    public int var;

    public VarInsnNode(int n, int n2) {
        super(n);
        this.var = n2;
    }

    public void setOpcode(int n) {
        this.opcode = n;
    }

    public int getType() {
        return 2;
    }

    public void accept(MethodVisitor methodVisitor) {
        methodVisitor.visitVarInsn(this.opcode, this.var);
    }

    public AbstractInsnNode clone(Map map2) {
        return new VarInsnNode(this.opcode, this.var);
    }
}

