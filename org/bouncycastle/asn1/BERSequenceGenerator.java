package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public class BERSequenceGenerator extends BERGenerator {
    public BERSequenceGenerator(OutputStream outputStream0) throws IOException {
    }

    public BERSequenceGenerator(OutputStream outputStream0, int v, boolean z) throws IOException {
        super(outputStream0, v, z);
        this.writeBERHeader(0x30);
    }

    public void addObject(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public void close() throws IOException {
    }
}

