package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractFp;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.raw.Nat224;

public class SecP224R1Point extends AbstractFp {
    public SecP224R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecP224R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    SecP224R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint add(ECPoint eCPoint0) {
        int[] arr_v7;
        int[] arr_v6;
        int[] arr_v5;
        int[] arr_v4;
        if(this.isInfinity()) {
            return eCPoint0;
        }
        if(eCPoint0.isInfinity()) {
            return this;
        }
        if(this == eCPoint0) {
            return this.twice();
        }
        ECCurve eCCurve0 = this.getCurve();
        SecP224R1FieldElement secP224R1FieldElement0 = (SecP224R1FieldElement)this.x;
        SecP224R1FieldElement secP224R1FieldElement1 = (SecP224R1FieldElement)this.y;
        SecP224R1FieldElement secP224R1FieldElement2 = (SecP224R1FieldElement)eCPoint0.getXCoord();
        SecP224R1FieldElement secP224R1FieldElement3 = (SecP224R1FieldElement)eCPoint0.getYCoord();
        SecP224R1FieldElement secP224R1FieldElement4 = (SecP224R1FieldElement)this.zs[0];
        SecP224R1FieldElement secP224R1FieldElement5 = (SecP224R1FieldElement)eCPoint0.getZCoord(0);
        int[] arr_v = Nat224.createExt();
        int[] arr_v1 = Nat224.create();
        int[] arr_v2 = Nat224.create();
        int[] arr_v3 = Nat224.create();
        boolean z = secP224R1FieldElement4.isOne();
        if(z) {
            arr_v4 = secP224R1FieldElement2.x;
            arr_v5 = secP224R1FieldElement3.x;
        }
        else {
            SecP224R1Field.square(secP224R1FieldElement4.x, arr_v2);
            SecP224R1Field.multiply(arr_v2, secP224R1FieldElement2.x, arr_v1);
            SecP224R1Field.multiply(arr_v2, secP224R1FieldElement4.x, arr_v2);
            SecP224R1Field.multiply(arr_v2, secP224R1FieldElement3.x, arr_v2);
            arr_v4 = arr_v1;
            arr_v5 = arr_v2;
        }
        boolean z1 = secP224R1FieldElement5.isOne();
        if(z1) {
            arr_v6 = secP224R1FieldElement0.x;
            arr_v7 = secP224R1FieldElement1.x;
        }
        else {
            SecP224R1Field.square(secP224R1FieldElement5.x, arr_v3);
            SecP224R1Field.multiply(arr_v3, secP224R1FieldElement0.x, arr_v);
            SecP224R1Field.multiply(arr_v3, secP224R1FieldElement5.x, arr_v3);
            SecP224R1Field.multiply(arr_v3, secP224R1FieldElement1.x, arr_v3);
            arr_v6 = arr_v;
            arr_v7 = arr_v3;
        }
        int[] arr_v8 = Nat224.create();
        SecP224R1Field.subtract(arr_v6, arr_v4, arr_v8);
        SecP224R1Field.subtract(arr_v7, arr_v5, arr_v1);
        if(Nat224.isZero(arr_v8)) {
            return Nat224.isZero(arr_v1) ? this.twice() : eCCurve0.getInfinity();
        }
        SecP224R1Field.square(arr_v8, arr_v2);
        int[] arr_v9 = Nat224.create();
        SecP224R1Field.multiply(arr_v2, arr_v8, arr_v9);
        SecP224R1Field.multiply(arr_v2, arr_v6, arr_v2);
        SecP224R1Field.negate(arr_v9, arr_v9);
        Nat224.mul(arr_v7, arr_v9, arr_v);
        SecP224R1Field.reduce32(Nat224.addBothTo(arr_v2, arr_v2, arr_v9), arr_v9);
        SecP224R1FieldElement secP224R1FieldElement6 = new SecP224R1FieldElement(arr_v3);
        SecP224R1Field.square(arr_v1, secP224R1FieldElement6.x);
        SecP224R1Field.subtract(secP224R1FieldElement6.x, arr_v9, secP224R1FieldElement6.x);
        SecP224R1FieldElement secP224R1FieldElement7 = new SecP224R1FieldElement(arr_v9);
        SecP224R1Field.subtract(arr_v2, secP224R1FieldElement6.x, secP224R1FieldElement7.x);
        SecP224R1Field.multiplyAddToExt(secP224R1FieldElement7.x, arr_v1, arr_v);
        SecP224R1Field.reduce(arr_v, secP224R1FieldElement7.x);
        SecP224R1FieldElement secP224R1FieldElement8 = new SecP224R1FieldElement(arr_v8);
        if(!z) {
            SecP224R1Field.multiply(secP224R1FieldElement8.x, secP224R1FieldElement4.x, secP224R1FieldElement8.x);
        }
        if(!z1) {
            SecP224R1Field.multiply(secP224R1FieldElement8.x, secP224R1FieldElement5.x, secP224R1FieldElement8.x);
        }
        return new SecP224R1Point(eCCurve0, secP224R1FieldElement6, secP224R1FieldElement7, new ECFieldElement[]{secP224R1FieldElement8}, this.withCompression);
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint detach() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint negate() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint threeTimes() {
        return !this.isInfinity() && !this.y.isZero() ? this.twice().add(this) : this;
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twice() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twicePlus(ECPoint eCPoint0) {
        if(this == eCPoint0) {
            return this.threeTimes();
        }
        if(this.isInfinity()) {
            return eCPoint0;
        }
        if(eCPoint0.isInfinity()) {
            return this.twice();
        }
        return this.y.isZero() ? eCPoint0 : this.twice().add(eCPoint0);
    }
}

