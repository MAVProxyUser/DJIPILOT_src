package org.bouncycastle.math.ec.custom.sec;

import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECPoint.AbstractFp;
import org.bouncycastle.math.ec.ECPoint;

public class SecP256R1Point extends AbstractFp {
    public SecP256R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1) {
    }

    public SecP256R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, boolean z) {
    }

    SecP256R1Point(ECCurve eCCurve0, ECFieldElement eCFieldElement0, ECFieldElement eCFieldElement1, ECFieldElement[] arr_eCFieldElement, boolean z) {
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

