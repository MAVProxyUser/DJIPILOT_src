package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class DomainParameters extends ASN1Object {
    private final ASN1Integer g;
    private final ASN1Integer j;
    private final ASN1Integer p;
    private final ASN1Integer q;
    private final ValidationParams validationParams;

    public DomainParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, ValidationParams validationParams0) {
    }

    private DomainParameters(ASN1Sequence aSN1Sequence0) {
    }

    public BigInteger getG() {
    }

    public static DomainParameters getInstance(Object object0) {
    }

    public static DomainParameters getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public BigInteger getJ() {
    }

    private static ASN1Encodable getNext(Enumeration enumeration0) {
        return enumeration0.hasMoreElements() ? ((ASN1Encodable)enumeration0.nextElement()) : null;
    }

    public BigInteger getP() {
    }

    public BigInteger getQ() {
    }

    public ValidationParams getValidationParams() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

