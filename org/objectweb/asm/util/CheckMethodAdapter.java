/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.util;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodAdapter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.util.CheckAnnotationAdapter;
import org.objectweb.asm.util.CheckMethodAdapter$1;

public class CheckMethodAdapter
extends MethodAdapter {
    public int version;
    private boolean startCode;
    private boolean endCode;
    private boolean endMethod;
    private final Map labels;
    private static final int[] TYPE;
    private static Field labelStatusField;
    static /* synthetic */ Class class$org$objectweb$asm$Label;

    public CheckMethodAdapter(MethodVisitor methodVisitor) {
        this(methodVisitor, new HashMap());
    }

    public CheckMethodAdapter(MethodVisitor methodVisitor, Map map2) {
        super(methodVisitor);
        this.labels = map2;
    }

    public CheckMethodAdapter(int n, String string, String string2, MethodVisitor methodVisitor, Map map2) {
        this(new CheckMethodAdapter$1(n, string, string2, null, null, methodVisitor), map2);
    }

    public AnnotationVisitor visitAnnotation(String string, boolean bl) {
        this.checkEndMethod();
        CheckMethodAdapter.checkDesc(string, false);
        return new CheckAnnotationAdapter(this.mv.visitAnnotation(string, bl));
    }

    public AnnotationVisitor visitAnnotationDefault() {
        this.checkEndMethod();
        return new CheckAnnotationAdapter(this.mv.visitAnnotationDefault(), false);
    }

    public AnnotationVisitor visitParameterAnnotation(int n, String string, boolean bl) {
        this.checkEndMethod();
        CheckMethodAdapter.checkDesc(string, false);
        return new CheckAnnotationAdapter(this.mv.visitParameterAnnotation(n, string, bl));
    }

    public void visitAttribute(Attribute attribute) {
        this.checkEndMethod();
        if (attribute == null) {
            throw new IllegalArgumentException("Invalid attribute (must not be null)");
        }
        this.mv.visitAttribute(attribute);
    }

    public void visitCode() {
        this.startCode = true;
        this.mv.visitCode();
    }

    public void visitFrame(int n, int n2, Object[] objectArray, int n3, Object[] objectArray2) {
        int n4;
        int n5;
        int n6;
        switch (n) {
            case -1: 
            case 0: {
                n6 = Integer.MAX_VALUE;
                n5 = Integer.MAX_VALUE;
                break;
            }
            case 3: {
                n6 = 0;
                n5 = 0;
                break;
            }
            case 4: {
                n6 = 0;
                n5 = 1;
                break;
            }
            case 1: 
            case 2: {
                n6 = 3;
                n5 = 0;
                break;
            }
            default: {
                throw new IllegalArgumentException("Invalid frame type " + n);
            }
        }
        if (n2 > n6) {
            throw new IllegalArgumentException("Invalid nLocal=" + n2 + " for frame type " + n);
        }
        if (n3 > n5) {
            throw new IllegalArgumentException("Invalid nStack=" + n3 + " for frame type " + n);
        }
        if (n != 2) {
            if (n2 > 0 && (objectArray == null || objectArray.length < n2)) {
                throw new IllegalArgumentException("Array local[] is shorter than nLocal");
            }
            for (n4 = 0; n4 < n2; ++n4) {
                CheckMethodAdapter.checkFrameValue(objectArray[n4]);
            }
        }
        if (n3 > 0 && (objectArray2 == null || objectArray2.length < n3)) {
            throw new IllegalArgumentException("Array stack[] is shorter than nStack");
        }
        for (n4 = 0; n4 < n3; ++n4) {
            CheckMethodAdapter.checkFrameValue(objectArray2[n4]);
        }
        this.mv.visitFrame(n, n2, objectArray, n3, objectArray2);
    }

    public void visitInsn(int n) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkOpcode(n, 0);
        this.mv.visitInsn(n);
    }

    public void visitIntInsn(int n, int n2) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkOpcode(n, 1);
        switch (n) {
            case 16: {
                CheckMethodAdapter.checkSignedByte(n2, "Invalid operand");
                break;
            }
            case 17: {
                CheckMethodAdapter.checkSignedShort(n2, "Invalid operand");
                break;
            }
            default: {
                if (n2 >= 4 && n2 <= 11) break;
                throw new IllegalArgumentException("Invalid operand (must be an array type code T_...): " + n2);
            }
        }
        this.mv.visitIntInsn(n, n2);
    }

    public void visitVarInsn(int n, int n2) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkOpcode(n, 2);
        CheckMethodAdapter.checkUnsignedShort(n2, "Invalid variable index");
        this.mv.visitVarInsn(n, n2);
    }

    public void visitTypeInsn(int n, String string) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkOpcode(n, 3);
        CheckMethodAdapter.checkInternalName(string, "type");
        if (n == 187 && string.charAt(0) == '[') {
            throw new IllegalArgumentException("NEW cannot be used to create arrays: " + string);
        }
        this.mv.visitTypeInsn(n, string);
    }

    public void visitFieldInsn(int n, String string, String string2, String string3) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkOpcode(n, 4);
        CheckMethodAdapter.checkInternalName(string, "owner");
        CheckMethodAdapter.checkUnqualifiedName(this.version, string2, "name");
        CheckMethodAdapter.checkDesc(string3, false);
        this.mv.visitFieldInsn(n, string, string2, string3);
    }

    public void visitMethodInsn(int n, String string, String string2, String string3) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkOpcode(n, 5);
        CheckMethodAdapter.checkMethodIdentifier(this.version, string2, "name");
        CheckMethodAdapter.checkInternalName(string, "owner");
        CheckMethodAdapter.checkMethodDesc(string3);
        if (n == 186 && string != "java/lang/dyn/Dynamic") {
            throw new IllegalArgumentException("INVOKEDYNAMIC cannot be used with another owner than INVOKEDYNAMIC_OWNER");
        }
        this.mv.visitMethodInsn(n, string, string2, string3);
    }

    public void visitJumpInsn(int n, Label label) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkOpcode(n, 6);
        this.checkLabel(label, false, "label");
        CheckMethodAdapter.checkNonDebugLabel(label);
        this.mv.visitJumpInsn(n, label);
    }

    public void visitLabel(Label label) {
        this.checkStartCode();
        this.checkEndCode();
        this.checkLabel(label, false, "label");
        if (this.labels.get(label) != null) {
            throw new IllegalArgumentException("Already visited label");
        }
        this.labels.put(label, new Integer(this.labels.size()));
        this.mv.visitLabel(label);
    }

    public void visitLdcInsn(Object object) {
        this.checkStartCode();
        this.checkEndCode();
        if (!(object instanceof Type)) {
            CheckMethodAdapter.checkConstant(object);
        }
        this.mv.visitLdcInsn(object);
    }

    public void visitIincInsn(int n, int n2) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkUnsignedShort(n, "Invalid variable index");
        CheckMethodAdapter.checkSignedShort(n2, "Invalid increment");
        this.mv.visitIincInsn(n, n2);
    }

    public void visitTableSwitchInsn(int n, int n2, Label label, Label[] labelArray) {
        this.checkStartCode();
        this.checkEndCode();
        if (n2 < n) {
            throw new IllegalArgumentException("Max = " + n2 + " must be greater than or equal to min = " + n);
        }
        this.checkLabel(label, false, "default label");
        CheckMethodAdapter.checkNonDebugLabel(label);
        if (labelArray == null || labelArray.length != n2 - n + 1) {
            throw new IllegalArgumentException("There must be max - min + 1 labels");
        }
        for (int j = 0; j < labelArray.length; ++j) {
            this.checkLabel(labelArray[j], false, "label at index " + j);
            CheckMethodAdapter.checkNonDebugLabel(labelArray[j]);
        }
        this.mv.visitTableSwitchInsn(n, n2, label, labelArray);
    }

    public void visitLookupSwitchInsn(Label label, int[] nArray, Label[] labelArray) {
        this.checkEndCode();
        this.checkStartCode();
        this.checkLabel(label, false, "default label");
        CheckMethodAdapter.checkNonDebugLabel(label);
        if (nArray == null || labelArray == null || nArray.length != labelArray.length) {
            throw new IllegalArgumentException("There must be the same number of keys and labels");
        }
        for (int j = 0; j < labelArray.length; ++j) {
            this.checkLabel(labelArray[j], false, "label at index " + j);
            CheckMethodAdapter.checkNonDebugLabel(labelArray[j]);
        }
        this.mv.visitLookupSwitchInsn(label, nArray, labelArray);
    }

    public void visitMultiANewArrayInsn(String string, int n) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkDesc(string, false);
        if (string.charAt(0) != '[') {
            throw new IllegalArgumentException("Invalid descriptor (must be an array type descriptor): " + string);
        }
        if (n < 1) {
            throw new IllegalArgumentException("Invalid dimensions (must be greater than 0): " + n);
        }
        if (n > string.lastIndexOf(91) + 1) {
            throw new IllegalArgumentException("Invalid dimensions (must not be greater than dims(desc)): " + n);
        }
        this.mv.visitMultiANewArrayInsn(string, n);
    }

    public void visitTryCatchBlock(Label label, Label label2, Label label3, String string) {
        this.checkStartCode();
        this.checkEndCode();
        this.checkLabel(label, false, "start label");
        this.checkLabel(label2, false, "end label");
        this.checkLabel(label3, false, "handler label");
        CheckMethodAdapter.checkNonDebugLabel(label);
        CheckMethodAdapter.checkNonDebugLabel(label2);
        CheckMethodAdapter.checkNonDebugLabel(label3);
        if (this.labels.get(label) != null || this.labels.get(label2) != null || this.labels.get(label3) != null) {
            throw new IllegalStateException("Try catch blocks must be visited before their labels");
        }
        if (string != null) {
            CheckMethodAdapter.checkInternalName(string, "type");
        }
        this.mv.visitTryCatchBlock(label, label2, label3, string);
    }

    public void visitLocalVariable(String string, String string2, String string3, Label label, Label label2, int n) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkUnqualifiedName(this.version, string, "name");
        CheckMethodAdapter.checkDesc(string2, false);
        this.checkLabel(label, true, "start label");
        this.checkLabel(label2, true, "end label");
        CheckMethodAdapter.checkUnsignedShort(n, "Invalid variable index");
        int n2 = (Integer)this.labels.get(label);
        int n3 = (Integer)this.labels.get(label2);
        if (n3 < n2) {
            throw new IllegalArgumentException("Invalid start and end labels (end must be greater than start)");
        }
        this.mv.visitLocalVariable(string, string2, string3, label, label2, n);
    }

    public void visitLineNumber(int n, Label label) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkUnsignedShort(n, "Invalid line number");
        this.checkLabel(label, true, "start label");
        this.mv.visitLineNumber(n, label);
    }

    public void visitMaxs(int n, int n2) {
        this.checkStartCode();
        this.checkEndCode();
        this.endCode = true;
        CheckMethodAdapter.checkUnsignedShort(n, "Invalid max stack");
        CheckMethodAdapter.checkUnsignedShort(n2, "Invalid max locals");
        this.mv.visitMaxs(n, n2);
    }

    public void visitEnd() {
        this.checkEndMethod();
        this.endMethod = true;
        this.mv.visitEnd();
    }

    void checkStartCode() {
        if (!this.startCode) {
            throw new IllegalStateException("Cannot visit instructions before visitCode has been called.");
        }
    }

    void checkEndCode() {
        if (this.endCode) {
            throw new IllegalStateException("Cannot visit instructions after visitMaxs has been called.");
        }
    }

    void checkEndMethod() {
        if (this.endMethod) {
            throw new IllegalStateException("Cannot visit elements after visitEnd has been called.");
        }
    }

    static void checkFrameValue(Object object) {
        if (object == Opcodes.TOP || object == Opcodes.INTEGER || object == Opcodes.FLOAT || object == Opcodes.LONG || object == Opcodes.DOUBLE || object == Opcodes.NULL || object == Opcodes.UNINITIALIZED_THIS) {
            return;
        }
        if (object instanceof String) {
            CheckMethodAdapter.checkInternalName((String)object, "Invalid stack frame value");
            return;
        }
        if (!(object instanceof Label)) {
            throw new IllegalArgumentException("Invalid stack frame value: " + object);
        }
    }

    static void checkOpcode(int n, int n2) {
        if (n < 0 || n > 199 || TYPE[n] != n2) {
            throw new IllegalArgumentException("Invalid opcode: " + n);
        }
    }

    static void checkSignedByte(int n, String string) {
        if (n < -128 || n > 127) {
            throw new IllegalArgumentException(string + " (must be a signed byte): " + n);
        }
    }

    static void checkSignedShort(int n, String string) {
        if (n < Short.MIN_VALUE || n > Short.MAX_VALUE) {
            throw new IllegalArgumentException(string + " (must be a signed short): " + n);
        }
    }

    static void checkUnsignedShort(int n, String string) {
        if (n < 0 || n > 65535) {
            throw new IllegalArgumentException(string + " (must be an unsigned short): " + n);
        }
    }

    static void checkConstant(Object object) {
        if (!(object instanceof Integer || object instanceof Float || object instanceof Long || object instanceof Double || object instanceof String)) {
            throw new IllegalArgumentException("Invalid constant: " + object);
        }
    }

    static void checkUnqualifiedName(int n, String string, String string2) {
        if ((n & 0xFFFF) < 49) {
            CheckMethodAdapter.checkIdentifier(string, string2);
        } else {
            for (int j = 0; j < string.length(); ++j) {
                if (".;[/".indexOf(string.charAt(j)) == -1) continue;
                throw new IllegalArgumentException("Invalid " + string2 + " (must be a valid unqualified name): " + string);
            }
        }
    }

    static void checkIdentifier(String string, String string2) {
        CheckMethodAdapter.checkIdentifier(string, 0, -1, string2);
    }

    static void checkIdentifier(String string, int n, int n2, String string2) {
        if (string == null || (n2 == -1 ? string.length() <= n : n2 <= n)) {
            throw new IllegalArgumentException("Invalid " + string2 + " (must not be null or empty)");
        }
        if (!Character.isJavaIdentifierStart(string.charAt(n))) {
            throw new IllegalArgumentException("Invalid " + string2 + " (must be a valid Java identifier): " + string);
        }
        int n3 = n2 == -1 ? string.length() : n2;
        for (int j = n + 1; j < n3; ++j) {
            if (Character.isJavaIdentifierPart(string.charAt(j))) continue;
            throw new IllegalArgumentException("Invalid " + string2 + " (must be a valid Java identifier): " + string);
        }
    }

    static void checkMethodIdentifier(int n, String string, String string2) {
        if (string == null || string.length() == 0) {
            throw new IllegalArgumentException("Invalid " + string2 + " (must not be null or empty)");
        }
        if ("<init>".equals(string) || "<clinit>".equals(string)) {
            return;
        }
        if ((n & 0xFFFF) >= 49) {
            for (int j = 0; j < string.length(); ++j) {
                if (".;[/<>".indexOf(string.charAt(j)) == -1) continue;
                throw new IllegalArgumentException("Invalid " + string2 + " (must be a valid unqualified name): " + string);
            }
            return;
        }
        if (!Character.isJavaIdentifierStart(string.charAt(0))) {
            throw new IllegalArgumentException("Invalid " + string2 + " (must be a '<init>', '<clinit>' or a valid Java identifier): " + string);
        }
        for (int j = 1; j < string.length(); ++j) {
            if (Character.isJavaIdentifierPart(string.charAt(j))) continue;
            throw new IllegalArgumentException("Invalid " + string2 + " (must be '<init>' or '<clinit>' or a valid Java identifier): " + string);
        }
    }

    static void checkInternalName(String string, String string2) {
        if (string == null || string.length() == 0) {
            throw new IllegalArgumentException("Invalid " + string2 + " (must not be null or empty)");
        }
        if (string.charAt(0) == '[') {
            CheckMethodAdapter.checkDesc(string, false);
        } else {
            CheckMethodAdapter.checkInternalName(string, 0, -1, string2);
        }
    }

    static void checkInternalName(String string, int n, int n2, String string2) {
        int n3 = n2 == -1 ? string.length() : n2;
        try {
            int n4;
            int n5 = n;
            do {
                if ((n4 = string.indexOf(47, n5 + 1)) == -1 || n4 > n3) {
                    n4 = n3;
                }
                CheckMethodAdapter.checkIdentifier(string, n5, n4, null);
                n5 = n4 + 1;
            } while (n4 != n3);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new IllegalArgumentException("Invalid " + string2 + " (must be a fully qualified class name in internal form): " + string);
        }
    }

    static void checkDesc(String string, boolean bl) {
        int n = CheckMethodAdapter.checkDesc(string, 0, bl);
        if (n != string.length()) {
            throw new IllegalArgumentException("Invalid descriptor: " + string);
        }
    }

    static int checkDesc(String string, int n, boolean bl) {
        if (string == null || n >= string.length()) {
            throw new IllegalArgumentException("Invalid type descriptor (must not be null or empty)");
        }
        switch (string.charAt(n)) {
            case 'V': {
                if (bl) {
                    return n + 1;
                }
                throw new IllegalArgumentException("Invalid descriptor: " + string);
            }
            case 'B': 
            case 'C': 
            case 'D': 
            case 'F': 
            case 'I': 
            case 'J': 
            case 'S': 
            case 'Z': {
                return n + 1;
            }
            case '[': {
                int n2;
                for (n2 = n + 1; n2 < string.length() && string.charAt(n2) == '['; ++n2) {
                }
                if (n2 < string.length()) {
                    return CheckMethodAdapter.checkDesc(string, n2, false);
                }
                throw new IllegalArgumentException("Invalid descriptor: " + string);
            }
            case 'L': {
                int n3 = string.indexOf(59, n);
                if (n3 == -1 || n3 - n < 2) {
                    throw new IllegalArgumentException("Invalid descriptor: " + string);
                }
                try {
                    CheckMethodAdapter.checkInternalName(string, n + 1, n3, null);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw new IllegalArgumentException("Invalid descriptor: " + string);
                }
                return n3 + 1;
            }
        }
        throw new IllegalArgumentException("Invalid descriptor: " + string);
    }

    static void checkMethodDesc(String string) {
        if (string == null || string.length() == 0) {
            throw new IllegalArgumentException("Invalid method descriptor (must not be null or empty)");
        }
        if (string.charAt(0) != '(' || string.length() < 3) {
            throw new IllegalArgumentException("Invalid descriptor: " + string);
        }
        int n = 1;
        if (string.charAt(n) != ')') {
            do {
                if (string.charAt(n) != 'V') continue;
                throw new IllegalArgumentException("Invalid descriptor: " + string);
            } while ((n = CheckMethodAdapter.checkDesc(string, n, false)) < string.length() && string.charAt(n) != ')');
        }
        if ((n = CheckMethodAdapter.checkDesc(string, n + 1, true)) != string.length()) {
            throw new IllegalArgumentException("Invalid descriptor: " + string);
        }
    }

    static void checkClassSignature(String string) {
        int n = 0;
        if (CheckMethodAdapter.getChar(string, 0) == '<') {
            n = CheckMethodAdapter.checkFormalTypeParameters(string, n);
        }
        n = CheckMethodAdapter.checkClassTypeSignature(string, n);
        while (CheckMethodAdapter.getChar(string, n) == 'L') {
            n = CheckMethodAdapter.checkClassTypeSignature(string, n);
        }
        if (n != string.length()) {
            throw new IllegalArgumentException(string + ": error at index " + n);
        }
    }

    static void checkMethodSignature(String string) {
        int n = 0;
        if (CheckMethodAdapter.getChar(string, 0) == '<') {
            n = CheckMethodAdapter.checkFormalTypeParameters(string, n);
        }
        n = CheckMethodAdapter.checkChar('(', string, n);
        while ("ZCBSIFJDL[T".indexOf(CheckMethodAdapter.getChar(string, n)) != -1) {
            n = CheckMethodAdapter.checkTypeSignature(string, n);
        }
        n = CheckMethodAdapter.getChar(string, n = CheckMethodAdapter.checkChar(')', string, n)) == 'V' ? ++n : CheckMethodAdapter.checkTypeSignature(string, n);
        while (CheckMethodAdapter.getChar(string, n) == '^') {
            if (CheckMethodAdapter.getChar(string, ++n) == 'L') {
                n = CheckMethodAdapter.checkClassTypeSignature(string, n);
                continue;
            }
            n = CheckMethodAdapter.checkTypeVariableSignature(string, n);
        }
        if (n != string.length()) {
            throw new IllegalArgumentException(string + ": error at index " + n);
        }
    }

    static void checkFieldSignature(String string) {
        int n = CheckMethodAdapter.checkFieldTypeSignature(string, 0);
        if (n != string.length()) {
            throw new IllegalArgumentException(string + ": error at index " + n);
        }
    }

    private static int checkFormalTypeParameters(String string, int n) {
        n = CheckMethodAdapter.checkChar('<', string, n);
        n = CheckMethodAdapter.checkFormalTypeParameter(string, n);
        while (CheckMethodAdapter.getChar(string, n) != '>') {
            n = CheckMethodAdapter.checkFormalTypeParameter(string, n);
        }
        return n + 1;
    }

    private static int checkFormalTypeParameter(String string, int n) {
        n = CheckMethodAdapter.checkIdentifier(string, n);
        if ("L[T".indexOf(CheckMethodAdapter.getChar(string, n = CheckMethodAdapter.checkChar(':', string, n))) != -1) {
            n = CheckMethodAdapter.checkFieldTypeSignature(string, n);
        }
        while (CheckMethodAdapter.getChar(string, n) == ':') {
            n = CheckMethodAdapter.checkFieldTypeSignature(string, n + 1);
        }
        return n;
    }

    private static int checkFieldTypeSignature(String string, int n) {
        switch (CheckMethodAdapter.getChar(string, n)) {
            case 'L': {
                return CheckMethodAdapter.checkClassTypeSignature(string, n);
            }
            case '[': {
                return CheckMethodAdapter.checkTypeSignature(string, n + 1);
            }
        }
        return CheckMethodAdapter.checkTypeVariableSignature(string, n);
    }

    private static int checkClassTypeSignature(String string, int n) {
        n = CheckMethodAdapter.checkChar('L', string, n);
        n = CheckMethodAdapter.checkIdentifier(string, n);
        while (CheckMethodAdapter.getChar(string, n) == '/') {
            n = CheckMethodAdapter.checkIdentifier(string, n + 1);
        }
        if (CheckMethodAdapter.getChar(string, n) == '<') {
            n = CheckMethodAdapter.checkTypeArguments(string, n);
        }
        while (CheckMethodAdapter.getChar(string, n) == '.') {
            if (CheckMethodAdapter.getChar(string, n = CheckMethodAdapter.checkIdentifier(string, n + 1)) != '<') continue;
            n = CheckMethodAdapter.checkTypeArguments(string, n);
        }
        return CheckMethodAdapter.checkChar(';', string, n);
    }

    private static int checkTypeArguments(String string, int n) {
        n = CheckMethodAdapter.checkChar('<', string, n);
        n = CheckMethodAdapter.checkTypeArgument(string, n);
        while (CheckMethodAdapter.getChar(string, n) != '>') {
            n = CheckMethodAdapter.checkTypeArgument(string, n);
        }
        return n + 1;
    }

    private static int checkTypeArgument(String string, int n) {
        char c2 = CheckMethodAdapter.getChar(string, n);
        if (c2 == '*') {
            return n + 1;
        }
        if (c2 == '+' || c2 == '-') {
            ++n;
        }
        return CheckMethodAdapter.checkFieldTypeSignature(string, n);
    }

    private static int checkTypeVariableSignature(String string, int n) {
        n = CheckMethodAdapter.checkChar('T', string, n);
        n = CheckMethodAdapter.checkIdentifier(string, n);
        return CheckMethodAdapter.checkChar(';', string, n);
    }

    private static int checkTypeSignature(String string, int n) {
        switch (CheckMethodAdapter.getChar(string, n)) {
            case 'B': 
            case 'C': 
            case 'D': 
            case 'F': 
            case 'I': 
            case 'J': 
            case 'S': 
            case 'Z': {
                return n + 1;
            }
        }
        return CheckMethodAdapter.checkFieldTypeSignature(string, n);
    }

    private static int checkIdentifier(String string, int n) {
        if (!Character.isJavaIdentifierStart(CheckMethodAdapter.getChar(string, n))) {
            throw new IllegalArgumentException(string + ": identifier expected at index " + n);
        }
        ++n;
        while (Character.isJavaIdentifierPart(CheckMethodAdapter.getChar(string, n))) {
            ++n;
        }
        return n;
    }

    private static int checkChar(char c2, String string, int n) {
        if (CheckMethodAdapter.getChar(string, n) == c2) {
            return n + 1;
        }
        throw new IllegalArgumentException(string + ": '" + c2 + "' expected at index " + n);
    }

    private static char getChar(String string, int n) {
        return n < string.length() ? string.charAt(n) : (char)'\u0000';
    }

    void checkLabel(Label label, boolean bl, String string) {
        if (label == null) {
            throw new IllegalArgumentException("Invalid " + string + " (must not be null)");
        }
        if (bl && this.labels.get(label) == null) {
            throw new IllegalArgumentException("Invalid " + string + " (must be visited first)");
        }
    }

    private static void checkNonDebugLabel(Label label) {
        Field field = CheckMethodAdapter.getLabelStatusField();
        int n = 0;
        try {
            n = field == null ? 0 : (Integer)field.get(label);
        }
        catch (IllegalAccessException illegalAccessException) {
            throw new Error("Internal error");
        }
        if ((n & 1) != 0) {
            throw new IllegalArgumentException("Labels used for debug info cannot be reused for control flow");
        }
    }

    private static Field getLabelStatusField() {
        if (labelStatusField == null && (labelStatusField = CheckMethodAdapter.getLabelField("a")) == null) {
            labelStatusField = CheckMethodAdapter.getLabelField("status");
        }
        return labelStatusField;
    }

    private static Field getLabelField(String string) {
        try {
            Field field = (class$org$objectweb$asm$Label == null ? (class$org$objectweb$asm$Label = CheckMethodAdapter.class$("org.objectweb.asm.Label")) : class$org$objectweb$asm$Label).getDeclaredField(string);
            field.setAccessible(true);
            return field;
        }
        catch (NoSuchFieldException noSuchFieldException) {
            return null;
        }
    }

    static /* synthetic */ Class class$(String string) {
        try {
            return Class.forName(string);
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new NoClassDefFoundError(classNotFoundException.getMessage());
        }
    }

    static {
        String string = "BBBBBBBBBBBBBBBBCCIAADDDDDAAAAAAAAAAAAAAAAAAAABBBBBBBBDDDDDAAAAAAAAAAAAAAAAAAAABBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBJBBBBBBBBBBBBBBBBBBBBHHHHHHHHHHHHHHHHDKLBBBBBBFFFFGGGGGECEBBEEBBAMHHAA";
        TYPE = new int[string.length()];
        for (int j = 0; j < TYPE.length; ++j) {
            CheckMethodAdapter.TYPE[j] = string.charAt(j) - 65 - 1;
        }
    }
}

