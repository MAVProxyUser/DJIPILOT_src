package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.Handle;
import org.objectweb.asm.MethodVisitor;

public class InvokeDynamicInsnNode extends AbstractInsnNode {
    public Handle bsm;
    public Object[] bsmArgs;
    public String desc;
    public String name;

    public InvokeDynamicInsnNode(String s, String s1, Handle handle0, Object[] arr_object) {
        super(0xBA);
        this.name = s;
        this.desc = s1;
        this.bsm = handle0;
        this.bsmArgs = arr_object;
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor0) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map0) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public int getType() {
    }
}

