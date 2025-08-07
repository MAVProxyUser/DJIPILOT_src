package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.BERSequence;
import org.bouncycastle.asn1.BERTaggedObject;

public class ContentInfo extends ASN1Object implements CMSObjectIdentifiers {
    private ASN1Encodable content;
    private ASN1ObjectIdentifier contentType;

    public ContentInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    public ContentInfo(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Encodable getContent() {
    }

    public ASN1ObjectIdentifier getContentType() {
    }

    public static ContentInfo getInstance(Object object0) {
        if((object0 instanceof ContentInfo)) {
            return (ContentInfo)object0;
        }
        return object0 == null ? null : new ContentInfo(ASN1Sequence.getInstance(object0));
    }

    public static ContentInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.contentType);
        ASN1Encodable aSN1Encodable0 = this.content;
        if(aSN1Encodable0 != null) {
            aSN1EncodableVector0.add(new BERTaggedObject(0, aSN1Encodable0));
        }
        return new BERSequence(aSN1EncodableVector0);
    }
}

