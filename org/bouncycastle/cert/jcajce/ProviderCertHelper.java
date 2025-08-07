package org.bouncycastle.cert.jcajce;

import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

class ProviderCertHelper extends CertHelper {
    private final Provider provider;

    ProviderCertHelper(Provider provider0) {
    }

    @Override  // org.bouncycastle.cert.jcajce.CertHelper
    protected CertificateFactory createCertificateFactory(String s) throws CertificateException {
    }
}

