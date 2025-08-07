package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.crmf.CertId;
import org.bouncycastle.asn1.x509.CertificateList;

public class RevRepContentBuilder {
    private ASN1EncodableVector crls;
    private ASN1EncodableVector revCerts;
    private ASN1EncodableVector status;

    public RevRepContentBuilder add(PKIStatusInfo pKIStatusInfo0) {
    }

    public RevRepContentBuilder add(PKIStatusInfo pKIStatusInfo0, CertId certId0) {
    }

    public RevRepContentBuilder addCrl(CertificateList certificateList0) {
    }

    public RevRepContent build() {
    }
}

