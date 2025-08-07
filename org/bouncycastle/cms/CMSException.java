package org.bouncycastle.cms;

public class CMSException extends Exception {
    Exception e;

    public CMSException(String s) {
    }

    public CMSException(String s, Exception exception0) {
    }

    @Override
    public Throwable getCause() {
    }

    public Exception getUnderlyingException() {
    }
}

