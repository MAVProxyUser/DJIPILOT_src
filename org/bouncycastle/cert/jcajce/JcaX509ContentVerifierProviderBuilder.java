package org.bouncycastle.cert.jcajce;

import java.security.Provider;
import java.security.cert.CertificateException;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.X509ContentVerifierProviderBuilder;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder;

public class JcaX509ContentVerifierProviderBuilder implements X509ContentVerifierProviderBuilder {
    private JcaContentVerifierProviderBuilder builder;

    @Override  // org.bouncycastle.cert.X509ContentVerifierProviderBuilder
    public ContentVerifierProvider build(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws OperatorCreationException {
    }

    @Override  // org.bouncycastle.cert.X509ContentVerifierProviderBuilder
    public ContentVerifierProvider build(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException {
        try {
            return this.builder.build(x509CertificateHolder0);
        }
        catch(CertificateException certificateException0) {
            throw new OperatorCreationException("Unable to process certificate: " + certificateException0.getMessage(), certificateException0);
        }
    }

    public JcaX509ContentVerifierProviderBuilder setProvider(String s) {
    }

    public JcaX509ContentVerifierProviderBuilder setProvider(Provider provider0) {
    }
}

