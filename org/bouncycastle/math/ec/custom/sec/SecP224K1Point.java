package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractFp;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.raw.Nat224;
import org.bouncycastle.math.raw.Nat;

public class SecP224K1Point extends AbstractFp {
    public SecP224K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecP224K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    SecP224K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint add(ECPoint eCPoint0) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint detach() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint negate() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint threeTimes() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twice() {
        if(this.isInfinity()) {
            return this;
        }
        ECCurve eCCurve0 = this.getCurve();
        SecP224K1FieldElement secP224K1FieldElement0 = (SecP224K1FieldElement)this.y;
        if(secP224K1FieldElement0.isZero()) {
            return eCCurve0.getInfinity();
        }
        SecP224K1FieldElement secP224K1FieldElement1 = (SecP224K1FieldElement)this.x;
        SecP224K1FieldElement secP224K1FieldElement2 = (SecP224K1FieldElement)this.zs[0];
        int[] arr_v = Nat224.create();
        SecP224K1Field.square(secP224K1FieldElement0.x, arr_v);
        int[] arr_v1 = Nat224.create();
        SecP224K1Field.square(arr_v, arr_v1);
        int[] arr_v2 = Nat224.create();
        SecP224K1Field.square(secP224K1FieldElement1.x, arr_v2);
        SecP224K1Field.reduce32(Nat224.addBothTo(arr_v2, arr_v2, arr_v2), arr_v2);
        SecP224K1Field.multiply(arr_v, secP224K1FieldElement1.x, arr_v);
        SecP224K1Field.reduce32(Nat.shiftUpBits(7, arr_v, 2, 0), arr_v);
        int[] arr_v3 = Nat224.create();
        SecP224K1Field.reduce32(Nat.shiftUpBits(7, arr_v1, 3, 0, arr_v3), arr_v3);
        SecP224K1FieldElement secP224K1FieldElement3 = new SecP224K1FieldElement(arr_v1);
        SecP224K1Field.square(arr_v2, secP224K1FieldElement3.x);
        SecP224K1Field.subtract(secP224K1FieldElement3.x, arr_v, secP224K1FieldElement3.x);
        SecP224K1Field.subtract(secP224K1FieldElement3.x, arr_v, secP224K1FieldElement3.x);
        SecP224K1FieldElement secP224K1FieldElement4 = new SecP224K1FieldElement(arr_v);
        SecP224K1Field.subtract(arr_v, secP224K1FieldElement3.x, secP224K1FieldElement4.x);
        SecP224K1Field.multiply(secP224K1FieldElement4.x, arr_v2, secP224K1FieldElement4.x);
        SecP224K1Field.subtract(secP224K1FieldElement4.x, arr_v3, secP224K1FieldElement4.x);
        SecP224K1FieldElement secP224K1FieldElement5 = new SecP224K1FieldElement(arr_v2);
        SecP224K1Field.twice(secP224K1FieldElement0.x, secP224K1FieldElement5.x);
        if(!secP224K1FieldElement2.isOne()) {
            SecP224K1Field.multiply(secP224K1FieldElement5.x, secP224K1FieldElement2.x, secP224K1FieldElement5.x);
        }
        return new SecP224K1Point(eCCurve0, secP224K1FieldElement3, secP224K1FieldElement4, new ECFieldElement[]{secP224K1FieldElement5}, this.withCompression);
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twicePlus(ECPoint eCPoint0) {
    }
}

