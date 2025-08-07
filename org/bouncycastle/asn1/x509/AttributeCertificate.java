package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;

public class AttributeCertificate extends ASN1Object {
    AttributeCertificateInfo acinfo;
    AlgorithmIdentifier signatureAlgorithm;
    DERBitString signatureValue;

    public AttributeCertificate(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 3) {
            this.acinfo = AttributeCertificateInfo.getInstance(aSN1Sequence0.getObjectAt(0));
            this.signatureAlgorithm = AlgorithmIdentifier.getInstance(aSN1Sequence0.getObjectAt(1));
            this.signatureValue = DERBitString.getInstance(aSN1Sequence0.getObjectAt(2));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public AttributeCertificate(AttributeCertificateInfo attributeCertificateInfo0, AlgorithmIdentifier algorithmIdentifier0, DERBitString dERBitString0) {
    }

    public AttributeCertificateInfo getAcinfo() {
    }

    public static AttributeCertificate getInstance(Object object0) {
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
    }

    public DERBitString getSignatureValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

