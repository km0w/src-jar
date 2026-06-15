/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.commons;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.commons.JSRInlinerAdapter$Instantiation;
import org.objectweb.asm.commons.JSRInlinerAdapter$Subroutine;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;

public class JSRInlinerAdapter
extends MethodNode
implements Opcodes {
    private final MethodVisitor mv;
    private final Map subroutineHeads = new HashMap();
    private final JSRInlinerAdapter$Subroutine mainSubroutine = new JSRInlinerAdapter$Subroutine();
    final BitSet dualCitizens = new BitSet();

    public JSRInlinerAdapter(MethodVisitor methodVisitor, int n, String string, String string2, String string3, String[] stringArray) {
        super(n, string, string2, string3, stringArray);
        this.mv = methodVisitor;
    }

    public void visitJumpInsn(int n, Label label) {
        super.visitJumpInsn(n, label);
        LabelNode labelNode = ((JumpInsnNode)this.instructions.getLast()).label;
        if (n == 168 && !this.subroutineHeads.containsKey(labelNode)) {
            this.subroutineHeads.put(labelNode, new JSRInlinerAdapter$Subroutine());
        }
    }

    public void visitEnd() {
        if (!this.subroutineHeads.isEmpty()) {
            this.markSubroutines();
            this.emitCode();
        }
        if (this.mv != null) {
            this.accept(this.mv);
        }
    }

    private void markSubroutines() {
        BitSet bitSet = new BitSet();
        this.markSubroutineWalk(this.mainSubroutine, 0, bitSet);
        Iterator iterator2 = this.subroutineHeads.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry entry = iterator2.next();
            LabelNode labelNode = (LabelNode)entry.getKey();
            JSRInlinerAdapter$Subroutine jSRInlinerAdapter$Subroutine = (JSRInlinerAdapter$Subroutine)entry.getValue();
            int n = this.instructions.indexOf(labelNode);
            this.markSubroutineWalk(jSRInlinerAdapter$Subroutine, n, bitSet);
        }
    }

    private void markSubroutineWalk(JSRInlinerAdapter$Subroutine jSRInlinerAdapter$Subroutine, int n, BitSet bitSet) {
        this.markSubroutineWalkDFS(jSRInlinerAdapter$Subroutine, n, bitSet);
        boolean bl = true;
        while (bl) {
            bl = false;
            Iterator iterator2 = this.tryCatchBlocks.iterator();
            while (iterator2.hasNext()) {
                TryCatchBlockNode tryCatchBlockNode = (TryCatchBlockNode)iterator2.next();
                int n2 = this.instructions.indexOf(tryCatchBlockNode.handler);
                if (jSRInlinerAdapter$Subroutine.instructions.get(n2)) continue;
                int n3 = this.instructions.indexOf(tryCatchBlockNode.start);
                int n4 = this.instructions.indexOf(tryCatchBlockNode.end);
                int n5 = jSRInlinerAdapter$Subroutine.instructions.nextSetBit(n3);
                if (n5 == -1 || n5 >= n4) continue;
                this.markSubroutineWalkDFS(jSRInlinerAdapter$Subroutine, n2, bitSet);
                bl = true;
            }
        }
    }

    private void markSubroutineWalkDFS(JSRInlinerAdapter$Subroutine jSRInlinerAdapter$Subroutine, int n, BitSet bitSet) {
        while (true) {
            LabelNode labelNode;
            int n2;
            int n3;
            AbstractInsnNode abstractInsnNode;
            AbstractInsnNode abstractInsnNode2 = this.instructions.get(n);
            if (jSRInlinerAdapter$Subroutine.instructions.get(n)) {
                return;
            }
            jSRInlinerAdapter$Subroutine.instructions.set(n);
            if (bitSet.get(n)) {
                this.dualCitizens.set(n);
            }
            bitSet.set(n);
            if (abstractInsnNode2.getType() == 6 && abstractInsnNode2.getOpcode() != 168) {
                abstractInsnNode = (JumpInsnNode)abstractInsnNode2;
                n3 = this.instructions.indexOf(abstractInsnNode.label);
                this.markSubroutineWalkDFS(jSRInlinerAdapter$Subroutine, n3, bitSet);
            }
            if (abstractInsnNode2.getType() == 10) {
                abstractInsnNode = (TableSwitchInsnNode)abstractInsnNode2;
                n3 = this.instructions.indexOf(((TableSwitchInsnNode)abstractInsnNode).dflt);
                this.markSubroutineWalkDFS(jSRInlinerAdapter$Subroutine, n3, bitSet);
                for (n2 = ((TableSwitchInsnNode)abstractInsnNode).labels.size() - 1; n2 >= 0; --n2) {
                    labelNode = (LabelNode)((TableSwitchInsnNode)abstractInsnNode).labels.get(n2);
                    n3 = this.instructions.indexOf(labelNode);
                    this.markSubroutineWalkDFS(jSRInlinerAdapter$Subroutine, n3, bitSet);
                }
            }
            if (abstractInsnNode2.getType() == 11) {
                abstractInsnNode = (LookupSwitchInsnNode)abstractInsnNode2;
                n3 = this.instructions.indexOf(((LookupSwitchInsnNode)abstractInsnNode).dflt);
                this.markSubroutineWalkDFS(jSRInlinerAdapter$Subroutine, n3, bitSet);
                for (n2 = ((LookupSwitchInsnNode)abstractInsnNode).labels.size() - 1; n2 >= 0; --n2) {
                    labelNode = (LabelNode)((LookupSwitchInsnNode)abstractInsnNode).labels.get(n2);
                    n3 = this.instructions.indexOf(labelNode);
                    this.markSubroutineWalkDFS(jSRInlinerAdapter$Subroutine, n3, bitSet);
                }
            }
            switch (this.instructions.get(n).getOpcode()) {
                case 167: 
                case 169: 
                case 170: 
                case 171: 
                case 172: 
                case 173: 
                case 174: 
                case 175: 
                case 176: 
                case 177: 
                case 191: {
                    return;
                }
            }
            ++n;
        }
    }

    private void emitCode() {
        LinkedList<JSRInlinerAdapter$Instantiation> linkedList = new LinkedList<JSRInlinerAdapter$Instantiation>();
        linkedList.add(new JSRInlinerAdapter$Instantiation(this, null, this.mainSubroutine));
        InsnList insnList = new InsnList();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (!linkedList.isEmpty()) {
            JSRInlinerAdapter$Instantiation jSRInlinerAdapter$Instantiation = (JSRInlinerAdapter$Instantiation)linkedList.removeFirst();
            this.emitSubroutine(jSRInlinerAdapter$Instantiation, linkedList, insnList, arrayList, arrayList2);
        }
        this.instructions = insnList;
        this.tryCatchBlocks = arrayList;
        this.localVariables = arrayList2;
    }

    private void emitSubroutine(JSRInlinerAdapter$Instantiation jSRInlinerAdapter$Instantiation, List list, InsnList insnList, List list2, List list3) {
        LabelNode labelNode;
        Object object;
        AbstractInsnNode abstractInsnNode;
        Object object2 = null;
        int n = this.instructions.size();
        for (int j = 0; j < n; ++j) {
            Object object3;
            abstractInsnNode = this.instructions.get(j);
            object = jSRInlinerAdapter$Instantiation.findOwner(j);
            if (abstractInsnNode.getType() == 7) {
                labelNode = (LabelNode)abstractInsnNode;
                object3 = jSRInlinerAdapter$Instantiation.rangeLabel(labelNode);
                if (object3 == object2) continue;
                insnList.add((AbstractInsnNode)object3);
                object2 = object3;
                continue;
            }
            if (object != jSRInlinerAdapter$Instantiation) continue;
            if (abstractInsnNode.getOpcode() == 169) {
                labelNode = null;
                object3 = jSRInlinerAdapter$Instantiation;
                while (object3 != null) {
                    if (((JSRInlinerAdapter$Instantiation)object3).subroutine.ownsInstruction(j)) {
                        labelNode = ((JSRInlinerAdapter$Instantiation)object3).returnLabel;
                    }
                    object3 = ((JSRInlinerAdapter$Instantiation)object3).previous;
                }
                if (labelNode == null) {
                    throw new RuntimeException("Instruction #" + j + " is a RET not owned by any subroutine");
                }
                insnList.add(new JumpInsnNode(167, labelNode));
                continue;
            }
            if (abstractInsnNode.getOpcode() == 168) {
                labelNode = ((JumpInsnNode)abstractInsnNode).label;
                object3 = (JSRInlinerAdapter$Subroutine)this.subroutineHeads.get(labelNode);
                JSRInlinerAdapter$Instantiation jSRInlinerAdapter$Instantiation2 = new JSRInlinerAdapter$Instantiation(this, jSRInlinerAdapter$Instantiation, (JSRInlinerAdapter$Subroutine)object3);
                LabelNode labelNode2 = jSRInlinerAdapter$Instantiation2.gotoLabel(labelNode);
                insnList.add(new InsnNode(1));
                insnList.add(new JumpInsnNode(167, labelNode2));
                insnList.add(jSRInlinerAdapter$Instantiation2.returnLabel);
                list.add(jSRInlinerAdapter$Instantiation2);
                continue;
            }
            insnList.add(abstractInsnNode.clone(jSRInlinerAdapter$Instantiation));
        }
        Iterator iterator2 = this.tryCatchBlocks.iterator();
        while (iterator2.hasNext()) {
            TryCatchBlockNode tryCatchBlockNode = (TryCatchBlockNode)iterator2.next();
            abstractInsnNode = jSRInlinerAdapter$Instantiation.rangeLabel(tryCatchBlockNode.start);
            if (abstractInsnNode == (object = jSRInlinerAdapter$Instantiation.rangeLabel(tryCatchBlockNode.end))) continue;
            labelNode = jSRInlinerAdapter$Instantiation.gotoLabel(tryCatchBlockNode.handler);
            if (abstractInsnNode == null || object == null || labelNode == null) {
                throw new RuntimeException("Internal error!");
            }
            list2.add(new TryCatchBlockNode((LabelNode)abstractInsnNode, (LabelNode)object, labelNode, tryCatchBlockNode.type));
        }
        iterator2 = this.localVariables.iterator();
        while (iterator2.hasNext()) {
            LocalVariableNode localVariableNode = (LocalVariableNode)iterator2.next();
            abstractInsnNode = jSRInlinerAdapter$Instantiation.rangeLabel(localVariableNode.start);
            if (abstractInsnNode == (object = jSRInlinerAdapter$Instantiation.rangeLabel(localVariableNode.end))) continue;
            list3.add(new LocalVariableNode(localVariableNode.name, localVariableNode.desc, localVariableNode.signature, (LabelNode)abstractInsnNode, (LabelNode)object, localVariableNode.index));
        }
    }

    private static void log(String string) {
        System.err.println(string);
    }
}

