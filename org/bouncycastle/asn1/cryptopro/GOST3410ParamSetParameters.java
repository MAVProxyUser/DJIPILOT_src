package org.bouncycastle.asn1.cryptopro;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class GOST3410ParamSetParameters extends ASN1Object {
    ASN1Integer a;
    int keySize;
    ASN1Integer p;
    ASN1Integer q;

    public GOST3410ParamSetParameters(int v, BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    public GOST3410ParamSetParameters(ASN1Sequence aSN1Sequence0) {
    }

    public BigInteger getA() {
    }

    public static GOST3410ParamSetParameters getInstance(Object object0) {
    }

    public static GOST3410ParamSetParameters getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public int getKeySize() {
    }

    public int getLKeySize() {
    }

    public BigInteger getP() {
    }

    public BigInteger getQ() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

