package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

public class IntInsnNode extends AbstractInsnNode {
    public int operand;

    public IntInsnNode(int v, int v1) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor0) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map0) {
        return new IntInsnNode(this.opcode, this.operand).cloneAnnotations(this);
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public int getType() {
    }

    public void setOpcode(int v) {
    }
}

