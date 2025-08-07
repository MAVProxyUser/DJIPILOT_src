package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class PKIPublicationInfo extends ASN1Object {
    private ASN1Integer action;
    private ASN1Sequence pubInfos;

    private PKIPublicationInfo(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Integer getAction() {
    }

    public static PKIPublicationInfo getInstance(Object object0) {
    }

    public SinglePubInfo[] getPubInfos() {
        ASN1Sequence aSN1Sequence0 = this.pubInfos;
        if(aSN1Sequence0 == null) {
            return null;
        }
        SinglePubInfo[] arr_singlePubInfo = new SinglePubInfo[aSN1Sequence0.size()];
        for(int v = 0; v != arr_singlePubInfo.length; ++v) {
            arr_singlePubInfo[v] = SinglePubInfo.getInstance(this.pubInfos.getObjectAt(v));
        }
        return arr_singlePubInfo;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

