package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1SequenceParser;
import org.bouncycastle.asn1.ASN1SetParser;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.EnvelopedDataParser;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class CMSEnvelopedDataParser extends CMSContentInfoParser {
    private boolean attrNotRead;
    private AlgorithmIdentifier encAlg;
    EnvelopedDataParser envelopedData;
    private OriginatorInformation originatorInfo;
    RecipientInformationStore recipientInfoStore;
    private AttributeTable unprotectedAttributes;

    public CMSEnvelopedDataParser(InputStream inputStream0) throws CMSException, IOException {
    }

    public CMSEnvelopedDataParser(byte[] arr_b) throws CMSException, IOException {
    }

    private byte[] encodeObj(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public AlgorithmIdentifier getContentEncryptionAlgorithm() {
    }

    public String getEncryptionAlgOID() {
    }

    public byte[] getEncryptionAlgParams() {
    }

    public OriginatorInformation getOriginatorInfo() {
    }

    public RecipientInformationStore getRecipientInfos() {
        return this.recipientInfoStore;
    }

    public AttributeTable getUnprotectedAttributes() throws IOException {
        if(this.unprotectedAttributes == null && (this.attrNotRead)) {
            ASN1SetParser aSN1SetParser0 = this.envelopedData.getUnprotectedAttrs();
            this.attrNotRead = false;
            if(aSN1SetParser0 != null) {
                ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
                while(true) {
                    ASN1Encodable aSN1Encodable0 = aSN1SetParser0.readObject();
                    if(aSN1Encodable0 == null) {
                        break;
                    }
                    aSN1EncodableVector0.add(((ASN1SequenceParser)aSN1Encodable0).toASN1Primitive());
                }
                this.unprotectedAttributes = new AttributeTable(new DERSet(aSN1EncodableVector0));
            }
        }
        return this.unprotectedAttributes;
    }
}

