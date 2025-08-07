package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;

public class BasicInterpreter extends Interpreter implements Opcodes {
    public BasicInterpreter() {
        super(0x50000);
    }

    protected BasicInterpreter(int v) {
    }

    public BasicValue binaryOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, BasicValue basicValue1) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value binaryOperation(AbstractInsnNode abstractInsnNode0, Value value0, Value value1) throws AnalyzerException {
    }

    public BasicValue copyOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0) throws AnalyzerException {
        return basicValue0;
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value copyOperation(AbstractInsnNode abstractInsnNode0, Value value0) throws AnalyzerException {
        return this.copyOperation(abstractInsnNode0, ((BasicValue)value0));
    }

    public BasicValue merge(BasicValue basicValue0, BasicValue basicValue1) {
        return basicValue0.equals(basicValue1) ? basicValue0 : BasicValue.UNINITIALIZED_VALUE;
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value merge(Value value0, Value value1) {
        return this.merge(((BasicValue)value0), ((BasicValue)value1));
    }

    public BasicValue naryOperation(AbstractInsnNode abstractInsnNode0, List list0) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value naryOperation(AbstractInsnNode abstractInsnNode0, List list0) throws AnalyzerException {
    }

    public BasicValue newOperation(AbstractInsnNode abstractInsnNode0) throws AnalyzerException {
        switch(abstractInsnNode0.getOpcode()) {
            case 1: {
                return this.newValue(Type.getObjectType("null"));
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                return BasicValue.INT_VALUE;
            }
            case 9: 
            case 10: {
                return BasicValue.LONG_VALUE;
            }
            case 11: 
            case 12: 
            case 13: {
                return BasicValue.FLOAT_VALUE;
            }
            case 14: 
            case 15: {
                return BasicValue.DOUBLE_VALUE;
            }
            case 16: 
            case 17: {
                return BasicValue.INT_VALUE;
            }
            case 18: {
                Object object0 = ((LdcInsnNode)abstractInsnNode0).cst;
                if((object0 instanceof Integer)) {
                    return BasicValue.INT_VALUE;
                }
                if((object0 instanceof Float)) {
                    return BasicValue.FLOAT_VALUE;
                }
                if((object0 instanceof Long)) {
                    return BasicValue.LONG_VALUE;
                }
                if((object0 instanceof Double)) {
                    return BasicValue.DOUBLE_VALUE;
                }
                if((object0 instanceof String)) {
                    return this.newValue(Type.getObjectType("java/lang/String"));
                }
                if((object0 instanceof Type)) {
                    switch(((Type)object0).getSort()) {
                        case 9: 
                        case 10: {
                            return this.newValue(Type.getObjectType("java/lang/Class"));
                        }
                        case 11: {
                            break;
                        }
                        default: {
                            throw new IllegalArgumentException("Illegal LDC constant " + object0);
                        }
                    }
                    return this.newValue(Type.getObjectType("java/lang/invoke/MethodType"));
                }
                if((object0 instanceof Handle)) {
                    return this.newValue(Type.getObjectType("java/lang/invoke/MethodHandle"));
                }
                throw new IllegalArgumentException("Illegal LDC constant " + object0);
            }
            case 0xA8: {
                return BasicValue.RETURNADDRESS_VALUE;
            }
            case 0xB2: {
                return this.newValue(Type.getType(((FieldInsnNode)abstractInsnNode0).desc));
            }
            case 0xBB: {
                return this.newValue(Type.getObjectType(((TypeInsnNode)abstractInsnNode0).desc));
            }
            default: {
                throw new Error("Internal error.");
            }
        }
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value newOperation(AbstractInsnNode abstractInsnNode0) throws AnalyzerException {
    }

    public BasicValue newValue(Type type0) {
        if(type0 == null) {
            return BasicValue.UNINITIALIZED_VALUE;
        }
        switch(type0.getSort()) {
            case 0: {
                return null;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                return BasicValue.INT_VALUE;
            }
            case 6: {
                return BasicValue.FLOAT_VALUE;
            }
            case 7: {
                return BasicValue.LONG_VALUE;
            }
            case 8: {
                return BasicValue.DOUBLE_VALUE;
            }
            case 9: 
            case 10: {
                return BasicValue.REFERENCE_VALUE;
            }
            default: {
                throw new Error("Internal error");
            }
        }
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value newValue(Type type0) {
    }

    public void returnOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, BasicValue basicValue1) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public void returnOperation(AbstractInsnNode abstractInsnNode0, Value value0, Value value1) throws AnalyzerException {
    }

    public BasicValue ternaryOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, BasicValue basicValue1, BasicValue basicValue2) throws AnalyzerException {
        return null;
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value ternaryOperation(AbstractInsnNode abstractInsnNode0, Value value0, Value value1, Value value2) throws AnalyzerException {
    }

    public BasicValue unaryOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0) throws AnalyzerException {
        switch(abstractInsnNode0.getOpcode()) {
            case 0x77: 
            case 0x87: 
            case 0x8A: 
            case 0x8D: {
                return BasicValue.DOUBLE_VALUE;
            }
            case 0x75: 
            case 0x85: 
            case 140: 
            case 0x8F: {
                return BasicValue.LONG_VALUE;
            }
            case 0x76: 
            case 0x86: 
            case 0x89: 
            case 0x90: {
                return BasicValue.FLOAT_VALUE;
            }
            case 0x74: 
            case 0x84: 
            case 0x88: 
            case 0x8B: 
            case 0x8E: 
            case 0x91: 
            case 0x92: 
            case 0x93: {
                return BasicValue.INT_VALUE;
            }
            case 0x99: 
            case 0x9A: 
            case 0x9B: 
            case 0x9C: 
            case 0x9D: 
            case 0x9E: 
            case 170: 
            case 0xAB: 
            case 0xAC: 
            case 0xAD: 
            case 0xAE: 
            case 0xAF: 
            case 0xB0: 
            case 0xB3: {
                return null;
            }
            case 180: {
                return this.newValue(Type.getType(((FieldInsnNode)abstractInsnNode0).desc));
            }
            case 0xBC: {
                switch(((IntInsnNode)abstractInsnNode0).operand) {
                    case 4: {
                        return this.newValue(Type.getType("[Z"));
                    }
                    case 5: {
                        return this.newValue(Type.getType("[C"));
                    }
                    case 6: {
                        return this.newValue(Type.getType("[F"));
                    }
                    case 7: {
                        return this.newValue(Type.getType("[D"));
                    }
                    case 8: {
                        return this.newValue(Type.getType("[B"));
                    }
                    case 9: {
                        return this.newValue(Type.getType("[S"));
                    }
                    case 10: {
                        return this.newValue(Type.getType("[I"));
                    }
                    case 11: {
                        break;
                    }
                    default: {
                        throw new AnalyzerException(abstractInsnNode0, "Invalid array type");
                    }
                }
                return this.newValue(Type.getType("[J"));
            }
            case 0xBD: {
                return this.newValue(Type.getType(("[" + Type.getObjectType(((TypeInsnNode)abstractInsnNode0).desc))));
            }
            case 190: {
                return BasicValue.INT_VALUE;
            }
            case 0xBF: {
                return null;
            }
            case 0xC0: {
                return this.newValue(Type.getObjectType(((TypeInsnNode)abstractInsnNode0).desc));
            }
            case 0xC1: {
                return BasicValue.INT_VALUE;
            }
            case 0xC2: 
            case 0xC3: 
            case 0xC6: 
            case 0xC7: {
                return null;
            }
            default: {
                throw new Error("Internal error.");
            }
        }
    }

    @Override  // org.objectweb.asm.tree.analysis.Interpreter
    public Value unaryOperation(AbstractInsnNode abstractInsnNode0, Value value0) throws AnalyzerException {
    }
}

