/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.commons;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.commons.JSRInlinerAdapter;
import org.objectweb.asm.commons.JSRInlinerAdapter$Subroutine;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.LabelNode;

class JSRInlinerAdapter$Instantiation
extends AbstractMap {
    final JSRInlinerAdapter$Instantiation previous;
    public final JSRInlinerAdapter$Subroutine subroutine;
    public final Map rangeTable = new HashMap();
    public final LabelNode returnLabel;
    private final /* synthetic */ JSRInlinerAdapter this$0;

    JSRInlinerAdapter$Instantiation(JSRInlinerAdapter jSRInlinerAdapter, JSRInlinerAdapter$Instantiation jSRInlinerAdapter$Instantiation, JSRInlinerAdapter$Subroutine jSRInlinerAdapter$Subroutine) {
        this.this$0 = jSRInlinerAdapter;
        this.previous = jSRInlinerAdapter$Instantiation;
        this.subroutine = jSRInlinerAdapter$Subroutine;
        Object object = jSRInlinerAdapter$Instantiation;
        while (object != null) {
            if (((JSRInlinerAdapter$Instantiation)object).subroutine == jSRInlinerAdapter$Subroutine) {
                throw new RuntimeException("Recursive invocation of " + jSRInlinerAdapter$Subroutine);
            }
            object = ((JSRInlinerAdapter$Instantiation)object).previous;
        }
        this.returnLabel = jSRInlinerAdapter$Instantiation != null ? new LabelNode() : null;
        object = null;
        int n = jSRInlinerAdapter.instructions.size();
        for (int j = 0; j < n; ++j) {
            AbstractInsnNode abstractInsnNode = jSRInlinerAdapter.instructions.get(j);
            if (abstractInsnNode.getType() == 7) {
                LabelNode labelNode = (LabelNode)abstractInsnNode;
                if (object == null) {
                    object = new LabelNode();
                }
                this.rangeTable.put(labelNode, object);
                continue;
            }
            if (this.findOwner(j) != this) continue;
            object = null;
        }
    }

    public JSRInlinerAdapter$Instantiation findOwner(int n) {
        if (!this.subroutine.ownsInstruction(n)) {
            return null;
        }
        if (!this.this$0.dualCitizens.get(n)) {
            return this;
        }
        JSRInlinerAdapter$Instantiation jSRInlinerAdapter$Instantiation = this;
        JSRInlinerAdapter$Instantiation jSRInlinerAdapter$Instantiation2 = this.previous;
        while (jSRInlinerAdapter$Instantiation2 != null) {
            if (jSRInlinerAdapter$Instantiation2.subroutine.ownsInstruction(n)) {
                jSRInlinerAdapter$Instantiation = jSRInlinerAdapter$Instantiation2;
            }
            jSRInlinerAdapter$Instantiation2 = jSRInlinerAdapter$Instantiation2.previous;
        }
        return jSRInlinerAdapter$Instantiation;
    }

    public LabelNode gotoLabel(LabelNode labelNode) {
        JSRInlinerAdapter$Instantiation jSRInlinerAdapter$Instantiation = this.findOwner(this.this$0.instructions.indexOf(labelNode));
        return (LabelNode)jSRInlinerAdapter$Instantiation.rangeTable.get(labelNode);
    }

    public LabelNode rangeLabel(LabelNode labelNode) {
        return (LabelNode)this.rangeTable.get(labelNode);
    }

    public Set entrySet() {
        return null;
    }

    public Object get(Object object) {
        return this.gotoLabel((LabelNode)object);
    }
}

