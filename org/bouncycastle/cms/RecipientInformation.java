package org.bouncycastle.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public abstract class RecipientInformation {
    private AuthAttributesProvider additionalData;
    protected AlgorithmIdentifier keyEncAlg;
    protected AlgorithmIdentifier messageAlgorithm;
    private RecipientOperator operator;
    private byte[] resultMac;
    protected RecipientId rid;
    protected CMSSecureReadable secureReadable;

    RecipientInformation(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, CMSSecureReadable cMSSecureReadable0, AuthAttributesProvider authAttributesProvider0) {
    }

    private byte[] encodeObj(ASN1Encodable aSN1Encodable0) throws IOException {
        return aSN1Encodable0 == null ? null : aSN1Encodable0.toASN1Primitive().getEncoded();
    }

    public byte[] getContent(Recipient recipient0) throws CMSException {
    }

    public byte[] getContentDigest() {
    }

    public CMSTypedStream getContentStream(Recipient recipient0) throws CMSException, IOException {
        this.operator = this.getRecipientOperator(recipient0);
        return this.additionalData == null ? new CMSTypedStream(this.operator.getInputStream(this.secureReadable.getInputStream())) : new CMSTypedStream(this.secureReadable.getInputStream());
    }

    public String getKeyEncryptionAlgOID() {
    }

    public byte[] getKeyEncryptionAlgParams() {
    }

    public AlgorithmIdentifier getKeyEncryptionAlgorithm() {
    }

    public byte[] getMac() {
    }

    public RecipientId getRID() {
    }

    protected abstract RecipientOperator getRecipientOperator(Recipient arg1) throws CMSException, IOException;
}

