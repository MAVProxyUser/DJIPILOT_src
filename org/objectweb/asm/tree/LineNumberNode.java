package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

public class LineNumberNode extends AbstractInsnNode {
    public int line;
    public LabelNode start;

    public LineNumberNode(int v, LabelNode labelNode0) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor0) {
        methodVisitor0.visitLineNumber(this.line, this.start.getLabel());
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map0) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public int getType() {
    }
}

