package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;
import org.bouncycastle.pqc.math.linearalgebra.GF2mField;
import org.bouncycastle.pqc.math.linearalgebra.Permutation;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialGF2mSmallM;

public class McEliecePrivateKey extends ASN1Object {
    private byte[] encField;
    private byte[] encGp;
    private byte[] encP1;
    private byte[] encP2;
    private byte[] encSInv;
    private int k;
    private int n;

    public McEliecePrivateKey(int v, int v1, GF2mField gF2mField0, PolynomialGF2mSmallM polynomialGF2mSmallM0, Permutation permutation0, Permutation permutation1, GF2Matrix gF2Matrix0) {
    }

    private McEliecePrivateKey(ASN1Sequence aSN1Sequence0) {
    }

    public GF2mField getField() {
    }

    public PolynomialGF2mSmallM getGoppaPoly() {
    }

    public static McEliecePrivateKey getInstance(Object object0) {
    }

    public int getK() {
    }

    public int getN() {
        return this.n;
    }

    public Permutation getP1() {
        return new Permutation(this.encP1);
    }

    public Permutation getP2() {
    }

    public GF2Matrix getSInv() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

