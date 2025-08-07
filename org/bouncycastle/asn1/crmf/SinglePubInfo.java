package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.GeneralName;

public class SinglePubInfo extends ASN1Object {
    private GeneralName pubLocation;
    private ASN1Integer pubMethod;

    private SinglePubInfo(ASN1Sequence aSN1Sequence0) {
    }

    public static SinglePubInfo getInstance(Object object0) {
        if((object0 instanceof SinglePubInfo)) {
            return (SinglePubInfo)object0;
        }
        return object0 == null ? null : new SinglePubInfo(ASN1Sequence.getInstance(object0));
    }

    public GeneralName getPubLocation() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

