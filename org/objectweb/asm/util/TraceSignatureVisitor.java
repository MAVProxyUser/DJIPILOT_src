package org.objectweb.asm.util;

import org.objectweb.asm.signature.SignatureVisitor;

public final class TraceSignatureVisitor extends SignatureVisitor {
    private int argumentStack;
    private int arrayStack;
    private final StringBuffer declaration;
    private StringBuffer exceptions;
    private boolean isInterface;
    private StringBuffer returnType;
    private boolean seenFormalParameter;
    private boolean seenInterface;
    private boolean seenInterfaceBound;
    private boolean seenParameter;
    private String separator;

    public TraceSignatureVisitor(int v) {
        super(0x50000);
        this.separator = "";
        this.isInterface = (v & 0x200) != 0;
        this.declaration = new StringBuffer();
    }

    private TraceSignatureVisitor(StringBuffer stringBuffer0) {
        super(0x50000);
        this.separator = "";
        this.declaration = stringBuffer0;
    }

    private void endFormals() {
    }

    private void endType() {
        int v = this.arrayStack;
        if(v % 2 == 0) {
            this.arrayStack = v / 2;
            return;
        }
        while(true) {
            int v1 = this.arrayStack;
            if(v1 % 2 == 0) {
                return;
            }
            this.arrayStack = v1 / 2;
            this.declaration.append("[]");
        }
    }

    public String getDeclaration() {
        return this.declaration.toString();
    }

    public String getExceptions() {
    }

    public String getReturnType() {
    }

    private void startType() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitArrayType() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public void visitBaseType(char c) {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitClassBound() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public void visitClassType(String s) {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitExceptionType() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public void visitFormalTypeParameter(String s) {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public void visitInnerClassType(String s) {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterface() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterfaceBound() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitParameterType() {
        this.endFormals();
        if(this.seenParameter) {
            this.declaration.append(", ");
        }
        else {
            this.seenParameter = true;
            this.declaration.append('(');
        }
        this.startType();
        return this;
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitReturnType() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitSuperclass() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitTypeArgument(char c) {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public void visitTypeArgument() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public void visitTypeVariable(String s) {
    }
}

