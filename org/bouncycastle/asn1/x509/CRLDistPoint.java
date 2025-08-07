package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class CRLDistPoint extends ASN1Object {
    ASN1Sequence seq;

    private CRLDistPoint(ASN1Sequence aSN1Sequence0) {
    }

    public CRLDistPoint(DistributionPoint[] arr_distributionPoint) {
    }

    public DistributionPoint[] getDistributionPoints() {
    }

    public static CRLDistPoint getInstance(Object object0) {
        if((object0 instanceof CRLDistPoint)) {
            return (CRLDistPoint)object0;
        }
        return object0 == null ? null : new CRLDistPoint(ASN1Sequence.getInstance(object0));
    }

    public static CRLDistPoint getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

