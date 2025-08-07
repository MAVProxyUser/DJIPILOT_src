package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class CertReqMessages extends ASN1Object {
    private ASN1Sequence content;

    private CertReqMessages(ASN1Sequence aSN1Sequence0) {
    }

    public CertReqMessages(CertReqMsg certReqMsg0) {
    }

    public CertReqMessages(CertReqMsg[] arr_certReqMsg) {
    }

    public static CertReqMessages getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    public CertReqMsg[] toCertReqMsgArray() {
    }
}

