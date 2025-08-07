package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.raw.Nat192;

public class SecP192K1FieldElement extends ECFieldElement {
    public static final BigInteger Q;
    protected int[] x;

    static {
        SecP192K1FieldElement.Q = SecP192K1Curve.q;
    }

    public SecP192K1FieldElement() {
    }

    public SecP192K1FieldElement(BigInteger bigInteger0) {
    }

    protected SecP192K1FieldElement(int[] arr_v) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement addOne() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public String getFieldName() {
        return "SecP192K1Field";
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public int getFieldSize() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement invert() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean isOne() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean isZero() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement negate() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement sqrt() {
        int[] arr_v = this.x;
        if(!Nat192.isZero(arr_v) && !Nat192.isOne(arr_v)) {
            int[] arr_v1 = Nat192.create();
            SecP192K1Field.square(arr_v, arr_v1);
            SecP192K1Field.multiply(arr_v1, arr_v, arr_v1);
            int[] arr_v2 = Nat192.create();
            SecP192K1Field.square(arr_v1, arr_v2);
            SecP192K1Field.multiply(arr_v2, arr_v, arr_v2);
            int[] arr_v3 = Nat192.create();
            SecP192K1Field.squareN(arr_v2, 3, arr_v3);
            SecP192K1Field.multiply(arr_v3, arr_v2, arr_v3);
            SecP192K1Field.squareN(arr_v3, 2, arr_v3);
            SecP192K1Field.multiply(arr_v3, arr_v1, arr_v3);
            SecP192K1Field.squareN(arr_v3, 8, arr_v1);
            SecP192K1Field.multiply(arr_v1, arr_v3, arr_v1);
            SecP192K1Field.squareN(arr_v1, 3, arr_v3);
            SecP192K1Field.multiply(arr_v3, arr_v2, arr_v3);
            int[] arr_v4 = Nat192.create();
            SecP192K1Field.squareN(arr_v3, 16, arr_v4);
            SecP192K1Field.multiply(arr_v4, arr_v1, arr_v4);
            SecP192K1Field.squareN(arr_v4, 35, arr_v1);
            SecP192K1Field.multiply(arr_v1, arr_v4, arr_v1);
            SecP192K1Field.squareN(arr_v1, 70, arr_v4);
            SecP192K1Field.multiply(arr_v4, arr_v1, arr_v4);
            SecP192K1Field.squareN(arr_v4, 19, arr_v1);
            SecP192K1Field.multiply(arr_v1, arr_v3, arr_v1);
            SecP192K1Field.squareN(arr_v1, 20, arr_v1);
            SecP192K1Field.multiply(arr_v1, arr_v3, arr_v1);
            SecP192K1Field.squareN(arr_v1, 4, arr_v1);
            SecP192K1Field.multiply(arr_v1, arr_v2, arr_v1);
            SecP192K1Field.squareN(arr_v1, 6, arr_v1);
            SecP192K1Field.multiply(arr_v1, arr_v2, arr_v1);
            SecP192K1Field.square(arr_v1, arr_v1);
            SecP192K1Field.square(arr_v1, arr_v2);
            return Nat192.eq(arr_v, arr_v2) ? new SecP192K1FieldElement(arr_v1) : null;
        }
        return this;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement square() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean testBitZero() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public BigInteger toBigInteger() {
    }
}

