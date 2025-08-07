package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractF2m;
import org.bouncycastle.math.ec.ECPoint;

public class SecT163R2Point extends AbstractF2m {
    public SecT163R2Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        this(eCCurve0, eCFieldElement0, eCFieldElement1, false);
    }

    public SecT163R2Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
        super(eCCurve0, eCFieldElement0, eCFieldElement1);
        if((eCFieldElement0 == null ? 1 : 0) == (eCFieldElement1 == null ? 1 : 0)) {
            this.withCompression = z;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    SecT163R2Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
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
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint negate() {
        if(this.isInfinity()) {
            return this;
        }
        ECFieldElement eCFieldElement0 = this.x;
        if(eCFieldElement0.isZero()) {
            return this;
        }
        ECFieldElement eCFieldElement1 = this.y;
        ECFieldElement eCFieldElement2 = this.zs[0];
        return new SecT163R2Point(this.curve, eCFieldElement0, eCFieldElement1.add(eCFieldElement2), new ECFieldElement[]{eCFieldElement2}, this.withCompression);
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
            ECFieldElement eCFieldElement5 = eCPoint0.getRawYCoord();
            ECFieldElement eCFieldElement6 = eCFieldElement0.square();
            ECFieldElement eCFieldElement7 = eCFieldElement3.square();
            ECFieldElement eCFieldElement8 = eCFieldElement4.square();
            ECFieldElement eCFieldElement9 = eCFieldElement3.multiply(eCFieldElement4);
            ECFieldElement eCFieldElement10 = eCFieldElement8.add(eCFieldElement7).add(eCFieldElement9);
            ECFieldElement eCFieldElement11 = eCFieldElement5.multiply(eCFieldElement8).add(eCFieldElement7).multiplyPlusProduct(eCFieldElement10, eCFieldElement6, eCFieldElement8);
            ECFieldElement eCFieldElement12 = eCFieldElement1.multiply(eCFieldElement8);
            ECFieldElement eCFieldElement13 = eCFieldElement12.add(eCFieldElement10).square();
            if(eCFieldElement13.isZero()) {
                return eCFieldElement11.isZero() ? eCPoint0.twice() : eCCurve0.getInfinity();
            }
            if(eCFieldElement11.isZero()) {
                boolean z = this.withCompression;
                return new SecT163R2Point(eCCurve0, eCFieldElement11, eCCurve0.getB().sqrt(), z);
            }
            ECFieldElement eCFieldElement14 = eCFieldElement11.square().multiply(eCFieldElement12);
            ECFieldElement eCFieldElement15 = eCFieldElement11.multiply(eCFieldElement13).multiply(eCFieldElement8);
            return new SecT163R2Point(eCCurve0, eCFieldElement14, eCFieldElement11.add(eCFieldElement13).square().multiplyPlusProduct(eCFieldElement10, eCFieldElement5.addOne(), eCFieldElement15), new ECFieldElement[]{eCFieldElement15}, this.withCompression);
        }
        return this.twice().add(eCPoint0);
    }
}

