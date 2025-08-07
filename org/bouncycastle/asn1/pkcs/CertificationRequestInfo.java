package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509Name;

public class CertificationRequestInfo extends ASN1Object {
    ASN1Set attributes;
    X500Name subject;
    SubjectPublicKeyInfo subjectPKInfo;
    ASN1Integer version;

    public CertificationRequestInfo(ASN1Sequence aSN1Sequence0) {
    }

    public CertificationRequestInfo(X500Name x500Name0, SubjectPublicKeyInfo subjectPublicKeyInfo0, ASN1Set aSN1Set0) {
    }

    public CertificationRequestInfo(X509Name x509Name0, SubjectPublicKeyInfo subjectPublicKeyInfo0, ASN1Set aSN1Set0) {
    }

    public ASN1Set getAttributes() {
    }

    public static CertificationRequestInfo getInstance(Object object0) {
        if((object0 instanceof CertificationRequestInfo)) {
            return (CertificationRequestInfo)object0;
        }
        return object0 == null ? null : new CertificationRequestInfo(ASN1Sequence.getInstance(object0));
    }

    public X500Name getSubject() {
    }

    public SubjectPublicKeyInfo getSubjectPublicKeyInfo() {
    }

    public ASN1Integer getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    private static void validateAttributes(ASN1Set aSN1Set0) {
    }
}

