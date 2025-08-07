package org.bouncycastle.asn1.cryptopro;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class ECGOST3410ParamSetParameters extends ASN1Object {
    ASN1Integer a;
    ASN1Integer b;
    ASN1Integer p;
    ASN1Integer q;
    ASN1Integer x;
    ASN1Integer y;

    public ECGOST3410ParamSetParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, int v, BigInteger bigInteger4) {
    }

    public ECGOST3410ParamSetParameters(ASN1Sequence aSN1Sequence0) {
    }

    public BigInteger getA() {
        return this.a.getPositiveValue();
    }

    public static ECGOST3410ParamSetParameters getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof ECGOST3410ParamSetParameters)) {
            if((object0 instanceof ASN1Sequence)) {
                return new ECGOST3410ParamSetParameters(((ASN1Sequence)object0));
            }
            throw new IllegalArgumentException("Invalid GOST3410Parameter: " + object0.getClass().getName());
        }
        return (ECGOST3410ParamSetParameters)object0;
    }

    public static ECGOST3410ParamSetParameters getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return ECGOST3410ParamSetParameters.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public BigInteger getP() {
        return this.p.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.q.getPositiveValue();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

