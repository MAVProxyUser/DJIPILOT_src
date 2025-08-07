package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class OtherRevocationInfoFormat extends ASN1Object {
    private ASN1Encodable otherRevInfo;
    private ASN1ObjectIdentifier otherRevInfoFormat;

    public OtherRevocationInfoFormat(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
        this.otherRevInfoFormat = aSN1ObjectIdentifier0;
        this.otherRevInfo = aSN1Encodable0;
    }

    private OtherRevocationInfoFormat(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Encodable getInfo() {
    }

    public ASN1ObjectIdentifier getInfoFormat() {
    }

    public static OtherRevocationInfoFormat getInstance(Object object0) {
        if((object0 instanceof OtherRevocationInfoFormat)) {
            return (OtherRevocationInfoFormat)object0;
        }
        return object0 == null ? null : new OtherRevocationInfoFormat(ASN1Sequence.getInstance(object0));
    }

    public static OtherRevocationInfoFormat getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

