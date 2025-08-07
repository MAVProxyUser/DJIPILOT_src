package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.raw.Nat224;
import org.bouncycastle.util.Arrays;

public class SecP224R1FieldElement extends ECFieldElement {
    public static final BigInteger Q;
    protected int[] x;

    static {
    }

    public SecP224R1FieldElement() {
        this.x = Nat224.create();
    }

    public SecP224R1FieldElement(BigInteger bigInteger0) {
        if(bigInteger0 != null && bigInteger0.signum() >= 0 && bigInteger0.compareTo(SecP224R1FieldElement.Q) < 0) {
            this.x = SecP224R1Field.fromBigInteger(bigInteger0);
            return;
        }
        throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
    }

    protected SecP224R1FieldElement(int[] arr_v) {
    }

    private static void RM(int[] arr_v, int[] arr_v1, int[] arr_v2, int[] arr_v3, int[] arr_v4, int[] arr_v5, int[] arr_v6) {
        SecP224R1Field.multiply(arr_v4, arr_v2, arr_v6);
        SecP224R1Field.multiply(arr_v6, arr_v, arr_v6);
        SecP224R1Field.multiply(arr_v3, arr_v1, arr_v5);
        SecP224R1Field.add(arr_v5, arr_v6, arr_v5);
        SecP224R1Field.multiply(arr_v3, arr_v2, arr_v6);
        Nat224.copy(arr_v5, arr_v3);
        SecP224R1Field.multiply(arr_v4, arr_v1, arr_v4);
        SecP224R1Field.add(arr_v4, arr_v6, arr_v4);
        SecP224R1Field.square(arr_v4, arr_v5);
        SecP224R1Field.multiply(arr_v5, arr_v, arr_v5);
    }

    private static void RP(int[] arr_v, int[] arr_v1, int[] arr_v2, int[] arr_v3, int[] arr_v4) {
    }

    private static void RS(int[] arr_v, int[] arr_v1, int[] arr_v2, int[] arr_v3) {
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
        int v = Arrays.hashCode(this.x, 0, 7);
        return SecP224R1FieldElement.Q.hashCode() ^ v;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement invert() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean isOne() {
        return Nat224.isOne(this.x);
    }

    private static boolean isSquare(int[] arr_v) {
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
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement square() {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement0) {
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public boolean testBitZero() {
        return Nat224.getBit(this.x, 0) == 1;
    }

    @Override  // org.bouncycastle.math.ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat224.toBigInteger(this.x);
    }

    private static boolean trySqrt(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }
}

