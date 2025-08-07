package org.bouncycastle.asn1.isismtt.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERPrintableString;

public class MonetaryLimit extends ASN1Object {
    ASN1Integer amount;
    DERPrintableString currency;
    ASN1Integer exponent;

    public MonetaryLimit(String s, int v, int v1) {
        this.currency = new DERPrintableString(s, true);
        this.amount = new ASN1Integer(((long)v));
        this.exponent = new ASN1Integer(((long)v1));
    }

    private MonetaryLimit(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 3) {
            Enumeration enumeration0 = aSN1Sequence0.getObjects();
            this.currency = DERPrintableString.getInstance(enumeration0.nextElement());
            this.amount = ASN1Integer.getInstance(enumeration0.nextElement());
            this.exponent = ASN1Integer.getInstance(enumeration0.nextElement());
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public BigInteger getAmount() {
    }

    public String getCurrency() {
    }

    public BigInteger getExponent() {
    }

    public static MonetaryLimit getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

