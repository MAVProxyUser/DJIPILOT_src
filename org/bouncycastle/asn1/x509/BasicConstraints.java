package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class BasicConstraints extends ASN1Object {
    ASN1Boolean cA;
    ASN1Integer pathLenConstraint;

    public BasicConstraints(int v) {
    }

    private BasicConstraints(ASN1Sequence aSN1Sequence0) {
    }

    public BasicConstraints(boolean z) {
    }

    public static BasicConstraints fromExtensions(Extensions extensions0) {
    }

    public static BasicConstraints getInstance(Object object0) {
    }

    public static BasicConstraints getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public BigInteger getPathLenConstraint() {
    }

    public boolean isCA() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        ASN1Boolean aSN1Boolean0 = this.cA;
        if(aSN1Boolean0 != null) {
            aSN1EncodableVector0.add(aSN1Boolean0);
        }
        ASN1Integer aSN1Integer0 = this.pathLenConstraint;
        if(aSN1Integer0 != null) {
            aSN1EncodableVector0.add(aSN1Integer0);
        }
        return new DERSequence(aSN1EncodableVector0);
    }

    @Override
    public String toString() {
    }
}

