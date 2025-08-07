package org.objectweb.asm.tree;

import org.objectweb.asm.MethodVisitor;

public class LocalVariableNode {
    public String desc;
    public LabelNode end;
    public int index;
    public String name;
    public String signature;
    public LabelNode start;

    public LocalVariableNode(String s, String s1, String s2, LabelNode labelNode0, LabelNode labelNode1, int v) {
    }

    public void accept(MethodVisitor methodVisitor0) {
    }
}

