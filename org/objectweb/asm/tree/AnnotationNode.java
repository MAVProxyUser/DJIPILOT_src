package org.objectweb.asm.tree;

import java.util.List;
import org.objectweb.asm.AnnotationVisitor;

public class AnnotationNode extends AnnotationVisitor {
    static Class class$org$objectweb$asm$tree$AnnotationNode;
    public String desc;
    public List values;

    static {
        AnnotationNode.class$org$objectweb$asm$tree$AnnotationNode = AnnotationNode.class$("org.objectweb.asm.tree.AnnotationNode");
    }

    public AnnotationNode(int v, String s) {
        super(v);
        this.desc = s;
    }

    public AnnotationNode(String s) {
    }

    AnnotationNode(List list0) {
    }

    static void accept(AnnotationVisitor annotationVisitor0, String s, Object object0) {
    }

    public void accept(AnnotationVisitor annotationVisitor0) {
    }

    public void check(int v) {
    }

    static Class class$(String s) {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public void visit(String s, Object object0) {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public AnnotationVisitor visitAnnotation(String s, String s1) {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public AnnotationVisitor visitArray(String s) {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public void visitEnum(String s, String s1, String s2) {
    }
}

