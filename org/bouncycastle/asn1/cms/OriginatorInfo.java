package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class OriginatorInfo extends ASN1Object {
    private ASN1Set certs;
    private ASN1Set crls;

    private OriginatorInfo(ASN1Sequence aSN1Sequence0) {
        ASN1TaggedObject aSN1TaggedObject0;
        switch(aSN1Sequence0.size()) {
            case 0: {
                return;
            }
            case 1: {
                aSN1TaggedObject0 = (ASN1TaggedObject)aSN1Sequence0.getObjectAt(0);
                switch(aSN1TaggedObject0.getTagNo()) {
                    case 0: {
                        this.certs = ASN1Set.getInstance(aSN1TaggedObject0, false);
                        return;
                    }
                    case 1: {
                        this.crls = ASN1Set.getInstance(aSN1TaggedObject0, false);
                        return;
                    }
                }
                throw new IllegalArgumentException("Bad tag in OriginatorInfo: " + aSN1TaggedObject0.getTagNo());
            }
            case 2: {
                this.certs = ASN1Set.getInstance(((ASN1TaggedObject)aSN1Sequence0.getObjectAt(0)), false);
                aSN1TaggedObject0 = (ASN1TaggedObject)aSN1Sequence0.getObjectAt(1);
                this.crls = ASN1Set.getInstance(aSN1TaggedObject0, false);
                return;
            }
            default: {
                throw new IllegalArgumentException("OriginatorInfo too big");
            }
        }
    }

    public OriginatorInfo(ASN1Set aSN1Set0, ASN1Set aSN1Set1) {
    }

    public ASN1Set getCRLs() {
    }

    public ASN1Set getCertificates() {
        return this.certs;
    }

    public static OriginatorInfo getInstance(Object object0) {
        if((object0 instanceof OriginatorInfo)) {
            return (OriginatorInfo)object0;
        }
        return object0 == null ? null : new OriginatorInfo(ASN1Sequence.getInstance(object0));
    }

    public static OriginatorInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

