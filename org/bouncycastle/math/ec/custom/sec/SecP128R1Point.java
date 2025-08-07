package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractFp;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.raw.Nat128;

public class SecP128R1Point extends AbstractFp {
    public SecP128R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecP128R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    SecP128R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
        super(eCCurve0, eCFieldElement0, eCFieldElement1, arr_eCFieldElement);
        this.withCompression = z;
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
        SecP128R1FieldElement secP128R1FieldElement0 = (SecP128R1FieldElement)this.x;
        SecP128R1FieldElement secP128R1FieldElement1 = (SecP128R1FieldElement)this.y;
        SecP128R1FieldElement secP128R1FieldElement2 = (SecP128R1FieldElement)eCPoint0.getXCoord();
        SecP128R1FieldElement secP128R1FieldElement3 = (SecP128R1FieldElement)eCPoint0.getYCoord();
        SecP128R1FieldElement secP128R1FieldElement4 = (SecP128R1FieldElement)this.zs[0];
        SecP128R1FieldElement secP128R1FieldElement5 = (SecP128R1FieldElement)eCPoint0.getZCoord(0);
        int[] arr_v = Nat128.createExt();
        int[] arr_v1 = Nat128.create();
        int[] arr_v2 = Nat128.create();
        int[] arr_v3 = Nat128.create();
        boolean z = secP128R1FieldElement4.isOne();
        if(z) {
            arr_v4 = secP128R1FieldElement2.x;
            arr_v5 = secP128R1FieldElement3.x;
        }
        else {
            SecP128R1Field.square(secP128R1FieldElement4.x, arr_v2);
            SecP128R1Field.multiply(arr_v2, secP128R1FieldElement2.x, arr_v1);
            SecP128R1Field.multiply(arr_v2, secP128R1FieldElement4.x, arr_v2);
            SecP128R1Field.multiply(arr_v2, secP128R1FieldElement3.x, arr_v2);
            arr_v4 = arr_v1;
            arr_v5 = arr_v2;
        }
        boolean z1 = secP128R1FieldElement5.isOne();
        if(z1) {
            arr_v6 = secP128R1FieldElement0.x;
            arr_v7 = secP128R1FieldElement1.x;
        }
        else {
            SecP128R1Field.square(secP128R1FieldElement5.x, arr_v3);
            SecP128R1Field.multiply(arr_v3, secP128R1FieldElement0.x, arr_v);
            SecP128R1Field.multiply(arr_v3, secP128R1FieldElement5.x, arr_v3);
            SecP128R1Field.multiply(arr_v3, secP128R1FieldElement1.x, arr_v3);
            arr_v6 = arr_v;
            arr_v7 = arr_v3;
        }
        int[] arr_v8 = Nat128.create();
        SecP128R1Field.subtract(arr_v6, arr_v4, arr_v8);
        SecP128R1Field.subtract(arr_v7, arr_v5, arr_v1);
        if(Nat128.isZero(arr_v8)) {
            return Nat128.isZero(arr_v1) ? this.twice() : eCCurve0.getInfinity();
        }
        SecP128R1Field.square(arr_v8, arr_v2);
        int[] arr_v9 = Nat128.create();
        SecP128R1Field.multiply(arr_v2, arr_v8, arr_v9);
        SecP128R1Field.multiply(arr_v2, arr_v6, arr_v2);
        SecP128R1Field.negate(arr_v9, arr_v9);
        Nat128.mul(arr_v7, arr_v9, arr_v);
        SecP128R1Field.reduce32(Nat128.addBothTo(arr_v2, arr_v2, arr_v9), arr_v9);
        SecP128R1FieldElement secP128R1FieldElement6 = new SecP128R1FieldElement(arr_v3);
        SecP128R1Field.square(arr_v1, secP128R1FieldElement6.x);
        SecP128R1Field.subtract(secP128R1FieldElement6.x, arr_v9, secP128R1FieldElement6.x);
        SecP128R1FieldElement secP128R1FieldElement7 = new SecP128R1FieldElement(arr_v9);
        SecP128R1Field.subtract(arr_v2, secP128R1FieldElement6.x, secP128R1FieldElement7.x);
        SecP128R1Field.multiplyAddToExt(secP128R1FieldElement7.x, arr_v1, arr_v);
        SecP128R1Field.reduce(arr_v, secP128R1FieldElement7.x);
        SecP128R1FieldElement secP128R1FieldElement8 = new SecP128R1FieldElement(arr_v8);
        if(!z) {
            SecP128R1Field.multiply(secP128R1FieldElement8.x, secP128R1FieldElement4.x, secP128R1FieldElement8.x);
        }
        if(!z1) {
            SecP128R1Field.multiply(secP128R1FieldElement8.x, secP128R1FieldElement5.x, secP128R1FieldElement8.x);
        }
        return new SecP128R1Point(eCCurve0, secP128R1FieldElement6, secP128R1FieldElement7, new ECFieldElement[]{secP128R1FieldElement8}, this.withCompression);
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

