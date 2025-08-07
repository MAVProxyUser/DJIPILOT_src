package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.math.ec.ECCurve;

public class X9Curve extends ASN1Object implements X9ObjectIdentifiers {
    private ECCurve curve;
    private ASN1ObjectIdentifier fieldIdentifier;
    private byte[] seed;

    public X9Curve(X9FieldID x9FieldID0, ASN1Sequence aSN1Sequence0) {
    }

    public X9Curve(ECCurve eCCurve0) {
    }

    public X9Curve(ECCurve eCCurve0, byte[] arr_b) {
    }

    public ECCurve getCurve() {
    }

    public byte[] getSeed() {
    }

    private void setFieldIdentifier() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        if(this.fieldIdentifier.equals(X9Curve.prime_field)) {
            aSN1EncodableVector0.add(new X9FieldElement(this.curve.getA()).toASN1Primitive());
            aSN1EncodableVector0.add(new X9FieldElement(this.curve.getB()).toASN1Primitive());
        }
        else if(this.fieldIdentifier.equals(X9Curve.characteristic_two_field)) {
            aSN1EncodableVector0.add(new X9FieldElement(this.curve.getA()).toASN1Primitive());
            aSN1EncodableVector0.add(new X9FieldElement(this.curve.getB()).toASN1Primitive());
        }
        byte[] arr_b = this.seed;
        if(arr_b != null) {
            aSN1EncodableVector0.add(new DERBitString(arr_b));
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

