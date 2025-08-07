package org.bouncycastle.cert.selector.jcajce;

import java.math.BigInteger;
import java.security.cert.X509CertSelector;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.selector.X509CertificateHolderSelector;

public class JcaX509CertSelectorConverter {
    protected X509CertSelector doConversion(X500Name x500Name0, BigInteger bigInteger0, byte[] arr_b) {
    }

    public X509CertSelector getCertSelector(X509CertificateHolderSelector x509CertificateHolderSelector0) {
        return this.doConversion(x509CertificateHolderSelector0.getIssuer(), x509CertificateHolderSelector0.getSerialNumber(), x509CertificateHolderSelector0.getSubjectKeyIdentifier());
    }
}

