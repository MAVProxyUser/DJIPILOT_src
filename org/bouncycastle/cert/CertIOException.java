package org.bouncycastle.cert;

import java.io.IOException;

public class CertIOException extends IOException {
    private Throwable cause;

    public CertIOException(String s) {
    }

    public CertIOException(String s, Throwable throwable0) {
        super(s);
        this.cause = throwable0;
    }

    @Override
    public Throwable getCause() {
    }
}

