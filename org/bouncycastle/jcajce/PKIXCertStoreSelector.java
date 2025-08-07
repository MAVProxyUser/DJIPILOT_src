package org.bouncycastle.jcajce;

import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.util.Collection;
import org.bouncycastle.util.Selector;

public class PKIXCertStoreSelector implements Selector {
    public static class Builder {
        private final CertSelector baseSelector;

        public Builder(CertSelector certSelector0) {
        }

        public PKIXCertStoreSelector build() {
        }
    }

    static class SelectorClone extends X509CertSelector {
        private final PKIXCertStoreSelector selector;

        SelectorClone(PKIXCertStoreSelector pKIXCertStoreSelector0) {
        }

        @Override
        public boolean match(Certificate certificate0) {
            PKIXCertStoreSelector pKIXCertStoreSelector0 = this.selector;
            return pKIXCertStoreSelector0 == null ? certificate0 != null : pKIXCertStoreSelector0.match(certificate0);
        }
    }

    private final CertSelector baseSelector;

    private PKIXCertStoreSelector(CertSelector certSelector0) {
    }

    PKIXCertStoreSelector(CertSelector certSelector0, org.bouncycastle.jcajce.PKIXCertStoreSelector.1 pKIXCertStoreSelector$10) {
    }

    static CertSelector access$100(PKIXCertStoreSelector pKIXCertStoreSelector0) {
        return pKIXCertStoreSelector0.baseSelector;
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    public static Collection getCertificates(PKIXCertStoreSelector pKIXCertStoreSelector0, CertStore certStore0) throws CertStoreException {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }

    public boolean match(Certificate certificate0) {
        return this.baseSelector.match(certificate0);
    }

    class org.bouncycastle.jcajce.PKIXCertStoreSelector.1 {
    }

}

