package org.objectweb.asm;

public abstract class AnnotationVisitor {
    protected final int api;
    protected AnnotationVisitor av;

    public AnnotationVisitor(int v) {
    }

    public AnnotationVisitor(int v, AnnotationVisitor annotationVisitor0) {
        switch(v) {
            case 0x40000: 
            case 0x50000: {
                this.api = v;
                this.av = annotationVisitor0;
                return;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }

    public void visit(String s, Object object0) {
    }

    public AnnotationVisitor visitAnnotation(String s, String s1) {
    }

    public AnnotationVisitor visitArray(String s) {
    }

    public void visitEnd() {
    }

    public void visitEnum(String s, String s1, String s2) {
        AnnotationVisitor annotationVisitor0 = this.av;
        if(annotationVisitor0 != null) {
            annotationVisitor0.visitEnum(s, s1, s2);
        }
    }
}

