package org.objectweb.asm.util;

import java.util.HashMap;
import java.util.Map;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.TypePath;

public class ASMifier extends Printer {
    static Class class$org$objectweb$asm$util$ASMifier;
    protected final int id;
    protected Map labelNames;
    protected final String name;

    static {
        ASMifier.class$org$objectweb$asm$util$ASMifier = ASMifier.class$("org.objectweb.asm.util.ASMifier");
    }

    public ASMifier() {
    }

    protected ASMifier(int v, String s, int v1) {
    }

    void appendAccess(int v) {
        String s;
        StringBuffer stringBuffer0;
        int v1;
        if((v & 1) == 0) {
            v1 = 1;
        }
        else {
            this.buf.append("ACC_PUBLIC");
            v1 = 0;
        }
        if((v & 2) != 0) {
            this.buf.append("ACC_PRIVATE");
            v1 = 0;
        }
        if((v & 4) != 0) {
            this.buf.append("ACC_PROTECTED");
            v1 = 0;
        }
        if((v & 16) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_FINAL");
            v1 = 0;
        }
        if((v & 8) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_STATIC");
            v1 = 0;
        }
        if((v & 0x20) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            if((v & 0x40000) == 0) {
                stringBuffer0 = this.buf;
                s = "ACC_SYNCHRONIZED";
            }
            else {
                stringBuffer0 = this.buf;
                s = "ACC_SUPER";
            }
            stringBuffer0.append(s);
            v1 = 0;
        }
        if((v & 0x40) != 0 && (v & 0x80000) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_VOLATILE");
            v1 = 0;
        }
        if((v & 0x40) != 0 && (v & 0x40000) == 0 && (v & 0x80000) == 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_BRIDGE");
            v1 = 0;
        }
        if((v & 0x80) != 0 && (v & 0x40000) == 0 && (v & 0x80000) == 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_VARARGS");
            v1 = 0;
        }
        if((v & 0x80) != 0 && (v & 0x80000) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_TRANSIENT");
            v1 = 0;
        }
        if((v & 0x100) != 0 && (v & 0x40000) == 0 && (v & 0x80000) == 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_NATIVE");
            v1 = 0;
        }
        if((v & 0x4000) != 0 && ((v & 0x40000) != 0 || (v & 0x80000) != 0 || (v & 0x100000) != 0)) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_ENUM");
            v1 = 0;
        }
        if((v & 0x2000) != 0 && ((v & 0x40000) != 0 || (v & 0x100000) != 0)) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_ANNOTATION");
            v1 = 0;
        }
        if((v & 0x400) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_ABSTRACT");
            v1 = 0;
        }
        if((v & 0x200) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_INTERFACE");
            v1 = 0;
        }
        if((v & 0x800) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_STRICT");
            v1 = 0;
        }
        if((v & 0x1000) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_SYNTHETIC");
            v1 = 0;
        }
        if((0x20000 & v) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_DEPRECATED");
            v1 = 0;
        }
        if((v & 0x8000) != 0) {
            if(v1 == 0) {
                this.buf.append(" + ");
            }
            this.buf.append("ACC_MANDATED");
            v1 = 0;
        }
        if(v1 != 0) {
            this.buf.append('0');
        }
    }

    static void appendConstant(StringBuffer stringBuffer0, Object object0) {
    }

    protected void appendConstant(Object object0) {
    }

    private void appendFrameTypes(int v, Object[] arr_object) {
    }

    protected void appendLabel(Label label0) {
    }

    static Class class$(String s) {
    }

    protected ASMifier createASMifier(String s, int v) {
    }

    private void declareFrameTypes(int v, Object[] arr_object) {
        for(int v1 = 0; v1 < v; ++v1) {
            if((arr_object[v1] instanceof Label)) {
                this.declareLabel(((Label)arr_object[v1]));
            }
        }
    }

    protected void declareLabel(Label label0) {
        if(this.labelNames == null) {
            this.labelNames = new HashMap();
        }
        if(((String)this.labelNames.get(label0)) == null) {
            String s = "l" + this.labelNames.size();
            this.labelNames.put(label0, s);
            StringBuffer stringBuffer0 = this.buf;
            stringBuffer0.append("Label ");
            stringBuffer0.append(s);
            stringBuffer0.append(" = new Label();\n");
        }
    }

    private void doVisitMethodInsn(int v, String s, String s1, String s2, boolean z) {
    }

    public static void main(String[] arr_s) throws Exception {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visit(int v, int v1, String s, String s1, String s2, String[] arr_s) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visit(String s, Object object0) {
    }

    public ASMifier visitAnnotation(String s, String s1) {
    }

    public ASMifier visitAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitAnnotation(String s, String s1) {
    }

    public ASMifier visitAnnotationDefault() {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitAnnotationDefault() {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitAnnotationEnd() {
    }

    public ASMifier visitArray(String s) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitArray(String s) {
    }

    public void visitAttribute(Attribute attribute0) {
    }

    public ASMifier visitClassAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitClassAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitClassAttribute(Attribute attribute0) {
        this.visitAttribute(attribute0);
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitClassEnd() {
    }

    public ASMifier visitClassTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitClassTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitCode() {
        this.text.add(this.name + ".visitCode();\n");
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitEnum(String s, String s1, String s2) {
    }

    public ASMifier visitField(int v, String s, String s1, String s2, Object object0) {
        this.buf.setLength(0);
        this.buf.append("{\n");
        this.buf.append("fv = cw.visitField(");
        this.appendAccess(v | 0x80000);
        this.buf.append(", ");
        this.appendConstant(s);
        this.buf.append(", ");
        this.appendConstant(s1);
        this.buf.append(", ");
        this.appendConstant(s2);
        this.buf.append(", ");
        this.appendConstant(object0);
        this.buf.append(");\n");
        this.text.add(this.buf.toString());
        ASMifier aSMifier0 = this.createASMifier("fv", 0);
        this.text.add(aSMifier0.getText());
        this.text.add("}\n");
        return aSMifier0;
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitField(int v, String s, String s1, String s2, Object object0) {
    }

    public ASMifier visitFieldAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitFieldAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitFieldAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitFieldEnd() {
        this.buf.setLength(0);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(this.name);
        stringBuffer0.append(".visitEnd();\n");
        this.text.add(this.buf.toString());
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitFieldInsn(int v, String s, String s1, String s2) {
    }

    public ASMifier visitFieldTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
        return this.visitTypeAnnotation(v, typePath0, s, z);
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitFieldTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitFrame(int v, int v1, Object[] arr_object, int v2, Object[] arr_object1) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitIincInsn(int v, int v1) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitInnerClass(String s, String s1, String s2, int v) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitInsn(int v) {
    }

    public ASMifier visitInsnAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitInsnAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitIntInsn(int v, int v1) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitInvokeDynamicInsn(String s, String s1, Handle handle0, Object[] arr_object) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitJumpInsn(int v, Label label0) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitLabel(Label label0) {
        this.buf.setLength(0);
        this.declareLabel(label0);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(this.name);
        stringBuffer0.append(".visitLabel(");
        this.appendLabel(label0);
        this.buf.append(");\n");
        this.text.add(this.buf.toString());
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitLdcInsn(Object object0) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitLineNumber(int v, Label label0) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitLocalVariable(String s, String s1, String s2, Label label0, Label label1, int v) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitLocalVariableAnnotation(int v, TypePath typePath0, Label[] arr_label, Label[] arr_label1, int[] arr_v, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitLookupSwitchInsn(Label label0, int[] arr_v, Label[] arr_label) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMaxs(int v, int v1) {
    }

    public ASMifier visitMethod(int v, String s, String s1, String s2, String[] arr_s) {
        String s3;
        StringBuffer stringBuffer0;
        this.buf.setLength(0);
        this.buf.append("{\n");
        this.buf.append("mv = cw.visitMethod(");
        this.appendAccess(v);
        this.buf.append(", ");
        this.appendConstant(s);
        this.buf.append(", ");
        this.appendConstant(s1);
        this.buf.append(", ");
        this.appendConstant(s2);
        this.buf.append(", ");
        if(arr_s != null && arr_s.length > 0) {
            this.buf.append("new String[] {");
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                this.buf.append((v1 == 0 ? " " : ", "));
                this.appendConstant(arr_s[v1]);
            }
            stringBuffer0 = this.buf;
            s3 = " }";
        }
        else {
            stringBuffer0 = this.buf;
            s3 = "null";
        }
        stringBuffer0.append(s3);
        this.buf.append(");\n");
        this.text.add(this.buf.toString());
        ASMifier aSMifier0 = this.createASMifier("mv", 0);
        this.text.add(aSMifier0.getText());
        this.text.add("}\n");
        return aSMifier0;
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitMethod(int v, String s, String s1, String s2, String[] arr_s) {
    }

    public ASMifier visitMethodAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitMethodAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMethodAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMethodEnd() {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMethodInsn(int v, String s, String s1, String s2) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMethodInsn(int v, String s, String s1, String s2, boolean z) {
        if(this.api < 0x50000) {
            super.visitMethodInsn(v, s, s1, s2, z);
            return;
        }
        this.doVisitMethodInsn(v, s, s1, s2, z);
    }

    public ASMifier visitMethodTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
        return this.visitTypeAnnotation(v, typePath0, s, z);
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitMethodTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
        return this.visitMethodTypeAnnotation(v, typePath0, s, z);
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMultiANewArrayInsn(String s, int v) {
        this.buf.setLength(0);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(this.name);
        stringBuffer0.append(".visitMultiANewArrayInsn(");
        this.appendConstant(s);
        StringBuffer stringBuffer1 = this.buf;
        stringBuffer1.append(", ");
        stringBuffer1.append(v);
        stringBuffer1.append(");\n");
        this.text.add(this.buf.toString());
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitOuterClass(String s, String s1, String s2) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitParameter(String s, int v) {
    }

    public ASMifier visitParameterAnnotation(int v, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitParameterAnnotation(int v, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitSource(String s, String s1) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitTableSwitchInsn(int v, int v1, Label label0, Label[] arr_label) {
    }

    public ASMifier visitTryCatchAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitTryCatchAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitTryCatchBlock(Label label0, Label label1, Label label2, String s) {
        this.buf.setLength(0);
        this.declareLabel(label0);
        this.declareLabel(label1);
        this.declareLabel(label2);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(this.name);
        stringBuffer0.append(".visitTryCatchBlock(");
        this.appendLabel(label0);
        this.buf.append(", ");
        this.appendLabel(label1);
        this.buf.append(", ");
        this.appendLabel(label2);
        this.buf.append(", ");
        this.appendConstant(s);
        this.buf.append(");\n");
        this.text.add(this.buf.toString());
    }

    public ASMifier visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    public ASMifier visitTypeAnnotation(String s, int v, TypePath typePath0, String s1, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitTypeInsn(int v, String s) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitVarInsn(int v, int v1) {
    }
}

