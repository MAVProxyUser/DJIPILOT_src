package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class DHPublicKey extends ASN1Object {
    private ASN1Integer y;

    public DHPublicKey(BigInteger bigInteger0) {
    }

    private DHPublicKey(ASN1Integer aSN1Integer0) {
        if(aSN1Integer0 != null) {
            this.y = aSN1Integer0;
            return;
        }
        throw new IllegalArgumentException("\'y\' cannot be null");
    }

    public static DHPublicKey getInstance(Object object0) {
    }

    public static DHPublicKey getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public BigInteger getY() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

