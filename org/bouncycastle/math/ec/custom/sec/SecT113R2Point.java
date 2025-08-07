package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractF2m;
import org.bouncycastle.math.ec.ECPoint;

public class SecT113R2Point extends AbstractF2m {
    public SecT113R2Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecT113R2Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
        super(eCCurve0, eCFieldElement0, eCFieldElement1);
        if((eCFieldElement0 == null ? 1 : 0) == (eCFieldElement1 == null ? 1 : 0)) {
            this.withCompression = z;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    SecT113R2Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint add(ECPoint eCPoint0) {
    }

    @Override  // org.bouncycastle.math.ec.ECPoint
    public ECPoint detach() {
        return new SecT113R2Point(null, this.getAffineXCoord(), this.getAffineYCoord());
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
    }
}

