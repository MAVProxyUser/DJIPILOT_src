package org.bouncycastle.asn1.ua;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.crypto.params.ECDomainParameters;

public class DSTU4145ECBinary extends ASN1Object {
    ASN1Integer a;
    ASN1OctetString b;
    ASN1OctetString bp;
    DSTU4145BinaryField f;
    ASN1Integer n;
    BigInteger version;

    private DSTU4145ECBinary(ASN1Sequence aSN1Sequence0) {
    }

    public DSTU4145ECBinary(ECDomainParameters eCDomainParameters0) {
    }

    public BigInteger getA() {
    }

    public byte[] getB() {
    }

    public DSTU4145BinaryField getField() {
    }

    public byte[] getG() {
    }

    public static DSTU4145ECBinary getInstance(Object object0) {
    }

    public BigInteger getN() {
        return this.n.getValue();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

