package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;

public class BasicVerifier extends BasicInterpreter {
    public BasicVerifier() {
    }

    protected BasicVerifier(int v) {
        super(v);
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue binaryOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, BasicValue basicValue1) throws AnalyzerException {
        BasicValue basicValue3;
        BasicValue basicValue2;
        String s;
        int v = abstractInsnNode0.getOpcode();
        if(v == 0xB5) {
            BasicValue basicValue4 = this.newValue(Type.getObjectType(((FieldInsnNode)abstractInsnNode0).owner));
            basicValue3 = this.newValue(Type.getType(((FieldInsnNode)abstractInsnNode0).desc));
            basicValue2 = basicValue4;
        }
        else {
            switch(v) {
                case 46: {
                    s = "[I";
                    basicValue2 = this.newValue(Type.getType(s));
                    basicValue3 = BasicValue.INT_VALUE;
                    break;
                }
                case 0x2F: {
                    s = "[J";
                    basicValue2 = this.newValue(Type.getType(s));
                    basicValue3 = BasicValue.INT_VALUE;
                    break;
                }
                case 0x30: {
                    s = "[F";
                    basicValue2 = this.newValue(Type.getType(s));
                    basicValue3 = BasicValue.INT_VALUE;
                    break;
                }
                case 49: {
                    s = "[D";
                    basicValue2 = this.newValue(Type.getType(s));
                    basicValue3 = BasicValue.INT_VALUE;
                    break;
                }
                case 50: {
                    s = "[Ljava/lang/Object;";
                    basicValue2 = this.newValue(Type.getType(s));
                    basicValue3 = BasicValue.INT_VALUE;
                    break;
                }
                case 51: {
                    s = "[Z";
                    if(!this.isSubTypeOf(basicValue0, this.newValue(Type.getType("[Z")))) {
                        s = "[B";
                    }
                    basicValue2 = this.newValue(Type.getType(s));
                    basicValue3 = BasicValue.INT_VALUE;
                    break;
                }
                case 52: {
                    s = "[C";
                    basicValue2 = this.newValue(Type.getType(s));
                    basicValue3 = BasicValue.INT_VALUE;
                    break;
                }
                case 53: {
                    s = "[S";
                    basicValue2 = this.newValue(Type.getType(s));
                    basicValue3 = BasicValue.INT_VALUE;
                    break;
                }
                case 0x79: 
                case 0x7B: 
                case 0x7D: {
                    basicValue2 = BasicValue.LONG_VALUE;
                    basicValue3 = BasicValue.INT_VALUE;
                    break;
                }
                case 97: 
                case 101: 
                case 105: 
                case 109: 
                case 0x71: 
                case 0x7F: 
                case 0x81: 
                case 0x83: 
                case 0x94: {
                    basicValue2 = BasicValue.LONG_VALUE;
                    basicValue3 = BasicValue.LONG_VALUE;
                    break;
                }
                case 98: 
                case 102: 
                case 106: 
                case 110: 
                case 0x72: 
                case 0x95: 
                case 150: {
                    basicValue2 = BasicValue.FLOAT_VALUE;
                    basicValue3 = BasicValue.FLOAT_VALUE;
                    break;
                }
                case 99: 
                case 103: 
                case 107: 
                case 0x6F: 
                case 0x73: 
                case 0x97: 
                case 0x98: {
                    basicValue2 = BasicValue.DOUBLE_VALUE;
                    basicValue3 = BasicValue.DOUBLE_VALUE;
                    break;
                }
                case 0x60: 
                case 100: 
                case 104: 
                case 108: 
                case 0x70: 
                case 120: 
                case 0x7A: 
                case 0x7C: 
                case 0x7E: 
                case 0x80: 
                case 130: 
                case 0x9F: 
                case 0xA0: 
                case 0xA1: 
                case 0xA2: 
                case 0xA3: 
                case 0xA4: {
                    basicValue2 = BasicValue.INT_VALUE;
                    basicValue3 = BasicValue.INT_VALUE;
                    break;
                }
                case 0xA5: 
                case 0xA6: {
                    basicValue2 = BasicValue.REFERENCE_VALUE;
                    basicValue3 = BasicValue.REFERENCE_VALUE;
                    break;
                }
                default: {
                    throw new Error("Internal error.");
                }
            }
        }
        if(this.isSubTypeOf(basicValue0, basicValue2)) {
            if(this.isSubTypeOf(basicValue1, basicValue3)) {
                return abstractInsnNode0.getOpcode() == 50 ? this.getElementValue(basicValue0) : super.binaryOperation(abstractInsnNode0, basicValue0, basicValue1);
            }
            throw new AnalyzerException(abstractInsnNode0, "Second argument", basicValue3, basicValue1);
        }
        throw new AnalyzerException(abstractInsnNode0, "First argument", basicValue2, basicValue0);
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public Value binaryOperation(AbstractInsnNode abstractInsnNode0, Value value0, Value value1) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue copyOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public Value copyOperation(AbstractInsnNode abstractInsnNode0, Value value0) throws AnalyzerException {
    }

    protected BasicValue getElementValue(BasicValue basicValue0) throws AnalyzerException {
    }

    protected boolean isArrayValue(BasicValue basicValue0) {
        return basicValue0.isReference();
    }

    protected boolean isSubTypeOf(BasicValue basicValue0, BasicValue basicValue1) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue naryOperation(AbstractInsnNode abstractInsnNode0, List list0) throws AnalyzerException {
        int v2;
        int v = abstractInsnNode0.getOpcode();
        int v1 = 0;
        if(v == 0xC5) {
            while(v1 < list0.size()) {
                Object object0 = list0.get(v1);
                if(BasicValue.INT_VALUE.equals(object0)) {
                    ++v1;
                    continue;
                }
                Value value0 = (Value)list0.get(v1);
                throw new AnalyzerException(abstractInsnNode0, null, BasicValue.INT_VALUE, value0);
            }
        }
        else {
            switch(v) {
                case 0xB8: 
                case 0xBA: {
                    v2 = 0;
                    break;
                }
                default: {
                    Type type0 = Type.getObjectType(((MethodInsnNode)abstractInsnNode0).owner);
                    if(this.isSubTypeOf(((BasicValue)list0.get(0)), this.newValue(type0))) {
                        v2 = 1;
                        break;
                    }
                    throw new AnalyzerException(abstractInsnNode0, "Method owner", this.newValue(type0), ((Value)list0.get(0)));
                }
            }
            Type[] arr_type = Type.getArgumentTypes((v == 0xBA ? ((InvokeDynamicInsnNode)abstractInsnNode0).desc : ((MethodInsnNode)abstractInsnNode0).desc));
            while(v2 < list0.size()) {
                BasicValue basicValue0 = this.newValue(arr_type[v1]);
                BasicValue basicValue1 = (BasicValue)list0.get(v2);
                if(this.isSubTypeOf(basicValue1, basicValue0)) {
                    ++v1;
                    ++v2;
                    continue;
                }
                throw new AnalyzerException(abstractInsnNode0, "Argument " + (v1 + 1), basicValue0, basicValue1);
            }
        }
        return super.naryOperation(abstractInsnNode0, list0);
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public Value naryOperation(AbstractInsnNode abstractInsnNode0, List list0) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public void returnOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, BasicValue basicValue1) throws AnalyzerException {
        if(this.isSubTypeOf(basicValue0, basicValue1)) {
            return;
        }
        throw new AnalyzerException(abstractInsnNode0, "Incompatible return type", basicValue1, basicValue0);
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public void returnOperation(AbstractInsnNode abstractInsnNode0, Value value0, Value value1) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue ternaryOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, BasicValue basicValue1, BasicValue basicValue2) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public Value ternaryOperation(AbstractInsnNode abstractInsnNode0, Value value0, Value value1, Value value2) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue unaryOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public Value unaryOperation(AbstractInsnNode abstractInsnNode0, Value value0) throws AnalyzerException {
    }
}

