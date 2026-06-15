/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.analysis.AnalyzerException;
import org.objectweb.asm.tree.analysis.Value;

public interface Interpreter {
    public Value newValue(Type var1);

    public Value newOperation(AbstractInsnNode var1) throws AnalyzerException;

    public Value copyOperation(AbstractInsnNode var1, Value var2) throws AnalyzerException;

    public Value unaryOperation(AbstractInsnNode var1, Value var2) throws AnalyzerException;

    public Value binaryOperation(AbstractInsnNode var1, Value var2, Value var3) throws AnalyzerException;

    public Value ternaryOperation(AbstractInsnNode var1, Value var2, Value var3, Value var4) throws AnalyzerException;

    public Value naryOperation(AbstractInsnNode var1, List var2) throws AnalyzerException;

    public void returnOperation(AbstractInsnNode var1, Value var2, Value var3) throws AnalyzerException;

    public Value merge(Value var1, Value var2);
}

