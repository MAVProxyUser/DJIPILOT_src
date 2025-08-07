package org.bouncycastle.asn1.dvcs;

import java.util.Date;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.cms.ContentInfo;

public class DVCSTime extends ASN1Object implements ASN1Choice {
    private final ASN1GeneralizedTime genTime;
    private final ContentInfo timeStampToken;

    public DVCSTime(Date date0) {
    }

    public DVCSTime(ASN1GeneralizedTime aSN1GeneralizedTime0) {
    }

    public DVCSTime(ContentInfo contentInfo0) {
    }

    public ASN1GeneralizedTime getGenTime() {
    }

    public static DVCSTime getInstance(Object object0) {
    }

    public static DVCSTime getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ContentInfo getTimeStampToken() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
        return this.genTime == null ? this.timeStampToken.toString() : this.genTime.toString();
    }
}

