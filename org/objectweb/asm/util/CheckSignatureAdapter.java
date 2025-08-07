package org.objectweb.asm.util;

import org.objectweb.asm.signature.SignatureVisitor;

public class CheckSignatureAdapter extends SignatureVisitor {
    public static final int CLASS_SIGNATURE;
    public static final int METHOD_SIGNATURE;
    public static final int TYPE_SIGNATURE;
    private boolean canBeVoid;
    private int state;
    private final SignatureVisitor sv;
    private final int type;

    protected CheckSignatureAdapter(int v, int v1, SignatureVisitor signatureVisitor0) {
    }

    public CheckSignatureAdapter(int v, SignatureVisitor signatureVisitor0) {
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
        if(this.state == 0x80) {
            CheckMethodAdapter.checkIdentifier(s, "inner class name");
            SignatureVisitor signatureVisitor0 = this.sv;
            if(signatureVisitor0 != null) {
                signatureVisitor0.visitInnerClassType(s);
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterface() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterfaceBound() {
        switch(this.state) {
            case 2: 
            case 4: {
                return this.sv == null ? new CheckSignatureAdapter(2, null) : new CheckSignatureAdapter(2, this.sv.visitInterfaceBound());
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitParameterType() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitReturnType() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitSuperclass() {
        if(this.type == 0 && (this.state & 7) != 0) {
            this.state = 8;
            return this.sv == null ? new CheckSignatureAdapter(2, null) : new CheckSignatureAdapter(2, this.sv.visitSuperclass());
        }
        throw new IllegalArgumentException();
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

