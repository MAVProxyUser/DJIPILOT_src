package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

public class MultiANewArrayInsnNode extends AbstractInsnNode {
    public String desc;
    public int dims;

    public MultiANewArrayInsnNode(String s, int v) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor0) {
        methodVisitor0.visitMultiANewArrayInsn(this.desc, this.dims);
        this.acceptAnnotations(methodVisitor0);
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map0) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public int getType() {
        return 13;
    }
}

