package org.bouncycastle.cert;

public class CertRuntimeException extends RuntimeException {
    private Throwable cause;

    public CertRuntimeException(String s, Throwable throwable0) {
        super(s);
        this.cause = throwable0;
    }

    @Override
    public Throwable getCause() {
    }
}

