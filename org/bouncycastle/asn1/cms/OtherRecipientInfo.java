package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class OtherRecipientInfo extends ASN1Object {
    private ASN1ObjectIdentifier oriType;
    private ASN1Encodable oriValue;

    public OtherRecipientInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    public OtherRecipientInfo(ASN1Sequence aSN1Sequence0) {
        this.oriType = ASN1ObjectIdentifier.getInstance(aSN1Sequence0.getObjectAt(0));
        this.oriValue = aSN1Sequence0.getObjectAt(1);
    }

    public static OtherRecipientInfo getInstance(Object object0) {
    }

    public static OtherRecipientInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1ObjectIdentifier getType() {
    }

    public ASN1Encodable getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.oriType);
        aSN1EncodableVector0.add(this.oriValue);
        return new DERSequence(aSN1EncodableVector0);
    }
}

