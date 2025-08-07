package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.pqc.math.linearalgebra.GF2mField;
import org.bouncycastle.pqc.math.linearalgebra.Permutation;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialGF2mSmallM;

public class McElieceCCA2PrivateKey extends ASN1Object {
    private AlgorithmIdentifier digest;
    private byte[] encField;
    private byte[] encGp;
    private byte[] encP;
    private int k;
    private int n;

    public McElieceCCA2PrivateKey(int v, int v1, GF2mField gF2mField0, PolynomialGF2mSmallM polynomialGF2mSmallM0, Permutation permutation0, AlgorithmIdentifier algorithmIdentifier0) {
        this.n = v;
        this.k = v1;
        this.encField = gF2mField0.getEncoded();
        this.encGp = polynomialGF2mSmallM0.getEncoded();
        this.encP = permutation0.getEncoded();
        this.digest = algorithmIdentifier0;
    }

    private McElieceCCA2PrivateKey(ASN1Sequence aSN1Sequence0) {
    }

    public AlgorithmIdentifier getDigest() {
        return this.digest;
    }

    public GF2mField getField() {
        return new GF2mField(this.encField);
    }

    public PolynomialGF2mSmallM getGoppaPoly() {
    }

    public static McElieceCCA2PrivateKey getInstance(Object object0) {
        if((object0 instanceof McElieceCCA2PrivateKey)) {
            return (McElieceCCA2PrivateKey)object0;
        }
        return object0 == null ? null : new McElieceCCA2PrivateKey(ASN1Sequence.getInstance(object0));
    }

    public int getK() {
    }

    public int getN() {
        return this.n;
    }

    public Permutation getP() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(new ASN1Integer(((long)this.n)));
        aSN1EncodableVector0.add(new ASN1Integer(((long)this.k)));
        aSN1EncodableVector0.add(new DEROctetString(this.encField));
        aSN1EncodableVector0.add(new DEROctetString(this.encGp));
        aSN1EncodableVector0.add(new DEROctetString(this.encP));
        aSN1EncodableVector0.add(this.digest);
        return new DERSequence(aSN1EncodableVector0);
    }
}

