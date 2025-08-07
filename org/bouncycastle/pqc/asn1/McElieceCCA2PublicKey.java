package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;

public class McElieceCCA2PublicKey extends ASN1Object {
    private final AlgorithmIdentifier digest;
    private final GF2Matrix g;
    private final int n;
    private final int t;

    public McElieceCCA2PublicKey(int v, int v1, GF2Matrix gF2Matrix0, AlgorithmIdentifier algorithmIdentifier0) {
    }

    private McElieceCCA2PublicKey(ASN1Sequence aSN1Sequence0) {
    }

    public AlgorithmIdentifier getDigest() {
        return this.digest;
    }

    public GF2Matrix getG() {
    }

    public static McElieceCCA2PublicKey getInstance(Object object0) {
    }

    public int getN() {
    }

    public int getT() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

