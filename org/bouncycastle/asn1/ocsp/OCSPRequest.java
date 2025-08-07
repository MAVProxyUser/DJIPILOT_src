package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class OCSPRequest extends ASN1Object {
    Signature optionalSignature;
    TBSRequest tbsRequest;

    private OCSPRequest(ASN1Sequence aSN1Sequence0) {
    }

    public OCSPRequest(TBSRequest tBSRequest0, Signature signature0) {
        this.tbsRequest = tBSRequest0;
        this.optionalSignature = signature0;
    }

    public static OCSPRequest getInstance(Object object0) {
    }

    public static OCSPRequest getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return OCSPRequest.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public Signature getOptionalSignature() {
    }

    public TBSRequest getTbsRequest() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

