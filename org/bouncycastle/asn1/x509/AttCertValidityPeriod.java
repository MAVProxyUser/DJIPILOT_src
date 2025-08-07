package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class AttCertValidityPeriod extends ASN1Object {
    ASN1GeneralizedTime notAfterTime;
    ASN1GeneralizedTime notBeforeTime;

    public AttCertValidityPeriod(ASN1GeneralizedTime aSN1GeneralizedTime0, ASN1GeneralizedTime aSN1GeneralizedTime1) {
    }

    private AttCertValidityPeriod(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 2) {
            this.notBeforeTime = ASN1GeneralizedTime.getInstance(aSN1Sequence0.getObjectAt(0));
            this.notAfterTime = ASN1GeneralizedTime.getInstance(aSN1Sequence0.getObjectAt(1));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public static AttCertValidityPeriod getInstance(Object object0) {
    }

    public ASN1GeneralizedTime getNotAfterTime() {
    }

    public ASN1GeneralizedTime getNotBeforeTime() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

