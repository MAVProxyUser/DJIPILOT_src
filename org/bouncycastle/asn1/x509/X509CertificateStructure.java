package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x500.X500Name;

public class X509CertificateStructure extends ASN1Object implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    ASN1Sequence seq;
    DERBitString sig;
    AlgorithmIdentifier sigAlgId;
    TBSCertificateStructure tbsCert;

    public X509CertificateStructure(ASN1Sequence aSN1Sequence0) {
    }

    public Time getEndDate() {
        return this.tbsCert.getEndDate();
    }

    public static X509CertificateStructure getInstance(Object object0) {
        if((object0 instanceof X509CertificateStructure)) {
            return (X509CertificateStructure)object0;
        }
        return object0 == null ? null : new X509CertificateStructure(ASN1Sequence.getInstance(object0));
    }

    public static X509CertificateStructure getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public X500Name getIssuer() {
    }

    public ASN1Integer getSerialNumber() {
    }

    public DERBitString getSignature() {
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
    }

    public Time getStartDate() {
    }

    public X500Name getSubject() {
    }

    public SubjectPublicKeyInfo getSubjectPublicKeyInfo() {
    }

    public TBSCertificateStructure getTBSCertificate() {
    }

    public int getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

