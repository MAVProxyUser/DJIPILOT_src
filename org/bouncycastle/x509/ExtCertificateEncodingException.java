package org.bouncycastle.x509;

import java.security.cert.CertificateEncodingException;

class ExtCertificateEncodingException extends CertificateEncodingException {
    Throwable cause;

    ExtCertificateEncodingException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }
}

