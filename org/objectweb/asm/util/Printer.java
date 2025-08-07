package org.objectweb.asm.util;

import java.io.PrintWriter;
import java.util.List;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.TypePath;

public abstract class Printer {
    public static final String[] HANDLE_TAG;
    public static final String[] OPCODES;
    public static final String[] TYPES;
    protected final int api;
    protected final StringBuffer buf;
    public final List text;

    static {
    }

    protected Printer(int v) {
    }

    static void _clinit_() {
    }

    public static void appendString(StringBuffer stringBuffer0, String s) {
    }

    public List getText() {
        return this.text;
    }

    public void print(PrintWriter printWriter0) {
    }

    static void printList(PrintWriter printWriter0, List list0) {
    }

    public abstract void visit(int arg1, int arg2, String arg3, String arg4, String arg5, String[] arg6);

    public abstract void visit(String arg1, Object arg2);

    public abstract Printer visitAnnotation(String arg1, String arg2);

    public abstract Printer visitAnnotationDefault();

    public abstract void visitAnnotationEnd();

    public abstract Printer visitArray(String arg1);

    public abstract Printer visitClassAnnotation(String arg1, boolean arg2);

    public abstract void visitClassAttribute(Attribute arg1);

    public abstract void visitClassEnd();

    public Printer visitClassTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    public abstract void visitCode();

    public abstract void visitEnum(String arg1, String arg2, String arg3);

    public abstract Printer visitField(int arg1, String arg2, String arg3, String arg4, Object arg5);

    public abstract Printer visitFieldAnnotation(String arg1, boolean arg2);

    public abstract void visitFieldAttribute(Attribute arg1);

    public abstract void visitFieldEnd();

    public abstract void visitFieldInsn(int arg1, String arg2, String arg3, String arg4);

    public Printer visitFieldTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    public abstract void visitFrame(int arg1, int arg2, Object[] arg3, int arg4, Object[] arg5);

    public abstract void visitIincInsn(int arg1, int arg2);

    public abstract void visitInnerClass(String arg1, String arg2, String arg3, int arg4);

    public abstract void visitInsn(int arg1);

    public Printer visitInsnAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    public abstract void visitIntInsn(int arg1, int arg2);

    public abstract void visitInvokeDynamicInsn(String arg1, String arg2, Handle arg3, Object[] arg4);

    public abstract void visitJumpInsn(int arg1, Label arg2);

    public abstract void visitLabel(Label arg1);

    public abstract void visitLdcInsn(Object arg1);

    public abstract void visitLineNumber(int arg1, Label arg2);

    public abstract void visitLocalVariable(String arg1, String arg2, String arg3, Label arg4, Label arg5, int arg6);

    public Printer visitLocalVariableAnnotation(int v, TypePath typePath0, Label[] arr_label, Label[] arr_label1, int[] arr_v, String s, boolean z) {
    }

    public abstract void visitLookupSwitchInsn(Label arg1, int[] arg2, Label[] arg3);

    public abstract void visitMaxs(int arg1, int arg2);

    public abstract Printer visitMethod(int arg1, String arg2, String arg3, String arg4, String[] arg5);

    public abstract Printer visitMethodAnnotation(String arg1, boolean arg2);

    public abstract void visitMethodAttribute(Attribute arg1);

    public abstract void visitMethodEnd();

    public void visitMethodInsn(int v, String s, String s1, String s2) {
    }

    public void visitMethodInsn(int v, String s, String s1, String s2, boolean z) {
        if(this.api < 0x50000) {
            if(z == (v == 0xB9)) {
                this.visitMethodInsn(v, s, s1, s2);
                return;
            }
            throw new IllegalArgumentException("INVOKESPECIAL/STATIC on interfaces require ASM 5");
        }
        throw new RuntimeException("Must be overriden");
    }

    public Printer visitMethodTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    public abstract void visitMultiANewArrayInsn(String arg1, int arg2);

    public abstract void visitOuterClass(String arg1, String arg2, String arg3);

    public void visitParameter(String s, int v) {
    }

    public abstract Printer visitParameterAnnotation(int arg1, String arg2, boolean arg3);

    public abstract void visitSource(String arg1, String arg2);

    public abstract void visitTableSwitchInsn(int arg1, int arg2, Label arg3, Label[] arg4);

    public Printer visitTryCatchAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    public abstract void visitTryCatchBlock(Label arg1, Label arg2, Label arg3, String arg4);

    public abstract void visitTypeInsn(int arg1, String arg2);

    public abstract void visitVarInsn(int arg1, int arg2);
}

