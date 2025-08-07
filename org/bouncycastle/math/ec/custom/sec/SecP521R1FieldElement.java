package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.raw.Mod;
import org.bouncycastle.math.raw.Nat;

public class SecP521R1FieldElement extends ECFieldElement {
    public static final BigInteger Q;
    protected int[] x;

    static {
        SecP521R1FieldElement.Q = SecP521R1Curve.q;
    }

    public SecP521R1FieldElement() {
        this.x = Nat.create(17);
    }

    public SecP521R1FieldElement(BigInteger bigInteger0) {
    }

    protected SecP521R1FieldElement(int[] arr_v) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement addOne() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement0) {
        int[] arr_v = Nat.create(17);
        Mod.invert(SecP521R1Field.P, ((SecP521R1FieldElement)eCFieldElement0).x, arr_v);
        SecP521R1Field.multiply(arr_v, this.x, arr_v);
        return new SecP521R1FieldElement(arr_v);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public String getFieldName() {
        return "SecP521R1Field";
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
        int[] arr_v = Nat.create(17);
        SecP521R1Field.multiply(this.x, ((SecP521R1FieldElement)eCFieldElement0).x, arr_v);
        return new SecP521R1FieldElement(arr_v);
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
    public ECFieldElement subtract(ECFieldElement eCFieldElement0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean testBitZero() {
        return Nat.getBit(this.x, 0) == 1;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public BigInteger toBigInteger() {
    }
}

