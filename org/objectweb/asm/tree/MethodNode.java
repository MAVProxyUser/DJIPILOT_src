package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.TypePath;

public class MethodNode extends MethodVisitor {
    public int access;
    public Object annotationDefault;
    public List attrs;
    static Class class$org$objectweb$asm$tree$MethodNode;
    public String desc;
    public List exceptions;
    public InsnList instructions;
    public List invisibleAnnotations;
    public List invisibleLocalVariableAnnotations;
    public List[] invisibleParameterAnnotations;
    public List invisibleTypeAnnotations;
    public List localVariables;
    public int maxLocals;
    public int maxStack;
    public String name;
    public List parameters;
    public String signature;
    public List tryCatchBlocks;
    public List visibleAnnotations;
    public List visibleLocalVariableAnnotations;
    public List[] visibleParameterAnnotations;
    public List visibleTypeAnnotations;
    private boolean visited;

    static {
    }

    public MethodNode() {
    }

    public MethodNode(int v) {
    }

    public MethodNode(int v, int v1, String s, String s1, String s2, String[] arr_s) {
        super(v);
        this.access = v1;
        this.name = s;
        this.desc = s1;
        this.signature = s2;
        int v2 = 0;
        this.exceptions = new ArrayList((arr_s == null ? 0 : arr_s.length));
        if((v1 & 0x400) != 0) {
            v2 = 1;
        }
        if(v2 == 0) {
            this.localVariables = new ArrayList(5);
        }
        this.tryCatchBlocks = new ArrayList();
        if(arr_s != null) {
            this.exceptions.addAll(Arrays.asList(arr_s));
        }
        this.instructions = new InsnList();
    }

    public MethodNode(int v, String s, String s1, String s2, String[] arr_s) {
    }

    public void accept(ClassVisitor classVisitor0) {
    }

    public void accept(MethodVisitor methodVisitor0) {
    }

    public void check(int v) {
    }

    static Class class$(String s) {
    }

    protected LabelNode getLabelNode(Label label0) {
    }

    private Object[] getLabelNodes(Object[] arr_object) {
    }

    private LabelNode[] getLabelNodes(Label[] arr_label) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitAnnotation(String s, boolean z) {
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
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitFrame(int v, int v1, Object[] arr_object, int v2, Object[] arr_object1) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitIincInsn(int v, int v1) {
        this.instructions.add(new IincInsnNode(v, v1));
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitInsn(int v) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitInsnAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitIntInsn(int v, int v1) {
        this.instructions.add(new IntInsnNode(v, v1));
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
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLineNumber(int v, Label label0) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLocalVariable(String s, String s1, String s2, Label label0, Label label1, int v) {
        this.localVariables.add(new LocalVariableNode(s, s1, s2, this.getLabelNode(label0), this.getLabelNode(label1), v));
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
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitMultiANewArrayInsn(String s, int v) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitParameter(String s, int v) {
        if(this.parameters == null) {
            this.parameters = new ArrayList(5);
        }
        this.parameters.add(new ParameterNode(s, v));
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitParameterAnnotation(int v, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitTableSwitchInsn(int v, int v1, Label label0, Label[] arr_label) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitTryCatchAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitTryCatchBlock(Label label0, Label label1, Label label2, String s) {
        this.tryCatchBlocks.add(new TryCatchBlockNode(this.getLabelNode(label0), this.getLabelNode(label1), this.getLabelNode(label2), s));
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitTypeInsn(int v, String s) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitVarInsn(int v, int v1) {
    }
}

