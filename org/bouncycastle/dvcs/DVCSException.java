package org.bouncycastle.dvcs;

public class DVCSException extends Exception {
    private Throwable cause;
    private static final long serialVersionUID;

    public DVCSException(String s) {
    }

    public DVCSException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
        return this.cause;
    }
}

