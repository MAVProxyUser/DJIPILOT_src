package org.bouncycastle.jce.provider;

import org.bouncycastle.jce.exception.ExtException;

public class AnnotatedException extends Exception implements ExtException {
    private Throwable _underlyingException;

    public AnnotatedException(String s) {
    }

    public AnnotatedException(String s, Throwable throwable0) {
        super(s);
        this._underlyingException = throwable0;
    }

    @Override  // org.bouncycastle.jce.exception.ExtException
    public Throwable getCause() {
    }

    Throwable getUnderlyingException() {
    }
}

