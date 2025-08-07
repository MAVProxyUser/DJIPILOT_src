package org.bouncycastle.jce.exception;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;

public class ExtCertPathValidatorException extends CertPathValidatorException implements ExtException {
    private Throwable cause;

    public ExtCertPathValidatorException(String s, Throwable throwable0) {
    }

    public ExtCertPathValidatorException(String s, Throwable throwable0, CertPath certPath0, int v) {
    }

    @Override  // org.bouncycastle.jce.exception.ExtException
    public Throwable getCause() {
        return this.cause;
    }
}

