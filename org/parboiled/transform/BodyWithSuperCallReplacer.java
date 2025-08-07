package org.parboiled.transform;

import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.parboiled.common.Preconditions;

class BodyWithSuperCallReplacer implements RuleMethodProcessor {
    @Override  // org.parboiled.transform.RuleMethodProcessor
    public boolean appliesTo(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public void process(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) throws Exception {
        Preconditions.checkArgNotNull(parserClassNode0, "classNode");
        Preconditions.checkArgNotNull(ruleMethod0, "method");
        ruleMethod0.instructions.clear();
        ruleMethod0.instructions.add(new VarInsnNode(25, 0));
        ruleMethod0.instructions.add(AsmUtils.createArgumentLoaders(ruleMethod0.desc));
        ruleMethod0.instructions.add(new MethodInsnNode(0xB7, parserClassNode0.getParentType().getInternalName(), ruleMethod0.name, ruleMethod0.desc));
        ruleMethod0.instructions.add(new InsnNode(0xB0));
    }
}

