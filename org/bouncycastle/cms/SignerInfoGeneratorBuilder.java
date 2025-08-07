package org.bouncycastle.cms;

import org.bouncycastle.asn1.cms.SignerIdentifier;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;

public class SignerInfoGeneratorBuilder {
    private DigestCalculatorProvider digestProvider;
    private boolean directSignature;
    private CMSSignatureEncryptionAlgorithmFinder sigEncAlgFinder;
    private CMSAttributeTableGenerator signedGen;
    private CMSAttributeTableGenerator unsignedGen;

    public SignerInfoGeneratorBuilder(DigestCalculatorProvider digestCalculatorProvider0) {
    }

    public SignerInfoGeneratorBuilder(DigestCalculatorProvider digestCalculatorProvider0, CMSSignatureEncryptionAlgorithmFinder cMSSignatureEncryptionAlgorithmFinder0) {
        this.digestProvider = digestCalculatorProvider0;
        this.sigEncAlgFinder = cMSSignatureEncryptionAlgorithmFinder0;
    }

    public SignerInfoGenerator build(ContentSigner contentSigner0, X509CertificateHolder x509CertificateHolder0) throws OperatorCreationException {
    }

    public SignerInfoGenerator build(ContentSigner contentSigner0, byte[] arr_b) throws OperatorCreationException {
    }

    private SignerInfoGenerator createGenerator(ContentSigner contentSigner0, SignerIdentifier signerIdentifier0) throws OperatorCreationException {
    }

    public SignerInfoGeneratorBuilder setDirectSignature(boolean z) {
    }

    public SignerInfoGeneratorBuilder setSignedAttributeGenerator(CMSAttributeTableGenerator cMSAttributeTableGenerator0) {
        this.signedGen = cMSAttributeTableGenerator0;
        return this;
    }

    public SignerInfoGeneratorBuilder setUnsignedAttributeGenerator(CMSAttributeTableGenerator cMSAttributeTableGenerator0) {
    }
}

