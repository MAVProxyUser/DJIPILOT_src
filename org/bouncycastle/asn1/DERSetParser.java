package org.bouncycastle.asn1;

import java.io.IOException;

public class DERSetParser implements ASN1SetParser {
    private ASN1StreamParser _parser;

    DERSetParser(ASN1StreamParser aSN1StreamParser0) {
        this._parser = aSN1StreamParser0;
    }

    @Override  // org.bouncycastle.asn1.InMemoryRepresentable
    public ASN1Primitive getLoadedObject() throws IOException {
        return new DERSet(this._parser.readVector(), false);
    }

    @Override  // org.bouncycastle.asn1.ASN1SetParser
    public ASN1Encodable readObject() throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
    }
}

