package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public class BERGenerator extends ASN1Generator {
    private boolean _isExplicit;
    private int _tagNo;
    private boolean _tagged;

    protected BERGenerator(OutputStream outputStream0) {
    }

    protected BERGenerator(OutputStream outputStream0, int v, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Generator
    public OutputStream getRawOutputStream() {
    }

    protected void writeBEREnd() throws IOException {
    }

    protected void writeBERHeader(int v) throws IOException {
    }

    private void writeHdr(int v) throws IOException {
        this._out.write(v);
        this._out.write(0x80);
    }
}

