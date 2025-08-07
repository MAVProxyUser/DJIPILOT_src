package org.bouncycastle.asn1;

import java.io.IOException;

public class BERSet extends ASN1Set {
    public BERSet() {
    }

    public BERSet(ASN1Encodable aSN1Encodable0) {
        super(aSN1Encodable0);
    }

    public BERSet(ASN1EncodableVector aSN1EncodableVector0) {
    }

    public BERSet(ASN1Encodable[] arr_aSN1Encodable) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Set
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
    }
}

