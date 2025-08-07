package org.bouncycastle.cms.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.CMSSignatureAlgorithmNameGenerator;
import org.bouncycastle.cms.SignerInformationVerifier;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.SignatureAlgorithmIdentifierFinder;
import org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder;

public class JcaSignerInfoVerifierBuilder {
    class Helper {
        private Helper(JcaSignerInfoVerifierBuilder jcaSignerInfoVerifierBuilder0) {
        }

        Helper(JcaSignerInfoVerifierBuilder jcaSignerInfoVerifierBuilder0, org.bouncycastle.cms.jcajce.JcaSignerInfoVerifierBuilder.1 jcaSignerInfoVerifierBuilder$10) {
        }

        ContentVerifierProvider createContentVerifierProvider(PublicKey publicKey0) throws OperatorCreationException {
        }

        ContentVerifierProvider createContentVerifierProvider(X509Certificate x509Certificate0) throws OperatorCreationException {
        }

        ContentVerifierProvider createContentVerifierProvider(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException, CertificateException {
        }

        DigestCalculatorProvider createDigestCalculatorProvider() throws OperatorCreationException {
        }
    }

    class NamedHelper extends Helper {
        private final String providerName;

        public NamedHelper(String s) {
            super(jcaSignerInfoVerifierBuilder0, null);
            this.providerName = s;
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(PublicKey publicKey0) throws OperatorCreationException {
            return new JcaContentVerifierProviderBuilder().setProvider(this.providerName).build(publicKey0);
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(X509Certificate x509Certificate0) throws OperatorCreationException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException, CertificateException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSignerInfoVerifierBuilder$Helper
        DigestCalculatorProvider createDigestCalculatorProvider() throws OperatorCreationException {
        }
    }

    class ProviderHelper extends Helper {
        private final Provider provider;

        public ProviderHelper(JcaSignerInfoVerifierBuilder jcaSignerInfoVerifierBuilder0, Provider provider0) {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(PublicKey publicKey0) throws OperatorCreationException {
            return new JcaContentVerifierProviderBuilder().setProvider(this.provider).build(publicKey0);
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(X509Certificate x509Certificate0) throws OperatorCreationException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSignerInfoVerifierBuilder$Helper
        ContentVerifierProvider createContentVerifierProvider(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException, CertificateException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSignerInfoVerifierBuilder$Helper
        DigestCalculatorProvider createDigestCalculatorProvider() throws OperatorCreationException {
        }
    }

    private DigestCalculatorProvider digestProvider;
    private Helper helper;
    private SignatureAlgorithmIdentifierFinder sigAlgIDFinder;
    private CMSSignatureAlgorithmNameGenerator sigAlgNameGen;

    public JcaSignerInfoVerifierBuilder(DigestCalculatorProvider digestCalculatorProvider0) {
    }

    public SignerInformationVerifier build(PublicKey publicKey0) throws OperatorCreationException {
    }

    public SignerInformationVerifier build(X509Certificate x509Certificate0) throws OperatorCreationException {
    }

    public SignerInformationVerifier build(X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException, CertificateException {
    }

    public JcaSignerInfoVerifierBuilder setProvider(String s) {
    }

    public JcaSignerInfoVerifierBuilder setProvider(Provider provider0) {
    }

    public JcaSignerInfoVerifierBuilder setSignatureAlgorithmFinder(SignatureAlgorithmIdentifierFinder signatureAlgorithmIdentifierFinder0) {
    }

    public JcaSignerInfoVerifierBuilder setSignatureAlgorithmNameGenerator(CMSSignatureAlgorithmNameGenerator cMSSignatureAlgorithmNameGenerator0) {
    }

    class org.bouncycastle.cms.jcajce.JcaSignerInfoVerifierBuilder.1 {
    }

}

