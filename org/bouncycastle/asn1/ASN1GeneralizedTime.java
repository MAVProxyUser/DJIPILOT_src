package org.bouncycastle.asn1;

import java.io.IOException;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;
import org.bouncycastle.util.Strings;

public class ASN1GeneralizedTime extends ASN1Primitive {
    private byte[] time;

    public ASN1GeneralizedTime(String s) {
        this.time = Strings.toByteArray(s);
        try {
            this.getDate();
            return;
        }
        catch(ParseException parseException0) {
            throw new IllegalArgumentException("invalid date string: " + parseException0.getMessage());
        }
    }

    public ASN1GeneralizedTime(Date date0) {
    }

    public ASN1GeneralizedTime(Date date0, Locale locale0) {
    }

    ASN1GeneralizedTime(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive0) {
    }

    private String calculateGMTOffset() {
    }

    private String convert(int v) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    int encodedLength() {
    }

    public Date getDate() throws ParseException {
    }

    public static ASN1GeneralizedTime getInstance(Object object0) {
    }

    public static ASN1GeneralizedTime getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public String getTime() {
    }

    public String getTimeString() {
    }

    private boolean hasFractionalSeconds() {
        for(int v = 0; true; ++v) {
            byte[] arr_b = this.time;
            if(v == arr_b.length) {
                return false;
            }
            if(arr_b[v] == 46 && v == 14) {
                return true;
            }
        }
        return false;
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    public int hashCode() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Primitive
    boolean isConstructed() {
    }
}

