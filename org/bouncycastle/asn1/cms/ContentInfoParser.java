package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1SequenceParser;
import org.bouncycastle.asn1.ASN1TaggedObjectParser;

public class ContentInfoParser {
    private ASN1TaggedObjectParser content;
    private ASN1ObjectIdentifier contentType;

    public ContentInfoParser(ASN1SequenceParser aSN1SequenceParser0) throws IOException {
    }

    public ASN1Encodable getContent(int v) throws IOException {
        return this.content == null ? null : this.content.getObjectParser(v, true);
    }

    public ASN1ObjectIdentifier getContentType() {
        return this.contentType;
    }
}

