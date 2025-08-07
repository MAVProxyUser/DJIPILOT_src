package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;

public class SourceInterpreter extends Interpreter implements Opcodes {
    public SourceInterpreter() {
    }

    protected SourceInterpreter(int v) {
    }

    public SourceValue binaryOperation(AbstractInsnNode abstractInsnNode0, SourceValue sourceValue0, SourceValue sourceValue1) {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value binaryOperation(AbstractInsnNode abstractInsnNode0, Value value0, Value value1) throws AnalyzerException {
    }

    public SourceValue copyOperation(AbstractInsnNode abstractInsnNode0, SourceValue sourceValue0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value copyOperation(AbstractInsnNode abstractInsnNode0, Value value0) throws AnalyzerException {
    }

    public SourceValue merge(SourceValue sourceValue0, SourceValue sourceValue1) {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value merge(Value value0, Value value1) {
    }

    public SourceValue naryOperation(AbstractInsnNode abstractInsnNode0, List list0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value naryOperation(AbstractInsnNode abstractInsnNode0, List list0) throws AnalyzerException {
    }

    public SourceValue newOperation(AbstractInsnNode abstractInsnNode0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value newOperation(AbstractInsnNode abstractInsnNode0) throws AnalyzerException {
    }

    public SourceValue newValue(Type type0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value newValue(Type type0) {
    }

    public void returnOperation(AbstractInsnNode abstractInsnNode0, SourceValue sourceValue0, SourceValue sourceValue1) {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public void returnOperation(AbstractInsnNode abstractInsnNode0, Value value0, Value value1) throws AnalyzerException {
        SourceValue sourceValue0 = (SourceValue)value0;
        SourceValue sourceValue1 = (SourceValue)value1;
    }

    public SourceValue ternaryOperation(AbstractInsnNode abstractInsnNode0, SourceValue sourceValue0, SourceValue sourceValue1, SourceValue sourceValue2) {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value ternaryOperation(AbstractInsnNode abstractInsnNode0, Value value0, Value value1, Value value2) throws AnalyzerException {
        return this.ternaryOperation(abstractInsnNode0, ((SourceValue)value0), ((SourceValue)value1), ((SourceValue)value2));
    }

    public SourceValue unaryOperation(AbstractInsnNode abstractInsnNode0, SourceValue sourceValue0) {
        switch(abstractInsnNode0.getOpcode()) {
            case 0x75: 
            case 0x77: 
            case 0x85: 
            case 0x87: 
            case 0x8A: 
            case 140: 
            case 0x8D: 
            case 0x8F: {
                return new SourceValue(2, abstractInsnNode0);
            }
            case 180: {
                return new SourceValue(Type.getType(((FieldInsnNode)abstractInsnNode0).desc).getSize(), abstractInsnNode0);
            }
            default: {
                return new SourceValue(1, abstractInsnNode0);
            }
        }
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value unaryOperation(AbstractInsnNode abstractInsnNode0, Value value0) throws AnalyzerException {
    }
}

