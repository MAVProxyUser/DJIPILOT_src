package org.bouncycastle.asn1;

import java.io.IOException;

public class DLBitString extends ASN1BitString {
    protected DLBitString(byte b, int v) {
    }

    public DLBitString(int v) {
    }

    public DLBitString(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public DLBitString(byte[] arr_b) {
        this(arr_b, 0);
    }

    public DLBitString(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.asn1.ASN1BitString
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
        return StreamUtil.calculateBodyLength(this.data.length + 1) + 1 + this.data.length + 1;
    }

    static DLBitString fromOctetString(byte[] arr_b) {
        if(arr_b.length >= 1) {
            int v = arr_b[0];
            byte[] arr_b1 = new byte[arr_b.length - 1];
            if(arr_b1.length != 0) {
                System.arraycopy(arr_b, 1, arr_b1, 0, arr_b.length - 1);
            }
            return new DLBitString(arr_b1, v);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }

    public static ASN1BitString getInstance(Object object0) {
    }

    public static ASN1BitString getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
        return false;
    }

    private static byte[] toByteArray(byte b) {
    }
}

