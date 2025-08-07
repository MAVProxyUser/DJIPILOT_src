package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.crmf.CertTemplate;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.X509Extensions;

public class RevDetails extends ASN1Object {
    private CertTemplate certDetails;
    private Extensions crlEntryDetails;

    private RevDetails(ASN1Sequence aSN1Sequence0) {
    }

    public RevDetails(CertTemplate certTemplate0) {
    }

    public RevDetails(CertTemplate certTemplate0, Extensions extensions0) {
    }

    public RevDetails(CertTemplate certTemplate0, X509Extensions x509Extensions0) {
        this.certDetails = certTemplate0;
        this.crlEntryDetails = Extensions.getInstance(x509Extensions0.toASN1Primitive());
    }

    public CertTemplate getCertDetails() {
    }

    public Extensions getCrlEntryDetails() {
    }

    public static RevDetails getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

