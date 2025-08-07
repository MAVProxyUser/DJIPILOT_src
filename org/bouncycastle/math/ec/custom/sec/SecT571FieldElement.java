package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.raw.Nat576;
import org.bouncycastle.util.Arrays;

public class SecT571FieldElement extends ECFieldElement {
    protected long[] x;

    public SecT571FieldElement() {
        this.x = Nat576.create64();
    }

    public SecT571FieldElement(BigInteger bigInteger0) {
    }

    protected SecT571FieldElement(long[] arr_v) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement addOne() {
        long[] arr_v = Nat576.create64();
        SecT571Field.addOne(this.x, arr_v);
        return new SecT571FieldElement(arr_v);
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
        return 2;
    }

    public int getK2() {
    }

    public int getK3() {
    }

    public int getM() {
    }

    public int getRepresentation() {
        return 3;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.x, 0, 9) ^ 5711052;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement invert() {
        long[] arr_v = Nat576.create64();
        SecT571Field.invert(this.x, arr_v);
        return new SecT571FieldElement(arr_v);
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
        long[] arr_v = this.x;
        long[] arr_v1 = ((SecT571FieldElement)eCFieldElement0).x;
        long[] arr_v2 = ((SecT571FieldElement)eCFieldElement1).x;
        long[] arr_v3 = ((SecT571FieldElement)eCFieldElement2).x;
        long[] arr_v4 = Nat576.createExt64();
        SecT571Field.multiplyAddToExt(arr_v, arr_v1, arr_v4);
        SecT571Field.multiplyAddToExt(arr_v2, arr_v3, arr_v4);
        long[] arr_v5 = Nat576.create64();
        SecT571Field.reduce(arr_v4, arr_v5);
        return new SecT571FieldElement(arr_v5);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement negate() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement sqrt() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement square() {
        long[] arr_v = Nat576.create64();
        SecT571Field.square(this.x, arr_v);
        return new SecT571FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement squarePow(int v) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement0) {
        return this.add(eCFieldElement0);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean testBitZero() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public BigInteger toBigInteger() {
    }
}

