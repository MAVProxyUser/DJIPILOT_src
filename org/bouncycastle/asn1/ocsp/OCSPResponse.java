package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;

public class OCSPResponse extends ASN1Object {
    ResponseBytes responseBytes;
    OCSPResponseStatus responseStatus;

    private OCSPResponse(ASN1Sequence aSN1Sequence0) {
    }

    public OCSPResponse(OCSPResponseStatus oCSPResponseStatus0, ResponseBytes responseBytes0) {
    }

    public static OCSPResponse getInstance(Object object0) {
        if((object0 instanceof OCSPResponse)) {
            return (OCSPResponse)object0;
        }
        return object0 == null ? null : new OCSPResponse(ASN1Sequence.getInstance(object0));
    }

    public static OCSPResponse getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ResponseBytes getResponseBytes() {
    }

    public OCSPResponseStatus getResponseStatus() {
        return this.responseStatus;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.responseStatus);
        ResponseBytes responseBytes0 = this.responseBytes;
        if(responseBytes0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 0, responseBytes0));
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

