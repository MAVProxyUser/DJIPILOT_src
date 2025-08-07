package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.X509Extensions;

public class TBSRequest extends ASN1Object {
    private static final ASN1Integer V1;
    Extensions requestExtensions;
    ASN1Sequence requestList;
    GeneralName requestorName;
    ASN1Integer version;
    boolean versionSet;

    static {
        TBSRequest.V1 = new ASN1Integer(0L);
    }

    private TBSRequest(ASN1Sequence aSN1Sequence0) {
    }

    public TBSRequest(GeneralName generalName0, ASN1Sequence aSN1Sequence0, Extensions extensions0) {
    }

    public TBSRequest(GeneralName generalName0, ASN1Sequence aSN1Sequence0, X509Extensions x509Extensions0) {
    }

    public static TBSRequest getInstance(Object object0) {
    }

    public static TBSRequest getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public Extensions getRequestExtensions() {
    }

    public ASN1Sequence getRequestList() {
    }

    public GeneralName getRequestorName() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

