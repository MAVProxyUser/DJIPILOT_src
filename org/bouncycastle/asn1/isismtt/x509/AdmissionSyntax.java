package org.bouncycastle.asn1.isismtt.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.GeneralName;

public class AdmissionSyntax extends ASN1Object {
    private GeneralName admissionAuthority;
    private ASN1Sequence contentsOfAdmissions;

    private AdmissionSyntax(ASN1Sequence aSN1Sequence0) {
    }

    public AdmissionSyntax(GeneralName generalName0, ASN1Sequence aSN1Sequence0) {
        this.admissionAuthority = generalName0;
        this.contentsOfAdmissions = aSN1Sequence0;
    }

    public GeneralName getAdmissionAuthority() {
    }

    public Admissions[] getContentsOfAdmissions() {
    }

    public static AdmissionSyntax getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

