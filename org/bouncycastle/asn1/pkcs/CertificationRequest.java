package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class CertificationRequest extends ASN1Object {
    protected CertificationRequestInfo reqInfo;
    protected AlgorithmIdentifier sigAlgId;
    protected DERBitString sigBits;

    protected CertificationRequest() {
    }

    public CertificationRequest(ASN1Sequence aSN1Sequence0) {
    }

    public CertificationRequest(CertificationRequestInfo certificationRequestInfo0, AlgorithmIdentifier algorithmIdentifier0, DERBitString dERBitString0) {
        this.reqInfo = null;
        this.sigAlgId = null;
        this.sigBits = null;
        this.reqInfo = certificationRequestInfo0;
        this.sigAlgId = algorithmIdentifier0;
        this.sigBits = dERBitString0;
    }

    public CertificationRequestInfo getCertificationRequestInfo() {
    }

    public static CertificationRequest getInstance(Object object0) {
        if((object0 instanceof CertificationRequest)) {
            return (CertificationRequest)object0;
        }
        return object0 == null ? null : new CertificationRequest(ASN1Sequence.getInstance(object0));
    }

    public DERBitString getSignature() {
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

