package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.raw.Nat192;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.util.Arrays;

public class SecT131FieldElement extends ECFieldElement {
    protected long[] x;

    public SecT131FieldElement() {
    }

    public SecT131FieldElement(BigInteger bigInteger0) {
    }

    protected SecT131FieldElement(long[] arr_v) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement0) {
        long[] arr_v = Nat192.create64();
        SecT131Field.add(this.x, ((SecT131FieldElement)eCFieldElement0).x, arr_v);
        return new SecT131FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement addOne() {
        long[] arr_v = Nat192.create64();
        SecT131Field.addOne(this.x, arr_v);
        return new SecT131FieldElement(arr_v);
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

    public int getK1() {
    }

    public int getK2() {
    }

    public int getK3() {
    }

    public int getM() {
        return 0x83;
    }

    public int getRepresentation() {
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.x, 0, 3) ^ 0x202F8;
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
    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement negate() {
        return this;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement sqrt() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement square() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        long[] arr_v = this.x;
        long[] arr_v1 = ((SecT131FieldElement)eCFieldElement0).x;
        long[] arr_v2 = ((SecT131FieldElement)eCFieldElement1).x;
        long[] arr_v3 = Nat.create64(5);
        SecT131Field.squareAddToExt(arr_v, arr_v3);
        SecT131Field.multiplyAddToExt(arr_v1, arr_v2, arr_v3);
        long[] arr_v4 = Nat192.create64();
        SecT131Field.reduce(arr_v3, arr_v4);
        return new SecT131FieldElement(arr_v4);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement squarePow(int v) {
        if(v < 1) {
            return this;
        }
        long[] arr_v = Nat192.create64();
        SecT131Field.squareN(this.x, v, arr_v);
        return new SecT131FieldElement(arr_v);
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

