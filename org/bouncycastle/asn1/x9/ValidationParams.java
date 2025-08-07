package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;

public class ValidationParams extends ASN1Object {
    private ASN1Integer pgenCounter;
    private DERBitString seed;

    private ValidationParams(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 2) {
            this.seed = DERBitString.getInstance(aSN1Sequence0.getObjectAt(0));
            this.pgenCounter = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(1));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public ValidationParams(DERBitString dERBitString0, ASN1Integer aSN1Integer0) {
    }

    public ValidationParams(byte[] arr_b, int v) {
    }

    public static ValidationParams getInstance(Object object0) {
    }

    public static ValidationParams getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return ValidationParams.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public BigInteger getPgenCounter() {
    }

    public byte[] getSeed() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

