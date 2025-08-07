package org.bouncycastle.asn1.x509;

import java.text.ParseException;
import java.util.Date;
import java.util.Locale;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.ASN1UTCTime;

public class Time extends ASN1Object implements ASN1Choice {
    ASN1Primitive time;

    public Time(Date date0) {
    }

    public Time(Date date0, Locale locale0) {
    }

    public Time(ASN1Primitive aSN1Primitive0) {
    }

    public Date getDate() {
        try {
            return (this.time instanceof ASN1UTCTime) ? ((ASN1UTCTime)this.time).getAdjustedDate() : ((ASN1GeneralizedTime)this.time).getDate();
        }
        catch(ParseException parseException0) {
            throw new IllegalStateException("invalid date string: " + parseException0.getMessage());
        }
    }

    public static Time getInstance(Object object0) {
    }

    public static Time getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public String getTime() {
        ASN1Primitive aSN1Primitive0 = this.time;
        return (aSN1Primitive0 instanceof ASN1UTCTime) ? ((ASN1UTCTime)aSN1Primitive0).getAdjustedTime() : ((ASN1GeneralizedTime)aSN1Primitive0).getTime();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

