package org.parboiled.transform;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.VarInsnNode;

abstract class GroupClassGenerator implements RuleMethodProcessor {
    protected ParserClassNode classNode;
    private final boolean forceCodeBuilding;
    private static final Object lock;
    protected RuleMethod method;

    static {
    }

    protected GroupClassGenerator(boolean z) {
    }

    protected abstract boolean appliesTo(InstructionGraphNode arg1);

    protected void convertXLoads(InstructionGroup instructionGroup0) {
        String s = instructionGroup0.getGroupClassType().getInternalName();
        for(Object object0: instructionGroup0.getNodes()) {
            InstructionGraphNode instructionGraphNode0 = (InstructionGraphNode)object0;
            if(!instructionGraphNode0.isXLoad()) {
                continue;
            }
            VarInsnNode varInsnNode0 = (VarInsnNode)instructionGraphNode0.getInstruction();
            FieldNode fieldNode0 = (FieldNode)instructionGroup0.getFields().get(varInsnNode0.var);
            instructionGroup0.getInstructions().insert(varInsnNode0, new FieldInsnNode(180, s, fieldNode0.name, fieldNode0.desc));
            instructionGroup0.getInstructions().set(varInsnNode0, new VarInsnNode(25, 0));
        }
    }

    private void createGroupClassType(InstructionGroup instructionGroup0) {
    }

    private void generateClassBasics(InstructionGroup instructionGroup0, ClassWriter classWriter0) {
        String s = this.getBaseType().getInternalName();
        classWriter0.visit(49, 0x1011, instructionGroup0.getGroupClassType().getInternalName(), null, s, null);
        classWriter0.visitSource(this.classNode.sourceFile, null);
    }

    private void generateConstructor(ClassWriter classWriter0) {
    }

    private void generateFields(InstructionGroup instructionGroup0, ClassWriter classWriter0) {
    }

    protected byte[] generateGroupClassCode(InstructionGroup instructionGroup0) {
    }

    protected abstract void generateMethod(InstructionGroup arg1, ClassWriter arg2);

    protected abstract Type getBaseType();

    protected void insertSetContextCalls(InstructionGroup instructionGroup0, int v) {
    }

    private void loadGroupClass(InstructionGroup instructionGroup0) {
        this.createGroupClassType(instructionGroup0);
        String s = instructionGroup0.getGroupClassType().getClassName();
        ClassLoader classLoader0 = this.classNode.getParentClass().getClassLoader();
        Object object0 = GroupClassGenerator.lock;
        synchronized(object0) {
            Class class0 = AsmUtils.findLoadedClass(s, classLoader0);
            if(class0 == null || (this.forceCodeBuilding)) {
                byte[] arr_b = this.generateGroupClassCode(instructionGroup0);
                instructionGroup0.setGroupClassCode(arr_b);
                if(class0 == null) {
                    AsmUtils.loadClass(s, arr_b, classLoader0);
                }
            }
            return;
        }
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public void process(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
    }
}

