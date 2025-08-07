package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class X9FieldID extends ASN1Object implements X9ObjectIdentifiers {
    private ASN1ObjectIdentifier id;
    private ASN1Primitive parameters;

    public X9FieldID(int v, int v1) {
    }

    public X9FieldID(int v, int v1, int v2, int v3) {
    }

    public X9FieldID(BigInteger bigInteger0) {
    }

    private X9FieldID(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1ObjectIdentifier getIdentifier() {
        return this.id;
    }

    public static X9FieldID getInstance(Object object0) {
        if((object0 instanceof X9FieldID)) {
            return (X9FieldID)object0;
        }
        return object0 == null ? null : new X9FieldID(ASN1Sequence.getInstance(object0));
    }

    public ASN1Primitive getParameters() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.id);
        aSN1EncodableVector0.add(this.parameters);
        return new DERSequence(aSN1EncodableVector0);
    }
}

