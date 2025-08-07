package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509Extensions;

public class CertTemplateBuilder {
    private Extensions extensions;
    private X500Name issuer;
    private DERBitString issuerUID;
    private SubjectPublicKeyInfo publicKey;
    private ASN1Integer serialNumber;
    private AlgorithmIdentifier signingAlg;
    private X500Name subject;
    private DERBitString subjectUID;
    private OptionalValidity validity;
    private ASN1Integer version;

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, int v, boolean z, ASN1Encodable aSN1Encodable0) {
    }

    public CertTemplate build() {
    }

    public CertTemplateBuilder setExtensions(Extensions extensions0) {
        this.extensions = extensions0;
        return this;
    }

    public CertTemplateBuilder setExtensions(X509Extensions x509Extensions0) {
    }

    public CertTemplateBuilder setIssuer(X500Name x500Name0) {
        this.issuer = x500Name0;
        return this;
    }

    public CertTemplateBuilder setIssuerUID(DERBitString dERBitString0) {
    }

    public CertTemplateBuilder setPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public CertTemplateBuilder setSerialNumber(ASN1Integer aSN1Integer0) {
        this.serialNumber = aSN1Integer0;
        return this;
    }

    public CertTemplateBuilder setSigningAlg(AlgorithmIdentifier algorithmIdentifier0) {
    }

    public CertTemplateBuilder setSubject(X500Name x500Name0) {
    }

    public CertTemplateBuilder setSubjectUID(DERBitString dERBitString0) {
        this.subjectUID = dERBitString0;
        return this;
    }

    public CertTemplateBuilder setValidity(OptionalValidity optionalValidity0) {
    }

    public CertTemplateBuilder setVersion(int v) {
    }
}

