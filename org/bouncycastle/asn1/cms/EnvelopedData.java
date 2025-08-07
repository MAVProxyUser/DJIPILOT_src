package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.BERSequence;
import org.bouncycastle.asn1.DERTaggedObject;

public class EnvelopedData extends ASN1Object {
    private EncryptedContentInfo encryptedContentInfo;
    private OriginatorInfo originatorInfo;
    private ASN1Set recipientInfos;
    private ASN1Set unprotectedAttrs;
    private ASN1Integer version;

    public EnvelopedData(ASN1Sequence aSN1Sequence0) {
    }

    public EnvelopedData(OriginatorInfo originatorInfo0, ASN1Set aSN1Set0, EncryptedContentInfo encryptedContentInfo0, ASN1Set aSN1Set1) {
    }

    public EnvelopedData(OriginatorInfo originatorInfo0, ASN1Set aSN1Set0, EncryptedContentInfo encryptedContentInfo0, Attributes attributes0) {
    }

    public static int calculateVersion(OriginatorInfo originatorInfo0, ASN1Set aSN1Set0, ASN1Set aSN1Set1) {
    }

    public EncryptedContentInfo getEncryptedContentInfo() {
    }

    public static EnvelopedData getInstance(Object object0) {
    }

    public static EnvelopedData getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public OriginatorInfo getOriginatorInfo() {
    }

    public ASN1Set getRecipientInfos() {
    }

    public ASN1Set getUnprotectedAttrs() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.version);
        OriginatorInfo originatorInfo0 = this.originatorInfo;
        if(originatorInfo0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 0, originatorInfo0));
        }
        aSN1EncodableVector0.add(this.recipientInfos);
        aSN1EncodableVector0.add(this.encryptedContentInfo);
        ASN1Set aSN1Set0 = this.unprotectedAttrs;
        if(aSN1Set0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 1, aSN1Set0));
        }
        return new BERSequence(aSN1EncodableVector0);
    }
}

