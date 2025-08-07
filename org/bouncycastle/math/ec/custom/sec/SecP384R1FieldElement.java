package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.raw.Nat;

public class SecP384R1FieldElement extends ECFieldElement {
    public static final BigInteger Q;
    protected int[] x;

    static {
    }

    public SecP384R1FieldElement() {
    }

    public SecP384R1FieldElement(BigInteger bigInteger0) {
    }

    protected SecP384R1FieldElement(int[] arr_v) {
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
        if(!Nat.isZero(12, arr_v) && !Nat.isOne(12, arr_v)) {
            int[] arr_v1 = Nat.create(12);
            int[] arr_v2 = Nat.create(12);
            int[] arr_v3 = Nat.create(12);
            int[] arr_v4 = Nat.create(12);
            SecP384R1Field.square(arr_v, arr_v1);
            SecP384R1Field.multiply(arr_v1, arr_v, arr_v1);
            SecP384R1Field.squareN(arr_v1, 2, arr_v2);
            SecP384R1Field.multiply(arr_v2, arr_v1, arr_v2);
            SecP384R1Field.square(arr_v2, arr_v2);
            SecP384R1Field.multiply(arr_v2, arr_v, arr_v2);
            SecP384R1Field.squareN(arr_v2, 5, arr_v3);
            SecP384R1Field.multiply(arr_v3, arr_v2, arr_v3);
            SecP384R1Field.squareN(arr_v3, 5, arr_v4);
            SecP384R1Field.multiply(arr_v4, arr_v2, arr_v4);
            SecP384R1Field.squareN(arr_v4, 15, arr_v2);
            SecP384R1Field.multiply(arr_v2, arr_v4, arr_v2);
            SecP384R1Field.squareN(arr_v2, 2, arr_v3);
            SecP384R1Field.multiply(arr_v1, arr_v3, arr_v1);
            SecP384R1Field.squareN(arr_v3, 28, arr_v3);
            SecP384R1Field.multiply(arr_v2, arr_v3, arr_v2);
            SecP384R1Field.squareN(arr_v2, 60, arr_v3);
            SecP384R1Field.multiply(arr_v3, arr_v2, arr_v3);
            SecP384R1Field.squareN(arr_v3, 120, arr_v2);
            SecP384R1Field.multiply(arr_v2, arr_v3, arr_v2);
            SecP384R1Field.squareN(arr_v2, 15, arr_v2);
            SecP384R1Field.multiply(arr_v2, arr_v4, arr_v2);
            SecP384R1Field.squareN(arr_v2, 33, arr_v2);
            SecP384R1Field.multiply(arr_v2, arr_v1, arr_v2);
            SecP384R1Field.squareN(arr_v2, 0x40, arr_v2);
            SecP384R1Field.multiply(arr_v2, arr_v, arr_v2);
            SecP384R1Field.squareN(arr_v2, 30, arr_v1);
            SecP384R1Field.square(arr_v1, arr_v2);
            return Nat.eq(12, arr_v, arr_v2) ? new SecP384R1FieldElement(arr_v1) : null;
        }
        return this;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement square() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement0) {
        int[] arr_v = Nat.create(12);
        SecP384R1Field.subtract(this.x, ((SecP384R1FieldElement)eCFieldElement0).x, arr_v);
        return new SecP384R1FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean testBitZero() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public BigInteger toBigInteger() {
    }
}

