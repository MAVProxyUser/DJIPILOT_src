package org.parboiled.transform;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;

class VarInitClassGenerator extends GroupClassGenerator {
    public VarInitClassGenerator(boolean z) {
        super(z);
    }

    @Override  // org.parboiled.transform.GroupClassGenerator
    protected boolean appliesTo(InstructionGraphNode instructionGraphNode0) {
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public boolean appliesTo(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
    }

    @Override  // org.parboiled.transform.GroupClassGenerator
    protected void generateMethod(InstructionGroup instructionGroup0, ClassWriter classWriter0) {
    }

    @Override  // org.parboiled.transform.GroupClassGenerator
    protected Type getBaseType() {
        return Types.BASE_VAR_INIT;
    }
}

