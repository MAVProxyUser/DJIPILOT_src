package org.bouncycastle.asn1;

import java.io.IOException;
import java.math.BigInteger;

public class ASN1Enumerated extends ASN1Primitive {
    private final byte[] bytes;
    private static ASN1Enumerated[] cache;

    static {
    }

    public ASN1Enumerated(int v) {
    }

    public ASN1Enumerated(BigInteger bigInteger0) {
    }

    public ASN1Enumerated(byte[] arr_b) {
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

    static ASN1Enumerated fromOctetString(byte[] arr_b) {
    }

    public static ASN1Enumerated getInstance(Object object0) {
    }

    public static ASN1Enumerated getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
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
}

