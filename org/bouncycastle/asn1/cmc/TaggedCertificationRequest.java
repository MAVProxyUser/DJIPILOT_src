package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class TaggedCertificationRequest extends ASN1Object {
    private final BodyPartID bodyPartID;
    private final CertificationRequest certificationRequest;

    private TaggedCertificationRequest(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 2) {
            this.bodyPartID = BodyPartID.getInstance(aSN1Sequence0.getObjectAt(0));
            this.certificationRequest = CertificationRequest.getInstance(aSN1Sequence0.getObjectAt(1));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public TaggedCertificationRequest(BodyPartID bodyPartID0, CertificationRequest certificationRequest0) {
    }

    public static TaggedCertificationRequest getInstance(Object object0) {
        if((object0 instanceof TaggedCertificationRequest)) {
            return (TaggedCertificationRequest)object0;
        }
        return object0 == null ? null : new TaggedCertificationRequest(ASN1Sequence.getInstance(object0));
    }

    public static TaggedCertificationRequest getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

