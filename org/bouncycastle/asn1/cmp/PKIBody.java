package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.crmf.CertReqMessages;
import org.bouncycastle.asn1.pkcs.CertificationRequest;

public class PKIBody extends ASN1Object implements ASN1Choice {
    public static final int TYPE_CA_KEY_UPDATE_ANN;
    public static final int TYPE_CERT_ANN;
    public static final int TYPE_CERT_CONFIRM;
    public static final int TYPE_CERT_REP;
    public static final int TYPE_CERT_REQ;
    public static final int TYPE_CONFIRM;
    public static final int TYPE_CRL_ANN;
    public static final int TYPE_CROSS_CERT_REP;
    public static final int TYPE_CROSS_CERT_REQ;
    public static final int TYPE_ERROR;
    public static final int TYPE_GEN_MSG;
    public static final int TYPE_GEN_REP;
    public static final int TYPE_INIT_REP;
    public static final int TYPE_INIT_REQ;
    public static final int TYPE_KEY_RECOVERY_REP;
    public static final int TYPE_KEY_RECOVERY_REQ;
    public static final int TYPE_KEY_UPDATE_REP;
    public static final int TYPE_KEY_UPDATE_REQ;
    public static final int TYPE_NESTED;
    public static final int TYPE_P10_CERT_REQ;
    public static final int TYPE_POLL_REP;
    public static final int TYPE_POLL_REQ;
    public static final int TYPE_POPO_CHALL;
    public static final int TYPE_POPO_REP;
    public static final int TYPE_REVOCATION_ANN;
    public static final int TYPE_REVOCATION_REP;
    public static final int TYPE_REVOCATION_REQ;
    private ASN1Encodable body;
    private int tagNo;

    public PKIBody(int v, ASN1Encodable aSN1Encodable0) {
    }

    private PKIBody(ASN1TaggedObject aSN1TaggedObject0) {
    }

    private static ASN1Encodable getBodyForType(int v, ASN1Encodable aSN1Encodable0) {
        switch(v) {
            case 0: {
                return CertReqMessages.getInstance(aSN1Encodable0);
            }
            case 1: {
                return CertRepMessage.getInstance(aSN1Encodable0);
            }
            case 2: {
                return CertReqMessages.getInstance(aSN1Encodable0);
            }
            case 3: {
                return CertRepMessage.getInstance(aSN1Encodable0);
            }
            case 4: {
                return CertificationRequest.getInstance(aSN1Encodable0);
            }
            case 5: {
                return POPODecKeyChallContent.getInstance(aSN1Encodable0);
            }
            case 6: {
                return POPODecKeyRespContent.getInstance(aSN1Encodable0);
            }
            case 7: {
                return CertReqMessages.getInstance(aSN1Encodable0);
            }
            case 8: {
                return CertRepMessage.getInstance(aSN1Encodable0);
            }
            case 9: {
                return CertReqMessages.getInstance(aSN1Encodable0);
            }
            case 10: {
                return KeyRecRepContent.getInstance(aSN1Encodable0);
            }
            case 11: {
                return RevReqContent.getInstance(aSN1Encodable0);
            }
            case 12: {
                return RevRepContent.getInstance(aSN1Encodable0);
            }
            case 13: {
                return CertReqMessages.getInstance(aSN1Encodable0);
            }
            case 14: {
                return CertRepMessage.getInstance(aSN1Encodable0);
            }
            case 15: {
                return CAKeyUpdAnnContent.getInstance(aSN1Encodable0);
            }
            case 16: {
                return CMPCertificate.getInstance(aSN1Encodable0);
            }
            case 17: {
                return RevAnnContent.getInstance(aSN1Encodable0);
            }
            case 18: {
                return CRLAnnContent.getInstance(aSN1Encodable0);
            }
            case 19: {
                return PKIConfirmContent.getInstance(aSN1Encodable0);
            }
            case 20: {
                return PKIMessages.getInstance(aSN1Encodable0);
            }
            case 21: {
                return GenMsgContent.getInstance(aSN1Encodable0);
            }
            case 22: {
                return GenRepContent.getInstance(aSN1Encodable0);
            }
            case 23: {
                return ErrorMsgContent.getInstance(aSN1Encodable0);
            }
            case 24: {
                return CertConfirmContent.getInstance(aSN1Encodable0);
            }
            case 25: {
                return PollReqContent.getInstance(aSN1Encodable0);
            }
            case 26: {
                return PollRepContent.getInstance(aSN1Encodable0);
            }
            default: {
                throw new IllegalArgumentException("unknown tag number: " + v);
            }
        }
    }

    public ASN1Encodable getContent() {
    }

    public static PKIBody getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof PKIBody)) {
            if((object0 instanceof ASN1TaggedObject)) {
                return new PKIBody(((ASN1TaggedObject)object0));
            }
            throw new IllegalArgumentException("Invalid object: " + object0.getClass().getName());
        }
        return (PKIBody)object0;
    }

    public int getType() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

