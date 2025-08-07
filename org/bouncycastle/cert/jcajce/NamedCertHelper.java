package org.bouncycastle.cert.jcajce;

import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

class NamedCertHelper extends CertHelper {
    private final String providerName;

    NamedCertHelper(String s) {
    }

    @Override  // org.bouncycastle.cert.jcajce.CertHelper
    protected CertificateFactory createCertificateFactory(String s) throws CertificateException, NoSuchProviderException {
    }
}

