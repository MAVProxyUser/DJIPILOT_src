package org.bouncycastle.jce.exception;

import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;

public class ExtCertPathBuilderException extends CertPathBuilderException implements ExtException {
    private Throwable cause;

    public ExtCertPathBuilderException(String s, Throwable throwable0) {
    }

    public ExtCertPathBuilderException(String s, Throwable throwable0, CertPath certPath0, int v) {
    }

    @Override  // org.bouncycastle.jce.exception.ExtException
    public Throwable getCause() {
    }
}

