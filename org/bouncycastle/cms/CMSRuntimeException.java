package org.bouncycastle.cms;

public class CMSRuntimeException extends RuntimeException {
    Exception e;

    public CMSRuntimeException(String s) {
        super(s);
    }

    public CMSRuntimeException(String s, Exception exception0) {
    }

    @Override
    public Throwable getCause() {
    }

    public Exception getUnderlyingException() {
    }
}

