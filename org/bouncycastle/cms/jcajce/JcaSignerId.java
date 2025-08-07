package org.bouncycastle.cms.jcajce;

import java.math.BigInteger;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cms.SignerId;

public class JcaSignerId extends SignerId {
    public JcaSignerId(X509Certificate x509Certificate0) {
    }

    public JcaSignerId(X500Principal x500Principal0, BigInteger bigInteger0) {
    }

    public JcaSignerId(X500Principal x500Principal0, BigInteger bigInteger0, byte[] arr_b) {
    }

    private static X500Name convertPrincipal(X500Principal x500Principal0) {
    }
}

