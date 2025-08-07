package org.bouncycastle.asn1;

import java.io.IOException;

public class DERApplicationSpecific extends ASN1ApplicationSpecific {
    public DERApplicationSpecific(int v, ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public DERApplicationSpecific(int v, ASN1EncodableVector aSN1EncodableVector0) {
        super(true, v, DERApplicationSpecific.getEncodedVector(aSN1EncodableVector0));
    }

    public DERApplicationSpecific(int v, byte[] arr_b) {
    }

    public DERApplicationSpecific(boolean z, int v, ASN1Encodable aSN1Encodable0) throws IOException {
    }

    DERApplicationSpecific(boolean z, int v, byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.ASN1ApplicationSpecific
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
        aSN1OutputStream0.writeEncoded((this.isConstructed ? 0x60 : 0x40), this.tag, this.octets);
    }

    private static byte[] getEncodedVector(ASN1EncodableVector aSN1EncodableVector0) {
    }

    private static byte[] getEncoding(boolean z, ASN1Encodable aSN1Encodable0) throws IOException {
    }
}

