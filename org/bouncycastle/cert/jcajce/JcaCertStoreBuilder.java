package org.bouncycastle.cert.jcajce;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.cert.CRLException;
import java.security.cert.CertStore;
import java.security.cert.CertificateException;
import java.security.cert.CollectionCertStoreParameters;
import java.util.List;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.Store;

public class JcaCertStoreBuilder {
    private JcaX509CertificateConverter certificateConverter;
    private List certs;
    private JcaX509CRLConverter crlConverter;
    private List crls;
    private Object provider;
    private String type;

    public JcaCertStoreBuilder addCRL(X509CRLHolder x509CRLHolder0) {
    }

    public JcaCertStoreBuilder addCRLs(Store store0) {
        this.crls.addAll(store0.getMatches(null));
        return this;
    }

    public JcaCertStoreBuilder addCertificate(X509CertificateHolder x509CertificateHolder0) {
    }

    public JcaCertStoreBuilder addCertificates(Store store0) {
    }

    public CertStore build() throws GeneralSecurityException {
    }

    private CollectionCertStoreParameters convertHolders(JcaX509CertificateConverter jcaX509CertificateConverter0, JcaX509CRLConverter jcaX509CRLConverter0) throws CertificateException, CRLException {
    }

    public JcaCertStoreBuilder setProvider(String s) {
        this.certificateConverter.setProvider(s);
        this.crlConverter.setProvider(s);
        this.provider = s;
        return this;
    }

    public JcaCertStoreBuilder setProvider(Provider provider0) {
    }

    public JcaCertStoreBuilder setType(String s) {
    }
}

