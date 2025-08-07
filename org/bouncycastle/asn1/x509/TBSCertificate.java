package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x500.X500Name;

public class TBSCertificate extends ASN1Object {
    Time endDate;
    Extensions extensions;
    X500Name issuer;
    DERBitString issuerUniqueId;
    ASN1Sequence seq;
    ASN1Integer serialNumber;
    AlgorithmIdentifier signature;
    Time startDate;
    X500Name subject;
    SubjectPublicKeyInfo subjectPublicKeyInfo;
    DERBitString subjectUniqueId;
    ASN1Integer version;

    private TBSCertificate(ASN1Sequence aSN1Sequence0) {
    }

    public Time getEndDate() {
    }

    public Extensions getExtensions() {
    }

    public static TBSCertificate getInstance(Object object0) {
    }

    public static TBSCertificate getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public X500Name getIssuer() {
    }

    public DERBitString getIssuerUniqueId() {
    }

    public ASN1Integer getSerialNumber() {
    }

    public AlgorithmIdentifier getSignature() {
    }

    public Time getStartDate() {
    }

    public X500Name getSubject() {
    }

    public SubjectPublicKeyInfo getSubjectPublicKeyInfo() {
    }

    public DERBitString getSubjectUniqueId() {
    }

    public ASN1Integer getVersion() {
    }

    public int getVersionNumber() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.seq;
    }
}

