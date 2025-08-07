package org.bouncycastle.asn1;

import java.io.IOException;

public class DEROctetString extends ASN1OctetString {
    public DEROctetString(ASN1Encodable aSN1Encodable0) throws IOException {
        super(aSN1Encodable0.toASN1Primitive().getEncoded("DER"));
    }

    public DEROctetString(byte[] arr_b) {
        super(arr_b);
    }

    static void encode(DEROutputStream dEROutputStream0, byte[] arr_b) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1OctetString
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }
}

