/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.commons;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodAdapter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;

public class AnalyzerAdapter
extends MethodAdapter {
    public List locals;
    public List stack;
    private List labels;
    public Map uninitializedTypes;
    private int maxStack;
    private int maxLocals;
    private String owner;

    public AnalyzerAdapter(String string, int n, String string2, String string3, MethodVisitor methodVisitor) {
        super(methodVisitor);
        this.owner = string;
        this.locals = new ArrayList();
        this.stack = new ArrayList();
        this.uninitializedTypes = new HashMap();
        if ((n & 8) == 0) {
            if ("<init>".equals(string2)) {
                this.locals.add(Opcodes.UNINITIALIZED_THIS);
            } else {
                this.locals.add(string);
            }
        }
        Type[] typeArray = Type.getArgumentTypes(string3);
        block7: for (int j = 0; j < typeArray.length; ++j) {
            Type type = typeArray[j];
            switch (type.getSort()) {
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: {
                    this.locals.add(Opcodes.INTEGER);
                    continue block7;
                }
                case 6: {
                    this.locals.add(Opcodes.FLOAT);
                    continue block7;
                }
                case 7: {
                    this.locals.add(Opcodes.LONG);
                    this.locals.add(Opcodes.TOP);
                    continue block7;
                }
                case 8: {
                    this.locals.add(Opcodes.DOUBLE);
                    this.locals.add(Opcodes.TOP);
                    continue block7;
                }
                case 9: {
                    this.locals.add(typeArray[j].getDescriptor());
                    continue block7;
                }
                default: {
                    this.locals.add(typeArray[j].getInternalName());
                }
            }
        }
    }

    public void visitFrame(int n, int n2, Object[] objectArray, int n3, Object[] objectArray2) {
        if (n != -1) {
            throw new IllegalStateException("ClassReader.accept() should be called with EXPAND_FRAMES flag");
        }
        if (this.mv != null) {
            this.mv.visitFrame(n, n2, objectArray, n3, objectArray2);
        }
        if (this.locals != null) {
            this.locals.clear();
            this.stack.clear();
        } else {
            this.locals = new ArrayList();
            this.stack = new ArrayList();
        }
        AnalyzerAdapter.visitFrameTypes(n2, objectArray, this.locals);
        AnalyzerAdapter.visitFrameTypes(n3, objectArray2, this.stack);
        this.maxStack = Math.max(this.maxStack, this.stack.size());
    }

    private static void visitFrameTypes(int n, Object[] objectArray, List list) {
        for (int j = 0; j < n; ++j) {
            Object object = objectArray[j];
            list.add(object);
            if (object != Opcodes.LONG && object != Opcodes.DOUBLE) continue;
            list.add(Opcodes.TOP);
        }
    }

    public void visitInsn(int n) {
        if (this.mv != null) {
            this.mv.visitInsn(n);
        }
        this.execute(n, 0, null);
        if (n >= 172 && n <= 177 || n == 191) {
            this.locals = null;
            this.stack = null;
        }
    }

    public void visitIntInsn(int n, int n2) {
        if (this.mv != null) {
            this.mv.visitIntInsn(n, n2);
        }
        this.execute(n, n2, null);
    }

    public void visitVarInsn(int n, int n2) {
        if (this.mv != null) {
            this.mv.visitVarInsn(n, n2);
        }
        this.execute(n, n2, null);
    }

    public void visitTypeInsn(int n, String string) {
        if (n == 187) {
            if (this.labels == null) {
                Label label = new Label();
                this.labels = new ArrayList(3);
                this.labels.add(label);
                if (this.mv != null) {
                    this.mv.visitLabel(label);
                }
            }
            for (int j = 0; j < this.labels.size(); ++j) {
                this.uninitializedTypes.put(this.labels.get(j), string);
            }
        }
        if (this.mv != null) {
            this.mv.visitTypeInsn(n, string);
        }
        this.execute(n, 0, string);
    }

    public void visitFieldInsn(int n, String string, String string2, String string3) {
        if (this.mv != null) {
            this.mv.visitFieldInsn(n, string, string2, string3);
        }
        this.execute(n, 0, string3);
    }

    public void visitMethodInsn(int n, String string, String string2, String string3) {
        if (this.mv != null) {
            this.mv.visitMethodInsn(n, string, string2, string3);
        }
        if (this.locals == null) {
            this.labels = null;
            return;
        }
        this.pop(string3);
        if (n != 184 && n != 186) {
            Object object = this.pop();
            if (n == 183 && string2.charAt(0) == '<') {
                int n2;
                String string4 = object == Opcodes.UNINITIALIZED_THIS ? this.owner : this.uninitializedTypes.get(object);
                for (n2 = 0; n2 < this.locals.size(); ++n2) {
                    if (this.locals.get(n2) != object) continue;
                    this.locals.set(n2, string4);
                }
                for (n2 = 0; n2 < this.stack.size(); ++n2) {
                    if (this.stack.get(n2) != object) continue;
                    this.stack.set(n2, string4);
                }
            }
        }
        this.pushDesc(string3);
        this.labels = null;
    }

    public void visitJumpInsn(int n, Label label) {
        if (this.mv != null) {
            this.mv.visitJumpInsn(n, label);
        }
        this.execute(n, 0, null);
        if (n == 167) {
            this.locals = null;
            this.stack = null;
        }
    }

    public void visitLabel(Label label) {
        if (this.mv != null) {
            this.mv.visitLabel(label);
        }
        if (this.labels == null) {
            this.labels = new ArrayList(3);
        }
        this.labels.add(label);
    }

    public void visitLdcInsn(Object object) {
        if (this.mv != null) {
            this.mv.visitLdcInsn(object);
        }
        if (this.locals == null) {
            this.labels = null;
            return;
        }
        if (object instanceof Integer) {
            this.push(Opcodes.INTEGER);
        } else if (object instanceof Long) {
            this.push(Opcodes.LONG);
            this.push(Opcodes.TOP);
        } else if (object instanceof Float) {
            this.push(Opcodes.FLOAT);
        } else if (object instanceof Double) {
            this.push(Opcodes.DOUBLE);
            this.push(Opcodes.TOP);
        } else if (object instanceof String) {
            this.push("java/lang/String");
        } else if (object instanceof Type) {
            this.push("java/lang/Class");
        } else {
            throw new IllegalArgumentException();
        }
        this.labels = null;
    }

    public void visitIincInsn(int n, int n2) {
        if (this.mv != null) {
            this.mv.visitIincInsn(n, n2);
        }
        this.execute(132, n, null);
    }

    public void visitTableSwitchInsn(int n, int n2, Label label, Label[] labelArray) {
        if (this.mv != null) {
            this.mv.visitTableSwitchInsn(n, n2, label, labelArray);
        }
        this.execute(170, 0, null);
        this.locals = null;
        this.stack = null;
    }

    public void visitLookupSwitchInsn(Label label, int[] nArray, Label[] labelArray) {
        if (this.mv != null) {
            this.mv.visitLookupSwitchInsn(label, nArray, labelArray);
        }
        this.execute(171, 0, null);
        this.locals = null;
        this.stack = null;
    }

    public void visitMultiANewArrayInsn(String string, int n) {
        if (this.mv != null) {
            this.mv.visitMultiANewArrayInsn(string, n);
        }
        this.execute(197, n, string);
    }

    public void visitMaxs(int n, int n2) {
        if (this.mv != null) {
            this.maxStack = Math.max(this.maxStack, n);
            this.maxLocals = Math.max(this.maxLocals, n2);
            this.mv.visitMaxs(this.maxStack, this.maxLocals);
        }
    }

    private Object get(int n) {
        this.maxLocals = Math.max(this.maxLocals, n);
        return n < this.locals.size() ? this.locals.get(n) : Opcodes.TOP;
    }

    private void set(int n, Object object) {
        this.maxLocals = Math.max(this.maxLocals, n);
        while (n >= this.locals.size()) {
            this.locals.add(Opcodes.TOP);
        }
        this.locals.set(n, object);
    }

    private void push(Object object) {
        this.stack.add(object);
        this.maxStack = Math.max(this.maxStack, this.stack.size());
    }

    private void pushDesc(String string) {
        int n = string.charAt(0) == '(' ? string.indexOf(41) + 1 : 0;
        switch (string.charAt(n)) {
            case 'V': {
                return;
            }
            case 'B': 
            case 'C': 
            case 'I': 
            case 'S': 
            case 'Z': {
                this.push(Opcodes.INTEGER);
                return;
            }
            case 'F': {
                this.push(Opcodes.FLOAT);
                return;
            }
            case 'J': {
                this.push(Opcodes.LONG);
                this.push(Opcodes.TOP);
                return;
            }
            case 'D': {
                this.push(Opcodes.DOUBLE);
                this.push(Opcodes.TOP);
                return;
            }
            case '[': {
                if (n == 0) {
                    this.push(string);
                    break;
                }
                this.push(string.substring(n, string.length()));
                break;
            }
            default: {
                if (n == 0) {
                    this.push(string.substring(1, string.length() - 1));
                    break;
                }
                this.push(string.substring(n + 1, string.length() - 1));
            }
        }
    }

    private Object pop() {
        return this.stack.remove(this.stack.size() - 1);
    }

    private void pop(int n) {
        int n2 = this.stack.size();
        int n3 = n2 - n;
        for (int j = n2 - 1; j >= n3; --j) {
            this.stack.remove(j);
        }
    }

    private void pop(String string) {
        char c2 = string.charAt(0);
        if (c2 == '(') {
            int n = 0;
            Type[] typeArray = Type.getArgumentTypes(string);
            for (int j = 0; j < typeArray.length; ++j) {
                n += typeArray[j].getSize();
            }
            this.pop(n);
        } else if (c2 == 'J' || c2 == 'D') {
            this.pop(2);
        } else {
            this.pop(1);
        }
    }

    private void execute(int n, int n2, String string) {
        if (this.locals == null) {
            this.labels = null;
            return;
        }
        block0 : switch (n) {
            case 0: 
            case 116: 
            case 117: 
            case 118: 
            case 119: 
            case 145: 
            case 146: 
            case 147: 
            case 167: 
            case 177: {
                break;
            }
            case 1: {
                this.push(Opcodes.NULL);
                break;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 16: 
            case 17: {
                this.push(Opcodes.INTEGER);
                break;
            }
            case 9: 
            case 10: {
                this.push(Opcodes.LONG);
                this.push(Opcodes.TOP);
                break;
            }
            case 11: 
            case 12: 
            case 13: {
                this.push(Opcodes.FLOAT);
                break;
            }
            case 14: 
            case 15: {
                this.push(Opcodes.DOUBLE);
                this.push(Opcodes.TOP);
                break;
            }
            case 21: 
            case 23: 
            case 25: {
                this.push(this.get(n2));
                break;
            }
            case 22: 
            case 24: {
                this.push(this.get(n2));
                this.push(Opcodes.TOP);
                break;
            }
            case 46: 
            case 51: 
            case 52: 
            case 53: {
                this.pop(2);
                this.push(Opcodes.INTEGER);
                break;
            }
            case 47: 
            case 143: {
                this.pop(2);
                this.push(Opcodes.LONG);
                this.push(Opcodes.TOP);
                break;
            }
            case 48: {
                this.pop(2);
                this.push(Opcodes.FLOAT);
                break;
            }
            case 49: 
            case 138: {
                this.pop(2);
                this.push(Opcodes.DOUBLE);
                this.push(Opcodes.TOP);
                break;
            }
            case 50: {
                this.pop(1);
                Object object = this.pop();
                if (object instanceof String) {
                    this.pushDesc(((String)object).substring(1));
                    break;
                }
                this.push("java/lang/Object");
                break;
            }
            case 54: 
            case 56: 
            case 58: {
                Object object;
                Object object2 = this.pop();
                this.set(n2, object2);
                if (n2 <= 0 || (object = this.get(n2 - 1)) != Opcodes.LONG && object != Opcodes.DOUBLE) break;
                this.set(n2 - 1, Opcodes.TOP);
                break;
            }
            case 55: 
            case 57: {
                Object object;
                this.pop(1);
                Object object3 = this.pop();
                this.set(n2, object3);
                this.set(n2 + 1, Opcodes.TOP);
                if (n2 <= 0 || (object = this.get(n2 - 1)) != Opcodes.LONG && object != Opcodes.DOUBLE) break;
                this.set(n2 - 1, Opcodes.TOP);
                break;
            }
            case 79: 
            case 81: 
            case 83: 
            case 84: 
            case 85: 
            case 86: {
                this.pop(3);
                break;
            }
            case 80: 
            case 82: {
                this.pop(4);
                break;
            }
            case 87: 
            case 153: 
            case 154: 
            case 155: 
            case 156: 
            case 157: 
            case 158: 
            case 170: 
            case 171: 
            case 172: 
            case 174: 
            case 176: 
            case 191: 
            case 194: 
            case 195: 
            case 198: 
            case 199: {
                this.pop(1);
                break;
            }
            case 88: 
            case 159: 
            case 160: 
            case 161: 
            case 162: 
            case 163: 
            case 164: 
            case 165: 
            case 166: 
            case 173: 
            case 175: {
                this.pop(2);
                break;
            }
            case 89: {
                Object object = this.pop();
                this.push(object);
                this.push(object);
                break;
            }
            case 90: {
                Object object = this.pop();
                Object object4 = this.pop();
                this.push(object);
                this.push(object4);
                this.push(object);
                break;
            }
            case 91: {
                Object object = this.pop();
                Object object5 = this.pop();
                Object object6 = this.pop();
                this.push(object);
                this.push(object6);
                this.push(object5);
                this.push(object);
                break;
            }
            case 92: {
                Object object = this.pop();
                Object object7 = this.pop();
                this.push(object7);
                this.push(object);
                this.push(object7);
                this.push(object);
                break;
            }
            case 93: {
                Object object = this.pop();
                Object object8 = this.pop();
                Object object9 = this.pop();
                this.push(object8);
                this.push(object);
                this.push(object9);
                this.push(object8);
                this.push(object);
                break;
            }
            case 94: {
                Object object = this.pop();
                Object object10 = this.pop();
                Object object11 = this.pop();
                Object object12 = this.pop();
                this.push(object10);
                this.push(object);
                this.push(object12);
                this.push(object11);
                this.push(object10);
                this.push(object);
                break;
            }
            case 95: {
                Object object = this.pop();
                Object object13 = this.pop();
                this.push(object);
                this.push(object13);
                break;
            }
            case 96: 
            case 100: 
            case 104: 
            case 108: 
            case 112: 
            case 120: 
            case 122: 
            case 124: 
            case 126: 
            case 128: 
            case 130: 
            case 136: 
            case 142: 
            case 149: 
            case 150: {
                this.pop(2);
                this.push(Opcodes.INTEGER);
                break;
            }
            case 97: 
            case 101: 
            case 105: 
            case 109: 
            case 113: 
            case 127: 
            case 129: 
            case 131: {
                this.pop(4);
                this.push(Opcodes.LONG);
                this.push(Opcodes.TOP);
                break;
            }
            case 98: 
            case 102: 
            case 106: 
            case 110: 
            case 114: 
            case 137: 
            case 144: {
                this.pop(2);
                this.push(Opcodes.FLOAT);
                break;
            }
            case 99: 
            case 103: 
            case 107: 
            case 111: 
            case 115: {
                this.pop(4);
                this.push(Opcodes.DOUBLE);
                this.push(Opcodes.TOP);
                break;
            }
            case 121: 
            case 123: 
            case 125: {
                this.pop(3);
                this.push(Opcodes.LONG);
                this.push(Opcodes.TOP);
                break;
            }
            case 132: {
                this.set(n2, Opcodes.INTEGER);
                break;
            }
            case 133: 
            case 140: {
                this.pop(1);
                this.push(Opcodes.LONG);
                this.push(Opcodes.TOP);
                break;
            }
            case 134: {
                this.pop(1);
                this.push(Opcodes.FLOAT);
                break;
            }
            case 135: 
            case 141: {
                this.pop(1);
                this.push(Opcodes.DOUBLE);
                this.push(Opcodes.TOP);
                break;
            }
            case 139: 
            case 190: 
            case 193: {
                this.pop(1);
                this.push(Opcodes.INTEGER);
                break;
            }
            case 148: 
            case 151: 
            case 152: {
                this.pop(4);
                this.push(Opcodes.INTEGER);
                break;
            }
            case 168: 
            case 169: {
                throw new RuntimeException("JSR/RET are not supported");
            }
            case 178: {
                this.pushDesc(string);
                break;
            }
            case 179: {
                this.pop(string);
                break;
            }
            case 180: {
                this.pop(1);
                this.pushDesc(string);
                break;
            }
            case 181: {
                this.pop(string);
                this.pop();
                break;
            }
            case 187: {
                this.push(this.labels.get(0));
                break;
            }
            case 188: {
                this.pop();
                switch (n2) {
                    case 4: {
                        this.pushDesc("[Z");
                        break block0;
                    }
                    case 5: {
                        this.pushDesc("[C");
                        break block0;
                    }
                    case 8: {
                        this.pushDesc("[B");
                        break block0;
                    }
                    case 9: {
                        this.pushDesc("[S");
                        break block0;
                    }
                    case 10: {
                        this.pushDesc("[I");
                        break block0;
                    }
                    case 6: {
                        this.pushDesc("[F");
                        break block0;
                    }
                    case 7: {
                        this.pushDesc("[D");
                        break block0;
                    }
                }
                this.pushDesc("[J");
                break;
            }
            case 189: {
                this.pop();
                this.pushDesc("[" + Type.getObjectType(string));
                break;
            }
            case 192: {
                this.pop();
                this.pushDesc(Type.getObjectType(string).getDescriptor());
                break;
            }
            default: {
                this.pop(n2);
                this.pushDesc(string);
            }
        }
        this.labels = null;
    }
}

