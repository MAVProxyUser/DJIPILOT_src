package org.bouncycastle.asn1;

import java.io.IOException;

public class BERTaggedObjectParser implements ASN1TaggedObjectParser {
    private boolean _constructed;
    private ASN1StreamParser _parser;
    private int _tagNumber;

    BERTaggedObjectParser(boolean z, int v, ASN1StreamParser aSN1StreamParser0) {
    }

    @Override  // org.bouncycastle.asn1.InMemoryRepresentable
    public ASN1Primitive getLoadedObject() throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1TaggedObjectParser
    public ASN1Encodable getObjectParser(int v, boolean z) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1TaggedObjectParser
    public int getTagNo() {
    }

    public boolean isConstructed() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
    }
}

