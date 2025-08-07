package org.objectweb.asm.signature;

public class SignatureWriter extends SignatureVisitor {
    private final StringBuffer a;
    private boolean b;
    private boolean c;
    private int d;

    private void a() {
    }

    private void b() {
    }

    @Override
    public String toString() {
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
        this.a.append('L');
        this.a.append(s);
        this.d *= 2;
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitExceptionType() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public void visitFormalTypeParameter(String s) {
        if(!this.b) {
            this.b = true;
            this.a.append('<');
        }
        this.a.append(s);
        this.a.append(':');
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public void visitInnerClassType(String s) {
        this.b();
        this.a.append('.');
        this.a.append(s);
        this.d *= 2;
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterface() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterfaceBound() {
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitParameterType() {
        this.a();
        if(!this.c) {
            this.c = true;
            this.a.append('(');
        }
        return this;
    }

    @Override  // org.objectweb.asm.signature.SignatureVisitor
    public SignatureVisitor visitReturnType() {
        this.a();
        if(!this.c) {
            this.a.append('(');
        }
        this.a.append(')');
        return this;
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
        this.a.append('T');
        this.a.append(s);
        this.a.append(';');
    }
}

