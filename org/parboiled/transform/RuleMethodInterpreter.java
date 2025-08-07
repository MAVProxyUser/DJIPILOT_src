package org.parboiled.transform;

import java.util.Arrays;
import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.analysis.AnalyzerException;
import org.objectweb.asm.tree.analysis.BasicInterpreter;
import org.objectweb.asm.tree.analysis.BasicValue;
import org.objectweb.asm.tree.analysis.Value;
import org.parboiled.support.Checks;

class RuleMethodInterpreter extends BasicInterpreter {
    class Edge {
        public final AbstractInsnNode from;
        public final AbstractInsnNode to;

        public Edge(RuleMethodInterpreter ruleMethodInterpreter0, AbstractInsnNode abstractInsnNode0, AbstractInsnNode abstractInsnNode1) {
        }
    }

    private final List additionalEdges;
    private final RuleMethod method;

    public RuleMethodInterpreter(RuleMethod ruleMethod0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue binaryOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, BasicValue basicValue1) throws AnalyzerException {
        return this.createNode(abstractInsnNode0, super.binaryOperation(abstractInsnNode0, null, null), new BasicValue[]{basicValue0, basicValue1});
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue copyOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0) throws AnalyzerException {
    }

    private InstructionGraphNode createNode(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, BasicValue[] arr_basicValue) {
        BasicValue basicValue1 = this.unwrap(basicValue0);
        List list0 = Arrays.asList(arr_basicValue);
        return this.method.setGraphNode(abstractInsnNode0, basicValue1, list0);
    }

    private AbstractInsnNode findArrayCreatorPredecessor(BasicValue basicValue0) {
        String s = "Internal error during analysis of rule method \'" + this.method.name + "\', please report this error to info@parboiled.org! Thank you!";
        Checks.ensure(basicValue0 instanceof InstructionGraphNode, s);
        InstructionGraphNode instructionGraphNode0 = (InstructionGraphNode)basicValue0;
    alab1:
        while(true) {
            switch(instructionGraphNode0.getInstruction().getOpcode()) {
                case 0xBC: 
                case 0xBD: 
                case 0xC5: {
                    break alab1;
                }
            }
            Checks.ensure(instructionGraphNode0.getPredecessors().size() == 1, s);
            instructionGraphNode0 = (InstructionGraphNode)instructionGraphNode0.getPredecessors().get(0);
        }
        return instructionGraphNode0.getInstruction();
    }

    public void finish() {
    }

    private InstructionGraphNode getGraphNode(AbstractInsnNode abstractInsnNode0) {
        return (InstructionGraphNode)this.method.getGraphNodes().get(this.method.instructions.indexOf(abstractInsnNode0));
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue merge(BasicValue basicValue0, BasicValue basicValue1) {
        return basicValue0;
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue naryOperation(AbstractInsnNode abstractInsnNode0, List list0) throws AnalyzerException {
        return this.createNode(abstractInsnNode0, super.naryOperation(abstractInsnNode0, null), ((BasicValue[])list0.toArray(new BasicValue[list0.size()])));
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public Value naryOperation(AbstractInsnNode abstractInsnNode0, List list0) throws AnalyzerException {
    }

    public void newControlFlowEdge(int v, int v1) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue newOperation(AbstractInsnNode abstractInsnNode0) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public Value newOperation(AbstractInsnNode abstractInsnNode0) throws AnalyzerException {
        return this.newOperation(abstractInsnNode0);
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue newValue(Type type0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public Value newValue(Type type0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public void returnOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, BasicValue basicValue1) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue ternaryOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, BasicValue basicValue1, BasicValue basicValue2) throws AnalyzerException {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue unaryOperation(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0) throws AnalyzerException {
    }

    private BasicValue unwrap(BasicValue basicValue0) {
    }
}

