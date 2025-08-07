package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERUTF8String;

public class CMCStatusInfoV2Builder {
    private final ASN1Sequence bodyList;
    private final CMCStatus cMCStatus;
    private OtherStatusInfo otherInfo;
    private DERUTF8String statusString;

    public CMCStatusInfoV2Builder(CMCStatus cMCStatus0, BodyPartID bodyPartID0) {
        this.cMCStatus = cMCStatus0;
        this.bodyList = new DERSequence(bodyPartID0);
    }

    public CMCStatusInfoV2Builder(CMCStatus cMCStatus0, BodyPartID[] arr_bodyPartID) {
        this.cMCStatus = cMCStatus0;
        this.bodyList = new DERSequence(arr_bodyPartID);
    }

    public CMCStatusInfoV2 build() {
    }

    public CMCStatusInfoV2Builder setOtherInfo(CMCFailInfo cMCFailInfo0) {
    }

    public CMCStatusInfoV2Builder setOtherInfo(ExtendedFailInfo extendedFailInfo0) {
        this.otherInfo = new OtherStatusInfo(extendedFailInfo0);
        return this;
    }

    public CMCStatusInfoV2Builder setOtherInfo(PendInfo pendInfo0) {
    }

    public CMCStatusInfoV2Builder setStatusString(String s) {
    }
}

