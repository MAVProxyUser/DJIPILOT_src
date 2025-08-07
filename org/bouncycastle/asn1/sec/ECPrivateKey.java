package org.bouncycastle.asn1.sec;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.util.BigIntegers;

public class ECPrivateKey extends ASN1Object {
    private ASN1Sequence seq;

    public ECPrivateKey(int v, BigInteger bigInteger0) {
        byte[] arr_b = BigIntegers.asUnsignedByteArray((v + 7) / 8, bigInteger0);
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(new ASN1Integer(1L));
        aSN1EncodableVector0.add(new DEROctetString(arr_b));
        this.seq = new DERSequence(aSN1EncodableVector0);
    }

    public ECPrivateKey(int v, BigInteger bigInteger0, ASN1Encodable aSN1Encodable0) {
        this(v, bigInteger0, null, aSN1Encodable0);
    }

    public ECPrivateKey(int v, BigInteger bigInteger0, DERBitString dERBitString0, ASN1Encodable aSN1Encodable0) {
    }

    public ECPrivateKey(BigInteger bigInteger0) {
        this(bigInteger0.bitLength(), bigInteger0);
    }

    public ECPrivateKey(BigInteger bigInteger0, ASN1Encodable aSN1Encodable0) {
    }

    public ECPrivateKey(BigInteger bigInteger0, DERBitString dERBitString0, ASN1Encodable aSN1Encodable0) {
    }

    private ECPrivateKey(ASN1Sequence aSN1Sequence0) {
    }

    public static ECPrivateKey getInstance(Object object0) {
        if((object0 instanceof ECPrivateKey)) {
            return (ECPrivateKey)object0;
        }
        return object0 == null ? null : new ECPrivateKey(ASN1Sequence.getInstance(object0));
    }

    public BigInteger getKey() {
    }

    private ASN1Primitive getObjectInTag(int v) {
    }

    public ASN1Primitive getParameters() {
    }

    public DERBitString getPublicKey() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

