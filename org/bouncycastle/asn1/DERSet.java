package org.bouncycastle.asn1;

import java.io.IOException;

public class DERSet extends ASN1Set {
    private int bodyLength;

    public DERSet() {
        this.bodyLength = -1;
    }

    public DERSet(ASN1Encodable aSN1Encodable0) {
    }

    public DERSet(ASN1EncodableVector aSN1EncodableVector0) {
    }

    DERSet(ASN1EncodableVector aSN1EncodableVector0, boolean z) {
        super(aSN1EncodableVector0, z);
        this.bodyLength = -1;
    }

    public DERSet(ASN1Encodable[] arr_aSN1Encodable) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Set
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
        int v = this.getBodyLength();
        return StreamUtil.calculateBodyLength(v) + 1 + v;
    }

    private int getBodyLength() throws IOException {
    }
}

