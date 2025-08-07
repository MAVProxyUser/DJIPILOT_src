package org.bouncycastle.asn1;

import java.io.IOException;
import java.math.BigInteger;

public class ASN1Integer extends ASN1Primitive {
    private final byte[] bytes;

    public ASN1Integer(long v) {
        this.bytes = BigInteger.valueOf(v).toByteArray();
    }

    public ASN1Integer(BigInteger bigInteger0) {
    }

    public ASN1Integer(byte[] arr_b) {
    }

    ASN1Integer(byte[] arr_b, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
    }

    public static ASN1Integer getInstance(Object object0) {
    }

    public static ASN1Integer getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public BigInteger getPositiveValue() {
    }

    public BigInteger getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
        return false;
    }

    @Override
    public String toString() {
    }
}

