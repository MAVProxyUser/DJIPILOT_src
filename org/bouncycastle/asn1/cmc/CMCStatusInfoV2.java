package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERUTF8String;

public class CMCStatusInfoV2 extends ASN1Object {
    private final ASN1Sequence bodyList;
    private final CMCStatus cMCStatus;
    private final OtherStatusInfo otherStatusInfo;
    private final DERUTF8String statusString;

    private CMCStatusInfoV2(ASN1Sequence aSN1Sequence0) {
    }

    CMCStatusInfoV2(CMCStatus cMCStatus0, ASN1Sequence aSN1Sequence0, DERUTF8String dERUTF8String0, OtherStatusInfo otherStatusInfo0) {
        this.cMCStatus = cMCStatus0;
        this.bodyList = aSN1Sequence0;
        this.statusString = dERUTF8String0;
        this.otherStatusInfo = otherStatusInfo0;
    }

    public BodyPartID[] getBodyList() {
    }

    public static CMCStatusInfoV2 getInstance(Object object0) {
    }

    public OtherStatusInfo getOtherStatusInfo() {
        return this.otherStatusInfo;
    }

    public DERUTF8String getStatusString() {
    }

    public CMCStatus getcMCStatus() {
    }

    public boolean hasOtherInfo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

