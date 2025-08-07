package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class ControlsProcessed extends ASN1Object {
    private final ASN1Sequence bodyPartReferences;

    private ControlsProcessed(ASN1Sequence aSN1Sequence0) {
    }

    public ControlsProcessed(BodyPartReference bodyPartReference0) {
        this.bodyPartReferences = new DERSequence(bodyPartReference0);
    }

    public ControlsProcessed(BodyPartReference[] arr_bodyPartReference) {
    }

    public BodyPartReference[] getBodyList() {
    }

    public static ControlsProcessed getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

