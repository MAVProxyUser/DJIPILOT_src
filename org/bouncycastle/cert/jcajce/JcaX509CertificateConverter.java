package org.bouncycastle.cert.jcajce;

import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.cert.X509CertificateHolder;

public class JcaX509CertificateConverter {
    class ExCertificateException extends CertificateException {
        private Throwable cause;

        public ExCertificateException(JcaX509CertificateConverter jcaX509CertificateConverter0, String s, Throwable throwable0) {
        }

        @Override
        public Throwable getCause() {
        }
    }

    class ExCertificateParsingException extends CertificateParsingException {
        private Throwable cause;

        public ExCertificateParsingException(JcaX509CertificateConverter jcaX509CertificateConverter0, String s, Throwable throwable0) {
        }

        @Override
        public Throwable getCause() {
            return this.cause;
        }
    }

    private CertHelper helper;

    public X509Certificate getCertificate(X509CertificateHolder x509CertificateHolder0) throws CertificateException {
    }

    public JcaX509CertificateConverter setProvider(String s) {
    }

    public JcaX509CertificateConverter setProvider(Provider provider0) {
    }
}

