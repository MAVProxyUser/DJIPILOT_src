package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.Extensions;

public class Request extends ASN1Object {
    CertID reqCert;
    Extensions singleRequestExtensions;

    private Request(ASN1Sequence aSN1Sequence0) {
    }

    public Request(CertID certID0, Extensions extensions0) {
        this.reqCert = certID0;
        this.singleRequestExtensions = extensions0;
    }

    public static Request getInstance(Object object0) {
        if((object0 instanceof Request)) {
            return (Request)object0;
        }
        return object0 == null ? null : new Request(ASN1Sequence.getInstance(object0));
    }

    public static Request getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public CertID getReqCert() {
    }

    public Extensions getSingleRequestExtensions() {
        return this.singleRequestExtensions;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

