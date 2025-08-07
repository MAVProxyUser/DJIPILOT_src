package org.objectweb.asm;

public abstract class ClassVisitor {
    protected final int api;
    protected ClassVisitor cv;

    public ClassVisitor(int v) {
    }

    public ClassVisitor(int v, ClassVisitor classVisitor0) {
    }

    public void visit(int v, int v1, String s, String s1, String s2, String[] arr_s) {
    }

    public AnnotationVisitor visitAnnotation(String s, boolean z) {
        return this.cv == null ? null : this.cv.visitAnnotation(s, z);
    }

    public void visitAttribute(Attribute attribute0) {
        ClassVisitor classVisitor0 = this.cv;
        if(classVisitor0 != null) {
            classVisitor0.visitAttribute(attribute0);
        }
    }

    public void visitEnd() {
    }

    public FieldVisitor visitField(int v, String s, String s1, String s2, Object object0) {
    }

    public void visitInnerClass(String s, String s1, String s2, int v) {
        ClassVisitor classVisitor0 = this.cv;
        if(classVisitor0 != null) {
            classVisitor0.visitInnerClass(s, s1, s2, v);
        }
    }

    public MethodVisitor visitMethod(int v, String s, String s1, String s2, String[] arr_s) {
    }

    public void visitOuterClass(String s, String s1, String s2) {
    }

    public void visitSource(String s, String s1) {
        ClassVisitor classVisitor0 = this.cv;
        if(classVisitor0 != null) {
            classVisitor0.visitSource(s, s1);
        }
    }

    public AnnotationVisitor visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }
}

