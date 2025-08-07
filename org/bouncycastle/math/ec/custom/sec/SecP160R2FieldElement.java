package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.raw.Nat160;

public class SecP160R2FieldElement extends ECFieldElement {
    public static final BigInteger Q;
    protected int[] x;

    static {
    }

    public SecP160R2FieldElement() {
    }

    public SecP160R2FieldElement(BigInteger bigInteger0) {
        if(bigInteger0 != null && bigInteger0.signum() >= 0 && bigInteger0.compareTo(SecP160R2FieldElement.Q) < 0) {
            this.x = SecP160R2Field.fromBigInteger(bigInteger0);
            return;
        }
        throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
    }

    protected SecP160R2FieldElement(int[] arr_v) {
        this.x = arr_v;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement0) {
        int[] arr_v = Nat160.create();
        SecP160R2Field.add(this.x, ((SecP160R2FieldElement)eCFieldElement0).x, arr_v);
        return new SecP160R2FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement addOne() {
        int[] arr_v = Nat160.create();
        SecP160R2Field.addOne(this.x, arr_v);
        return new SecP160R2FieldElement(arr_v);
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
        return SecP160R2FieldElement.Q.bitLength();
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
        return Nat160.isZero(this.x);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement0) {
        int[] arr_v = Nat160.create();
        SecP160R2Field.multiply(this.x, ((SecP160R2FieldElement)eCFieldElement0).x, arr_v);
        return new SecP160R2FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement negate() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement sqrt() {
        int[] arr_v = this.x;
        if(!Nat160.isZero(arr_v) && !Nat160.isOne(arr_v)) {
            int[] arr_v1 = Nat160.create();
            SecP160R2Field.square(arr_v, arr_v1);
            SecP160R2Field.multiply(arr_v1, arr_v, arr_v1);
            int[] arr_v2 = Nat160.create();
            SecP160R2Field.square(arr_v1, arr_v2);
            SecP160R2Field.multiply(arr_v2, arr_v, arr_v2);
            int[] arr_v3 = Nat160.create();
            SecP160R2Field.square(arr_v2, arr_v3);
            SecP160R2Field.multiply(arr_v3, arr_v, arr_v3);
            int[] arr_v4 = Nat160.create();
            SecP160R2Field.squareN(arr_v3, 3, arr_v4);
            SecP160R2Field.multiply(arr_v4, arr_v2, arr_v4);
            SecP160R2Field.squareN(arr_v4, 7, arr_v3);
            SecP160R2Field.multiply(arr_v3, arr_v4, arr_v3);
            SecP160R2Field.squareN(arr_v3, 3, arr_v4);
            SecP160R2Field.multiply(arr_v4, arr_v2, arr_v4);
            int[] arr_v5 = Nat160.create();
            SecP160R2Field.squareN(arr_v4, 14, arr_v5);
            SecP160R2Field.multiply(arr_v5, arr_v3, arr_v5);
            SecP160R2Field.squareN(arr_v5, 0x1F, arr_v3);
            SecP160R2Field.multiply(arr_v3, arr_v5, arr_v3);
            SecP160R2Field.squareN(arr_v3, 62, arr_v5);
            SecP160R2Field.multiply(arr_v5, arr_v3, arr_v5);
            SecP160R2Field.squareN(arr_v5, 3, arr_v3);
            SecP160R2Field.multiply(arr_v3, arr_v2, arr_v3);
            SecP160R2Field.squareN(arr_v3, 18, arr_v3);
            SecP160R2Field.multiply(arr_v3, arr_v4, arr_v3);
            SecP160R2Field.squareN(arr_v3, 2, arr_v3);
            SecP160R2Field.multiply(arr_v3, arr_v, arr_v3);
            SecP160R2Field.squareN(arr_v3, 3, arr_v3);
            SecP160R2Field.multiply(arr_v3, arr_v1, arr_v3);
            SecP160R2Field.squareN(arr_v3, 6, arr_v3);
            SecP160R2Field.multiply(arr_v3, arr_v2, arr_v3);
            SecP160R2Field.squareN(arr_v3, 2, arr_v3);
            SecP160R2Field.multiply(arr_v3, arr_v, arr_v3);
            SecP160R2Field.square(arr_v3, arr_v1);
            return Nat160.eq(arr_v, arr_v1) ? new SecP160R2FieldElement(arr_v3) : null;
        }
        return this;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement square() {
        int[] arr_v = Nat160.create();
        SecP160R2Field.square(this.x, arr_v);
        return new SecP160R2FieldElement(arr_v);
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

