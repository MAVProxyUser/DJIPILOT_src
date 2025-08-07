package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class DHDomainParameters extends ASN1Object {
    private ASN1Integer g;
    private ASN1Integer j;
    private ASN1Integer p;
    private ASN1Integer q;
    private DHValidationParms validationParms;

    public DHDomainParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, DHValidationParms dHValidationParms0) {
    }

    public DHDomainParameters(ASN1Integer aSN1Integer0, ASN1Integer aSN1Integer1, ASN1Integer aSN1Integer2, ASN1Integer aSN1Integer3, DHValidationParms dHValidationParms0) {
    }

    private DHDomainParameters(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Integer getG() {
    }

    public static DHDomainParameters getInstance(Object object0) {
    }

    public static DHDomainParameters getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return DHDomainParameters.getInstance(ASN1Sequence.getInstance(aSN1TaggedObject0, z));
    }

    public ASN1Integer getJ() {
        return this.j;
    }

    private static ASN1Encodable getNext(Enumeration enumeration0) {
    }

    public ASN1Integer getP() {
    }

    public ASN1Integer getQ() {
    }

    public DHValidationParms getValidationParms() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

