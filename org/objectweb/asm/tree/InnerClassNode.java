package org.objectweb.asm.tree;

import org.objectweb.asm.ClassVisitor;

public class InnerClassNode {
    public int access;
    public String innerName;
    public String name;
    public String outerName;

    public InnerClassNode(String s, String s1, String s2, int v) {
        this.name = s;
        this.outerName = s1;
        this.innerName = s2;
        this.access = v;
    }

    public void accept(ClassVisitor classVisitor0) {
    }
}

