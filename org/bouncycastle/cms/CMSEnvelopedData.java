package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.util.Encodable;

public class CMSEnvelopedData implements Encodable {
    ContentInfo contentInfo;
    private AlgorithmIdentifier encAlg;
    private OriginatorInformation originatorInfo;
    RecipientInformationStore recipientInfoStore;
    private ASN1Set unprotectedAttributes;

    public CMSEnvelopedData(InputStream inputStream0) throws CMSException {
    }

    public CMSEnvelopedData(ContentInfo contentInfo0) throws CMSException {
    }

    public CMSEnvelopedData(byte[] arr_b) throws CMSException {
    }

    private byte[] encodeObj(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public AlgorithmIdentifier getContentEncryptionAlgorithm() {
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public String getEncryptionAlgOID() {
    }

    public byte[] getEncryptionAlgParams() {
    }

    public OriginatorInformation getOriginatorInfo() {
    }

    public RecipientInformationStore getRecipientInfos() {
    }

    public AttributeTable getUnprotectedAttributes() {
    }

    public ContentInfo toASN1Structure() {
    }
}

