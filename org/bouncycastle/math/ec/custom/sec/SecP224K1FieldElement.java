package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.raw.Mod;
import org.bouncycastle.math.raw.Nat224;
import org.bouncycastle.util.Arrays;

public class SecP224K1FieldElement extends ECFieldElement {
    private static final int[] PRECOMP_POW2;
    public static final BigInteger Q;
    protected int[] x;

    static {
        SecP224K1FieldElement.Q = SecP224K1Curve.q;
        SecP224K1FieldElement.PRECOMP_POW2 = new int[]{0x33BFD202, 0xDCFAD133, 0x2287624A, -1014948952, -1470801668, 0x1EAEF5D7, 0x8EDF154C};
    }

    public SecP224K1FieldElement() {
        this.x = Nat224.create();
    }

    public SecP224K1FieldElement(BigInteger bigInteger0) {
        if(bigInteger0 != null && bigInteger0.signum() >= 0 && bigInteger0.compareTo(SecP224K1FieldElement.Q) < 0) {
            this.x = SecP224K1Field.fromBigInteger(bigInteger0);
            return;
        }
        throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
    }

    protected SecP224K1FieldElement(int[] arr_v) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement addOne() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement0) {
        int[] arr_v = Nat224.create();
        Mod.invert(SecP224K1Field.P, ((SecP224K1FieldElement)eCFieldElement0).x, arr_v);
        SecP224K1Field.multiply(arr_v, this.x, arr_v);
        return new SecP224K1FieldElement(arr_v);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public String getFieldName() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public int getFieldSize() {
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.x, 0, 7);
        return SecP224K1FieldElement.Q.hashCode() ^ v;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement invert() {
        int[] arr_v = Nat224.create();
        Mod.invert(SecP224K1Field.P, this.x, arr_v);
        return new SecP224K1FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean isOne() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean isZero() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement0) {
        int[] arr_v = Nat224.create();
        SecP224K1Field.multiply(this.x, ((SecP224K1FieldElement)eCFieldElement0).x, arr_v);
        return new SecP224K1FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement negate() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement sqrt() {
        int[] arr_v = this.x;
        if(!Nat224.isZero(arr_v) && !Nat224.isOne(arr_v)) {
            int[] arr_v1 = Nat224.create();
            SecP224K1Field.square(arr_v, arr_v1);
            SecP224K1Field.multiply(arr_v1, arr_v, arr_v1);
            SecP224K1Field.square(arr_v1, arr_v1);
            SecP224K1Field.multiply(arr_v1, arr_v, arr_v1);
            int[] arr_v2 = Nat224.create();
            SecP224K1Field.square(arr_v1, arr_v2);
            SecP224K1Field.multiply(arr_v2, arr_v, arr_v2);
            int[] arr_v3 = Nat224.create();
            SecP224K1Field.squareN(arr_v2, 4, arr_v3);
            SecP224K1Field.multiply(arr_v3, arr_v2, arr_v3);
            int[] arr_v4 = Nat224.create();
            SecP224K1Field.squareN(arr_v3, 3, arr_v4);
            SecP224K1Field.multiply(arr_v4, arr_v1, arr_v4);
            SecP224K1Field.squareN(arr_v4, 8, arr_v4);
            SecP224K1Field.multiply(arr_v4, arr_v3, arr_v4);
            SecP224K1Field.squareN(arr_v4, 4, arr_v3);
            SecP224K1Field.multiply(arr_v3, arr_v2, arr_v3);
            SecP224K1Field.squareN(arr_v3, 19, arr_v2);
            SecP224K1Field.multiply(arr_v2, arr_v4, arr_v2);
            int[] arr_v5 = Nat224.create();
            SecP224K1Field.squareN(arr_v2, 42, arr_v5);
            SecP224K1Field.multiply(arr_v5, arr_v2, arr_v5);
            SecP224K1Field.squareN(arr_v5, 23, arr_v2);
            SecP224K1Field.multiply(arr_v2, arr_v3, arr_v2);
            SecP224K1Field.squareN(arr_v2, 84, arr_v3);
            SecP224K1Field.multiply(arr_v3, arr_v5, arr_v3);
            SecP224K1Field.squareN(arr_v3, 20, arr_v3);
            SecP224K1Field.multiply(arr_v3, arr_v4, arr_v3);
            SecP224K1Field.squareN(arr_v3, 3, arr_v3);
            SecP224K1Field.multiply(arr_v3, arr_v, arr_v3);
            SecP224K1Field.squareN(arr_v3, 2, arr_v3);
            SecP224K1Field.multiply(arr_v3, arr_v, arr_v3);
            SecP224K1Field.squareN(arr_v3, 4, arr_v3);
            SecP224K1Field.multiply(arr_v3, arr_v1, arr_v3);
            SecP224K1Field.square(arr_v3, arr_v3);
            SecP224K1Field.square(arr_v3, arr_v5);
            if(Nat224.eq(arr_v, arr_v5)) {
                return new SecP224K1FieldElement(arr_v3);
            }
            SecP224K1Field.multiply(arr_v3, SecP224K1FieldElement.PRECOMP_POW2, arr_v3);
            SecP224K1Field.square(arr_v3, arr_v5);
            return Nat224.eq(arr_v, arr_v5) ? new SecP224K1FieldElement(arr_v3) : null;
        }
        return this;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement square() {
        int[] arr_v = Nat224.create();
        SecP224K1Field.square(this.x, arr_v);
        return new SecP224K1FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement0) {
        int[] arr_v = Nat224.create();
        SecP224K1Field.subtract(this.x, ((SecP224K1FieldElement)eCFieldElement0).x, arr_v);
        return new SecP224K1FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean testBitZero() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat224.toBigInteger(this.x);
    }
}

