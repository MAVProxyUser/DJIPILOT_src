package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;

public class V2Form extends ASN1Object {
    IssuerSerial baseCertificateID;
    GeneralNames issuerName;
    ObjectDigestInfo objectDigestInfo;

    public V2Form(ASN1Sequence aSN1Sequence0) {
        int v;
        if(aSN1Sequence0.size() <= 3) {
            if((aSN1Sequence0.getObjectAt(0) instanceof ASN1TaggedObject)) {
                v = 0;
            }
            else {
                this.issuerName = GeneralNames.getInstance(aSN1Sequence0.getObjectAt(0));
                v = 1;
            }
            while(v != aSN1Sequence0.size()) {
                ASN1TaggedObject aSN1TaggedObject0 = ASN1TaggedObject.getInstance(aSN1Sequence0.getObjectAt(v));
                if(aSN1TaggedObject0.getTagNo() == 0) {
                    this.baseCertificateID = IssuerSerial.getInstance(aSN1TaggedObject0, false);
                    ++v;
                    continue;
                }
                if(aSN1TaggedObject0.getTagNo() == 1) {
                    this.objectDigestInfo = ObjectDigestInfo.getInstance(aSN1TaggedObject0, false);
                    ++v;
                    continue;
                }
                throw new IllegalArgumentException("Bad tag number: " + aSN1TaggedObject0.getTagNo());
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public V2Form(GeneralNames generalNames0) {
    }

    public V2Form(GeneralNames generalNames0, IssuerSerial issuerSerial0) {
    }

    public V2Form(GeneralNames generalNames0, IssuerSerial issuerSerial0, ObjectDigestInfo objectDigestInfo0) {
    }

    public V2Form(GeneralNames generalNames0, ObjectDigestInfo objectDigestInfo0) {
    }

    public IssuerSerial getBaseCertificateID() {
    }

    public static V2Form getInstance(Object object0) {
    }

    public static V2Form getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public GeneralNames getIssuerName() {
    }

    public ObjectDigestInfo getObjectDigestInfo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        GeneralNames generalNames0 = this.issuerName;
        if(generalNames0 != null) {
            aSN1EncodableVector0.add(generalNames0);
        }
        IssuerSerial issuerSerial0 = this.baseCertificateID;
        if(issuerSerial0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 0, issuerSerial0));
        }
        ObjectDigestInfo objectDigestInfo0 = this.objectDigestInfo;
        if(objectDigestInfo0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(false, 1, objectDigestInfo0));
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

