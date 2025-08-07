package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERUTF8String;

public class ContentHints extends ASN1Object {
    private DERUTF8String contentDescription;
    private ASN1ObjectIdentifier contentType;

    public ContentHints(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public ContentHints(ASN1ObjectIdentifier aSN1ObjectIdentifier0, DERUTF8String dERUTF8String0) {
        this.contentType = aSN1ObjectIdentifier0;
        this.contentDescription = dERUTF8String0;
    }

    private ContentHints(ASN1Sequence aSN1Sequence0) {
    }

    public DERUTF8String getContentDescription() {
    }

    public ASN1ObjectIdentifier getContentType() {
    }

    public static ContentHints getInstance(Object object0) {
        if((object0 instanceof ContentHints)) {
            return (ContentHints)object0;
        }
        return object0 == null ? null : new ContentHints(ASN1Sequence.getInstance(object0));
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

