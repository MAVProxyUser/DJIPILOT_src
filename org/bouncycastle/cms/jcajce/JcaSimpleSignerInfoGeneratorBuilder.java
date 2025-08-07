package org.bouncycastle.cms.jcajce;

import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.bouncycastle.cms.SignerInfoGenerator;
import org.bouncycastle.cms.SignerInfoGeneratorBuilder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.JcaDigestCalculatorProviderBuilder;

public class JcaSimpleSignerInfoGeneratorBuilder {
    class Helper {
        private Helper(JcaSimpleSignerInfoGeneratorBuilder jcaSimpleSignerInfoGeneratorBuilder0) {
        }

        Helper(JcaSimpleSignerInfoGeneratorBuilder jcaSimpleSignerInfoGeneratorBuilder0, org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoGeneratorBuilder.1 jcaSimpleSignerInfoGeneratorBuilder$10) {
        }

        ContentSigner createContentSigner(String s, PrivateKey privateKey0) throws OperatorCreationException {
        }

        DigestCalculatorProvider createDigestCalculatorProvider() throws OperatorCreationException {
            return new JcaDigestCalculatorProviderBuilder().build();
        }
    }

    class NamedHelper extends Helper {
        private final String providerName;

        public NamedHelper(JcaSimpleSignerInfoGeneratorBuilder jcaSimpleSignerInfoGeneratorBuilder0, String s) {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoGeneratorBuilder$Helper
        ContentSigner createContentSigner(String s, PrivateKey privateKey0) throws OperatorCreationException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoGeneratorBuilder$Helper
        DigestCalculatorProvider createDigestCalculatorProvider() throws OperatorCreationException {
        }
    }

    class ProviderHelper extends Helper {
        private final Provider provider;

        public ProviderHelper(JcaSimpleSignerInfoGeneratorBuilder jcaSimpleSignerInfoGeneratorBuilder0, Provider provider0) {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoGeneratorBuilder$Helper
        ContentSigner createContentSigner(String s, PrivateKey privateKey0) throws OperatorCreationException {
        }

        @Override  // org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoGeneratorBuilder$Helper
        DigestCalculatorProvider createDigestCalculatorProvider() throws OperatorCreationException {
        }
    }

    private boolean hasNoSignedAttributes;
    private Helper helper;
    private CMSAttributeTableGenerator signedGen;
    private CMSAttributeTableGenerator unsignedGen;

    public SignerInfoGenerator build(String s, PrivateKey privateKey0, X509Certificate x509Certificate0) throws OperatorCreationException, CertificateEncodingException {
    }

    public SignerInfoGenerator build(String s, PrivateKey privateKey0, byte[] arr_b) throws OperatorCreationException, CertificateEncodingException {
    }

    private SignerInfoGeneratorBuilder configureAndBuild() throws OperatorCreationException {
    }

    public JcaSimpleSignerInfoGeneratorBuilder setDirectSignature(boolean z) {
    }

    public JcaSimpleSignerInfoGeneratorBuilder setProvider(String s) throws OperatorCreationException {
    }

    public JcaSimpleSignerInfoGeneratorBuilder setProvider(Provider provider0) throws OperatorCreationException {
    }

    public JcaSimpleSignerInfoGeneratorBuilder setSignedAttributeGenerator(AttributeTable attributeTable0) {
    }

    public JcaSimpleSignerInfoGeneratorBuilder setSignedAttributeGenerator(CMSAttributeTableGenerator cMSAttributeTableGenerator0) {
    }

    public JcaSimpleSignerInfoGeneratorBuilder setUnsignedAttributeGenerator(CMSAttributeTableGenerator cMSAttributeTableGenerator0) {
        this.unsignedGen = cMSAttributeTableGenerator0;
        return this;
    }

    class org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoGeneratorBuilder.1 {
    }

}

