package org.bouncycastle.eac;

public class EACException extends Exception {
    private Throwable cause;

    public EACException(String s) {
        super(s);
    }

    public EACException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }
}

