package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractF2m;
import org.bouncycastle.math.ec.ECPoint;

public class SecT239K1Point extends AbstractF2m {
    public SecT239K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecT239K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    SecT239K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
        super(eCCurve0, eCFieldElement0, eCFieldElement1, arr_eCFieldElement);
        this.withCompression = z;
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint add(ECPoint eCPoint0) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint detach() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public boolean getCompressionYTilde() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECFieldElement getYCoord() {
        ECFieldElement eCFieldElement0 = this.x;
        ECFieldElement eCFieldElement1 = this.y;
        if(!this.isInfinity() && !eCFieldElement0.isZero()) {
            ECFieldElement eCFieldElement2 = eCFieldElement1.add(eCFieldElement0).multiply(eCFieldElement0);
            ECFieldElement eCFieldElement3 = this.zs[0];
            return eCFieldElement3.isOne() ? eCFieldElement2 : eCFieldElement2.divide(eCFieldElement3);
        }
        return eCFieldElement1;
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint negate() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twice() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twicePlus(ECPoint eCPoint0) {
        if(this.isInfinity()) {
            return eCPoint0;
        }
        if(eCPoint0.isInfinity()) {
            return this.twice();
        }
        ECCurve eCCurve0 = this.getCurve();
        ECFieldElement eCFieldElement0 = this.x;
        if(eCFieldElement0.isZero()) {
            return eCPoint0;
        }
        ECFieldElement eCFieldElement1 = eCPoint0.getRawXCoord();
        ECFieldElement eCFieldElement2 = eCPoint0.getZCoord(0);
        if(!eCFieldElement1.isZero() && (eCFieldElement2.isOne())) {
            ECFieldElement eCFieldElement3 = this.y;
            ECFieldElement eCFieldElement4 = this.zs[0];
            ECFieldElement eCFieldElement5 = eCFieldElement0.square();
            ECFieldElement eCFieldElement6 = eCFieldElement3.square();
            ECFieldElement eCFieldElement7 = eCFieldElement4.square();
            ECFieldElement eCFieldElement8 = eCFieldElement6.add(eCFieldElement3.multiply(eCFieldElement4));
            ECFieldElement eCFieldElement9 = eCPoint0.getRawYCoord().addOne();
            ECFieldElement eCFieldElement10 = eCFieldElement9.multiply(eCFieldElement7).add(eCFieldElement6).multiplyPlusProduct(eCFieldElement8, eCFieldElement5, eCFieldElement7);
            ECFieldElement eCFieldElement11 = eCFieldElement1.multiply(eCFieldElement7);
            ECFieldElement eCFieldElement12 = eCFieldElement11.add(eCFieldElement8).square();
            if(eCFieldElement12.isZero()) {
                return eCFieldElement10.isZero() ? eCPoint0.twice() : eCCurve0.getInfinity();
            }
            if(eCFieldElement10.isZero()) {
                return new SecT239K1Point(eCCurve0, eCFieldElement10, eCCurve0.getB(), this.withCompression);
            }
            ECFieldElement eCFieldElement13 = eCFieldElement10.square().multiply(eCFieldElement11);
            ECFieldElement eCFieldElement14 = eCFieldElement10.multiply(eCFieldElement12).multiply(eCFieldElement7);
            return new SecT239K1Point(eCCurve0, eCFieldElement13, eCFieldElement10.add(eCFieldElement12).square().multiplyPlusProduct(eCFieldElement8, eCFieldElement9, eCFieldElement14), new ECFieldElement[]{eCFieldElement14}, this.withCompression);
        }
        return this.twice().add(eCPoint0);
    }
}

