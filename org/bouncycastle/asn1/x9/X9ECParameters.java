package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;

public class X9ECParameters extends ASN1Object implements X9ObjectIdentifiers {
    private static final BigInteger ONE;
    private ECCurve curve;
    private X9FieldID fieldID;
    private X9ECPoint g;
    private BigInteger h;
    private BigInteger n;
    private byte[] seed;

    static {
    }

    private X9ECParameters(ASN1Sequence aSN1Sequence0) {
    }

    public X9ECParameters(ECCurve eCCurve0, X9ECPoint x9ECPoint0, BigInteger bigInteger0, BigInteger bigInteger1) {
        this(eCCurve0, x9ECPoint0, bigInteger0, bigInteger1, null);
    }

    public X9ECParameters(ECCurve eCCurve0, X9ECPoint x9ECPoint0, BigInteger bigInteger0, BigInteger bigInteger1, byte[] arr_b) {
    }

    public X9ECParameters(ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0) {
    }

    public X9ECParameters(ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public X9ECParameters(ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1, byte[] arr_b) {
    }

    public X9ECPoint getBaseEntry() {
    }

    public ECCurve getCurve() {
        return this.curve;
    }

    public X9Curve getCurveEntry() {
    }

    public X9FieldID getFieldIDEntry() {
    }

    public ECPoint getG() {
    }

    public BigInteger getH() {
        return this.h;
    }

    public static X9ECParameters getInstance(Object object0) {
    }

    public BigInteger getN() {
    }

    public byte[] getSeed() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

