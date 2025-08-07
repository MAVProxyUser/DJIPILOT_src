package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x500.X500Name;

public class Certificate extends ASN1Object {
    ASN1Sequence seq;
    DERBitString sig;
    AlgorithmIdentifier sigAlgId;
    TBSCertificate tbsCert;

    private Certificate(ASN1Sequence aSN1Sequence0) {
    }

    public Time getEndDate() {
    }

    public static Certificate getInstance(Object object0) {
    }

    public static Certificate getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return Certificate.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public X500Name getIssuer() {
    }

    public ASN1Integer getSerialNumber() {
    }

    public DERBitString getSignature() {
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
        return this.sigAlgId;
    }

    public Time getStartDate() {
    }

    public X500Name getSubject() {
    }

    public SubjectPublicKeyInfo getSubjectPublicKeyInfo() {
    }

    public TBSCertificate getTBSCertificate() {
    }

    public ASN1Integer getVersion() {
    }

    public int getVersionNumber() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

