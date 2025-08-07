package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.util.Arrays;

public class SecT233FieldElement extends ECFieldElement {
    protected long[] x;

    public SecT233FieldElement() {
    }

    public SecT233FieldElement(BigInteger bigInteger0) {
    }

    protected SecT233FieldElement(long[] arr_v) {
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
        return 2;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.x, 0, 4) ^ 2330074;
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

