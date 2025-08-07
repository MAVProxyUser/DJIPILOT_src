package org.bouncycastle.asn1;

import java.io.IOException;

public class BERApplicationSpecific extends ASN1ApplicationSpecific {
    public BERApplicationSpecific(int v, ASN1Encodable aSN1Encodable0) throws IOException {
        this(true, v, aSN1Encodable0);
    }

    public BERApplicationSpecific(int v, ASN1EncodableVector aSN1EncodableVector0) {
    }

    public BERApplicationSpecific(boolean z, int v, ASN1Encodable aSN1Encodable0) throws IOException {
        super((z) || (aSN1Encodable0.toASN1Primitive().isConstructed()), v, BERApplicationSpecific.getEncoding(z, aSN1Encodable0));
    }

    BERApplicationSpecific(boolean z, int v, byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.ASN1ApplicationSpecific
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    private static byte[] getEncodedVector(ASN1EncodableVector aSN1EncodableVector0) {
    }

    private static byte[] getEncoding(boolean z, ASN1Encodable aSN1Encodable0) throws IOException {
    }
}

