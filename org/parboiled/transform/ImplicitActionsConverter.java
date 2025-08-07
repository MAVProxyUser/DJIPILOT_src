package org.parboiled.transform;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.MethodInsnNode;

class ImplicitActionsConverter implements RuleMethodProcessor {
    private final Set covered;
    private RuleMethod method;

    ImplicitActionsConverter() {
        this.covered = new HashSet();
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public boolean appliesTo(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
    }

    private MethodInsnNode createActionWrappingInsn() {
    }

    private int getArgumentIndex(InstructionGraphNode instructionGraphNode0, InstructionGraphNode instructionGraphNode1) {
        int v = instructionGraphNode0.getInstruction().getOpcode() == 0xB8 ? 0 : 1;
        for(int v1 = v; v1 < instructionGraphNode0.getPredecessors().size(); ++v1) {
            if(instructionGraphNode1.equals(((InstructionGraphNode)instructionGraphNode0.getPredecessors().get(v1)))) {
                return v1 - v;
            }
        }
        throw new IllegalStateException();
    }

    private List getDependents(InstructionGraphNode instructionGraphNode0) {
    }

    private boolean isImplicitAction(InstructionGraphNode instructionGraphNode0) {
    }

    private boolean isObjectArgumentToRuleCreatingMethodCall(InstructionGraphNode instructionGraphNode0, InstructionGraphNode instructionGraphNode1) {
    }

    private boolean isStoredIntoObjectArray(InstructionGraphNode instructionGraphNode0) {
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public void process(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) throws Exception {
    }

    private void replaceWithActionWrapper(InstructionGraphNode instructionGraphNode0) {
    }

    private void walkNode(InstructionGraphNode instructionGraphNode0) {
        if(this.covered.contains(instructionGraphNode0)) {
            return;
        }
        this.covered.add(instructionGraphNode0);
        if(this.isImplicitAction(instructionGraphNode0)) {
            this.replaceWithActionWrapper(instructionGraphNode0);
            this.method.setContainsExplicitActions(true);
            return;
        }
        if(!instructionGraphNode0.isActionRoot()) {
            for(Object object0: instructionGraphNode0.getPredecessors()) {
                this.walkNode(((InstructionGraphNode)object0));
            }
        }
    }
}

