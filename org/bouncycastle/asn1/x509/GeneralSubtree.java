package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class GeneralSubtree extends ASN1Object {
    private static final BigInteger ZERO;
    private GeneralName base;
    private ASN1Integer maximum;
    private ASN1Integer minimum;

    static {
    }

    private GeneralSubtree(ASN1Sequence aSN1Sequence0) {
    }

    public GeneralSubtree(GeneralName generalName0) {
    }

    public GeneralSubtree(GeneralName generalName0, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public GeneralName getBase() {
    }

    public static GeneralSubtree getInstance(Object object0) {
    }

    public static GeneralSubtree getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public BigInteger getMaximum() {
    }

    public BigInteger getMinimum() {
        return this.minimum == null ? GeneralSubtree.ZERO : this.minimum.getValue();
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

