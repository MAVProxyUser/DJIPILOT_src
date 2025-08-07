package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class PKIResponse extends ASN1Object {
    private final ASN1Sequence cmsSequence;
    private final ASN1Sequence controlSequence;
    private final ASN1Sequence otherMsgSequence;

    private PKIResponse(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 3) {
            this.controlSequence = ASN1Sequence.getInstance(aSN1Sequence0.getObjectAt(0));
            this.cmsSequence = ASN1Sequence.getInstance(aSN1Sequence0.getObjectAt(1));
            this.otherMsgSequence = ASN1Sequence.getInstance(aSN1Sequence0.getObjectAt(2));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public ASN1Sequence getCmsSequence() {
    }

    public ASN1Sequence getControlSequence() {
    }

    public static PKIResponse getInstance(Object object0) {
        if((object0 instanceof PKIResponse)) {
            return (PKIResponse)object0;
        }
        return object0 == null ? null : new PKIResponse(ASN1Sequence.getInstance(object0));
    }

    public static PKIResponse getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1Sequence getOtherMsgSequence() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

