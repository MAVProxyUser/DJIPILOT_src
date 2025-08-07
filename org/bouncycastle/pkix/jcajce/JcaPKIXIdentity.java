package org.bouncycastle.pkix.jcajce;

import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.pkix.PKIXIdentity;

public class JcaPKIXIdentity extends PKIXIdentity {
    private final X509Certificate[] certs;
    private final PrivateKey privKey;

    public JcaPKIXIdentity(PrivateKey privateKey0, X509Certificate[] arr_x509Certificate) {
    }

    private static X509CertificateHolder[] getCertificates(X509Certificate[] arr_x509Certificate) {
    }

    public PrivateKey getPrivateKey() {
    }

    private static PrivateKeyInfo getPrivateKeyInfo(PrivateKey privateKey0) {
    }

    public X509Certificate getX509Certificate() {
    }
}

