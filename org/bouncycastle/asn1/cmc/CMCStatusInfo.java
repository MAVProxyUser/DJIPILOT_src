package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERUTF8String;

public class CMCStatusInfo extends ASN1Object {
    public static class OtherInfo extends ASN1Object implements ASN1Choice {
        private final CMCFailInfo failInfo;
        private final PendInfo pendInfo;

        OtherInfo(CMCFailInfo cMCFailInfo0) {
        }

        private OtherInfo(CMCFailInfo cMCFailInfo0, PendInfo pendInfo0) {
        }

        OtherInfo(PendInfo pendInfo0) {
        }

        static OtherInfo access$000(Object object0) {
        }

        private static OtherInfo getInstance(Object object0) {
            if((object0 instanceof OtherInfo)) {
                return (OtherInfo)object0;
            }
            if((object0 instanceof ASN1Encodable)) {
                ASN1Primitive aSN1Primitive0 = ((ASN1Encodable)object0).toASN1Primitive();
                if((aSN1Primitive0 instanceof ASN1Integer)) {
                    return new OtherInfo(CMCFailInfo.getInstance(aSN1Primitive0));
                }
                if((aSN1Primitive0 instanceof ASN1Sequence)) {
                    return new OtherInfo(PendInfo.getInstance(aSN1Primitive0));
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance(): " + object0.getClass().getName());
        }

        public boolean isFailInfo() {
        }

        @Override  // org.bouncycastle.asn1.ASN1Object
        public ASN1Primitive toASN1Primitive() {
        }
    }

    private final ASN1Sequence bodyList;
    private final CMCStatus cMCStatus;
    private final OtherInfo otherInfo;
    private final DERUTF8String statusString;

    private CMCStatusInfo(ASN1Sequence aSN1Sequence0) {
    }

    CMCStatusInfo(CMCStatus cMCStatus0, ASN1Sequence aSN1Sequence0, DERUTF8String dERUTF8String0, OtherInfo cMCStatusInfo$OtherInfo0) {
    }

    public BodyPartID[] getBodyList() {
    }

    public CMCStatus getCMCStatus() {
    }

    public static CMCStatusInfo getInstance(Object object0) {
    }

    public OtherInfo getOtherInfo() {
    }

    public DERUTF8String getStatusString() {
    }

    public boolean hasOtherInfo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

