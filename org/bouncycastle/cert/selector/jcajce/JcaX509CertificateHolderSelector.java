package org.bouncycastle.cert.selector.jcajce;

import java.math.BigInteger;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.selector.X509CertificateHolderSelector;

public class JcaX509CertificateHolderSelector extends X509CertificateHolderSelector {
    public JcaX509CertificateHolderSelector(X509Certificate x509Certificate0) {
    }

    public JcaX509CertificateHolderSelector(X500Principal x500Principal0, BigInteger bigInteger0) {
    }

    public JcaX509CertificateHolderSelector(X500Principal x500Principal0, BigInteger bigInteger0, byte[] arr_b) {
        super(JcaX509CertificateHolderSelector.convertPrincipal(x500Principal0), bigInteger0, arr_b);
    }

    private static X500Name convertPrincipal(X500Principal x500Principal0) {
    }

    private static byte[] getSubjectKeyId(X509Certificate x509Certificate0) {
    }
}

