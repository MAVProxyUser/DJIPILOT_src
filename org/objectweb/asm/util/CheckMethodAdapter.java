package org.objectweb.asm.util;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.TypePath;

public class CheckMethodAdapter extends MethodVisitor {
    private static final int[] TYPE;
    private int access;
    static Class class$org$objectweb$asm$Label;
    static Class class$org$objectweb$asm$util$CheckMethodAdapter;
    private int compressedFrames;
    private boolean endCode;
    private boolean endMethod;
    private int expandedFrames;
    private List handlers;
    private int insnCount;
    private static Field labelStatusField;
    private final Map labels;
    private int lastFrame;
    private boolean startCode;
    private Set usedLabels;
    public int version;

    static {
        CheckMethodAdapter._clinit_();
        CheckMethodAdapter.TYPE = new int[202];
        for(int v = 0; true; ++v) {
            int[] arr_v = CheckMethodAdapter.TYPE;
            if(v >= arr_v.length) {
                return;
            }
            arr_v[v] = "BBBBBBBBBBBBBBBBCCIAADDDDDAAAAAAAAAAAAAAAAAAAABBBBBBBBDDDDDAAAAAAAAAAAAAAAAAAAABBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBJBBBBBBBBBBBBBBBBBBBBHHHHHHHHHHHHHHHHDKLBBBBBBFFFFGGGGAECEBBEEBBAMHHAA".charAt(v) - 66;
        }
    }

    public CheckMethodAdapter(int v, String s, String s1, MethodVisitor methodVisitor0, Map map0) {
    }

    protected CheckMethodAdapter(int v, MethodVisitor methodVisitor0, Map map0) {
    }

    public CheckMethodAdapter(MethodVisitor methodVisitor0) {
    }

    public CheckMethodAdapter(MethodVisitor methodVisitor0, Map map0) {
    }

    private static void _clinit_() {
    }

    static void checkConstant(Object object0) {
        if(!(object0 instanceof Integer) && !(object0 instanceof Float) && !(object0 instanceof Long) && !(object0 instanceof Double) && !(object0 instanceof String)) {
            throw new IllegalArgumentException("Invalid constant: " + object0);
        }
    }

    static int checkDesc(String s, int v, boolean z) {
    }

    static void checkDesc(String s, boolean z) {
    }

    void checkEndCode() {
        if(!this.endCode) {
            return;
        }
        throw new IllegalStateException("Cannot visit instructions after visitMaxs has been called.");
    }

    void checkEndMethod() {
        if(!this.endMethod) {
            return;
        }
        throw new IllegalStateException("Cannot visit elements after visitEnd has been called.");
    }

    void checkFrameValue(Object object0) {
        if(object0 != Opcodes.TOP && object0 != Opcodes.INTEGER && object0 != Opcodes.FLOAT && object0 != Opcodes.LONG && object0 != Opcodes.DOUBLE && object0 != Opcodes.NULL && object0 != Opcodes.UNINITIALIZED_THIS) {
            if((object0 instanceof String)) {
                CheckMethodAdapter.checkInternalName(((String)object0), "Invalid stack frame value");
                return;
            }
            if((object0 instanceof Label)) {
                this.usedLabels.add(((Label)object0));
                return;
            }
            throw new IllegalArgumentException("Invalid stack frame value: " + object0);
        }
    }

    static void checkIdentifier(String s, int v, int v1, String s1) {
    }

    static void checkIdentifier(String s, String s1) {
    }

    static void checkInternalName(String s, int v, int v1, String s1) {
    }

    static void checkInternalName(String s, String s1) {
    }

    void checkLDCConstant(Object object0) {
    }

    void checkLabel(Label label0, boolean z, String s) {
        if(label0 != null) {
            if((z) && this.labels.get(label0) == null) {
                throw new IllegalArgumentException("Invalid " + s + " (must be visited first)");
            }
            return;
        }
        throw new IllegalArgumentException("Invalid " + s + " (must not be null)");
    }

    static void checkMethodDesc(String s) {
    }

    static void checkMethodIdentifier(int v, String s, String s1) {
    }

    private static void checkNonDebugLabel(Label label0) {
    }

    static void checkOpcode(int v, int v1) {
    }

    static void checkSignedByte(int v, String s) {
    }

    static void checkSignedShort(int v, String s) {
    }

    void checkStartCode() {
        if(this.startCode) {
            return;
        }
        throw new IllegalStateException("Cannot visit instructions before visitCode has been called.");
    }

    static void checkUnqualifiedName(int v, String s, String s1) {
        if((v & 0xFFFF) < 49) {
            CheckMethodAdapter.checkIdentifier(s, s1);
            return;
        }
        int v1 = 0;
        while(v1 < s.length()) {
            if(".;[/".indexOf(s.charAt(v1)) == -1) {
                ++v1;
                continue;
            }
            throw new IllegalArgumentException("Invalid " + s1 + " (must be a valid unqualified name): " + s);
        }
    }

    static void checkUnsignedShort(int v, String s) {
    }

    static Class class$(String s) {
        try {
            return Class.forName(s);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new NoClassDefFoundError(classNotFoundException0.getMessage());
        }
    }

    private void doVisitMethodInsn(int v, String s, String s1, String s2, boolean z) {
    }

    private static Field getLabelField(String s) {
        try {
            Field field0 = CheckMethodAdapter.class$org$objectweb$asm$Label.getDeclaredField(s);
            field0.setAccessible(true);
            return field0;
        }
        catch(NoSuchFieldException unused_ex) {
            return null;
        }
    }

    private static Field getLabelStatusField() {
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
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitInsn(int v) {
        this.checkStartCode();
        this.checkEndCode();
        CheckMethodAdapter.checkOpcode(v, 0);
        super.visitInsn(v);
        ++this.insnCount;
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
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLineNumber(int v, Label label0) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLocalVariable(String s, String s1, String s2, Label label0, Label label1, int v) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitLocalVariableAnnotation(int v, TypePath typePath0, Label[] arr_label, Label[] arr_label1, int[] arr_v, String s, boolean z) {
        this.checkStartCode();
        this.checkEndCode();
        switch(v >>> 24) {
            case 0x40: 
            case 65: {
                break;
            }
            default: {
                throw new IllegalArgumentException("Invalid type reference sort 0x" + Integer.toHexString(v >>> 24));
            }
        }
        CheckClassAdapter.checkTypeRefAndPath(v, typePath0);
        int v1 = 0;
        CheckMethodAdapter.checkDesc(s, false);
        if(arr_label != null && arr_label1 != null && arr_v != null && arr_label1.length == arr_label.length && arr_v.length == arr_label.length) {
            while(v1 < arr_label.length) {
                this.checkLabel(arr_label[v1], true, "start label");
                this.checkLabel(arr_label1[v1], true, "end label");
                CheckMethodAdapter.checkUnsignedShort(arr_v[v1], "Invalid variable index");
                int v2 = (int)(((Integer)this.labels.get(arr_label[v1])));
                if(((int)(((Integer)this.labels.get(arr_label1[v1])))) >= v2) {
                    ++v1;
                    continue;
                }
                throw new IllegalArgumentException("Invalid start and end labels (end must be greater than start)");
            }
            return super.visitLocalVariableAnnotation(v, typePath0, arr_label, arr_label1, arr_v, s, z);
        }
        throw new IllegalArgumentException("Invalid start, end and index arrays (must be non null and of identical length");
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLookupSwitchInsn(Label label0, int[] arr_v, Label[] arr_label) {
        this.checkEndCode();
        this.checkStartCode();
        this.checkLabel(label0, false, "default label");
        CheckMethodAdapter.checkNonDebugLabel(label0);
        if(arr_v != null && arr_label != null && arr_v.length == arr_label.length) {
            for(int v1 = 0; v1 < arr_label.length; ++v1) {
                this.checkLabel(arr_label[v1], false, "label at index " + v1);
                CheckMethodAdapter.checkNonDebugLabel(arr_label[v1]);
            }
            super.visitLookupSwitchInsn(label0, arr_v, arr_label);
            this.usedLabels.add(label0);
            for(int v = 0; v < arr_label.length; ++v) {
                this.usedLabels.add(arr_label[v]);
            }
            ++this.insnCount;
            return;
        }
        throw new IllegalArgumentException("There must be the same number of keys and labels");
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
        this.checkStartCode();
        this.checkEndCode();
        this.checkLabel(label0, false, "start label");
        this.checkLabel(label1, false, "end label");
        this.checkLabel(label2, false, "handler label");
        CheckMethodAdapter.checkNonDebugLabel(label0);
        CheckMethodAdapter.checkNonDebugLabel(label1);
        CheckMethodAdapter.checkNonDebugLabel(label2);
        if(this.labels.get(label0) == null && this.labels.get(label1) == null && this.labels.get(label2) == null) {
            if(s != null) {
                CheckMethodAdapter.checkInternalName(s, "type");
            }
            super.visitTryCatchBlock(label0, label1, label2, s);
            this.handlers.add(label0);
            this.handlers.add(label1);
            return;
        }
        throw new IllegalStateException("Try catch blocks must be visited before their labels");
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

