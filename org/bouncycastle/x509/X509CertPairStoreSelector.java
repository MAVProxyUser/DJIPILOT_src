package org.bouncycastle.x509;

import org.bouncycastle.util.Selector;

public class X509CertPairStoreSelector implements Selector {
    private X509CertificatePair certPair;
    private X509CertStoreSelector forwardSelector;
    private X509CertStoreSelector reverseSelector;

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
        Object object0 = new X509CertPairStoreSelector();
        object0.certPair = this.certPair;
        X509CertStoreSelector x509CertStoreSelector0 = this.forwardSelector;
        if(x509CertStoreSelector0 != null) {
            ((X509CertPairStoreSelector)object0).setForwardSelector(((X509CertStoreSelector)x509CertStoreSelector0.clone()));
        }
        X509CertStoreSelector x509CertStoreSelector1 = this.reverseSelector;
        if(x509CertStoreSelector1 != null) {
            ((X509CertPairStoreSelector)object0).setReverseSelector(((X509CertStoreSelector)x509CertStoreSelector1.clone()));
        }
        return object0;
    }

    public X509CertificatePair getCertPair() {
        return this.certPair;
    }

    public X509CertStoreSelector getForwardSelector() {
    }

    public X509CertStoreSelector getReverseSelector() {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }

    public void setCertPair(X509CertificatePair x509CertificatePair0) {
    }

    public void setForwardSelector(X509CertStoreSelector x509CertStoreSelector0) {
    }

    public void setReverseSelector(X509CertStoreSelector x509CertStoreSelector0) {
    }
}

