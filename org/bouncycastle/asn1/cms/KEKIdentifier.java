package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class KEKIdentifier extends ASN1Object {
    private ASN1GeneralizedTime date;
    private ASN1OctetString keyIdentifier;
    private OtherKeyAttribute other;

    private KEKIdentifier(ASN1Sequence aSN1Sequence0) {
    }

    public KEKIdentifier(byte[] arr_b, ASN1GeneralizedTime aSN1GeneralizedTime0, OtherKeyAttribute otherKeyAttribute0) {
    }

    public ASN1GeneralizedTime getDate() {
    }

    public static KEKIdentifier getInstance(Object object0) {
    }

    public static KEKIdentifier getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return KEKIdentifier.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public ASN1OctetString getKeyIdentifier() {
        return this.keyIdentifier;
    }

    public OtherKeyAttribute getOther() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

