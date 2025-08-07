package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

public class VarInsnNode extends AbstractInsnNode {
    public int var;

    public VarInsnNode(int v, int v1) {
        super(v);
        this.var = v1;
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor0) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map0) {
        return new VarInsnNode(this.opcode, this.var).cloneAnnotations(this);
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public int getType() {
        return 2;
    }

    public void setOpcode(int v) {
    }
}

