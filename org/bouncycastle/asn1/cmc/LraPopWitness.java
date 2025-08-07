package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class LraPopWitness extends ASN1Object {
    private final ASN1Sequence bodyIds;
    private final BodyPartID pkiDataBodyid;

    private LraPopWitness(ASN1Sequence aSN1Sequence0) {
    }

    public LraPopWitness(BodyPartID bodyPartID0, ASN1Sequence aSN1Sequence0) {
    }

    public BodyPartID[] getBodyIds() {
    }

    public static LraPopWitness getInstance(Object object0) {
    }

    public BodyPartID getPkiDataBodyid() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

