package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.BERSequence;
import org.bouncycastle.asn1.DERTaggedObject;

public class AuthEnvelopedData extends ASN1Object {
    private ASN1Set authAttrs;
    private EncryptedContentInfo authEncryptedContentInfo;
    private ASN1OctetString mac;
    private OriginatorInfo originatorInfo;
    private ASN1Set recipientInfos;
    private ASN1Set unauthAttrs;
    private ASN1Integer version;

    private AuthEnvelopedData(ASN1Sequence aSN1Sequence0) {
    }

    public AuthEnvelopedData(OriginatorInfo originatorInfo0, ASN1Set aSN1Set0, EncryptedContentInfo encryptedContentInfo0, ASN1Set aSN1Set1, ASN1OctetString aSN1OctetString0, ASN1Set aSN1Set2) {
    }

    public ASN1Set getAuthAttrs() {
    }

    public EncryptedContentInfo getAuthEncryptedContentInfo() {
    }

    public static AuthEnvelopedData getInstance(Object object0) {
    }

    public static AuthEnvelopedData getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1OctetString getMac() {
    }

    public OriginatorInfo getOriginatorInfo() {
    }

    public ASN1Set getRecipientInfos() {
        return this.recipientInfos;
    }

    public ASN1Set getUnauthAttrs() {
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
        aSN1EncodableVector0.add(this.authEncryptedContentInfo);
        ASN1Set aSN1Set0 = this.authAttrs;
        if(aSN1Set0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 1, aSN1Set0));
        }
        aSN1EncodableVector0.add(this.mac);
        ASN1Set aSN1Set1 = this.unauthAttrs;
        if(aSN1Set1 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 2, aSN1Set1));
        }
        return new BERSequence(aSN1EncodableVector0);
    }
}

