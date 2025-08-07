package org.bouncycastle.asn1;

import java.io.IOException;

public class BERApplicationSpecificParser implements ASN1ApplicationSpecificParser {
    private final ASN1StreamParser parser;
    private final int tag;

    BERApplicationSpecificParser(int v, ASN1StreamParser aSN1StreamParser0) {
    }

    @Override  // org.bouncycastle.asn1.InMemoryRepresentable
    public ASN1Primitive getLoadedObject() throws IOException {
        ASN1EncodableVector aSN1EncodableVector0 = this.parser.readVector();
        return new BERApplicationSpecific(this.tag, aSN1EncodableVector0);
    }

    @Override  // org.bouncycastle.asn1.ASN1ApplicationSpecificParser
    public ASN1Encodable readObject() throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
    }
}

