package org.objectweb.asm.util;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.TypePath;

public final class TraceMethodVisitor extends MethodVisitor {
    public final Printer p;

    public TraceMethodVisitor(MethodVisitor methodVisitor0, Printer printer0) {
    }

    public TraceMethodVisitor(Printer printer0) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitAnnotation(String s, boolean z) {
        Printer printer0 = this.p.visitMethodAnnotation(s, z);
        return this.mv == null ? new TraceAnnotationVisitor(null, printer0) : new TraceAnnotationVisitor(this.mv.visitAnnotation(s, z), printer0);
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitAnnotationDefault() {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitCode() {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitFieldInsn(int v, String s, String s1, String s2) {
        this.p.visitFieldInsn(v, s, s1, s2);
        super.visitFieldInsn(v, s, s1, s2);
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitFrame(int v, int v1, Object[] arr_object, int v2, Object[] arr_object1) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitIincInsn(int v, int v1) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitInsn(int v) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitInsnAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitIntInsn(int v, int v1) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitInvokeDynamicInsn(String s, String s1, Handle handle0, Object[] arr_object) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitJumpInsn(int v, Label label0) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLabel(Label label0) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLdcInsn(Object object0) {
        this.p.visitLdcInsn(object0);
        super.visitLdcInsn(object0);
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLineNumber(int v, Label label0) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLocalVariable(String s, String s1, String s2, Label label0, Label label1, int v) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitLocalVariableAnnotation(int v, TypePath typePath0, Label[] arr_label, Label[] arr_label1, int[] arr_v, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLookupSwitchInsn(Label label0, int[] arr_v, Label[] arr_label) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitMaxs(int v, int v1) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitMethodInsn(int v, String s, String s1, String s2) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitMethodInsn(int v, String s, String s1, String s2, boolean z) {
        if(this.api < 0x50000) {
            super.visitMethodInsn(v, s, s1, s2, z);
            return;
        }
        this.p.visitMethodInsn(v, s, s1, s2, z);
        if(this.mv != null) {
            this.mv.visitMethodInsn(v, s, s1, s2, z);
        }
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitMultiANewArrayInsn(String s, int v) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitParameter(String s, int v) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitParameterAnnotation(int v, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitTableSwitchInsn(int v, int v1, Label label0, Label[] arr_label) {
        this.p.visitTableSwitchInsn(v, v1, label0, arr_label);
        super.visitTableSwitchInsn(v, v1, label0, arr_label);
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitTryCatchAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitTryCatchBlock(Label label0, Label label1, Label label2, String s) {
        this.p.visitTryCatchBlock(label0, label1, label2, s);
        super.visitTryCatchBlock(label0, label1, label2, s);
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
        Printer printer0 = this.p.visitMethodTypeAnnotation(v, typePath0, s, z);
        return this.mv == null ? new TraceAnnotationVisitor(null, printer0) : new TraceAnnotationVisitor(this.mv.visitTypeAnnotation(v, typePath0, s, z), printer0);
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitTypeInsn(int v, String s) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitVarInsn(int v, int v1) {
    }
}

