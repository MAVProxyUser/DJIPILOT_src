package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractF2m;
import org.bouncycastle.math.ec.ECPoint;

public class SecT283R1Point extends AbstractF2m {
    public SecT283R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
        this(eCCurve0, eCFieldElement0, eCFieldElement1, false);
    }

    public SecT283R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    SecT283R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint add(ECPoint eCPoint0) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint detach() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public boolean getCompressionYTilde() {
        ECFieldElement eCFieldElement0 = this.getRawXCoord();
        return eCFieldElement0.isZero() ? false : this.getRawYCoord().testBitZero() != eCFieldElement0.testBitZero();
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
        return new SecT283R1Point(this.curve, eCFieldElement0, eCFieldElement1.add(eCFieldElement2), new ECFieldElement[]{eCFieldElement2}, this.withCompression);
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twice() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twicePlus(ECPoint eCPoint0) {
    }
}

