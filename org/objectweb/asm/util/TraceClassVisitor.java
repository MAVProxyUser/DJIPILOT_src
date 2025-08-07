package org.objectweb.asm.util;

import java.io.PrintWriter;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.TypePath;

public final class TraceClassVisitor extends ClassVisitor {
    public final Printer p;
    private final PrintWriter pw;

    public TraceClassVisitor(PrintWriter printWriter0) {
    }

    public TraceClassVisitor(ClassVisitor classVisitor0, PrintWriter printWriter0) {
    }

    public TraceClassVisitor(ClassVisitor classVisitor0, Printer printer0, PrintWriter printWriter0) {
        super(0x50000, classVisitor0);
        this.pw = printWriter0;
        this.p = printer0;
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visit(int v, int v1, String s, String s1, String s2, String[] arr_s) {
        this.p.visit(v, v1, s, s1, s2, arr_s);
        super.visit(v, v1, s, s1, s2, arr_s);
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public AnnotationVisitor visitAnnotation(String s, boolean z) {
        Printer printer0 = this.p.visitClassAnnotation(s, z);
        return this.cv == null ? new TraceAnnotationVisitor(null, printer0) : new TraceAnnotationVisitor(this.cv.visitAnnotation(s, z), printer0);
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitEnd() {
        this.p.visitClassEnd();
        PrintWriter printWriter0 = this.pw;
        if(printWriter0 != null) {
            this.p.print(printWriter0);
            this.pw.flush();
        }
        super.visitEnd();
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public FieldVisitor visitField(int v, String s, String s1, String s2, Object object0) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitInnerClass(String s, String s1, String s2, int v) {
        this.p.visitInnerClass(s, s1, s2, v);
        super.visitInnerClass(s, s1, s2, v);
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public MethodVisitor visitMethod(int v, String s, String s1, String s2, String[] arr_s) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitOuterClass(String s, String s1, String s2) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitSource(String s, String s1) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public AnnotationVisitor visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }
}

