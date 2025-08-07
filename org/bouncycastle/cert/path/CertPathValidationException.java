package org.bouncycastle.cert.path;

public class CertPathValidationException extends Exception {
    private final Exception cause;

    public CertPathValidationException(String s) {
    }

    public CertPathValidationException(String s, Exception exception0) {
    }

    @Override
    public Throwable getCause() {
        return this.cause;
    }
}

