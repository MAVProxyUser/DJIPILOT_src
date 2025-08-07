package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class RSAPublicKeyStructure extends ASN1Object {
    private BigInteger modulus;
    private BigInteger publicExponent;

    public RSAPublicKeyStructure(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public RSAPublicKeyStructure(ASN1Sequence aSN1Sequence0) {
    }

    public static RSAPublicKeyStructure getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof RSAPublicKeyStructure)) {
            if((object0 instanceof ASN1Sequence)) {
                return new RSAPublicKeyStructure(((ASN1Sequence)object0));
            }
            throw new IllegalArgumentException("Invalid RSAPublicKeyStructure: " + object0.getClass().getName());
        }
        return (RSAPublicKeyStructure)object0;
    }

    public static RSAPublicKeyStructure getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public BigInteger getModulus() {
    }

    public BigInteger getPublicExponent() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

