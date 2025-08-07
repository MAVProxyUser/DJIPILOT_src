package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;

public class McEliecePublicKey extends ASN1Object {
    private final GF2Matrix g;
    private final int n;
    private final int t;

    public McEliecePublicKey(int v, int v1, GF2Matrix gF2Matrix0) {
    }

    private McEliecePublicKey(ASN1Sequence aSN1Sequence0) {
    }

    public GF2Matrix getG() {
        return new GF2Matrix(this.g);
    }

    public static McEliecePublicKey getInstance(Object object0) {
    }

    public int getN() {
        return this.n;
    }

    public int getT() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

