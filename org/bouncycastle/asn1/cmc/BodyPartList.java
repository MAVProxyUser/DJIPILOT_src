package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class BodyPartList extends ASN1Object {
    private final BodyPartID[] bodyPartIDs;

    private BodyPartList(ASN1Sequence aSN1Sequence0) {
        this.bodyPartIDs = Utils.toBodyPartIDArray(aSN1Sequence0);
    }

    public BodyPartList(BodyPartID bodyPartID0) {
    }

    public BodyPartList(BodyPartID[] arr_bodyPartID) {
        this.bodyPartIDs = Utils.clone(arr_bodyPartID);
    }

    public BodyPartID[] getBodyPartIDs() {
    }

    public static BodyPartList getInstance(Object object0) {
    }

    public static BodyPartList getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(this.bodyPartIDs);
    }
}

