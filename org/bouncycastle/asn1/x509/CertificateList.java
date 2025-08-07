package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x500.X500Name;

public class CertificateList extends ASN1Object {
    int hashCodeValue;
    boolean isHashCodeSet;
    DERBitString sig;
    AlgorithmIdentifier sigAlgId;
    TBSCertList tbsCertList;

    public CertificateList(ASN1Sequence aSN1Sequence0) {
    }

    public static CertificateList getInstance(Object object0) {
    }

    public static CertificateList getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return CertificateList.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public X500Name getIssuer() {
    }

    public Time getNextUpdate() {
    }

    public Enumeration getRevokedCertificateEnumeration() {
    }

    public CRLEntry[] getRevokedCertificates() {
    }

    public DERBitString getSignature() {
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
    }

    public TBSCertList getTBSCertList() {
        return this.tbsCertList;
    }

    public Time getThisUpdate() {
        return this.tbsCertList.getThisUpdate();
    }

    public int getVersionNumber() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public int hashCode() {
        if(!this.isHashCodeSet) {
            this.hashCodeValue = super.hashCode();
            this.isHashCodeSet = true;
        }
        return this.hashCodeValue;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

