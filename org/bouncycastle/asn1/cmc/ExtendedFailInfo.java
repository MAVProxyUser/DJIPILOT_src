package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class ExtendedFailInfo extends ASN1Object {
    private final ASN1ObjectIdentifier failInfoOID;
    private final ASN1Encodable failInfoValue;

    public ExtendedFailInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private ExtendedFailInfo(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1ObjectIdentifier getFailInfoOID() {
    }

    public ASN1Encodable getFailInfoValue() {
    }

    public static ExtendedFailInfo getInstance(Object object0) {
        if((object0 instanceof ExtendedFailInfo)) {
            return (ExtendedFailInfo)object0;
        }
        if((object0 instanceof ASN1Encodable)) {
            ASN1Primitive aSN1Primitive0 = ((ASN1Encodable)object0).toASN1Primitive();
            return (aSN1Primitive0 instanceof ASN1Sequence) ? new ExtendedFailInfo(((ASN1Sequence)aSN1Primitive0)) : null;
        }
        return (object0 instanceof byte[]) ? ExtendedFailInfo.getInstance(ASN1Sequence.getInstance(object0)) : null;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

