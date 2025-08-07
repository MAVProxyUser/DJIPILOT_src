package org.bouncycastle.cms;

import java.io.OutputStream;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.SignerIdentifier;
import org.bouncycastle.asn1.cms.SignerInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.DigestAlgorithmIdentifierFinder;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.util.io.TeeOutputStream;

public class SignerInfoGenerator {
    private byte[] calculatedDigest;
    private X509CertificateHolder certHolder;
    private final DigestAlgorithmIdentifierFinder digAlgFinder;
    private final DigestCalculator digester;
    private final CMSAttributeTableGenerator sAttrGen;
    private final CMSSignatureEncryptionAlgorithmFinder sigEncAlgFinder;
    private final ContentSigner signer;
    private final SignerIdentifier signerIdentifier;
    private final CMSAttributeTableGenerator unsAttrGen;

    SignerInfoGenerator(SignerIdentifier signerIdentifier0, ContentSigner contentSigner0, DigestCalculatorProvider digestCalculatorProvider0, CMSSignatureEncryptionAlgorithmFinder cMSSignatureEncryptionAlgorithmFinder0) throws OperatorCreationException {
    }

    SignerInfoGenerator(SignerIdentifier signerIdentifier0, ContentSigner contentSigner0, DigestCalculatorProvider digestCalculatorProvider0, CMSSignatureEncryptionAlgorithmFinder cMSSignatureEncryptionAlgorithmFinder0, CMSAttributeTableGenerator cMSAttributeTableGenerator0, CMSAttributeTableGenerator cMSAttributeTableGenerator1) throws OperatorCreationException {
    }

    SignerInfoGenerator(SignerIdentifier signerIdentifier0, ContentSigner contentSigner0, DigestCalculatorProvider digestCalculatorProvider0, CMSSignatureEncryptionAlgorithmFinder cMSSignatureEncryptionAlgorithmFinder0, boolean z) throws OperatorCreationException {
    }

    public SignerInfoGenerator(SignerInfoGenerator signerInfoGenerator0, CMSAttributeTableGenerator cMSAttributeTableGenerator0, CMSAttributeTableGenerator cMSAttributeTableGenerator1) {
    }

    public SignerInfo generate(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
    }

    public X509CertificateHolder getAssociatedCertificate() {
    }

    private ASN1Set getAttributeSet(AttributeTable attributeTable0) {
        return attributeTable0 != null ? new DERSet(attributeTable0.toASN1EncodableVector()) : null;
    }

    private Map getBaseParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) {
    }

    public byte[] getCalculatedDigest() {
    }

    public OutputStream getCalculatingOutputStream() {
        DigestCalculator digestCalculator0 = this.digester;
        if(digestCalculator0 != null) {
            return this.sAttrGen == null ? new TeeOutputStream(digestCalculator0.getOutputStream(), this.signer.getOutputStream()) : digestCalculator0.getOutputStream();
        }
        return this.signer.getOutputStream();
    }

    public AlgorithmIdentifier getDigestAlgorithm() {
    }

    public int getGeneratedVersion() {
    }

    public SignerIdentifier getSID() {
    }

    public CMSAttributeTableGenerator getSignedAttributeTableGenerator() {
    }

    public CMSAttributeTableGenerator getUnsignedAttributeTableGenerator() {
    }

    public boolean hasAssociatedCertificate() {
    }

    void setAssociatedCertificate(X509CertificateHolder x509CertificateHolder0) {
    }
}

