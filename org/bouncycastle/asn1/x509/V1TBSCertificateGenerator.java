package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1UTCTime;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x500.X500Name;

public class V1TBSCertificateGenerator {
    Time endDate;
    X500Name issuer;
    ASN1Integer serialNumber;
    AlgorithmIdentifier signature;
    Time startDate;
    X500Name subject;
    SubjectPublicKeyInfo subjectPublicKeyInfo;
    DERTaggedObject version;

    public V1TBSCertificateGenerator() {
        this.version = new DERTaggedObject(true, 0, new ASN1Integer(0L));
    }

    public TBSCertificate generateTBSCertificate() {
    }

    public void setEndDate(ASN1UTCTime aSN1UTCTime0) {
        this.endDate = new Time(aSN1UTCTime0);
    }

    public void setEndDate(Time time0) {
    }

    public void setIssuer(X500Name x500Name0) {
    }

    public void setIssuer(X509Name x509Name0) {
    }

    public void setSerialNumber(ASN1Integer aSN1Integer0) {
    }

    public void setSignature(AlgorithmIdentifier algorithmIdentifier0) {
    }

    public void setStartDate(ASN1UTCTime aSN1UTCTime0) {
    }

    public void setStartDate(Time time0) {
    }

    public void setSubject(X500Name x500Name0) {
    }

    public void setSubject(X509Name x509Name0) {
    }

    public void setSubjectPublicKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }
}

