package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.math.ec.ECFieldElement;

public class X9FieldElement extends ASN1Object {
    private static X9IntegerConverter converter;
    protected ECFieldElement f;

    static {
    }

    public X9FieldElement(int v, int v1, int v2, int v3, ASN1OctetString aSN1OctetString0) {
    }

    public X9FieldElement(BigInteger bigInteger0, ASN1OctetString aSN1OctetString0) {
    }

    public X9FieldElement(ECFieldElement eCFieldElement0) {
    }

    public ECFieldElement getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

