package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x500.X500Name;

public class TBSCertificateStructure extends ASN1Object implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    Time endDate;
    X509Extensions extensions;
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

    public TBSCertificateStructure(ASN1Sequence aSN1Sequence0) {
        int v;
        this.seq = aSN1Sequence0;
        if((aSN1Sequence0.getObjectAt(0) instanceof DERTaggedObject)) {
            this.version = ASN1Integer.getInstance(((ASN1TaggedObject)aSN1Sequence0.getObjectAt(0)), true);
            v = 0;
        }
        else {
            this.version = new ASN1Integer(0L);
            v = -1;
        }
        this.serialNumber = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(v + 1));
        this.signature = AlgorithmIdentifier.getInstance(aSN1Sequence0.getObjectAt(v + 2));
        this.issuer = X500Name.getInstance(aSN1Sequence0.getObjectAt(v + 3));
        ASN1Sequence aSN1Sequence1 = (ASN1Sequence)aSN1Sequence0.getObjectAt(v + 4);
        this.startDate = Time.getInstance(aSN1Sequence1.getObjectAt(0));
        this.endDate = Time.getInstance(aSN1Sequence1.getObjectAt(1));
        this.subject = X500Name.getInstance(aSN1Sequence0.getObjectAt(v + 5));
        this.subjectPublicKeyInfo = SubjectPublicKeyInfo.getInstance(aSN1Sequence0.getObjectAt(v + 6));
        for(int v1 = aSN1Sequence0.size() - (v + 6) - 1; v1 > 0; --v1) {
            DERTaggedObject dERTaggedObject0 = (DERTaggedObject)aSN1Sequence0.getObjectAt(v + 6 + v1);
            switch(dERTaggedObject0.getTagNo()) {
                case 1: {
                    this.issuerUniqueId = DERBitString.getInstance(dERTaggedObject0, false);
                    break;
                }
                case 2: {
                    this.subjectUniqueId = DERBitString.getInstance(dERTaggedObject0, false);
                    break;
                }
                case 3: {
                    this.extensions = X509Extensions.getInstance(dERTaggedObject0);
                }
            }
        }
    }

    public Time getEndDate() {
    }

    public X509Extensions getExtensions() {
    }

    public static TBSCertificateStructure getInstance(Object object0) {
    }

    public static TBSCertificateStructure getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public X500Name getIssuer() {
    }

    public DERBitString getIssuerUniqueId() {
    }

    public ASN1Integer getSerialNumber() {
        return this.serialNumber;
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
        return this.subjectUniqueId;
    }

    public int getVersion() {
        return this.version.getValue().intValue() + 1;
    }

    public ASN1Integer getVersionNumber() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

