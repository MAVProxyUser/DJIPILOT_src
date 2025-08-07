package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class RSAPrivateKeyStructure extends ASN1Object {
    private BigInteger coefficient;
    private BigInteger exponent1;
    private BigInteger exponent2;
    private BigInteger modulus;
    private ASN1Sequence otherPrimeInfos;
    private BigInteger prime1;
    private BigInteger prime2;
    private BigInteger privateExponent;
    private BigInteger publicExponent;
    private int version;

    public RSAPrivateKeyStructure(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7) {
        this.otherPrimeInfos = null;
        this.version = 0;
        this.modulus = bigInteger0;
        this.publicExponent = bigInteger1;
        this.privateExponent = bigInteger2;
        this.prime1 = bigInteger3;
        this.prime2 = bigInteger4;
        this.exponent1 = bigInteger5;
        this.exponent2 = bigInteger6;
        this.coefficient = bigInteger7;
    }

    public RSAPrivateKeyStructure(ASN1Sequence aSN1Sequence0) {
    }

    public BigInteger getCoefficient() {
    }

    public BigInteger getExponent1() {
    }

    public BigInteger getExponent2() {
    }

    public static RSAPrivateKeyStructure getInstance(Object object0) {
    }

    public static RSAPrivateKeyStructure getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public BigInteger getModulus() {
    }

    public BigInteger getPrime1() {
    }

    public BigInteger getPrime2() {
    }

    public BigInteger getPrivateExponent() {
        return this.privateExponent;
    }

    public BigInteger getPublicExponent() {
        return this.publicExponent;
    }

    public int getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

