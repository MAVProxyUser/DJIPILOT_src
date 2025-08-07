package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class OtherMsg extends ASN1Object {
    private final BodyPartID bodyPartID;
    private final ASN1ObjectIdentifier otherMsgType;
    private final ASN1Encodable otherMsgValue;

    private OtherMsg(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 3) {
            this.bodyPartID = BodyPartID.getInstance(aSN1Sequence0.getObjectAt(0));
            this.otherMsgType = ASN1ObjectIdentifier.getInstance(aSN1Sequence0.getObjectAt(1));
            this.otherMsgValue = aSN1Sequence0.getObjectAt(2);
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public OtherMsg(BodyPartID bodyPartID0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
        this.bodyPartID = bodyPartID0;
        this.otherMsgType = aSN1ObjectIdentifier0;
        this.otherMsgValue = aSN1Encodable0;
    }

    public BodyPartID getBodyPartID() {
    }

    public static OtherMsg getInstance(Object object0) {
    }

    public static OtherMsg getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1ObjectIdentifier getOtherMsgType() {
        return this.otherMsgType;
    }

    public ASN1Encodable getOtherMsgValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.bodyPartID);
        aSN1EncodableVector0.add(this.otherMsgType);
        aSN1EncodableVector0.add(this.otherMsgValue);
        return new DERSequence(aSN1EncodableVector0);
    }
}

