package org.bouncycastle.asn1.cmc;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class BodyPartID extends ASN1Object {
    public static final long bodyIdMax;
    private final long id;

    public BodyPartID(long v) {
        if(v >= 0L && v <= 0xFFFFFFFFL) {
            this.id = v;
            return;
        }
        throw new IllegalArgumentException("id out of range");
    }

    private BodyPartID(ASN1Integer aSN1Integer0) {
    }

    private static long convert(BigInteger bigInteger0) {
    }

    public long getID() {
    }

    public static BodyPartID getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

