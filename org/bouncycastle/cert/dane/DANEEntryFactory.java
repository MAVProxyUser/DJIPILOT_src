package org.bouncycastle.cert.dane;

import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.DigestCalculator;

public class DANEEntryFactory {
    private final DANEEntrySelectorFactory selectorFactory;

    public DANEEntryFactory(DigestCalculator digestCalculator0) {
        this.selectorFactory = new DANEEntrySelectorFactory(digestCalculator0);
    }

    public DANEEntry createEntry(String s, int v, X509CertificateHolder x509CertificateHolder0) throws DANEException {
    }

    public DANEEntry createEntry(String s, X509CertificateHolder x509CertificateHolder0) throws DANEException {
    }
}

