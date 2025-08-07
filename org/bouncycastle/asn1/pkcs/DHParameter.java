package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class DHParameter extends ASN1Object {
    ASN1Integer g;
    ASN1Integer l;
    ASN1Integer p;

    public DHParameter(BigInteger bigInteger0, BigInteger bigInteger1, int v) {
    }

    private DHParameter(ASN1Sequence aSN1Sequence0) {
        Enumeration enumeration0 = aSN1Sequence0.getObjects();
        this.p = ASN1Integer.getInstance(enumeration0.nextElement());
        this.g = ASN1Integer.getInstance(enumeration0.nextElement());
        this.l = enumeration0.hasMoreElements() ? ((ASN1Integer)enumeration0.nextElement()) : null;
    }

    public BigInteger getG() {
    }

    public static DHParameter getInstance(Object object0) {
        if((object0 instanceof DHParameter)) {
            return (DHParameter)object0;
        }
        return object0 == null ? null : new DHParameter(ASN1Sequence.getInstance(object0));
    }

    public BigInteger getL() {
    }

    public BigInteger getP() {
        return this.p.getPositiveValue();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

