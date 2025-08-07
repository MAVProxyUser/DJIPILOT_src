package org.parboiled.transform;

import org.objectweb.asm.tree.analysis.Analyzer;
import org.objectweb.asm.tree.analysis.Interpreter;
import org.parboiled.common.Preconditions;

class InstructionGraphCreator implements RuleMethodProcessor {
    @Override  // org.parboiled.transform.RuleMethodProcessor
    public boolean appliesTo(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
        Preconditions.checkArgNotNull(parserClassNode0, "classNode");
        Preconditions.checkArgNotNull(ruleMethod0, "method");
        return (ruleMethod0.containsImplicitActions()) || (ruleMethod0.containsExplicitActions()) || (ruleMethod0.containsVars());
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public void process(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) throws Exception {

        class org.parboiled.transform.InstructionGraphCreator.1 extends Analyzer {
            final RuleMethodInterpreter val$interpreter;

            org.parboiled.transform.InstructionGraphCreator.1(InstructionGraphCreator instructionGraphCreator0, Interpreter interpreter0, RuleMethodInterpreter ruleMethodInterpreter0) {
            }

            @Override  // org.objectweb.asm.tree.analysis.Analyzer
            public void newControlFlowEdge(int v, int v1) {
            }

            @Override  // org.objectweb.asm.tree.analysis.Analyzer
            public boolean newControlFlowExceptionEdge(int v, int v1) {
            }
        }

    }
}

