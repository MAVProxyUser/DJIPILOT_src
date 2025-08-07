package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.PolicyInformation;

public class OtherSigningCertificate extends ASN1Object {
    ASN1Sequence certs;
    ASN1Sequence policies;

    private OtherSigningCertificate(ASN1Sequence aSN1Sequence0) {
    }

    public OtherSigningCertificate(OtherCertID otherCertID0) {
    }

    public OtherCertID[] getCerts() {
    }

    public static OtherSigningCertificate getInstance(Object object0) {
    }

    public PolicyInformation[] getPolicies() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

