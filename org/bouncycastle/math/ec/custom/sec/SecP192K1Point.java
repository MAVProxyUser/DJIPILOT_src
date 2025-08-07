package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractFp;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.raw.Nat192;
import org.bouncycastle.math.raw.Nat;

public class SecP192K1Point extends AbstractFp {
    public SecP192K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecP192K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
        super(eCCurve0, eCFieldElement0, eCFieldElement1);
        if((eCFieldElement0 == null ? 1 : 0) == (eCFieldElement1 == null ? 1 : 0)) {
            this.withCompression = z;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    SecP192K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint add(ECPoint eCPoint0) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint detach() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint negate() {
        return this.isInfinity() ? this : new SecP192K1Point(this.curve, this.x, this.y.negate(), this.zs, this.withCompression);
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
        SecP192K1FieldElement secP192K1FieldElement0 = (SecP192K1FieldElement)this.y;
        if(secP192K1FieldElement0.isZero()) {
            return eCCurve0.getInfinity();
        }
        SecP192K1FieldElement secP192K1FieldElement1 = (SecP192K1FieldElement)this.x;
        SecP192K1FieldElement secP192K1FieldElement2 = (SecP192K1FieldElement)this.zs[0];
        int[] arr_v = Nat192.create();
        SecP192K1Field.square(secP192K1FieldElement0.x, arr_v);
        int[] arr_v1 = Nat192.create();
        SecP192K1Field.square(arr_v, arr_v1);
        int[] arr_v2 = Nat192.create();
        SecP192K1Field.square(secP192K1FieldElement1.x, arr_v2);
        SecP192K1Field.reduce32(Nat192.addBothTo(arr_v2, arr_v2, arr_v2), arr_v2);
        SecP192K1Field.multiply(arr_v, secP192K1FieldElement1.x, arr_v);
        SecP192K1Field.reduce32(Nat.shiftUpBits(6, arr_v, 2, 0), arr_v);
        int[] arr_v3 = Nat192.create();
        SecP192K1Field.reduce32(Nat.shiftUpBits(6, arr_v1, 3, 0, arr_v3), arr_v3);
        SecP192K1FieldElement secP192K1FieldElement3 = new SecP192K1FieldElement(arr_v1);
        SecP192K1Field.square(arr_v2, secP192K1FieldElement3.x);
        SecP192K1Field.subtract(secP192K1FieldElement3.x, arr_v, secP192K1FieldElement3.x);
        SecP192K1Field.subtract(secP192K1FieldElement3.x, arr_v, secP192K1FieldElement3.x);
        SecP192K1FieldElement secP192K1FieldElement4 = new SecP192K1FieldElement(arr_v);
        SecP192K1Field.subtract(arr_v, secP192K1FieldElement3.x, secP192K1FieldElement4.x);
        SecP192K1Field.multiply(secP192K1FieldElement4.x, arr_v2, secP192K1FieldElement4.x);
        SecP192K1Field.subtract(secP192K1FieldElement4.x, arr_v3, secP192K1FieldElement4.x);
        SecP192K1FieldElement secP192K1FieldElement5 = new SecP192K1FieldElement(arr_v2);
        SecP192K1Field.twice(secP192K1FieldElement0.x, secP192K1FieldElement5.x);
        if(!secP192K1FieldElement2.isOne()) {
            SecP192K1Field.multiply(secP192K1FieldElement5.x, secP192K1FieldElement2.x, secP192K1FieldElement5.x);
        }
        return new SecP192K1Point(eCCurve0, secP192K1FieldElement3, secP192K1FieldElement4, new ECFieldElement[]{secP192K1FieldElement5}, this.withCompression);
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twicePlus(ECPoint eCPoint0) {
    }
}

