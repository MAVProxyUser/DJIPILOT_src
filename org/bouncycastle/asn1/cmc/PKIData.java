package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class PKIData extends ASN1Object {
    private final TaggedContentInfo[] cmsSequence;
    private final TaggedAttribute[] controlSequence;
    private final OtherMsg[] otherMsgSequence;
    private final TaggedRequest[] reqSequence;

    private PKIData(ASN1Sequence aSN1Sequence0) {
    }

    public PKIData(TaggedAttribute[] arr_taggedAttribute, TaggedRequest[] arr_taggedRequest, TaggedContentInfo[] arr_taggedContentInfo, OtherMsg[] arr_otherMsg) {
    }

    public TaggedContentInfo[] getCmsSequence() {
    }

    public TaggedAttribute[] getControlSequence() {
        return this.controlSequence;
    }

    public static PKIData getInstance(Object object0) {
    }

    public OtherMsg[] getOtherMsgSequence() {
    }

    public TaggedRequest[] getReqSequence() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

