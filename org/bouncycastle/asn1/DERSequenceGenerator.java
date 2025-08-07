package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class DERSequenceGenerator extends DERGenerator {
    private final ByteArrayOutputStream _bOut;

    public DERSequenceGenerator(OutputStream outputStream0) throws IOException {
        super(outputStream0);
        this._bOut = new ByteArrayOutputStream();
    }

    public DERSequenceGenerator(OutputStream outputStream0, int v, boolean z) throws IOException {
    }

    public void addObject(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public void close() throws IOException {
        this.writeDEREncoded(0x30, this._bOut.toByteArray());
    }

    @Override  // org.bouncycastle.asn1.ASN1Generator
    public OutputStream getRawOutputStream() {
    }
}

