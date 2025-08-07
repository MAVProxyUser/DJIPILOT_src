package org.bouncycastle.asn1.x509.qualified;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERPrintableString;

public class Iso4217CurrencyCode extends ASN1Object implements ASN1Choice {
    final int ALPHABETIC_MAXSIZE;
    final int NUMERIC_MAXSIZE;
    final int NUMERIC_MINSIZE;
    int numeric;
    ASN1Encodable obj;

    public Iso4217CurrencyCode(int v) {
    }

    public Iso4217CurrencyCode(String s) {
        this.ALPHABETIC_MAXSIZE = 3;
        this.NUMERIC_MINSIZE = 1;
        this.NUMERIC_MAXSIZE = 999;
        if(s.length() <= 3) {
            this.obj = new DERPrintableString(s);
            return;
        }
        throw new IllegalArgumentException("wrong size in alphabetic code : max size is 3");
    }

    public String getAlphabetic() {
    }

    public static Iso4217CurrencyCode getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof Iso4217CurrencyCode)) {
            if((object0 instanceof ASN1Integer)) {
                return new Iso4217CurrencyCode(ASN1Integer.getInstance(object0).getValue().intValue());
            }
            if((object0 instanceof DERPrintableString)) {
                return new Iso4217CurrencyCode(DERPrintableString.getInstance(object0).getString());
            }
            throw new IllegalArgumentException("unknown object in getInstance");
        }
        return (Iso4217CurrencyCode)object0;
    }

    public int getNumeric() {
    }

    public boolean isAlphabetic() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

