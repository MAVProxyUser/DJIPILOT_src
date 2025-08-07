package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECConstants;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractF2m;
import org.bouncycastle.math.ec.ECPoint;

public class SecT163R1Point extends AbstractF2m {
    public SecT163R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecT163R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    SecT163R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint add(ECPoint eCPoint0) {
        ECFieldElement eCFieldElement8;
        ECFieldElement eCFieldElement7;
        ECFieldElement eCFieldElement6;
        if(this.isInfinity()) {
            return eCPoint0;
        }
        if(eCPoint0.isInfinity()) {
            return this;
        }
        ECCurve eCCurve0 = this.getCurve();
        ECFieldElement eCFieldElement0 = this.x;
        ECFieldElement eCFieldElement1 = eCPoint0.getRawXCoord();
        if(eCFieldElement0.isZero()) {
            return eCFieldElement1.isZero() ? eCCurve0.getInfinity() : eCPoint0.add(this);
        }
        ECFieldElement eCFieldElement2 = this.y;
        ECFieldElement eCFieldElement3 = this.zs[0];
        ECFieldElement eCFieldElement4 = eCPoint0.getRawYCoord();
        ECFieldElement eCFieldElement5 = eCPoint0.getZCoord(0);
        boolean z = eCFieldElement3.isOne();
        if(z) {
            eCFieldElement6 = eCFieldElement1;
            eCFieldElement7 = eCFieldElement4;
        }
        else {
            eCFieldElement6 = eCFieldElement1.multiply(eCFieldElement3);
            eCFieldElement7 = eCFieldElement4.multiply(eCFieldElement3);
        }
        boolean z1 = eCFieldElement5.isOne();
        if(z1) {
            eCFieldElement8 = eCFieldElement2;
        }
        else {
            eCFieldElement0 = eCFieldElement0.multiply(eCFieldElement5);
            eCFieldElement8 = eCFieldElement2.multiply(eCFieldElement5);
        }
        ECFieldElement eCFieldElement9 = eCFieldElement8.add(eCFieldElement7);
        ECFieldElement eCFieldElement10 = eCFieldElement0.add(eCFieldElement6);
        if(eCFieldElement10.isZero()) {
            return eCFieldElement9.isZero() ? this.twice() : eCCurve0.getInfinity();
        }
        if(eCFieldElement1.isZero()) {
            ECPoint eCPoint1 = this.normalize();
            ECFieldElement eCFieldElement11 = eCPoint1.getXCoord();
            ECFieldElement eCFieldElement12 = eCPoint1.getYCoord();
            ECFieldElement eCFieldElement13 = eCFieldElement12.add(eCFieldElement4).divide(eCFieldElement11);
            ECFieldElement eCFieldElement14 = eCFieldElement13.square().add(eCFieldElement13).add(eCFieldElement11).add(eCCurve0.getA());
            if(eCFieldElement14.isZero()) {
                boolean z2 = this.withCompression;
                return new SecT163R1Point(eCCurve0, eCFieldElement14, eCCurve0.getB().sqrt(), z2);
            }
            return new SecT163R1Point(eCCurve0, eCFieldElement14, eCFieldElement13.multiply(eCFieldElement11.add(eCFieldElement14)).add(eCFieldElement14).add(eCFieldElement12).divide(eCFieldElement14).add(eCFieldElement14), new ECFieldElement[]{eCCurve0.fromBigInteger(ECConstants.ONE)}, this.withCompression);
        }
        ECFieldElement eCFieldElement15 = eCFieldElement10.square();
        ECFieldElement eCFieldElement16 = eCFieldElement9.multiply(eCFieldElement0);
        ECFieldElement eCFieldElement17 = eCFieldElement9.multiply(eCFieldElement6);
        ECFieldElement eCFieldElement18 = eCFieldElement16.multiply(eCFieldElement17);
        if(eCFieldElement18.isZero()) {
            boolean z3 = this.withCompression;
            return new SecT163R1Point(eCCurve0, eCFieldElement18, eCCurve0.getB().sqrt(), z3);
        }
        ECFieldElement eCFieldElement19 = eCFieldElement9.multiply(eCFieldElement15);
        ECFieldElement eCFieldElement20 = z1 ? eCFieldElement19 : eCFieldElement19.multiply(eCFieldElement5);
        ECFieldElement eCFieldElement21 = eCFieldElement17.add(eCFieldElement15).squarePlusProduct(eCFieldElement20, eCFieldElement2.add(eCFieldElement3));
        if(!z) {
            eCFieldElement20 = eCFieldElement20.multiply(eCFieldElement3);
        }
        return new SecT163R1Point(eCCurve0, eCFieldElement18, eCFieldElement21, new ECFieldElement[]{eCFieldElement20}, this.withCompression);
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
        return new SecT163R1Point(this.curve, eCFieldElement0, eCFieldElement1.add(eCFieldElement2), new ECFieldElement[]{eCFieldElement2}, this.withCompression);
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
            ECFieldElement eCFieldElement8 = eCFieldElement3.multiply(eCFieldElement4);
            ECFieldElement eCFieldElement9 = eCCurve0.getA().multiply(eCFieldElement7).add(eCFieldElement6).add(eCFieldElement8);
            ECFieldElement eCFieldElement10 = eCPoint0.getRawYCoord().addOne();
            ECFieldElement eCFieldElement11 = eCCurve0.getA().add(eCFieldElement10).multiply(eCFieldElement7).add(eCFieldElement6).multiplyPlusProduct(eCFieldElement9, eCFieldElement5, eCFieldElement7);
            ECFieldElement eCFieldElement12 = eCFieldElement1.multiply(eCFieldElement7);
            ECFieldElement eCFieldElement13 = eCFieldElement12.add(eCFieldElement9).square();
            if(eCFieldElement13.isZero()) {
                return eCFieldElement11.isZero() ? eCPoint0.twice() : eCCurve0.getInfinity();
            }
            if(eCFieldElement11.isZero()) {
                boolean z = this.withCompression;
                return new SecT163R1Point(eCCurve0, eCFieldElement11, eCCurve0.getB().sqrt(), z);
            }
            ECFieldElement eCFieldElement14 = eCFieldElement11.square().multiply(eCFieldElement12);
            ECFieldElement eCFieldElement15 = eCFieldElement11.multiply(eCFieldElement13).multiply(eCFieldElement7);
            return new SecT163R1Point(eCCurve0, eCFieldElement14, eCFieldElement11.add(eCFieldElement13).square().multiplyPlusProduct(eCFieldElement9, eCFieldElement10, eCFieldElement15), new ECFieldElement[]{eCFieldElement15}, this.withCompression);
        }
        return this.twice().add(eCPoint0);
    }
}

