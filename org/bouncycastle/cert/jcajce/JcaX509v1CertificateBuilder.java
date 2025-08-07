package org.bouncycastle.cert.jcajce;

import java.math.BigInteger;
import java.security.PublicKey;
import java.util.Date;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.X509v1CertificateBuilder;

public class JcaX509v1CertificateBuilder extends X509v1CertificateBuilder {
    public JcaX509v1CertificateBuilder(X500Principal x500Principal0, BigInteger bigInteger0, Date date0, Date date1, X500Principal x500Principal1, PublicKey publicKey0) {
    }

    public JcaX509v1CertificateBuilder(X500Name x500Name0, BigInteger bigInteger0, Date date0, Date date1, X500Name x500Name1, PublicKey publicKey0) {
    }
}

