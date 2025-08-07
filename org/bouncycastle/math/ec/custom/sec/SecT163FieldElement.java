package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.raw.Nat192;
import org.bouncycastle.util.Arrays;

public class SecT163FieldElement extends ECFieldElement {
    protected long[] x;

    public SecT163FieldElement() {
    }

    public SecT163FieldElement(BigInteger bigInteger0) {
    }

    protected SecT163FieldElement(long[] arr_v) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement0) {
        long[] arr_v = Nat192.create64();
        SecT163Field.add(this.x, ((SecT163FieldElement)eCFieldElement0).x, arr_v);
        return new SecT163FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement addOne() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return (object0 instanceof SecT163FieldElement) ? Nat192.eq64(this.x, ((SecT163FieldElement)object0).x) : false;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public String getFieldName() {
        return "SecT163Field";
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
    }

    public int getRepresentation() {
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.x, 0, 3) ^ 0x27FB3;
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
        long[] arr_v = Nat192.create64();
        SecT163Field.multiply(this.x, ((SecT163FieldElement)eCFieldElement0).x, arr_v);
        return new SecT163FieldElement(arr_v);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
        return this.multiplyPlusProduct(eCFieldElement0, eCFieldElement1, eCFieldElement2);
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2) {
        long[] arr_v = this.x;
        long[] arr_v1 = ((SecT163FieldElement)eCFieldElement0).x;
        long[] arr_v2 = ((SecT163FieldElement)eCFieldElement1).x;
        long[] arr_v3 = ((SecT163FieldElement)eCFieldElement2).x;
        long[] arr_v4 = Nat192.createExt64();
        SecT163Field.multiplyAddToExt(arr_v, arr_v1, arr_v4);
        SecT163Field.multiplyAddToExt(arr_v2, arr_v3, arr_v4);
        long[] arr_v5 = Nat192.create64();
        SecT163Field.reduce(arr_v4, arr_v5);
        return new SecT163FieldElement(arr_v5);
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
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        long[] arr_v = this.x;
        long[] arr_v1 = ((SecT163FieldElement)eCFieldElement0).x;
        long[] arr_v2 = ((SecT163FieldElement)eCFieldElement1).x;
        long[] arr_v3 = Nat192.createExt64();
        SecT163Field.squareAddToExt(arr_v, arr_v3);
        SecT163Field.multiplyAddToExt(arr_v1, arr_v2, arr_v3);
        long[] arr_v4 = Nat192.create64();
        SecT163Field.reduce(arr_v3, arr_v4);
        return new SecT163FieldElement(arr_v4);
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
    }
}

