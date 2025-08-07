package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class CertRequest extends ASN1Object {
    private ASN1Integer certReqId;
    private CertTemplate certTemplate;
    private Controls controls;

    public CertRequest(int v, CertTemplate certTemplate0, Controls controls0) {
    }

    public CertRequest(ASN1Integer aSN1Integer0, CertTemplate certTemplate0, Controls controls0) {
    }

    private CertRequest(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Integer getCertReqId() {
        return this.certReqId;
    }

    public CertTemplate getCertTemplate() {
    }

    public Controls getControls() {
    }

    public static CertRequest getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

