package org.bouncycastle.cert.cmp;

public class CMPRuntimeException extends RuntimeException {
    private Throwable cause;

    public CMPRuntimeException(String s, Throwable throwable0) {
        super(s);
        this.cause = throwable0;
    }

    @Override
    public Throwable getCause() {
        return this.cause;
    }
}

