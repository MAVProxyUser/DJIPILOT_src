package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.PolicyInformation;

public class SigningCertificate extends ASN1Object {
    ASN1Sequence certs;
    ASN1Sequence policies;

    private SigningCertificate(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() >= 1 && aSN1Sequence0.size() <= 2) {
            this.certs = ASN1Sequence.getInstance(aSN1Sequence0.getObjectAt(0));
            if(aSN1Sequence0.size() > 1) {
                this.policies = ASN1Sequence.getInstance(aSN1Sequence0.getObjectAt(1));
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public SigningCertificate(ESSCertID eSSCertID0) {
    }

    public ESSCertID[] getCerts() {
    }

    public static SigningCertificate getInstance(Object object0) {
    }

    public PolicyInformation[] getPolicies() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

