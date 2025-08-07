package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERIA5String;

public class TimeStampedData extends ASN1Object {
    private ASN1OctetString content;
    private DERIA5String dataUri;
    private MetaData metaData;
    private Evidence temporalEvidence;
    private ASN1Integer version;

    private TimeStampedData(ASN1Sequence aSN1Sequence0) {
        this.version = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(0));
        int v = 1;
        if((aSN1Sequence0.getObjectAt(1) instanceof DERIA5String)) {
            this.dataUri = DERIA5String.getInstance(aSN1Sequence0.getObjectAt(1));
            v = 2;
        }
        if(((aSN1Sequence0.getObjectAt(v) instanceof MetaData)) || ((aSN1Sequence0.getObjectAt(v) instanceof ASN1Sequence))) {
            this.metaData = MetaData.getInstance(aSN1Sequence0.getObjectAt(v));
            ++v;
        }
        if((aSN1Sequence0.getObjectAt(v) instanceof ASN1OctetString)) {
            this.content = ASN1OctetString.getInstance(aSN1Sequence0.getObjectAt(v));
            ++v;
        }
        this.temporalEvidence = Evidence.getInstance(aSN1Sequence0.getObjectAt(v));
    }

    public TimeStampedData(DERIA5String dERIA5String0, MetaData metaData0, ASN1OctetString aSN1OctetString0, Evidence evidence0) {
    }

    public ASN1OctetString getContent() {
    }

    public DERIA5String getDataUri() {
    }

    public static TimeStampedData getInstance(Object object0) {
    }

    public MetaData getMetaData() {
    }

    public Evidence getTemporalEvidence() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

