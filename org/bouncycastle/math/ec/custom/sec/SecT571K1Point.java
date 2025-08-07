package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractF2m;
import org.bouncycastle.math.ec.ECPoint;

public class SecT571K1Point extends AbstractF2m {
    public SecT571K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecT571K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    SecT571K1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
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
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twice() {
        if(this.isInfinity()) {
            return this;
        }
        ECCurve eCCurve0 = this.getCurve();
        ECFieldElement eCFieldElement0 = this.x;
        if(eCFieldElement0.isZero()) {
            return eCCurve0.getInfinity();
        }
        ECFieldElement eCFieldElement1 = this.y;
        ECFieldElement eCFieldElement2 = this.zs[0];
        boolean z = eCFieldElement2.isOne();
        ECFieldElement eCFieldElement3 = z ? eCFieldElement2 : eCFieldElement2.square();
        ECFieldElement eCFieldElement4 = z ? eCFieldElement1.square().add(eCFieldElement1) : eCFieldElement1.add(eCFieldElement2).multiply(eCFieldElement1);
        if(eCFieldElement4.isZero()) {
            return new SecT571K1Point(eCCurve0, eCFieldElement4, eCCurve0.getB(), this.withCompression);
        }
        ECFieldElement eCFieldElement5 = eCFieldElement4.square();
        ECFieldElement eCFieldElement6 = z ? eCFieldElement4 : eCFieldElement4.multiply(eCFieldElement3);
        ECFieldElement eCFieldElement7 = eCFieldElement1.add(eCFieldElement0).square();
        if(!z) {
            eCFieldElement2 = eCFieldElement3.square();
        }
        return new SecT571K1Point(eCCurve0, eCFieldElement5, eCFieldElement7.add(eCFieldElement4).add(eCFieldElement3).multiply(eCFieldElement7).add(eCFieldElement2).add(eCFieldElement5).add(eCFieldElement6), new ECFieldElement[]{eCFieldElement6}, this.withCompression);
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twicePlus(ECPoint eCPoint0) {
    }
}

