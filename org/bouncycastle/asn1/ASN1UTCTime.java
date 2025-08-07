package org.bouncycastle.asn1;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

public class ASN1UTCTime extends ASN1Primitive {
    private byte[] time;

    public ASN1UTCTime(String s) {
        this.time = Strings.toByteArray(s);
        try {
            this.getDate();
            return;
        }
        catch(ParseException parseException0) {
            throw new IllegalArgumentException("invalid date string: " + parseException0.getMessage());
        }
    }

    public ASN1UTCTime(Date date0) {
    }

    public ASN1UTCTime(Date date0, Locale locale0) {
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("yyMMddHHmmss\'Z\'", locale0);
        simpleDateFormat0.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.time = Strings.toByteArray(simpleDateFormat0.format(date0));
    }

    ASN1UTCTime(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
        return (aSN1Primitive0 instanceof ASN1UTCTime) ? Arrays.areEqual(this.time, ((ASN1UTCTime)aSN1Primitive0).time) : false;
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
        return StreamUtil.calculateBodyLength(this.time.length) + 1 + this.time.length;
    }

    public Date getAdjustedDate() throws ParseException {
    }

    public String getAdjustedTime() {
    }

    public Date getDate() throws ParseException {
    }

    public static ASN1UTCTime getInstance(Object object0) {
    }

    public static ASN1UTCTime getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public String getTime() {
        String s1;
        StringBuilder stringBuilder0;
        String s = Strings.fromByteArray(this.time);
        if(s.indexOf(45) >= 0 || s.indexOf(43) >= 0) {
            int v = s.indexOf(45) >= 0 ? s.indexOf(45) : s.indexOf(43);
            if(v == s.length() - 3) {
                s = s + "00";
            }
            if(v == 10) {
                stringBuilder0 = new StringBuilder();
                stringBuilder0.append(s.substring(0, 10));
                stringBuilder0.append("00GMT");
                stringBuilder0.append(s.substring(10, 13));
                stringBuilder0.append(":");
                s1 = s.substring(13, 15);
            }
            else {
                stringBuilder0 = new StringBuilder();
                stringBuilder0.append(s.substring(0, 12));
                stringBuilder0.append("GMT");
                stringBuilder0.append(s.substring(12, 15));
                stringBuilder0.append(":");
                s1 = s.substring(15, 17);
            }
        }
        else if(s.length() == 11) {
            stringBuilder0 = new StringBuilder();
            stringBuilder0.append(s.substring(0, 10));
            s1 = "00GMT+00:00";
        }
        else {
            stringBuilder0 = new StringBuilder();
            stringBuilder0.append(s.substring(0, 12));
            s1 = "GMT+00:00";
        }
        stringBuilder0.append(s1);
        return stringBuilder0.toString();
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
        return false;
    }

    @Override
    public String toString() {
        return Strings.fromByteArray(this.time);
    }
}

