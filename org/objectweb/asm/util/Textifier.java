package org.objectweb.asm.util;

import java.util.Map;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.Type;
import org.objectweb.asm.TypePath;
import org.objectweb.asm.TypeReference;
import org.objectweb.asm.signature.SignatureReader;

public class Textifier extends Printer {
    public static final int CLASS_DECLARATION;
    public static final int CLASS_SIGNATURE;
    public static final int FIELD_DESCRIPTOR;
    public static final int FIELD_SIGNATURE;
    public static final int HANDLE_DESCRIPTOR;
    public static final int INTERNAL_NAME;
    public static final int METHOD_DESCRIPTOR;
    public static final int METHOD_SIGNATURE;
    public static final int PARAMETERS_DECLARATION;
    public static final int TYPE_DECLARATION;
    private int access;
    static Class class$org$objectweb$asm$util$Textifier;
    protected Map labelNames;
    protected String ltab;
    protected String tab;
    protected String tab2;
    protected String tab3;
    private int valueNumber;

    static {
    }

    public Textifier() {
    }

    protected Textifier(int v) {
    }

    private void appendAccess(int v) {
    }

    private void appendComa(int v) {
    }

    protected void appendDescriptor(int v, String s) {
    }

    private void appendFrameTypes(int v, Object[] arr_object) {
    }

    protected void appendHandle(Handle handle0) {
    }

    protected void appendLabel(Label label0) {
    }

    private void appendTypeReference(int v) {
        String s3;
        String s2;
        StringBuffer stringBuffer1;
        String s1;
        int v1;
        String s;
        StringBuffer stringBuffer0;
        TypeReference typeReference0 = new TypeReference(v);
        switch(typeReference0.getSort()) {
            case 0: {
                stringBuffer0 = this.buf;
                s = "CLASS_TYPE_PARAMETER ";
                stringBuffer0.append(s);
                v1 = typeReference0.getTypeParameterIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 1: {
                stringBuffer0 = this.buf;
                s = "METHOD_TYPE_PARAMETER ";
                stringBuffer0.append(s);
                v1 = typeReference0.getTypeParameterIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 16: {
                stringBuffer0 = this.buf;
                stringBuffer0.append("CLASS_EXTENDS ");
                v1 = typeReference0.getSuperTypeIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 17: {
                stringBuffer0 = this.buf;
                s1 = "CLASS_TYPE_PARAMETER_BOUND ";
                goto label_22;
            }
            case 18: {
                stringBuffer0 = this.buf;
                s1 = "METHOD_TYPE_PARAMETER_BOUND ";
            label_22:
                stringBuffer0.append(s1);
                stringBuffer0.append(typeReference0.getTypeParameterIndex());
                stringBuffer0.append(", ");
                v1 = typeReference0.getTypeParameterBoundIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 19: {
                stringBuffer1 = this.buf;
                s2 = "FIELD";
                stringBuffer1.append(s2);
                return;
            }
            case 20: {
                stringBuffer1 = this.buf;
                s2 = "METHOD_RETURN";
                stringBuffer1.append(s2);
                return;
            }
            case 21: {
                stringBuffer1 = this.buf;
                s2 = "METHOD_RECEIVER";
                stringBuffer1.append(s2);
                return;
            }
            case 22: {
                stringBuffer0 = this.buf;
                stringBuffer0.append("METHOD_FORMAL_PARAMETER ");
                v1 = typeReference0.getFormalParameterIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 23: {
                stringBuffer0 = this.buf;
                stringBuffer0.append("THROWS ");
                v1 = typeReference0.getExceptionIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 0x40: {
                stringBuffer1 = this.buf;
                s2 = "LOCAL_VARIABLE";
                stringBuffer1.append(s2);
                return;
            }
            case 65: {
                stringBuffer1 = this.buf;
                s2 = "RESOURCE_VARIABLE";
                stringBuffer1.append(s2);
                return;
            }
            case 66: {
                stringBuffer0 = this.buf;
                stringBuffer0.append("EXCEPTION_PARAMETER ");
                v1 = typeReference0.getTryCatchBlockIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 67: {
                stringBuffer1 = this.buf;
                s2 = "INSTANCEOF";
                stringBuffer1.append(s2);
                return;
            }
            case 68: {
                stringBuffer1 = this.buf;
                s2 = "NEW";
                stringBuffer1.append(s2);
                return;
            }
            case 69: {
                stringBuffer1 = this.buf;
                s2 = "CONSTRUCTOR_REFERENCE";
                stringBuffer1.append(s2);
                return;
            }
            case 70: {
                stringBuffer1 = this.buf;
                s2 = "METHOD_REFERENCE";
                stringBuffer1.append(s2);
                return;
            }
            case 71: {
                stringBuffer0 = this.buf;
                s3 = "CAST ";
                stringBuffer0.append(s3);
                v1 = typeReference0.getTypeArgumentIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 72: {
                stringBuffer0 = this.buf;
                s3 = "CONSTRUCTOR_INVOCATION_TYPE_ARGUMENT ";
                stringBuffer0.append(s3);
                v1 = typeReference0.getTypeArgumentIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 73: {
                stringBuffer0 = this.buf;
                s3 = "METHOD_INVOCATION_TYPE_ARGUMENT ";
                stringBuffer0.append(s3);
                v1 = typeReference0.getTypeArgumentIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 74: {
                stringBuffer0 = this.buf;
                s3 = "CONSTRUCTOR_REFERENCE_TYPE_ARGUMENT ";
                stringBuffer0.append(s3);
                v1 = typeReference0.getTypeArgumentIndex();
                stringBuffer0.append(v1);
                return;
            }
            case 75: {
                stringBuffer0 = this.buf;
                s3 = "METHOD_REFERENCE_TYPE_ARGUMENT ";
                stringBuffer0.append(s3);
                v1 = typeReference0.getTypeArgumentIndex();
                stringBuffer0.append(v1);
                return;
            }
            default: {
                return;
            }
        }
    }

    static Class class$(String s) {
    }

    protected Textifier createTextifier() {
    }

    private void doVisitMethodInsn(int v, String s, String s1, String s2, boolean z) {
        this.buf.setLength(0);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(this.tab2);
        stringBuffer0.append(Textifier.OPCODES[v]);
        stringBuffer0.append(' ');
        this.appendDescriptor(0, s);
        StringBuffer stringBuffer1 = this.buf;
        stringBuffer1.append('.');
        stringBuffer1.append(s1);
        stringBuffer1.append(' ');
        this.appendDescriptor(3, s2);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
    }

    public static void main(String[] arr_s) throws Exception {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visit(int v, int v1, String s, String s1, String s2, String[] arr_s) {
        this.access = v1;
        this.buf.setLength(0);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append("// class version ");
        stringBuffer0.append(0xFFFF & v);
        stringBuffer0.append('.');
        stringBuffer0.append(v >>> 16);
        stringBuffer0.append(" (");
        stringBuffer0.append(v);
        stringBuffer0.append(")\n");
        if((0x20000 & v1) != 0) {
            this.buf.append("// DEPRECATED\n");
        }
        StringBuffer stringBuffer1 = this.buf;
        stringBuffer1.append("// access flags 0x");
        stringBuffer1.append(Integer.toHexString(v1).toUpperCase());
        stringBuffer1.append('\n');
        this.appendDescriptor(5, s1);
        if(s1 != null) {
            TraceSignatureVisitor traceSignatureVisitor0 = new TraceSignatureVisitor(v1);
            new SignatureReader(s1);
            StringBuffer stringBuffer2 = this.buf;
            stringBuffer2.append("// declaration: ");
            stringBuffer2.append(s);
            stringBuffer2.append(traceSignatureVisitor0.getDeclaration());
            stringBuffer2.append('\n');
        }
        this.appendAccess(v1 & -33);
        if((v1 & 0x2000) != 0) {
            this.buf.append("@interface ");
        }
        else if((v1 & 0x200) != 0) {
            this.buf.append("interface ");
        }
        else if((v1 & 0x4000) == 0) {
            this.buf.append("class ");
        }
        this.appendDescriptor(0, s);
        if(s2 != null && !"java/lang/Object".equals(s2)) {
            this.buf.append(" extends ");
            this.appendDescriptor(0, s2);
            this.buf.append(' ');
        }
        if(arr_s != null && arr_s.length > 0) {
            this.buf.append(" implements ");
            for(int v2 = 0; v2 < arr_s.length; ++v2) {
                this.appendDescriptor(0, arr_s[v2]);
                this.buf.append(' ');
            }
        }
        this.buf.append(" {\n\n");
        this.text.add(this.buf.toString());
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visit(String s, Object object0) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitAnnotation(String s, String s1) {
    }

    public Textifier visitAnnotation(String s, String s1) {
        this.buf.setLength(0);
        int v = this.valueNumber;
        this.valueNumber = v + 1;
        this.appendComa(v);
        if(s != null) {
            StringBuffer stringBuffer0 = this.buf;
            stringBuffer0.append(s);
            stringBuffer0.append('=');
        }
        this.buf.append('@');
        this.appendDescriptor(1, s1);
        this.buf.append('(');
        this.text.add(this.buf.toString());
        Textifier textifier0 = this.createTextifier();
        this.text.add(textifier0.getText());
        this.text.add(")");
        return textifier0;
    }

    public Textifier visitAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitAnnotationDefault() {
    }

    public Textifier visitAnnotationDefault() {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitAnnotationEnd() {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitArray(String s) {
        return this.visitArray(s);
    }

    public Textifier visitArray(String s) {
    }

    public void visitAttribute(Attribute attribute0) {
    }

    private void visitBoolean(boolean z) {
        this.buf.append(z);
    }

    private void visitByte(byte b) {
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append("(byte)");
        stringBuffer0.append(((int)b));
    }

    private void visitChar(char c) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitClassAnnotation(String s, boolean z) {
    }

    public Textifier visitClassAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitClassAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitClassEnd() {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitClassTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitCode() {
    }

    private void visitDouble(double f) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitEnum(String s, String s1, String s2) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitField(int v, String s, String s1, String s2, Object object0) {
        return this.visitField(v, s, s1, s2, object0);
    }

    public Textifier visitField(int v, String s, String s1, String s2, Object object0) {
        this.buf.setLength(0);
        this.buf.append('\n');
        if((0x20000 & v) != 0) {
            StringBuffer stringBuffer0 = this.buf;
            stringBuffer0.append(this.tab);
            stringBuffer0.append("// DEPRECATED\n");
        }
        StringBuffer stringBuffer1 = this.buf;
        stringBuffer1.append(this.tab);
        stringBuffer1.append("// access flags 0x");
        stringBuffer1.append(Integer.toHexString(v).toUpperCase());
        stringBuffer1.append('\n');
        if(s2 != null) {
            this.buf.append(this.tab);
            this.appendDescriptor(2, s2);
            TraceSignatureVisitor traceSignatureVisitor0 = new TraceSignatureVisitor(0);
            new SignatureReader(s2);
            StringBuffer stringBuffer2 = this.buf;
            stringBuffer2.append(this.tab);
            stringBuffer2.append("// declaration: ");
            stringBuffer2.append(traceSignatureVisitor0.getDeclaration());
            stringBuffer2.append('\n');
        }
        this.buf.append(this.tab);
        this.appendAccess(v);
        this.appendDescriptor(1, s1);
        StringBuffer stringBuffer3 = this.buf;
        stringBuffer3.append(' ');
        stringBuffer3.append(s);
        if(object0 != null) {
            this.buf.append(" = ");
            if((object0 instanceof String)) {
                StringBuffer stringBuffer4 = this.buf;
                stringBuffer4.append('\"');
                stringBuffer4.append(object0);
                stringBuffer4.append('\"');
            }
            else {
                this.buf.append(object0);
            }
        }
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        Textifier textifier0 = this.createTextifier();
        this.text.add(textifier0.getText());
        return textifier0;
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitFieldAnnotation(String s, boolean z) {
    }

    public Textifier visitFieldAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitFieldAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitFieldEnd() {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitFieldInsn(int v, String s, String s1, String s2) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitFieldTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
        return this.visitTypeAnnotation(v, typePath0, s, z);
    }

    private void visitFloat(float f) {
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

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitInsnAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    private void visitInt(int v) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitIntInsn(int v, int v1) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitInvokeDynamicInsn(String s, String s1, Handle handle0, Object[] arr_object) {
        this.buf.setLength(0);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(this.tab2);
        stringBuffer0.append("INVOKEDYNAMIC");
        stringBuffer0.append(' ');
        this.buf.append(s);
        this.appendDescriptor(3, s1);
        this.buf.append(" [");
        this.buf.append('\n');
        this.buf.append(this.tab3);
        this.appendHandle(handle0);
        this.buf.append('\n');
        StringBuffer stringBuffer1 = this.buf;
        stringBuffer1.append(this.tab3);
        stringBuffer1.append("// arguments:");
        if(arr_object.length == 0) {
            this.buf.append(" none");
        }
        else {
            this.buf.append('\n');
            for(int v = 0; v < arr_object.length; ++v) {
                this.buf.append(this.tab3);
                Object object0 = arr_object[v];
                if((object0 instanceof String)) {
                    Printer.appendString(this.buf, ((String)object0));
                }
                else if(!(object0 instanceof Type)) {
                    if((object0 instanceof Handle)) {
                        this.appendHandle(((Handle)object0));
                    }
                    else {
                        this.buf.append(object0);
                    }
                }
                else if(((Type)object0).getSort() == 11) {
                    this.appendDescriptor(3, ((Type)object0).getDescriptor());
                }
                else {
                    StringBuffer stringBuffer2 = this.buf;
                    stringBuffer2.append(((Type)object0).getDescriptor());
                    stringBuffer2.append(".class");
                }
                this.buf.append(", \n");
            }
            this.buf.setLength(this.buf.length() - 3);
        }
        this.buf.append('\n');
        StringBuffer stringBuffer3 = this.buf;
        stringBuffer3.append(this.tab2);
        stringBuffer3.append("]\n");
        this.text.add(this.buf.toString());
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitJumpInsn(int v, Label label0) {
        this.buf.setLength(0);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(this.tab2);
        stringBuffer0.append(Textifier.OPCODES[v]);
        stringBuffer0.append(' ');
        this.appendLabel(label0);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitLabel(Label label0) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitLdcInsn(Object object0) {
        this.buf.setLength(0);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(this.tab2);
        stringBuffer0.append("LDC ");
        if((object0 instanceof String)) {
            Printer.appendString(this.buf, ((String)object0));
        }
        else if((object0 instanceof Type)) {
            StringBuffer stringBuffer1 = this.buf;
            stringBuffer1.append(((Type)object0).getDescriptor());
            stringBuffer1.append(".class");
        }
        else {
            this.buf.append(object0);
        }
        this.buf.append('\n');
        this.text.add(this.buf.toString());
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

    private void visitLong(long v) {
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(v);
        stringBuffer0.append('L');
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitLookupSwitchInsn(Label label0, int[] arr_v, Label[] arr_label) {
        this.buf.setLength(0);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(this.tab2);
        stringBuffer0.append("LOOKUPSWITCH\n");
        for(int v = 0; v < arr_label.length; ++v) {
            StringBuffer stringBuffer1 = this.buf;
            stringBuffer1.append(this.tab3);
            stringBuffer1.append(arr_v[v]);
            stringBuffer1.append(": ");
            this.appendLabel(arr_label[v]);
            this.buf.append('\n');
        }
        StringBuffer stringBuffer2 = this.buf;
        stringBuffer2.append(this.tab3);
        stringBuffer2.append("default: ");
        this.appendLabel(label0);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMaxs(int v, int v1) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitMethod(int v, String s, String s1, String s2, String[] arr_s) {
    }

    public Textifier visitMethod(int v, String s, String s1, String s2, String[] arr_s) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitMethodAnnotation(String s, boolean z) {
        return this.visitMethodAnnotation(s, z);
    }

    public Textifier visitMethodAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMethodAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMethodEnd() {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMethodInsn(int v, String s, String s1, String s2) {
        if(this.api >= 0x50000) {
            super.visitMethodInsn(v, s, s1, s2);
            return;
        }
        this.doVisitMethodInsn(v, s, s1, s2, v == 0xB9);
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMethodInsn(int v, String s, String s1, String s2, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitMethodTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitMultiANewArrayInsn(String s, int v) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitOuterClass(String s, String s1, String s2) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitParameter(String s, int v) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitParameterAnnotation(int v, String s, boolean z) {
    }

    public Textifier visitParameterAnnotation(int v, String s, boolean z) {
    }

    private void visitShort(short v) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitSource(String s, String s1) {
    }

    private void visitString(String s) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitTableSwitchInsn(int v, int v1, Label label0, Label[] arr_label) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public Printer visitTryCatchAnnotation(int v, TypePath typePath0, String s, boolean z) {
        this.buf.setLength(0);
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(this.tab2);
        stringBuffer0.append("TRYCATCHBLOCK @");
        this.appendDescriptor(1, s);
        this.buf.append('(');
        this.text.add(this.buf.toString());
        Printer printer0 = this.createTextifier();
        this.text.add(((Textifier)printer0).getText());
        this.buf.setLength(0);
        this.buf.append(") : ");
        this.appendTypeReference(v);
        StringBuffer stringBuffer1 = this.buf;
        stringBuffer1.append(", ");
        stringBuffer1.append(typePath0);
        this.buf.append((z ? "\n" : " // invisible\n"));
        this.text.add(this.buf.toString());
        return printer0;
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitTryCatchBlock(Label label0, Label label1, Label label2, String s) {
    }

    private void visitType(Type type0) {
        StringBuffer stringBuffer0 = this.buf;
        stringBuffer0.append(type0.getClassName());
        stringBuffer0.append(".class");
    }

    public Textifier visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitTypeInsn(int v, String s) {
    }

    @Override  // org.objectweb.asm.util.Printer
    public void visitVarInsn(int v, int v1) {
    }
}

