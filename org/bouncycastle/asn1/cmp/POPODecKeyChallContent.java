package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class POPODecKeyChallContent extends ASN1Object {
    private ASN1Sequence content;

    private POPODecKeyChallContent(ASN1Sequence aSN1Sequence0) {
        this.content = aSN1Sequence0;
    }

    public static POPODecKeyChallContent getInstance(Object object0) {
        if((object0 instanceof POPODecKeyChallContent)) {
            return (POPODecKeyChallContent)object0;
        }
        return object0 == null ? null : new POPODecKeyChallContent(ASN1Sequence.getInstance(object0));
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    public Challenge[] toChallengeArray() {
    }
}

