package org.bouncycastle.operator;

public class RuntimeOperatorException extends RuntimeException {
    private Throwable cause;

    public RuntimeOperatorException(String s) {
        super(s);
    }

    public RuntimeOperatorException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }
}

