package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.crmf.CertId;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class OOBCertHash extends ASN1Object {
    private CertId certId;
    private AlgorithmIdentifier hashAlg;
    private DERBitString hashVal;

    private OOBCertHash(ASN1Sequence aSN1Sequence0) {
        int v = aSN1Sequence0.size() - 1;
        int v1 = v - 1;
        this.hashVal = DERBitString.getInstance(aSN1Sequence0.getObjectAt(v));
        while(v1 >= 0) {
            ASN1TaggedObject aSN1TaggedObject0 = (ASN1TaggedObject)aSN1Sequence0.getObjectAt(v1);
            if(aSN1TaggedObject0.getTagNo() == 0) {
                this.hashAlg = AlgorithmIdentifier.getInstance(aSN1TaggedObject0, true);
            }
            else {
                this.certId = CertId.getInstance(aSN1TaggedObject0, true);
            }
            --v1;
        }
    }

    public OOBCertHash(AlgorithmIdentifier algorithmIdentifier0, CertId certId0, DERBitString dERBitString0) {
    }

    public OOBCertHash(AlgorithmIdentifier algorithmIdentifier0, CertId certId0, byte[] arr_b) {
    }

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, int v, ASN1Encodable aSN1Encodable0) {
    }

    public CertId getCertId() {
        return this.certId;
    }

    public AlgorithmIdentifier getHashAlg() {
    }

    public DERBitString getHashVal() {
    }

    public static OOBCertHash getInstance(Object object0) {
        if((object0 instanceof OOBCertHash)) {
            return (OOBCertHash)object0;
        }
        return object0 == null ? null : new OOBCertHash(ASN1Sequence.getInstance(object0));
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

