package org.bouncycastle.asn1.oiw;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class ElGamalParameter extends ASN1Object {
    ASN1Integer g;
    ASN1Integer p;

    public ElGamalParameter(BigInteger bigInteger0, BigInteger bigInteger1) {
        this.p = new ASN1Integer(bigInteger0);
        this.g = new ASN1Integer(bigInteger1);
    }

    private ElGamalParameter(ASN1Sequence aSN1Sequence0) {
    }

    public BigInteger getG() {
    }

    public static ElGamalParameter getInstance(Object object0) {
    }

    public BigInteger getP() {
        return this.p.getPositiveValue();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

