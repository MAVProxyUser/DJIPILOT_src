package org.bouncycastle.asn1;

import java.io.IOException;

public class DERBitString extends ASN1BitString {
    protected DERBitString(byte b, int v) {
    }

    public DERBitString(int v) {
        super(DERBitString.getBytes(v), DERBitString.getPadBits(v));
    }

    public DERBitString(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public DERBitString(byte[] arr_b) {
    }

    public DERBitString(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.asn1.ASN1BitString
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
    }

    static DERBitString fromOctetString(byte[] arr_b) {
    }

    public static DERBitString getInstance(Object object0) {
    }

    public static DERBitString getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        ASN1Primitive aSN1Primitive0 = aSN1TaggedObject0.getObject();
        return (z) || ((aSN1Primitive0 instanceof DERBitString)) ? DERBitString.getInstance(aSN1Primitive0) : DERBitString.fromOctetString(((ASN1OctetString)aSN1Primitive0).getOctets());
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }

    private static byte[] toByteArray(byte b) {
    }
}

