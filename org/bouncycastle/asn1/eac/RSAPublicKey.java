package org.bouncycastle.asn1.eac;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class RSAPublicKey extends PublicKeyDataObject {
    private BigInteger exponent;
    private static int exponentValid;
    private BigInteger modulus;
    private static int modulusValid;
    private ASN1ObjectIdentifier usage;
    private int valid;

    static {
    }

    public RSAPublicKey(ASN1ObjectIdentifier aSN1ObjectIdentifier0, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    RSAPublicKey(ASN1Sequence aSN1Sequence0) {
        this.valid = 0;
        Enumeration enumeration0 = aSN1Sequence0.getObjects();
        this.usage = ASN1ObjectIdentifier.getInstance(enumeration0.nextElement());
        while(enumeration0.hasMoreElements()) {
            UnsignedInteger unsignedInteger0 = UnsignedInteger.getInstance(enumeration0.nextElement());
            switch(unsignedInteger0.getTagNo()) {
                case 1: {
                    this.setModulus(unsignedInteger0);
                    continue;
                }
                case 2: {
                    goto label_10;
                }
            }
            throw new IllegalArgumentException("Unknown DERTaggedObject :" + unsignedInteger0.getTagNo() + "-> not an Iso7816RSAPublicKeyStructure");
        label_10:
            this.setExponent(unsignedInteger0);
        }
        throw new IllegalArgumentException("missing argument -> not an Iso7816RSAPublicKeyStructure");
    }

    public BigInteger getModulus() {
    }

    public BigInteger getPublicExponent() {
        return this.exponent;
    }

    @Override  // org.bouncycastle.asn1.eac.PublicKeyDataObject
    public ASN1ObjectIdentifier getUsage() {
    }

    private void setExponent(UnsignedInteger unsignedInteger0) {
    }

    private void setModulus(UnsignedInteger unsignedInteger0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

