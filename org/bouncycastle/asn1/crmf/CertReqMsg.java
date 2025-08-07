package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class CertReqMsg extends ASN1Object {
    private CertRequest certReq;
    private ProofOfPossession pop;
    private ASN1Sequence regInfo;

    private CertReqMsg(ASN1Sequence aSN1Sequence0) {
    }

    public CertReqMsg(CertRequest certRequest0, ProofOfPossession proofOfPossession0, AttributeTypeAndValue[] arr_attributeTypeAndValue) {
        if(certRequest0 != null) {
            this.certReq = certRequest0;
            this.pop = proofOfPossession0;
            if(arr_attributeTypeAndValue != null) {
                this.regInfo = new DERSequence(arr_attributeTypeAndValue);
            }
            return;
        }
        throw new IllegalArgumentException("\'certReq\' cannot be null");
    }

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, ASN1Encodable aSN1Encodable0) {
    }

    public CertRequest getCertReq() {
    }

    public static CertReqMsg getInstance(Object object0) {
    }

    public static CertReqMsg getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return CertReqMsg.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public ProofOfPossession getPop() {
    }

    public ProofOfPossession getPopo() {
    }

    public AttributeTypeAndValue[] getRegInfo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

