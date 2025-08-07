package org.bouncycastle.asn1;

import java.io.IOException;

public class BERSequence extends ASN1Sequence {
    public BERSequence() {
    }

    public BERSequence(ASN1Encodable aSN1Encodable0) {
        super(aSN1Encodable0);
    }

    public BERSequence(ASN1EncodableVector aSN1EncodableVector0) {
    }

    public BERSequence(ASN1Encodable[] arr_aSN1Encodable) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Sequence
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
    }
}

