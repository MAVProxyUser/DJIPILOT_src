package org.parboiled.transform;

import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.parboiled.common.Preconditions;

class RuleMethodRewriter implements RuleMethodProcessor {
    private int actionNr;
    private InstructionGroup group;
    private RuleMethod method;
    private int varInitNr;

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public boolean appliesTo(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
        Preconditions.checkArgNotNull(parserClassNode0, "classNode");
        Preconditions.checkArgNotNull(ruleMethod0, "method");
        return (ruleMethod0.containsExplicitActions()) || (ruleMethod0.containsVars());
    }

    private void createNewGroupClassInstance() {
        int v;
        StringBuilder stringBuilder1;
        String s = this.group.getGroupClassType().getInternalName();
        InstructionGraphNode instructionGraphNode0 = this.group.getRoot();
        this.insert(new TypeInsnNode(0xBB, s));
        this.insert(new InsnNode(89));
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.method.name);
        if(instructionGraphNode0.isActionRoot()) {
            stringBuilder1 = new StringBuilder();
            stringBuilder1.append("_Action");
            v = this.actionNr + 1;
            this.actionNr = v;
        }
        else {
            stringBuilder1 = new StringBuilder();
            stringBuilder1.append("_VarInit");
            v = this.varInitNr + 1;
            this.varInitNr = v;
        }
        stringBuilder1.append(v);
        stringBuilder0.append(stringBuilder1.toString());
        this.insert(new LdcInsnNode(stringBuilder0.toString()));
        this.insert(new MethodInsnNode(0xB7, s, "<init>", "(Ljava/lang/String;)V"));
        if((instructionGraphNode0.isActionRoot()) && (this.method.hasSkipActionsInPredicatesAnnotation())) {
            this.insert(new InsnNode(89));
            this.insert(new MethodInsnNode(0xB6, s, "setSkipInPredicates", "()V"));
        }
    }

    private void initializeFields() {
    }

    private void insert(AbstractInsnNode abstractInsnNode0) {
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public void process(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) throws Exception {
        this.method = (RuleMethod)Preconditions.checkArgNotNull(ruleMethod0, "method");
        this.actionNr = 0;
        this.varInitNr = 0;
        for(Object object0: ruleMethod0.getGroups()) {
            this.group = (InstructionGroup)object0;
            this.createNewGroupClassInstance();
            this.initializeFields();
            InstructionGraphNode instructionGraphNode0 = ((InstructionGroup)object0).getRoot();
            if(instructionGraphNode0.isActionRoot()) {
                this.removeGroupRootInstruction();
                continue;
            }
            ((MethodInsnNode)instructionGraphNode0.getInstruction()).desc = "(Lorg/parboiled/common/Factory;)V";
        }
        ruleMethod0.setBodyRewritten();
    }

    private void removeGroupRootInstruction() {
    }
}

