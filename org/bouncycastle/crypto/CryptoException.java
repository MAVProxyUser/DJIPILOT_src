package org.bouncycastle.crypto;

public class CryptoException extends Exception {
    private Throwable cause;

    public CryptoException() {
    }

    public CryptoException(String s) {
    }

    public CryptoException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
        return this.cause;
    }
}

