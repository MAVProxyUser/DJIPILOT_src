package org.bouncycastle.x509;

import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import org.bouncycastle.util.Selector;

public class X509CertStoreSelector extends X509CertSelector implements Selector {
    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    public static X509CertStoreSelector getInstance(X509CertSelector x509CertSelector0) {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }

    @Override
    public boolean match(Certificate certificate0) {
        return this.match(certificate0);
    }
}

