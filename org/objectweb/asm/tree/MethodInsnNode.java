package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

public class MethodInsnNode extends AbstractInsnNode {
    public String desc;
    public boolean itf;
    public String name;
    public String owner;

    public MethodInsnNode(int v, String s, String s1, String s2) {
        this(v, s, s1, s2, v == 0xB9);
    }

    public MethodInsnNode(int v, String s, String s1, String s2, boolean z) {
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

    public void setOpcode(int v) {
    }
}

