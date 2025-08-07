package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;

public abstract class Interpreter {
    protected final int api;

    protected Interpreter(int v) {
        this.api = v;
    }

    public abstract Value binaryOperation(AbstractInsnNode arg1, Value arg2, Value arg3) throws AnalyzerException;

    public abstract Value copyOperation(AbstractInsnNode arg1, Value arg2) throws AnalyzerException;

    public abstract Value merge(Value arg1, Value arg2);

    public abstract Value naryOperation(AbstractInsnNode arg1, List arg2) throws AnalyzerException;

    public abstract Value newOperation(AbstractInsnNode arg1) throws AnalyzerException;

    public abstract Value newValue(Type arg1);

    public abstract void returnOperation(AbstractInsnNode arg1, Value arg2, Value arg3) throws AnalyzerException;

    public abstract Value ternaryOperation(AbstractInsnNode arg1, Value arg2, Value arg3, Value arg4) throws AnalyzerException;

    public abstract Value unaryOperation(AbstractInsnNode arg1, Value arg2) throws AnalyzerException;
}

