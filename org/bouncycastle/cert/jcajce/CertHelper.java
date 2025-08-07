package org.bouncycastle.cert.jcajce;

import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

abstract class CertHelper {
    protected abstract CertificateFactory createCertificateFactory(String arg1) throws CertificateException, NoSuchProviderException;

    public CertificateFactory getCertificateFactory(String s) throws NoSuchProviderException, CertificateException {
    }
}

