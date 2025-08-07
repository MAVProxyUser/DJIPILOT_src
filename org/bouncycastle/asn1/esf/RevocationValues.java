package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.ocsp.BasicOCSPResponse;
import org.bouncycastle.asn1.x509.CertificateList;

public class RevocationValues extends ASN1Object {
    private ASN1Sequence crlVals;
    private ASN1Sequence ocspVals;
    private OtherRevVals otherRevVals;

    private RevocationValues(ASN1Sequence aSN1Sequence0) {
    }

    public RevocationValues(CertificateList[] arr_certificateList, BasicOCSPResponse[] arr_basicOCSPResponse, OtherRevVals otherRevVals0) {
    }

    public CertificateList[] getCrlVals() {
    }

    public static RevocationValues getInstance(Object object0) {
    }

    public BasicOCSPResponse[] getOcspVals() {
    }

    public OtherRevVals getOtherRevVals() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        ASN1Sequence aSN1Sequence0 = this.crlVals;
        if(aSN1Sequence0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 0, aSN1Sequence0));
        }
        ASN1Sequence aSN1Sequence1 = this.ocspVals;
        if(aSN1Sequence1 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 1, aSN1Sequence1));
        }
        OtherRevVals otherRevVals0 = this.otherRevVals;
        if(otherRevVals0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 2, otherRevVals0.toASN1Primitive()));
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

