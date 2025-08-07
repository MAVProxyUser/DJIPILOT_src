package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class InfoTypeAndValue extends ASN1Object {
    private ASN1ObjectIdentifier infoType;
    private ASN1Encodable infoValue;

    public InfoTypeAndValue(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public InfoTypeAndValue(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
        this.infoType = aSN1ObjectIdentifier0;
        this.infoValue = aSN1Encodable0;
    }

    private InfoTypeAndValue(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1ObjectIdentifier getInfoType() {
    }

    public ASN1Encodable getInfoValue() {
    }

    public static InfoTypeAndValue getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.infoType);
        ASN1Encodable aSN1Encodable0 = this.infoValue;
        if(aSN1Encodable0 != null) {
            aSN1EncodableVector0.add(aSN1Encodable0);
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

