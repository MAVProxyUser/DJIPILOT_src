package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

public class CertTemplate extends ASN1Object {
    private Extensions extensions;
    private X500Name issuer;
    private DERBitString issuerUID;
    private SubjectPublicKeyInfo publicKey;
    private ASN1Sequence seq;
    private ASN1Integer serialNumber;
    private AlgorithmIdentifier signingAlg;
    private X500Name subject;
    private DERBitString subjectUID;
    private OptionalValidity validity;
    private ASN1Integer version;

    private CertTemplate(ASN1Sequence aSN1Sequence0) {
    }

    public Extensions getExtensions() {
    }

    public static CertTemplate getInstance(Object object0) {
    }

    public X500Name getIssuer() {
    }

    public DERBitString getIssuerUID() {
    }

    public SubjectPublicKeyInfo getPublicKey() {
    }

    public ASN1Integer getSerialNumber() {
    }

    public AlgorithmIdentifier getSigningAlg() {
    }

    public X500Name getSubject() {
    }

    public DERBitString getSubjectUID() {
    }

    public OptionalValidity getValidity() {
    }

    public int getVersion() {
        return this.version.getValue().intValue();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

