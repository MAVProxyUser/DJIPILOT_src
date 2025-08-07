package org.bouncycastle.asn1.cms;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class TimeStampTokenEvidence extends ASN1Object {
    private TimeStampAndCRL[] timeStampAndCRLs;

    private TimeStampTokenEvidence(ASN1Sequence aSN1Sequence0) {
        this.timeStampAndCRLs = new TimeStampAndCRL[aSN1Sequence0.size()];
        Enumeration enumeration0 = aSN1Sequence0.getObjects();
        for(int v = 0; enumeration0.hasMoreElements(); ++v) {
            TimeStampAndCRL[] arr_timeStampAndCRL = this.timeStampAndCRLs;
            arr_timeStampAndCRL[v] = TimeStampAndCRL.getInstance(enumeration0.nextElement());
        }
    }

    public TimeStampTokenEvidence(TimeStampAndCRL timeStampAndCRL0) {
    }

    public TimeStampTokenEvidence(TimeStampAndCRL[] arr_timeStampAndCRL) {
    }

    public static TimeStampTokenEvidence getInstance(Object object0) {
    }

    public static TimeStampTokenEvidence getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    public TimeStampAndCRL[] toTimeStampAndCRLArray() {
    }
}

