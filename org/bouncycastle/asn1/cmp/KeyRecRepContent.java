package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;

public class KeyRecRepContent extends ASN1Object {
    private ASN1Sequence caCerts;
    private ASN1Sequence keyPairHist;
    private CMPCertificate newSigCert;
    private PKIStatusInfo status;

    private KeyRecRepContent(ASN1Sequence aSN1Sequence0) {
        Enumeration enumeration0 = aSN1Sequence0.getObjects();
        this.status = PKIStatusInfo.getInstance(enumeration0.nextElement());
        while(enumeration0.hasMoreElements()) {
            ASN1TaggedObject aSN1TaggedObject0 = ASN1TaggedObject.getInstance(enumeration0.nextElement());
            switch(aSN1TaggedObject0.getTagNo()) {
                case 0: {
                    this.newSigCert = CMPCertificate.getInstance(aSN1TaggedObject0.getObject());
                    continue;
                }
                case 1: {
                    this.caCerts = ASN1Sequence.getInstance(aSN1TaggedObject0.getObject());
                    continue;
                }
                case 2: {
                    goto label_10;
                }
            }
            throw new IllegalArgumentException("unknown tag number: " + aSN1TaggedObject0.getTagNo());
        label_10:
            this.keyPairHist = ASN1Sequence.getInstance(aSN1TaggedObject0.getObject());
        }
    }

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, int v, ASN1Encodable aSN1Encodable0) {
        if(aSN1Encodable0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, v, aSN1Encodable0));
        }
    }

    public CMPCertificate[] getCaCerts() {
    }

    public static KeyRecRepContent getInstance(Object object0) {
    }

    public CertifiedKeyPair[] getKeyPairHist() {
    }

    public CMPCertificate getNewSigCert() {
    }

    public PKIStatusInfo getStatus() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.status);
        this.addOptional(aSN1EncodableVector0, 0, this.newSigCert);
        this.addOptional(aSN1EncodableVector0, 1, this.caCerts);
        this.addOptional(aSN1EncodableVector0, 2, this.keyPairHist);
        return new DERSequence(aSN1EncodableVector0);
    }
}

