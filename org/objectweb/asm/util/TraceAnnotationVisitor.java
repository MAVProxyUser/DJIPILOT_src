package org.objectweb.asm.util;

import org.objectweb.asm.AnnotationVisitor;

public final class TraceAnnotationVisitor extends AnnotationVisitor {
    private final Printer p;

    public TraceAnnotationVisitor(AnnotationVisitor annotationVisitor0, Printer printer0) {
    }

    public TraceAnnotationVisitor(Printer printer0) {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public void visit(String s, Object object0) {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public AnnotationVisitor visitAnnotation(String s, String s1) {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public AnnotationVisitor visitArray(String s) {
        Printer printer0 = this.p.visitArray(s);
        return this.av == null ? new TraceAnnotationVisitor(null, printer0) : new TraceAnnotationVisitor(this.av.visitArray(s), printer0);
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public void visitEnum(String s, String s1, String s2) {
    }
}

