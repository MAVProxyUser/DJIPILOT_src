package org.bouncycastle.x509;

import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.x509.CertificatePair;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public class X509CertificatePair {
    private final JcaJceHelper bcHelper;
    private X509Certificate forward;
    private X509Certificate reverse;

    public X509CertificatePair(X509Certificate x509Certificate0, X509Certificate x509Certificate1) {
    }

    public X509CertificatePair(CertificatePair certificatePair0) throws CertificateParsingException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public byte[] getEncoded() throws CertificateEncodingException {
    }

    public X509Certificate getForward() {
    }

    public X509Certificate getReverse() {
        return this.reverse;
    }

    @Override
    public int hashCode() {
    }
}

