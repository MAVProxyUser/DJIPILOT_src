package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERUTF8String;

public class CMCStatusInfoBuilder {
    private final ASN1Sequence bodyList;
    private final CMCStatus cMCStatus;
    private OtherInfo otherInfo;
    private DERUTF8String statusString;

    public CMCStatusInfoBuilder(CMCStatus cMCStatus0, BodyPartID bodyPartID0) {
    }

    public CMCStatusInfoBuilder(CMCStatus cMCStatus0, BodyPartID[] arr_bodyPartID) {
    }

    public CMCStatusInfo build() {
    }

    public CMCStatusInfoBuilder setOtherInfo(CMCFailInfo cMCFailInfo0) {
        this.otherInfo = new OtherInfo(cMCFailInfo0);
        return this;
    }

    public CMCStatusInfoBuilder setOtherInfo(PendInfo pendInfo0) {
        this.otherInfo = new OtherInfo(pendInfo0);
        return this;
    }

    public CMCStatusInfoBuilder setStatusString(String s) {
    }
}

