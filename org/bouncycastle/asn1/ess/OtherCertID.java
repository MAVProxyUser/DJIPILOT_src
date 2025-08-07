package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.asn1.x509.IssuerSerial;

public class OtherCertID extends ASN1Object {
    private IssuerSerial issuerSerial;
    private ASN1Encodable otherCertHash;

    private OtherCertID(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() >= 1 && aSN1Sequence0.size() <= 2) {
            boolean z = aSN1Sequence0.getObjectAt(0).toASN1Primitive() instanceof ASN1OctetString;
            ASN1Encodable aSN1Encodable0 = aSN1Sequence0.getObjectAt(0);
            ASN1OctetString aSN1OctetString0 = z ? ASN1OctetString.getInstance(aSN1Encodable0) : DigestInfo.getInstance(aSN1Encodable0);
            this.otherCertHash = aSN1OctetString0;
            if(aSN1Sequence0.size() > 1) {
                this.issuerSerial = IssuerSerial.getInstance(aSN1Sequence0.getObjectAt(1));
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public OtherCertID(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
        this.otherCertHash = new DigestInfo(algorithmIdentifier0, arr_b);
    }

    public OtherCertID(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b, IssuerSerial issuerSerial0) {
    }

    public AlgorithmIdentifier getAlgorithmHash() {
    }

    public byte[] getCertHash() {
    }

    public static OtherCertID getInstance(Object object0) {
    }

    public IssuerSerial getIssuerSerial() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

