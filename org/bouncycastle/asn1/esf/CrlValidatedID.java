package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class CrlValidatedID extends ASN1Object {
    private OtherHash crlHash;
    private CrlIdentifier crlIdentifier;

    private CrlValidatedID(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() >= 1 && aSN1Sequence0.size() <= 2) {
            this.crlHash = OtherHash.getInstance(aSN1Sequence0.getObjectAt(0));
            if(aSN1Sequence0.size() > 1) {
                this.crlIdentifier = CrlIdentifier.getInstance(aSN1Sequence0.getObjectAt(1));
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public CrlValidatedID(OtherHash otherHash0) {
    }

    public CrlValidatedID(OtherHash otherHash0, CrlIdentifier crlIdentifier0) {
    }

    public OtherHash getCrlHash() {
    }

    public CrlIdentifier getCrlIdentifier() {
    }

    public static CrlValidatedID getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

