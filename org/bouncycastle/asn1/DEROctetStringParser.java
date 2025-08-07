package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

public class DEROctetStringParser implements ASN1OctetStringParser {
    private DefiniteLengthInputStream stream;

    DEROctetStringParser(DefiniteLengthInputStream definiteLengthInputStream0) {
    }

    @Override  // org.bouncycastle.asn1.InMemoryRepresentable
    public ASN1Primitive getLoadedObject() throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1OctetStringParser
    public InputStream getOctetStream() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
    }
}

