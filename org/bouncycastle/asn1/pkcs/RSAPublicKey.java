package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class RSAPublicKey extends ASN1Object {
    private BigInteger modulus;
    private BigInteger publicExponent;

    public RSAPublicKey(BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    private RSAPublicKey(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 2) {
            Enumeration enumeration0 = aSN1Sequence0.getObjects();
            this.modulus = ASN1Integer.getInstance(enumeration0.nextElement()).getPositiveValue();
            this.publicExponent = ASN1Integer.getInstance(enumeration0.nextElement()).getPositiveValue();
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public static RSAPublicKey getInstance(Object object0) {
    }

    public static RSAPublicKey getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return RSAPublicKey.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public BigInteger getModulus() {
    }

    public BigInteger getPublicExponent() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

