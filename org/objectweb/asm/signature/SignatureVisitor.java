package org.objectweb.asm.signature;

public abstract class SignatureVisitor {
    public static final char EXTENDS;
    public static final char INSTANCEOF;
    public static final char SUPER;
    protected final int api;

    public SignatureVisitor(int v) {
    }

    public SignatureVisitor visitArrayType() {
    }

    public void visitBaseType(char c) {
    }

    public SignatureVisitor visitClassBound() {
    }

    public void visitClassType(String s) {
    }

    public void visitEnd() {
    }

    public SignatureVisitor visitExceptionType() {
        return this;
    }

    public void visitFormalTypeParameter(String s) {
    }

    public void visitInnerClassType(String s) {
    }

    public SignatureVisitor visitInterface() {
    }

    public SignatureVisitor visitInterfaceBound() {
    }

    public SignatureVisitor visitParameterType() {
    }

    public SignatureVisitor visitReturnType() {
    }

    public SignatureVisitor visitSuperclass() {
        return this;
    }

    public SignatureVisitor visitTypeArgument(char c) {
    }

    public void visitTypeArgument() {
    }

    public void visitTypeVariable(String s) {
    }
}

