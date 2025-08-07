package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;

public class PKIHeader extends ASN1Object {
    public static final int CMP_1999;
    public static final int CMP_2000;
    public static final GeneralName NULL_NAME;
    private PKIFreeText freeText;
    private ASN1Sequence generalInfo;
    private ASN1GeneralizedTime messageTime;
    private AlgorithmIdentifier protectionAlg;
    private ASN1Integer pvno;
    private ASN1OctetString recipKID;
    private ASN1OctetString recipNonce;
    private GeneralName recipient;
    private GeneralName sender;
    private ASN1OctetString senderKID;
    private ASN1OctetString senderNonce;
    private ASN1OctetString transactionID;

    static {
    }

    public PKIHeader(int v, GeneralName generalName0, GeneralName generalName1) {
    }

    private PKIHeader(ASN1Integer aSN1Integer0, GeneralName generalName0, GeneralName generalName1) {
    }

    private PKIHeader(ASN1Sequence aSN1Sequence0) {
    }

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, int v, ASN1Encodable aSN1Encodable0) {
        if(aSN1Encodable0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, v, aSN1Encodable0));
        }
    }

    public PKIFreeText getFreeText() {
    }

    public InfoTypeAndValue[] getGeneralInfo() {
    }

    public static PKIHeader getInstance(Object object0) {
    }

    public ASN1GeneralizedTime getMessageTime() {
    }

    public AlgorithmIdentifier getProtectionAlg() {
    }

    public ASN1Integer getPvno() {
    }

    public ASN1OctetString getRecipKID() {
        return this.recipKID;
    }

    public ASN1OctetString getRecipNonce() {
    }

    public GeneralName getRecipient() {
        return this.recipient;
    }

    public GeneralName getSender() {
    }

    public ASN1OctetString getSenderKID() {
    }

    public ASN1OctetString getSenderNonce() {
    }

    public ASN1OctetString getTransactionID() {
        return this.transactionID;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

