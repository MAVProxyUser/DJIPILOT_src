package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class CRLNumber extends ASN1Object {
    private BigInteger number;

    public CRLNumber(BigInteger bigInteger0) {
    }

    public BigInteger getCRLNumber() {
    }

    public static CRLNumber getInstance(Object object0) {
        if((object0 instanceof CRLNumber)) {
            return (CRLNumber)object0;
        }
        return object0 == null ? null : new CRLNumber(ASN1Integer.getInstance(object0).getValue());
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

