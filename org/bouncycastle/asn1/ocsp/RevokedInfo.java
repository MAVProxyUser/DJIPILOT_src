package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.CRLReason;

public class RevokedInfo extends ASN1Object {
    private CRLReason revocationReason;
    private ASN1GeneralizedTime revocationTime;

    public RevokedInfo(ASN1GeneralizedTime aSN1GeneralizedTime0, CRLReason cRLReason0) {
        this.revocationTime = aSN1GeneralizedTime0;
        this.revocationReason = cRLReason0;
    }

    private RevokedInfo(ASN1Sequence aSN1Sequence0) {
    }

    public static RevokedInfo getInstance(Object object0) {
    }

    public static RevokedInfo getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public CRLReason getRevocationReason() {
    }

    public ASN1GeneralizedTime getRevocationTime() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

