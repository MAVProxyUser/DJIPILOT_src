package org.bouncycastle.asn1;

import java.io.IOException;

public class DERSequence extends ASN1Sequence {
    private int bodyLength;

    public DERSequence() {
    }

    public DERSequence(ASN1Encodable aSN1Encodable0) {
    }

    public DERSequence(ASN1EncodableVector aSN1EncodableVector0) {
    }

    public DERSequence(ASN1Encodable[] arr_aSN1Encodable) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Sequence
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
    }

    private int getBodyLength() throws IOException {
    }
}

