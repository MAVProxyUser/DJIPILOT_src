package org.bouncycastle.jce.exception;

import java.io.IOException;

public class ExtIOException extends IOException implements ExtException {
    private Throwable cause;

    public ExtIOException(String s, Throwable throwable0) {
    }

    @Override  // org.bouncycastle.jce.exception.ExtException
    public Throwable getCause() {
    }
}

