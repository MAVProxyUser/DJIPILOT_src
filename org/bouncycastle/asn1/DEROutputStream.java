package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public class DEROutputStream extends ASN1OutputStream {
    public DEROutputStream(OutputStream outputStream0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1OutputStream
    ASN1OutputStream getDERSubStream() {
    }

    @Override  // org.bouncycastle.asn1.ASN1OutputStream
    ASN1OutputStream getDLSubStream() {
        return this;
    }

    @Override  // org.bouncycastle.asn1.ASN1OutputStream
    public void writeObject(ASN1Encodable aSN1Encodable0) throws IOException {
    }
}

