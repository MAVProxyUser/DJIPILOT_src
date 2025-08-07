package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class ErrorMsgContent extends ASN1Object {
    private ASN1Integer errorCode;
    private PKIFreeText errorDetails;
    private PKIStatusInfo pkiStatusInfo;

    private ErrorMsgContent(ASN1Sequence aSN1Sequence0) {
    }

    public ErrorMsgContent(PKIStatusInfo pKIStatusInfo0) {
    }

    public ErrorMsgContent(PKIStatusInfo pKIStatusInfo0, ASN1Integer aSN1Integer0, PKIFreeText pKIFreeText0) {
        if(pKIStatusInfo0 != null) {
            this.pkiStatusInfo = pKIStatusInfo0;
            this.errorCode = aSN1Integer0;
            this.errorDetails = pKIFreeText0;
            return;
        }
        throw new IllegalArgumentException("\'pkiStatusInfo\' cannot be null");
    }

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, ASN1Encodable aSN1Encodable0) {
    }

    public ASN1Integer getErrorCode() {
    }

    public PKIFreeText getErrorDetails() {
    }

    public static ErrorMsgContent getInstance(Object object0) {
    }

    public PKIStatusInfo getPKIStatusInfo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.pkiStatusInfo);
        this.addOptional(aSN1EncodableVector0, this.errorCode);
        this.addOptional(aSN1EncodableVector0, this.errorDetails);
        return new DERSequence(aSN1EncodableVector0);
    }
}

