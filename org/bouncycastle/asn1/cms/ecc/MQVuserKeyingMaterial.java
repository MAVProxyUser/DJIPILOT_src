package org.bouncycastle.asn1.cms.ecc;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.cms.OriginatorPublicKey;

public class MQVuserKeyingMaterial extends ASN1Object {
    private ASN1OctetString addedukm;
    private OriginatorPublicKey ephemeralPublicKey;

    private MQVuserKeyingMaterial(ASN1Sequence aSN1Sequence0) {
        switch(aSN1Sequence0.size()) {
            case 1: 
            case 2: {
                break;
            }
            default: {
                throw new IllegalArgumentException("Sequence has incorrect number of elements");
            }
        }
        this.ephemeralPublicKey = OriginatorPublicKey.getInstance(aSN1Sequence0.getObjectAt(0));
        if(aSN1Sequence0.size() > 1) {
            this.addedukm = ASN1OctetString.getInstance(((ASN1TaggedObject)aSN1Sequence0.getObjectAt(1)), true);
        }
    }

    public MQVuserKeyingMaterial(OriginatorPublicKey originatorPublicKey0, ASN1OctetString aSN1OctetString0) {
        if(originatorPublicKey0 != null) {
            this.ephemeralPublicKey = originatorPublicKey0;
            this.addedukm = aSN1OctetString0;
            return;
        }
        throw new IllegalArgumentException("Ephemeral public key cannot be null");
    }

    public ASN1OctetString getAddedukm() {
        return this.addedukm;
    }

    public OriginatorPublicKey getEphemeralPublicKey() {
    }

    public static MQVuserKeyingMaterial getInstance(Object object0) {
    }

    public static MQVuserKeyingMaterial getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.ephemeralPublicKey);
        ASN1OctetString aSN1OctetString0 = this.addedukm;
        if(aSN1OctetString0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 0, aSN1OctetString0));
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

