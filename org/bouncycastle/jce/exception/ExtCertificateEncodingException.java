package org.bouncycastle.jce.exception;

import java.security.cert.CertificateEncodingException;

public class ExtCertificateEncodingException extends CertificateEncodingException implements ExtException {
    private Throwable cause;

    public ExtCertificateEncodingException(String s, Throwable throwable0) {
    }

    @Override  // org.bouncycastle.jce.exception.ExtException
    public Throwable getCause() {
    }
}

