package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class CertificatePair extends ASN1Object {
    private Certificate forward;
    private Certificate reverse;

    private CertificatePair(ASN1Sequence aSN1Sequence0) {
        switch(aSN1Sequence0.size()) {
            case 1: 
            case 2: {
                break;
            }
            default: {
                throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
            }
        }
        Enumeration enumeration0 = aSN1Sequence0.getObjects();
        while(enumeration0.hasMoreElements()) {
            ASN1TaggedObject aSN1TaggedObject0 = ASN1TaggedObject.getInstance(enumeration0.nextElement());
            if(aSN1TaggedObject0.getTagNo() == 0) {
                this.forward = Certificate.getInstance(aSN1TaggedObject0, true);
                continue;
            }
            if(aSN1TaggedObject0.getTagNo() == 1) {
                this.reverse = Certificate.getInstance(aSN1TaggedObject0, true);
                continue;
            }
            throw new IllegalArgumentException("Bad tag number: " + aSN1TaggedObject0.getTagNo());
        }
    }

    public CertificatePair(Certificate certificate0, Certificate certificate1) {
    }

    public Certificate getForward() {
    }

    public static CertificatePair getInstance(Object object0) {
    }

    public Certificate getReverse() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

