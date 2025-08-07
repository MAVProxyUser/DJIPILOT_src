package org.bouncycastle.cert.jcajce;

import java.security.Provider;
import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import org.bouncycastle.cert.X509CRLHolder;

public class JcaX509CRLConverter {
    class ExCRLException extends CRLException {
        private Throwable cause;

        public ExCRLException(JcaX509CRLConverter jcaX509CRLConverter0, String s, Throwable throwable0) {
        }

        @Override
        public Throwable getCause() {
        }
    }

    private CertHelper helper;

    public X509CRL getCRL(X509CRLHolder x509CRLHolder0) throws CRLException {
    }

    public JcaX509CRLConverter setProvider(String s) {
    }

    public JcaX509CRLConverter setProvider(Provider provider0) {
    }
}

