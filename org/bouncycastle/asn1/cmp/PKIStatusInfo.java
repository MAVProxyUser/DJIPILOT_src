package org.bouncycastle.asn1.cmp;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;

public class PKIStatusInfo extends ASN1Object {
    DERBitString failInfo;
    ASN1Integer status;
    PKIFreeText statusString;

    private PKIStatusInfo(ASN1Sequence aSN1Sequence0) {
    }

    public PKIStatusInfo(PKIStatus pKIStatus0) {
    }

    public PKIStatusInfo(PKIStatus pKIStatus0, PKIFreeText pKIFreeText0) {
    }

    public PKIStatusInfo(PKIStatus pKIStatus0, PKIFreeText pKIFreeText0, PKIFailureInfo pKIFailureInfo0) {
        this.status = ASN1Integer.getInstance(pKIStatus0.toASN1Primitive());
        this.statusString = pKIFreeText0;
        this.failInfo = pKIFailureInfo0;
    }

    public DERBitString getFailInfo() {
    }

    public static PKIStatusInfo getInstance(Object object0) {
        if((object0 instanceof PKIStatusInfo)) {
            return (PKIStatusInfo)object0;
        }
        return object0 == null ? null : new PKIStatusInfo(ASN1Sequence.getInstance(object0));
    }

    public static PKIStatusInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public BigInteger getStatus() {
    }

    public PKIFreeText getStatusString() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

