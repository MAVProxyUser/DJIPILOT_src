package org.bouncycastle.jce.provider;

import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.x500.X500Name;

class PrincipalUtils {
    static X500Name getCA(TrustAnchor trustAnchor0) {
    }

    static X500Name getEncodedIssuerPrincipal(Object object0) {
    }

    static X500Name getIssuerPrincipal(X509CRL x509CRL0) {
    }

    static X500Name getIssuerPrincipal(X509Certificate x509Certificate0) {
        return X500Name.getInstance(x509Certificate0.getIssuerX500Principal().getEncoded());
    }

    static X500Name getSubjectPrincipal(X509Certificate x509Certificate0) {
    }
}

