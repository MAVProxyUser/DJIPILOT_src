package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;

public class TaggedAttribute extends ASN1Object {
    private final ASN1ObjectIdentifier attrType;
    private final ASN1Set attrValues;
    private final BodyPartID bodyPartID;

    private TaggedAttribute(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 3) {
            this.bodyPartID = BodyPartID.getInstance(aSN1Sequence0.getObjectAt(0));
            this.attrType = ASN1ObjectIdentifier.getInstance(aSN1Sequence0.getObjectAt(1));
            this.attrValues = ASN1Set.getInstance(aSN1Sequence0.getObjectAt(2));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public TaggedAttribute(BodyPartID bodyPartID0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Set aSN1Set0) {
    }

    public ASN1ObjectIdentifier getAttrType() {
    }

    public ASN1Set getAttrValues() {
        return this.attrValues;
    }

    public BodyPartID getBodyPartID() {
    }

    public static TaggedAttribute getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

