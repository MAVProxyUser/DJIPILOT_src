package org.parboiled.transform;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.tree.InsnList;

class InstructionGroupCreator implements RuleMethodProcessor {
    private final Map memberModifiers;
    private RuleMethod method;

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public boolean appliesTo(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
    }

    private void createGroups() {
    }

    private int getIndexOfFirstInsn(InstructionGroup instructionGroup0) {
    }

    private int getIndexOfLastInsn(InstructionGroup instructionGroup0) {
        List list0 = instructionGroup0.getNodes();
        return this.method.instructions.indexOf(((InstructionGraphNode)list0.get(list0.size() - 1)).getInstruction());
    }

    private boolean isPrivate(String s, String s1, String s2) {
        return "<init>".equals(s1) ? this.isPrivateInstantiation(s, s2) : this.isPrivateMethod(s, s1, s2);
    }

    private boolean isPrivateField(String s, String s1) {
    }

    private boolean isPrivateInstantiation(String s, String s1) {
    }

    private boolean isPrivateMethod(String s, String s1, String s2) {
    }

    private void markGroup(InstructionGraphNode instructionGraphNode0, InstructionGroup instructionGroup0) {
    }

    private void markUngroupedEnclosedNodes(InstructionGroup instructionGroup0) {
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public void process(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
    }

    private void sort(InstructionGroup instructionGroup0) {

        class org.parboiled.transform.InstructionGroupCreator.1 implements Comparator {
            final InsnList val$instructions;

            org.parboiled.transform.InstructionGroupCreator.1(InstructionGroupCreator instructionGroupCreator0, InsnList insnList0) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }

            public int compare(InstructionGraphNode instructionGraphNode0, InstructionGraphNode instructionGraphNode1) {
            }
        }

    }

    private void verify(InstructionGroup instructionGroup0) {
    }

    private void verifyAccess(InstructionGraphNode instructionGraphNode0) {
    }
}

