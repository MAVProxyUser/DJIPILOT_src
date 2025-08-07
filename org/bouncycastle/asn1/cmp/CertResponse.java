package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class CertResponse extends ASN1Object {
    private ASN1Integer certReqId;
    private CertifiedKeyPair certifiedKeyPair;
    private ASN1OctetString rspInfo;
    private PKIStatusInfo status;

    public CertResponse(ASN1Integer aSN1Integer0, PKIStatusInfo pKIStatusInfo0) {
        this(aSN1Integer0, pKIStatusInfo0, null, null);
    }

    public CertResponse(ASN1Integer aSN1Integer0, PKIStatusInfo pKIStatusInfo0, CertifiedKeyPair certifiedKeyPair0, ASN1OctetString aSN1OctetString0) {
    }

    private CertResponse(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Integer getCertReqId() {
    }

    public CertifiedKeyPair getCertifiedKeyPair() {
    }

    public static CertResponse getInstance(Object object0) {
    }

    public PKIStatusInfo getStatus() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

