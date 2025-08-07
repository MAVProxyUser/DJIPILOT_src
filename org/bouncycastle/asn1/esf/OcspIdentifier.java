package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.ocsp.ResponderID;

public class OcspIdentifier extends ASN1Object {
    private ResponderID ocspResponderID;
    private ASN1GeneralizedTime producedAt;

    private OcspIdentifier(ASN1Sequence aSN1Sequence0) {
    }

    public OcspIdentifier(ResponderID responderID0, ASN1GeneralizedTime aSN1GeneralizedTime0) {
    }

    public static OcspIdentifier getInstance(Object object0) {
    }

    public ResponderID getOcspResponderID() {
    }

    public ASN1GeneralizedTime getProducedAt() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.ocspResponderID);
        aSN1EncodableVector0.add(this.producedAt);
        return new DERSequence(aSN1EncodableVector0);
    }
}

