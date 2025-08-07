package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Null;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class X962Parameters extends ASN1Object implements ASN1Choice {
    private ASN1Primitive params;

    public X962Parameters(ASN1Null aSN1Null0) {
    }

    public X962Parameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public X962Parameters(ASN1Primitive aSN1Primitive0) {
    }

    public X962Parameters(X9ECParameters x9ECParameters0) {
    }

    public static X962Parameters getInstance(Object object0) {
    }

    public static X962Parameters getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
        return X962Parameters.getInstance(aSN1TaggedObject0.getObject());
    }

    public ASN1Primitive getParameters() {
    }

    public boolean isImplicitlyCA() {
    }

    public boolean isNamedCurve() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.params;
    }
}

