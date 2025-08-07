package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractF2m;
import org.bouncycastle.math.ec.ECPoint;

public class SecT233R1Point extends AbstractF2m {
    public SecT233R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecT233R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    SecT233R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint add(ECPoint eCPoint0) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint detach() {
        return new SecT233R1Point(null, this.getAffineXCoord(), this.getAffineYCoord());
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
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twice() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twicePlus(ECPoint eCPoint0) {
    }
}

