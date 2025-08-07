package org.objectweb.asm.util;

import org.objectweb.asm.AnnotationVisitor;

public class CheckAnnotationAdapter extends AnnotationVisitor {
    private boolean end;
    private final boolean named;

    public CheckAnnotationAdapter(AnnotationVisitor annotationVisitor0) {
    }

    CheckAnnotationAdapter(AnnotationVisitor annotationVisitor0, boolean z) {
    }

    private void checkEnd() {
    }

    private void checkName(String s) {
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
        this.checkEnd();
        this.end = true;
        if(this.av != null) {
            this.av.visitEnd();
        }
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public void visitEnum(String s, String s1, String s2) {
    }
}

