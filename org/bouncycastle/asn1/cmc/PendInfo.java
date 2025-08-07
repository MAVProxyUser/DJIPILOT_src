package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;

public class PendInfo extends ASN1Object {
    private final ASN1GeneralizedTime pendTime;
    private final byte[] pendToken;

    private PendInfo(ASN1Sequence aSN1Sequence0) {
    }

    public PendInfo(byte[] arr_b, ASN1GeneralizedTime aSN1GeneralizedTime0) {
    }

    public static PendInfo getInstance(Object object0) {
        if((object0 instanceof PendInfo)) {
            return (PendInfo)object0;
        }
        return object0 == null ? null : new PendInfo(ASN1Sequence.getInstance(object0));
    }

    public ASN1GeneralizedTime getPendTime() {
    }

    public byte[] getPendToken() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(new DEROctetString(this.pendToken));
        aSN1EncodableVector0.add(this.pendTime);
        return new DERSequence(aSN1EncodableVector0);
    }
}

