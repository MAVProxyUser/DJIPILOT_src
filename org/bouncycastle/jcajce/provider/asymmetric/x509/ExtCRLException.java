package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CRLException;

class ExtCRLException extends CRLException {
    Throwable cause;

    ExtCRLException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }
}

