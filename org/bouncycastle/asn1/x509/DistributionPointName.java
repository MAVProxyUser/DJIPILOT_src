package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERTaggedObject;

public class DistributionPointName extends ASN1Object implements ASN1Choice {
    public static final int FULL_NAME;
    public static final int NAME_RELATIVE_TO_CRL_ISSUER;
    ASN1Encodable name;
    int type;

    public DistributionPointName(int v, ASN1Encodable aSN1Encodable0) {
    }

    public DistributionPointName(ASN1TaggedObject aSN1TaggedObject0) {
    }

    public DistributionPointName(GeneralNames generalNames0) {
        this(0, generalNames0);
    }

    private void appendObject(StringBuffer stringBuffer0, String s, String s1, String s2) {
        stringBuffer0.append("    ");
        stringBuffer0.append(s1);
        stringBuffer0.append(":");
        stringBuffer0.append(s);
        stringBuffer0.append("    ");
        stringBuffer0.append("    ");
        stringBuffer0.append(s2);
        stringBuffer0.append(s);
    }

    public static DistributionPointName getInstance(Object object0) {
    }

    public static DistributionPointName getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1Encodable getName() {
    }

    public int getType() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return new DERTaggedObject(false, this.type, this.name);
    }

    @Override
    public String toString() {
    }
}

