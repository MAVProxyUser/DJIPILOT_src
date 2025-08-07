package org.objectweb.asm;

public abstract class MethodVisitor {
    protected final int api;
    protected MethodVisitor mv;

    public MethodVisitor(int v) {
    }

    public MethodVisitor(int v, MethodVisitor methodVisitor0) {
    }

    public AnnotationVisitor visitAnnotation(String s, boolean z) {
    }

    public AnnotationVisitor visitAnnotationDefault() {
    }

    public void visitAttribute(Attribute attribute0) {
    }

    public void visitCode() {
    }

    public void visitEnd() {
    }

    public void visitFieldInsn(int v, String s, String s1, String s2) {
    }

    public void visitFrame(int v, int v1, Object[] arr_object, int v2, Object[] arr_object1) {
    }

    public void visitIincInsn(int v, int v1) {
        MethodVisitor methodVisitor0 = this.mv;
        if(methodVisitor0 != null) {
            methodVisitor0.visitIincInsn(v, v1);
        }
    }

    public void visitInsn(int v) {
    }

    public AnnotationVisitor visitInsnAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    public void visitIntInsn(int v, int v1) {
    }

    public void visitInvokeDynamicInsn(String s, String s1, Handle handle0, Object[] arr_object) {
    }

    public void visitJumpInsn(int v, Label label0) {
    }

    public void visitLabel(Label label0) {
    }

    public void visitLdcInsn(Object object0) {
        MethodVisitor methodVisitor0 = this.mv;
        if(methodVisitor0 != null) {
            methodVisitor0.visitLdcInsn(object0);
        }
    }

    public void visitLineNumber(int v, Label label0) {
        MethodVisitor methodVisitor0 = this.mv;
        if(methodVisitor0 != null) {
            methodVisitor0.visitLineNumber(v, label0);
        }
    }

    public void visitLocalVariable(String s, String s1, String s2, Label label0, Label label1, int v) {
    }

    public AnnotationVisitor visitLocalVariableAnnotation(int v, TypePath typePath0, Label[] arr_label, Label[] arr_label1, int[] arr_v, String s, boolean z) {
    }

    public void visitLookupSwitchInsn(Label label0, int[] arr_v, Label[] arr_label) {
    }

    public void visitMaxs(int v, int v1) {
    }

    public void visitMethodInsn(int v, String s, String s1, String s2) {
    }

    public void visitMethodInsn(int v, String s, String s1, String s2, boolean z) {
    }

    public void visitMultiANewArrayInsn(String s, int v) {
    }

    public void visitParameter(String s, int v) {
        if(this.api >= 0x50000) {
            MethodVisitor methodVisitor0 = this.mv;
            if(methodVisitor0 != null) {
                methodVisitor0.visitParameter(s, v);
            }
            return;
        }
        throw new RuntimeException();
    }

    public AnnotationVisitor visitParameterAnnotation(int v, String s, boolean z) {
    }

    public void visitTableSwitchInsn(int v, int v1, Label label0, Label[] arr_label) {
        MethodVisitor methodVisitor0 = this.mv;
        if(methodVisitor0 != null) {
            methodVisitor0.visitTableSwitchInsn(v, v1, label0, arr_label);
        }
    }

    public AnnotationVisitor visitTryCatchAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    public void visitTryCatchBlock(Label label0, Label label1, Label label2, String s) {
    }

    public AnnotationVisitor visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    public void visitTypeInsn(int v, String s) {
    }

    public void visitVarInsn(int v, int v1) {
    }
}

