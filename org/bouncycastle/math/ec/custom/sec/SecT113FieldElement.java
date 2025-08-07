package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.raw.Nat128;
import org.bouncycastle.util.Arrays;

public class SecT113FieldElement extends ECFieldElement {
    protected long[] x;

    public SecT113FieldElement() {
        this.x = Nat128.create64();
    }

    public SecT113FieldElement(BigInteger bigInteger0) {
    }

    protected SecT113FieldElement(long[] arr_v) {
        this.x = arr_v;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement0) {
        long[] arr_v = Nat128.create64();
        SecT113Field.add(this.x, ((SecT113FieldElement)eCFieldElement0).x, arr_v);
        return new SecT113FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement addOne() {
        long[] arr_v = Nat128.create64();
        SecT113Field.addOne(this.x, arr_v);
        return new SecT113FieldElement(arr_v);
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
        return 0x71;
    }

    public int getK1() {
    }

    public int getK2() {
        return 0;
    }

    public int getK3() {
    }

    public int getM() {
    }

    public int getRepresentation() {
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.x, 0, 2) ^ 113009;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement invert() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean isOne() {
        return Nat128.isOne64(this.x);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean isZero() {
        return Nat128.isZero64(this.x);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement0) {
        long[] arr_v = Nat128.create64();
        SecT113Field.multiply(this.x, ((SecT113FieldElement)eCFieldElement0).x, arr_v);
        return new SecT113FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement negate() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement sqrt() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement square() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        return this.squarePlusProduct(eCFieldElement0, eCFieldElement1);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement squarePow(int v) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean testBitZero() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat128.toBigInteger64(this.x);
    }
}

