package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.IssuerSerial;

public class ESSCertID extends ASN1Object {
    private ASN1OctetString certHash;
    private IssuerSerial issuerSerial;

    private ESSCertID(ASN1Sequence aSN1Sequence0) {
    }

    public ESSCertID(byte[] arr_b) {
    }

    public ESSCertID(byte[] arr_b, IssuerSerial issuerSerial0) {
    }

    public byte[] getCertHash() {
    }

    public static ESSCertID getInstance(Object object0) {
    }

    public IssuerSerial getIssuerSerial() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.certHash);
        IssuerSerial issuerSerial0 = this.issuerSerial;
        if(issuerSerial0 != null) {
            aSN1EncodableVector0.add(issuerSerial0);
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

