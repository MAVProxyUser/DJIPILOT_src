package org.bouncycastle.cms.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.DefaultCMSSignatureAlgorithmNameGenerator;
import org.bouncycastle.cms.SignerInformationVerifier;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.operator.DefaultSignatureAlgorithmIdentifierFinder;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder;

public class JcaSimpleSignerInfoVerifierBuilder {
    class Helper {
        private Helper(JcaSimpleSignerInfoVerifierBuilder jcaSimpleSignerInfoVerifierBuilder0) {
        }

        Helper(JcaSimpleSignerInfoVerifierBuilder jcaSimpleSignerInfoVerifierBuilder0, org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder.1 jcaSimpleSignerInfoVerifierBuilder$10) {
        }

        ContentVerifierProvider createContentVerifierProvider(PublicKey publicKey0) throws OperatorCreationException {
        }

        ContentVerifierProvider createContentVerifierProvider(X509Certificate x509Certificate0) throws OperatorCreationException {
            return new JcaContentVerifierProviderBuilder().build(x509Certificate0);
        }

        ContentVerifierProvider createContentVerifierProvider(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException, CertificateException {
        }

        DigestCalculatorProvider createDigestCalculatorProvider() throws OperatorCreationException {
        }
    }

    class NamedHelper extends Helper {
        private final String providerName;

        public NamedHelper(String s) {
            super(jcaSimpleSignerInfoVerifierBuilder0, null);
            this.providerName = s;
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(PublicKey publicKey0) throws OperatorCreationException {
            return new JcaContentVerifierProviderBuilder().setProvider(this.providerName).build(publicKey0);
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(X509Certificate x509Certificate0) throws OperatorCreationException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException, CertificateException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder$Helper
        DigestCalculatorProvider createDigestCalculatorProvider() throws OperatorCreationException {
        }
    }

    class ProviderHelper extends Helper {
        private final Provider provider;

        public ProviderHelper(JcaSimpleSignerInfoVerifierBuilder jcaSimpleSignerInfoVerifierBuilder0, Provider provider0) {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(PublicKey publicKey0) throws OperatorCreationException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(X509Certificate x509Certificate0) throws OperatorCreationException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException, CertificateException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder$Helper
        DigestCalculatorProvider createDigestCalculatorProvider() throws OperatorCreationException {
        }
    }

    private Helper helper;

    public SignerInformationVerifier build(PublicKey publicKey0) throws OperatorCreationException {
    }

    public SignerInformationVerifier build(X509Certificate x509Certificate0) throws OperatorCreationException {
        return new SignerInformationVerifier(new DefaultCMSSignatureAlgorithmNameGenerator(), new DefaultSignatureAlgorithmIdentifierFinder(), this.helper.createContentVerifierProvider(x509Certificate0), this.helper.createDigestCalculatorProvider());
    }

    public SignerInformationVerifier build(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException, CertificateException {
    }

    public JcaSimpleSignerInfoVerifierBuilder setProvider(String s) {
    }

    public JcaSimpleSignerInfoVerifierBuilder setProvider(Provider provider0) {
    }

    class org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder.1 {
    }

}

