package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class DSAParameter extends ASN1Object {
    ASN1Integer g;
    ASN1Integer p;
    ASN1Integer q;

    public DSAParameter(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
        this.p = new ASN1Integer(bigInteger0);
        this.q = new ASN1Integer(bigInteger1);
        this.g = new ASN1Integer(bigInteger2);
    }

    private DSAParameter(ASN1Sequence aSN1Sequence0) {
    }

    public BigInteger getG() {
    }

    public static DSAParameter getInstance(Object object0) {
        if((object0 instanceof DSAParameter)) {
            return (DSAParameter)object0;
        }
        return object0 == null ? null : new DSAParameter(ASN1Sequence.getInstance(object0));
    }

    public static DSAParameter getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public BigInteger getP() {
    }

    public BigInteger getQ() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.p);
        aSN1EncodableVector0.add(this.q);
        aSN1EncodableVector0.add(this.g);
        return new DERSequence(aSN1EncodableVector0);
    }
}

