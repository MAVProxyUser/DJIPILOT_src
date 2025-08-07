package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class POPODecKeyRespContent extends ASN1Object {
    private ASN1Sequence content;

    private POPODecKeyRespContent(ASN1Sequence aSN1Sequence0) {
    }

    public static POPODecKeyRespContent getInstance(Object object0) {
        if((object0 instanceof POPODecKeyRespContent)) {
            return (POPODecKeyRespContent)object0;
        }
        return object0 == null ? null : new POPODecKeyRespContent(ASN1Sequence.getInstance(object0));
    }

    public ASN1Integer[] toASN1IntegerArray() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

