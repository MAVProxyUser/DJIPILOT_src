package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class BodyPartReference extends ASN1Object implements ASN1Choice {
    private final BodyPartID bodyPartID;
    private final BodyPartPath bodyPartPath;

    public BodyPartReference(BodyPartID bodyPartID0) {
    }

    public BodyPartReference(BodyPartPath bodyPartPath0) {
    }

    public BodyPartID getBodyPartID() {
    }

    public BodyPartPath getBodyPartPath() {
        return this.bodyPartPath;
    }

    public static BodyPartReference getInstance(Object object0) {
    }

    public boolean isBodyPartID() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

