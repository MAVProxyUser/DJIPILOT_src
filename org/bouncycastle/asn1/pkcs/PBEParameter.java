package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class PBEParameter extends ASN1Object {
    ASN1Integer iterations;
    ASN1OctetString salt;

    private PBEParameter(ASN1Sequence aSN1Sequence0) {
    }

    public PBEParameter(byte[] arr_b, int v) {
    }

    public static PBEParameter getInstance(Object object0) {
        if((object0 instanceof PBEParameter)) {
            return (PBEParameter)object0;
        }
        return object0 == null ? null : new PBEParameter(ASN1Sequence.getInstance(object0));
    }

    public BigInteger getIterationCount() {
    }

    public byte[] getSalt() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.salt);
        aSN1EncodableVector0.add(this.iterations);
        return new DERSequence(aSN1EncodableVector0);
    }
}

