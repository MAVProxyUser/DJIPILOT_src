package org.objectweb.asm;

public abstract class FieldVisitor {
    protected final int api;
    protected FieldVisitor fv;

    public FieldVisitor(int v) {
    }

    public FieldVisitor(int v, FieldVisitor fieldVisitor0) {
    }

    public AnnotationVisitor visitAnnotation(String s, boolean z) {
        return this.fv == null ? null : this.fv.visitAnnotation(s, z);
    }

    public void visitAttribute(Attribute attribute0) {
    }

    public void visitEnd() {
    }

    public AnnotationVisitor visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }
}

