package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.DERBitString;

public class V2AttributeCertificateInfoGenerator {
    private ASN1EncodableVector attributes;
    private ASN1GeneralizedTime endDate;
    private Extensions extensions;
    private Holder holder;
    private AttCertIssuer issuer;
    private DERBitString issuerUniqueID;
    private ASN1Integer serialNumber;
    private AlgorithmIdentifier signature;
    private ASN1GeneralizedTime startDate;
    private ASN1Integer version;

    public V2AttributeCertificateInfoGenerator() {
        this.version = new ASN1Integer(1L);
        this.attributes = new ASN1EncodableVector();
    }

    public void addAttribute(String s, ASN1Encodable aSN1Encodable0) {
    }

    public void addAttribute(Attribute attribute0) {
    }

    public AttributeCertificateInfo generateAttributeCertificateInfo() {
    }

    public void setEndDate(ASN1GeneralizedTime aSN1GeneralizedTime0) {
    }

    public void setExtensions(Extensions extensions0) {
    }

    public void setExtensions(X509Extensions x509Extensions0) {
    }

    public void setHolder(Holder holder0) {
    }

    public void setIssuer(AttCertIssuer attCertIssuer0) {
    }

    public void setIssuerUniqueID(DERBitString dERBitString0) {
    }

    public void setSerialNumber(ASN1Integer aSN1Integer0) {
    }

    public void setSignature(AlgorithmIdentifier algorithmIdentifier0) {
    }

    public void setStartDate(ASN1GeneralizedTime aSN1GeneralizedTime0) {
    }
}

