package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.X509Extensions;

public class SingleResponse extends ASN1Object {
    private CertID certID;
    private CertStatus certStatus;
    private ASN1GeneralizedTime nextUpdate;
    private Extensions singleExtensions;
    private ASN1GeneralizedTime thisUpdate;

    private SingleResponse(ASN1Sequence aSN1Sequence0) {
    }

    public SingleResponse(CertID certID0, CertStatus certStatus0, ASN1GeneralizedTime aSN1GeneralizedTime0, ASN1GeneralizedTime aSN1GeneralizedTime1, Extensions extensions0) {
    }

    public SingleResponse(CertID certID0, CertStatus certStatus0, ASN1GeneralizedTime aSN1GeneralizedTime0, ASN1GeneralizedTime aSN1GeneralizedTime1, X509Extensions x509Extensions0) {
        this(certID0, certStatus0, aSN1GeneralizedTime0, aSN1GeneralizedTime1, Extensions.getInstance(x509Extensions0));
    }

    public CertID getCertID() {
    }

    public CertStatus getCertStatus() {
    }

    public static SingleResponse getInstance(Object object0) {
    }

    public static SingleResponse getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1GeneralizedTime getNextUpdate() {
    }

    public Extensions getSingleExtensions() {
    }

    public ASN1GeneralizedTime getThisUpdate() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

