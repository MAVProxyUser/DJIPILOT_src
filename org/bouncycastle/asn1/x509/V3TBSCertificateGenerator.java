package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1UTCTime;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x500.X500Name;

public class V3TBSCertificateGenerator {
    private boolean altNamePresentAndCritical;
    Time endDate;
    Extensions extensions;
    X500Name issuer;
    private DERBitString issuerUniqueID;
    ASN1Integer serialNumber;
    AlgorithmIdentifier signature;
    Time startDate;
    X500Name subject;
    SubjectPublicKeyInfo subjectPublicKeyInfo;
    private DERBitString subjectUniqueID;
    DERTaggedObject version;

    public TBSCertificate generateTBSCertificate() {
    }

    public void setEndDate(ASN1UTCTime aSN1UTCTime0) {
    }

    public void setEndDate(Time time0) {
    }

    public void setExtensions(Extensions extensions0) {
    }

    public void setExtensions(X509Extensions x509Extensions0) {
    }

    public void setIssuer(X500Name x500Name0) {
    }

    public void setIssuer(X509Name x509Name0) {
    }

    public void setIssuerUniqueID(DERBitString dERBitString0) {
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

    public void setSubjectUniqueID(DERBitString dERBitString0) {
    }
}

