package org.bouncycastle.asn1.ua;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class DSTU4145BinaryField extends ASN1Object {
    private int j;
    private int k;
    private int l;
    private int m;

    public DSTU4145BinaryField(int v, int v1) {
        this(v, v1, 0, 0);
    }

    public DSTU4145BinaryField(int v, int v1, int v2, int v3) {
        this.m = v;
        this.k = v1;
        this.j = v2;
        this.l = v3;
    }

    private DSTU4145BinaryField(ASN1Sequence aSN1Sequence0) {
    }

    public static DSTU4145BinaryField getInstance(Object object0) {
    }

    public int getK1() {
    }

    public int getK2() {
    }

    public int getK3() {
    }

    public int getM() {
        return this.m;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

