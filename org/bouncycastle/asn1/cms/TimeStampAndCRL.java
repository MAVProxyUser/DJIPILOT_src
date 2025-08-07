package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.CertificateList;

public class TimeStampAndCRL extends ASN1Object {
    private CertificateList crl;
    private ContentInfo timeStamp;

    private TimeStampAndCRL(ASN1Sequence aSN1Sequence0) {
    }

    public TimeStampAndCRL(ContentInfo contentInfo0) {
    }

    public CertificateList getCRL() {
    }

    public CertificateList getCertificateList() {
    }

    public static TimeStampAndCRL getInstance(Object object0) {
        if((object0 instanceof TimeStampAndCRL)) {
            return (TimeStampAndCRL)object0;
        }
        return object0 == null ? null : new TimeStampAndCRL(ASN1Sequence.getInstance(object0));
    }

    public ContentInfo getTimeStampToken() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

