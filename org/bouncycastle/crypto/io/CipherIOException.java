package org.bouncycastle.crypto.io;

import java.io.IOException;

public class CipherIOException extends IOException {
    private final Throwable cause;
    private static final long serialVersionUID;

    public CipherIOException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }
}

