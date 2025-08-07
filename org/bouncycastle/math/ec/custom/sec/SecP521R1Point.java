package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractFp;
import org.bouncycastle.math.ec.ECPoint;

public class SecP521R1Point extends AbstractFp {
    public SecP521R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecP521R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    SecP521R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint add(ECPoint eCPoint0) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint detach() {
    }

    protected ECFieldElement doubleProductFromSquares(ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
    }

    protected ECFieldElement eight(ECFieldElement eCFieldElement0) {
    }

    protected ECFieldElement four(ECFieldElement eCFieldElement0) {
        return this.two(this.two(eCFieldElement0));
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint negate() {
        return this.isInfinity() ? this : new SecP521R1Point(this.curve, this.x, this.y.negate(), this.zs, this.withCompression);
    }

    protected ECFieldElement three(ECFieldElement eCFieldElement0) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint threeTimes() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twice() {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint twicePlus(ECPoint eCPoint0) {
    }

    protected ECFieldElement two(ECFieldElement eCFieldElement0) {
    }
}

