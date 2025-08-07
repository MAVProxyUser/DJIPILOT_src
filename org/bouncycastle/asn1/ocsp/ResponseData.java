package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.X509Extensions;

public class ResponseData extends ASN1Object {
    private static final ASN1Integer V1;
    private ASN1GeneralizedTime producedAt;
    private ResponderID responderID;
    private Extensions responseExtensions;
    private ASN1Sequence responses;
    private ASN1Integer version;
    private boolean versionPresent;

    static {
    }

    public ResponseData(ASN1Integer aSN1Integer0, ResponderID responderID0, ASN1GeneralizedTime aSN1GeneralizedTime0, ASN1Sequence aSN1Sequence0, Extensions extensions0) {
    }

    private ResponseData(ASN1Sequence aSN1Sequence0) {
        int v = 0;
        if(((aSN1Sequence0.getObjectAt(0) instanceof ASN1TaggedObject)) && ((ASN1TaggedObject)aSN1Sequence0.getObjectAt(0)).getTagNo() == 0) {
            this.versionPresent = true;
            this.version = ASN1Integer.getInstance(((ASN1TaggedObject)aSN1Sequence0.getObjectAt(0)), true);
            v = 1;
        }
        else {
            this.version = ResponseData.V1;
        }
        this.responderID = ResponderID.getInstance(aSN1Sequence0.getObjectAt(v));
        this.producedAt = ASN1GeneralizedTime.getInstance(aSN1Sequence0.getObjectAt(v + 1));
        this.responses = (ASN1Sequence)aSN1Sequence0.getObjectAt(v + 2);
        if(aSN1Sequence0.size() > v + 3) {
            this.responseExtensions = Extensions.getInstance(((ASN1TaggedObject)aSN1Sequence0.getObjectAt(v + 3)), true);
        }
    }

    public ResponseData(ResponderID responderID0, ASN1GeneralizedTime aSN1GeneralizedTime0, ASN1Sequence aSN1Sequence0, Extensions extensions0) {
    }

    public ResponseData(ResponderID responderID0, ASN1GeneralizedTime aSN1GeneralizedTime0, ASN1Sequence aSN1Sequence0, X509Extensions x509Extensions0) {
    }

    public static ResponseData getInstance(Object object0) {
    }

    public static ResponseData getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return ResponseData.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public ASN1GeneralizedTime getProducedAt() {
    }

    public ResponderID getResponderID() {
    }

    public Extensions getResponseExtensions() {
    }

    public ASN1Sequence getResponses() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

